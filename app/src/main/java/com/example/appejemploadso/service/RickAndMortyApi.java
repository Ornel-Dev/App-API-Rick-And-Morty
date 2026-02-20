package com.example.appejemploadso.service;

import com.example.appejemploadso.model.Character;
import com.example.appejemploadso.model.CharacterResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface RickAndMortyApi {
    @GET("character")
    Call<CharacterResponse> getCharacters();

    @GET("character/{id}")
    Call<Character> getCharacterDetails(@Path("id") int id); // Add this method
}
