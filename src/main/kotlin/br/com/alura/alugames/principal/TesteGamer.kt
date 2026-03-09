package org.example.br.com.alura.alugames.principal

import org.example.br.com.alura.alugames.model.Gamer

fun main() {
    val gamer1 = Gamer("kleber","kleberhotmail.com")
    println(gamer1)

    val gamer2 = Gamer("Bruna","Bruna@gmail.com", "12/10/1999", "brunahada")
    println(gamer2)

    gamer1.let {
        it.dataNascimento = "14/03/1999"
        it.usuario = "kleberchase"
    }.also {
        println(gamer1.idInterno)
    }

    println(gamer1)
}