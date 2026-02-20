package com.example.appejemploadso.ui.detail;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.appejemploadso.R;
import com.example.appejemploadso.model.Character;
import com.example.appejemploadso.service.ApiClient;
import com.example.appejemploadso.service.RickAndMortyApi;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CharacterDetailActivity extends AppCompatActivity {

    private TextView nameTextView;
    private TextView statusTextView;
    private TextView speciesTextView;
    private ImageView imageView;
    private Button backButton;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_character_detail);

        // Inicialización de vistas
        nameTextView = findViewById(R.id.character_name);
        statusTextView = findViewById(R.id.character_status);
        speciesTextView = findViewById(R.id.character_species);
        imageView = findViewById(R.id.character_image);
        backButton = findViewById(R.id.back_button);

        // Obtener el ID del personaje desde el intent
        int characterId = getIntent().getIntExtra("character_id", -1);
        fetchCharacterDetails(characterId);

        // Acción del botón de "Volver"
        backButton.setOnClickListener(v -> finish()); // Finaliza la actividad y vuelve atrás
    }

    private void fetchCharacterDetails(int characterId) {
        RickAndMortyApi apiService = ApiClient.getClient().create(RickAndMortyApi.class);
        Call<Character> call = apiService.getCharacterDetails(characterId);

        call.enqueue(new Callback<Character>() {
            @Override
            public void onResponse(Call<Character> call, Response<Character> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Character character = response.body();

                    // Actualizar los campos de texto con los detalles del personaje
                    nameTextView.setText(character.getName());
                    statusTextView.setText(character.getStatus());
                    speciesTextView.setText(character.getSpecies());

                    // Cargar la imagen usando Glide
                    Glide.with(CharacterDetailActivity.this)
                            .load(character.getImage()) // URL de la imagen
                            .into(imageView);
                }
            }

            @Override
            public void onFailure(Call<Character> call, Throwable t) {
                // Manejar el error de la API
                nameTextView.setText(R.string.error_loading_character);
            }
        });
    }
}
