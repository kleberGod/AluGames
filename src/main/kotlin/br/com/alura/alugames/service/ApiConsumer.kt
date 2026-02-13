package org.example.br.com.alura.alugames.service

import com.google.gson.Gson
import org.example.br.com.alura.alugames.model.InfoJogo
import org.example.br.com.alura.alugames.model.Jogo
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse.BodyHandlers

class ApiConsumer {

    fun buscaJogo(id: String): Jogo? {
        val endereco = "https://www.cheapshark.com/api/1.0/games?id=$id"

        val client: HttpClient = HttpClient.newHttpClient()
        val request = HttpRequest.newBuilder()
            .uri(URI.create(endereco))
            .build()
        val response = client
            .send(request, BodyHandlers.ofString())

        val json = response.body()

        var meuJogo: Jogo? = null

        val gson = Gson()

        val resultado = runCatching {
            val meuInfoJogo = gson.fromJson(json, InfoJogo::class.java)
            meuJogo = Jogo(meuInfoJogo.info.title, meuInfoJogo.info.thumb)
        }

        resultado.onFailure { println("Jogo não encontrado!") }

        return meuJogo
    }
}