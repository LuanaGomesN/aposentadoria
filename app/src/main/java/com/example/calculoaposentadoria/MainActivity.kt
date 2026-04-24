package com.example.calculoaposentadoria

import android.app.Activity
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculoaposentadoria.databinding.ActivityMainBinding
import kotlin.toString

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        //Dados para Spinner
        val Itens = listOf("Masculino", "Feminino")
        //acessando o spinner
        val adapter = ArrayAdapter(this,android.R.layout.simple_spinner_item,Itens)
        binding.spinnerGenero.adapter = adapter

        binding.buttonCalcular.setOnClickListener{

            val idadeTexto = binding.editTextNome.text.toString()
            binding.textViewResultado.text = "Digite sua idade"

            val idade = idadeTexto.toInt()
            val generoSelecionado = binding.spinnerGenero.selectedItem.toString()
            var resultado: Int

            if (generoSelecionado == "Masculino"){
                resultado = 65 - idade
                if (resultado <= 0){
                    binding.textViewResultado.text = "Você já deveria estar aposentado"
                }
                else {
                    binding.textViewResultado.text = "Faltam $resultado anos para você se aposentar"
                }
            } else if(generoSelecionado == "Feminino"){
                resultado = 62 - idade
                if (resultado <= 0){
                    binding.textViewResultado.text = "Você já deveria estar aposentada"
                }
                else {
                    binding.textViewResultado.text =
                        "Faltam $resultado anos para você se aposentar"
                }

            }

        }
    }
}