package com.example.freetoplay_finder.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.freetoplay_finder.Adapter.GameAdapter
import com.example.freetoplay_finder.R
import com.example.freetoplay_finder.data.GameService
import com.example.freetoplay_finder.data.Games
import com.example.freetoplay_finder.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    lateinit var adapter: GameAdapter
    var filteredGameList: List<Games> = emptyList()
    var originalGameList: List<Games> = emptyList()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        getGamesList()
        initUI()
    }

    fun initUI() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(query: String?): Boolean {

                return false
            }

            override fun onQueryTextChange(newText: String): Boolean {
                filteredGameList = originalGameList.filter { it.title.contains(newText, true) }
                adapter.updateItems(filteredGameList)
                return false
            }
        })

        adapter = GameAdapter(filteredGameList)
        binding.recyclerView.setHasFixedSize(true)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    fun getGamesList() {
        binding.progressBarView.isVisible = true
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val service = GameService.getInstance()
                originalGameList = service.getAllGames()
                filteredGameList = originalGameList
                CoroutineScope(Dispatchers.Main).launch {
                    adapter.updateItems(filteredGameList)
                    runOnUiThread {
                        binding.progressBarView.isVisible = false
                    }

                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

}