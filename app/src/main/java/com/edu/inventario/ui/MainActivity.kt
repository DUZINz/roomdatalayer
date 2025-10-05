package com.edu.inventario.ui
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.edu.inventario.data.AppDatabase
import com.edu.inventario.databinding.ActivityMainBinding
import com.edu.inventario.repository.InventarioRepository
import com.edu.inventario.viewmodel.InventarioViewModel
import com.edu.inventario.viewmodel.InventarioViewModelFactory
import kotlinx.coroutines.flow.collectLatest

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: InventarioViewModel by viewModels {
        InventarioViewModelFactory(
            InventarioRepository(AppDatabase.getDatabase(this).itemDao())
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Observa mudanças na lista
        lifecycleScope.launchWhenStarted {
            viewModel.todosOsItens.collectLatest { lista ->
                binding.textViewItens.text = lista.joinToString("\n") {
                    "${it.nome} (${it.raridade}) x${it.quantidade}"
                }
            }
        }

        // Exemplo: adiciona item ao clicar no botão
        binding.buttonAdicionar.setOnClickListener {
            val nome = binding.editTextNome.text.toString()
            val quantidade = binding.editTextQuantidade.text.toString().toInt()
            val raridade = binding.editTextRaridade.text.toString()

            viewModel.adicionarItem(nome, quantidade, raridade)
        }
    }
}
