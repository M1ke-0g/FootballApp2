package com.example.footballapp.data;

import com.example.footballapp.util.Constants; // <-- ¡La solución!
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    private static Retrofit retrofit;

    // Crea y devuelve una instancia de Retrofit
    public static Retrofit getRetrofitInstance() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(Constants.BASE_URL) // <-- Uso corregido
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    // Proporciona una instancia del servicio API
    public static FootballApiService getApiService() {
        return getRetrofitInstance().create(FootballApiService.class);
    }
}