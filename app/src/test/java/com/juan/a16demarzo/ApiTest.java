package com.juan.a16demarzo;

import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.io.IOException;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ApiTest {

    private MockWebServer server;
    private ApiService apiService;

    @Before
    public void setup() throws IOException {
        server = new MockWebServer();
        server.start();

        apiService = new Retrofit.Builder()
                .baseUrl(server.url("/"))
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService.class);
    }

    @Test
    public void obtenerPost1DebeRetornarTituloCorrecto() throws IOException {
        // 1. Simulamos la respuesta JSON que daría Placeholder
        MockResponse mockResponse = new MockResponse()
                .setResponseCode(200)
                .setBody("{\"id\": 1, \"title\": \"Prueba SENA\", \"body\": \"Contenido de prueba\"}");

        server.enqueue(mockResponse);

        // 2. Ejecutamos la llamada
        Call<Post> call = apiService.getFirstPost();
        Response<Post> response = call.execute();

        // 3. Verificamos respuesta
        assertTrue(response.isSuccessful());
        Post post = response.body();
        assertEquals("Prueba SENA", post.getTitle());
        assertEquals(1, post.getId());
    }

    @After
    public void tearDown() throws IOException {
        server.shutdown();
    }
}
