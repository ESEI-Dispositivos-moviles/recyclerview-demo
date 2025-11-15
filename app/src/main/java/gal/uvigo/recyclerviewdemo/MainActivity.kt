package gal.uvigo.recyclerviewdemo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import gal.uvigo.recyclerviewdemo.adapter.AdapterListBasic
import gal.uvigo.recyclerviewdemo.data.DataGenerator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initRecyclerView();
    }

    private fun initRecyclerView() {
        val contacts = DataGenerator.getPeopleData(this)
        val recyclerView = findViewById<RecyclerView>(R.id.contacts_list)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = AdapterListBasic(contacts)
    }
}