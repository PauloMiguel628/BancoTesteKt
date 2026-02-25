package com.example.bancoapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var saldoAtual = 0.0

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referenciando os componentes da tela
        val tvSaldo = findViewById<TextView>(R.id.tvSaldo)
        val etValor = findViewById<EditText>(R.id.etValor)
        val btnDepositar = findViewById<Button>(R.id.btnDepositar)
        val btnSacar = findViewById<Button>(R.id.btnSacar)

        // Ação do botão Depositar
        btnDepositar.setOnClickListener {
            val valorInput = etValor.text.toString()
            if (valorInput.isNotEmpty()) {
                val valor = valorInput.toDouble()
                if (valor > 0) {
                    saldoAtual += valor
                    atualizarSaldo(tvSaldo)
                    etValor.text.clear()
                } else {
                    mostrarMensagem("Digite um valor maior que zero.")
                }
            } else {
                mostrarMensagem("Informe um valor.")
            }
        }

        // Ação do botão Sacar
        btnSacar.setOnClickListener {
            val valorInput = etValor.text.toString()
            if (valorInput.isNotEmpty()) {
                val valor = valorInput.toDouble()
                if (valor > 0 && saldoAtual >= valor) {
                    saldoAtual -= valor
                    atualizarSaldo(tvSaldo)
                    etValor.text.clear()
                } else if (valor > saldoAtual) {
                    mostrarMensagem("Saldo insuficiente.")
                } else {
                    mostrarMensagem("Digite um valor válido.")
                }
            } else {
                mostrarMensagem("Informe um valor.")
            }
        }
    }

    private fun atualizarSaldo(textView: TextView) {
        // Formata o saldo para exibir com duas casas decimais
        textView.text = String.format("Saldo: R$ %.2f", saldoAtual)
    }

    private fun mostrarMensagem(mensagem: String) {
        Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show()
    }
}