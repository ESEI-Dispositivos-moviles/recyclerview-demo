package gal.uvigo.recyclerviewdemo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import gal.uvigo.recyclerviewdemo.adapter.AdapterListBasic
import gal.uvigo.recyclerviewdemo.data.DataGenerator
import gal.uvigo.recyclerviewdemo.model.Person

class MainActivity : AppCompatActivity() {
    private lateinit var contactsAdapter: AdapterListBasic
    private lateinit var contactsRecyclerView: RecyclerView
    private val contacts = mutableListOf<Person>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initRecyclerView()
        initFab()
    }

    private fun initRecyclerView() {
        contacts.clear()
        contacts.addAll(DataGenerator.getPeopleData(this))

        contactsRecyclerView = findViewById(R.id.contacts_list)

        contactsRecyclerView.layoutManager = LinearLayoutManager(this)

        contactsAdapter = AdapterListBasic()
        contactsRecyclerView.adapter = contactsAdapter
        contactsAdapter.submitList(contacts.toList())
    }

    private fun initFab() {
        val fab = findViewById<FloatingActionButton>(R.id.add_contact_fab)
        fab.setOnClickListener {
            val newPerson = DataGenerator.getRandomPerson(this)
            contacts.add(0, newPerson)
            contactsAdapter.submitList(contacts.toList())
            contactsRecyclerView.smoothScrollToPosition(0)
        }
    }
}
