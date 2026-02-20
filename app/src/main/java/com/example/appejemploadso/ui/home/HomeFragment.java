package com.example.appejemploadso.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appejemploadso.databinding.FragmentHomeBinding;
import com.example.appejemploadso.model.Character;
import com.example.appejemploadso.model.CharacterResponse;
import com.example.appejemploadso.service.RickAndMortyApi;
import com.example.appejemploadso.service.ApiClient;
import com.example.appejemploadso.ui.detail.CharacterDetailActivity;

import java.util.Collections;
import java.util.Comparator;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        RecyclerView recyclerView = binding.recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        fetchCharacters(recyclerView);

        return root;
    }

    private void fetchCharacters(RecyclerView recyclerView) {
        RickAndMortyApi apiService = ApiClient.getClient().create(RickAndMortyApi.class);
        Call<CharacterResponse> call = apiService.getCharacters();
        call.enqueue(new Callback<CharacterResponse>() {
            @Override
            public void onResponse(Call<CharacterResponse> call, Response<CharacterResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    CharacterResponse characterResponse = response.body();
                    List<Character> characters = characterResponse.getResults();
                    

                    Collections.sort(characters, new Comparator<Character>() {
                        @Override
                        public int compare(Character c1, Character c2) {
                            return c1.getName().compareTo(c2.getName());
                        }
                    });

                    CharacterAdapter adapter = new CharacterAdapter(characters, character -> {
                        // Handle item click
                        Intent intent = new Intent(getContext(), CharacterDetailActivity.class);
                        intent.putExtra("character_id", character.getId());  // Pass the character ID
                        startActivity(intent);
                    });
                    recyclerView.setAdapter(adapter);
                } else {
                    // Handle error
                }
            }

            @Override
            public void onFailure(Call<CharacterResponse> call, Throwable t) {
                // Handle error
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
