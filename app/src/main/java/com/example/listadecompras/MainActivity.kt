package com.example.listadecompras

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var editTextItem: EditText
    private lateinit var buttonAdd: Button
    private lateinit var recyclerViewItems: RecyclerView
    private lateinit var textViewEmpty: TextView
    private lateinit var adapter: ItemCompraAdapter
    private val listaDeCompras = mutableListOf<ItemCompra>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializa as views
        editTextItem = findViewById(R.id.editTextItem)
        buttonAdd = findViewById(R.id.buttonAdd)
        recyclerViewItems = findViewById(R.id.recyclerViewItems)
        textViewEmpty = findViewById(R.id.textViewEmpty)

        // Configura o RecyclerView
        recyclerViewItems.layoutManager = LinearLayoutManager(this)
        adapter = ItemCompraAdapter(
            listaDeCompras,
            { item -> atualizarItem(item) },
            { item -> removerItem(item) }
        )
        recyclerViewItems.adapter = adapter

        // Configura o botão de adicionar
        buttonAdd.setOnClickListener {
            adicionarItem()
        }

        // Verifica se a lista está vazia
        atualizarVisibilidadeListaVazia()
    }

    private fun adicionarItem() {
        val nomeItem = editTextItem.text.toString().trim()
        if (nomeItem.isNotEmpty()) {
            val novoItem = ItemCompra(nome = nomeItem)
            adapter.adicionarItem(novoItem)
            editTextItem.text.clear()
            atualizarVisibilidadeListaVazia()
        }
    }

    private fun atualizarItem(item: ItemCompra) {
        // Atualização já é feita no adapter quando o checkbox é clicado
    }

    private fun removerItem(item: ItemCompra) {
        adapter.removerItem(item)
        atualizarVisibilidadeListaVazia()
    }

    private fun atualizarVisibilidadeListaVazia() {
        if (listaDeCompras.isEmpty()) {
            textViewEmpty.visibility = View.VISIBLE
            recyclerViewItems.visibility = View.GONE
        } else {
            textViewEmpty.visibility = View.GONE
            recyclerViewItems.visibility = View.VISIBLE
        }
    }
}