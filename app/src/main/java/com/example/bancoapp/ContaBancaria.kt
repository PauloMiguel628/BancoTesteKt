package com.example.bancoapp

class ContaBancaria {

    // O 'private set' impede que o saldo seja alterado diretamente de fora da classe
    var saldo: Double = 0.0
        private set

    fun depositar(valor: Double): Boolean {
        if (valor > 0) {
            saldo += valor
            return true
        }
        return false
    }

    fun sacar(valor: Double): Boolean {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor
            return true
        }
        return false
    }
}