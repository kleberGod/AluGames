package org.example.br.com.alura.alugames.principal

import org.example.br.com.alura.alugames.model.Jogo
import org.example.br.com.alura.alugames.service.ApiConsumer
import java.util.*


fun main() {
    val leitura = Scanner(System.`in`)
    println("Digite um código de jogo:")
    val busca = leitura.nextLine()
    var meuJogo: Jogo? = null


    val buscaApi = ApiConsumer()
    meuJogo = buscaApi.buscaJogo(busca)

    if (meuJogo != null) {
        println("Deseja inserir descrição? S/N")
        val opcao = leitura.nextLine()
        if (opcao.equals("S", ignoreCase = true)) {
            println("insira a descrição:")
            val descricaoPersonalizada = leitura.nextLine();
            meuJogo?.descricao = descricaoPersonalizada
        } else {
            meuJogo?.descricao = meuJogo.titulo
        }
        println(meuJogo)
    }
}