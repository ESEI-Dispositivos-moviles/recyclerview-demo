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

class MainActivity : AppCompatActivity() {
    private lateinit var contactsAdapter: AdapterListBasic
    private lateinit var contactsRecyclerView: RecyclerView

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
        // TODO 06: Prepare the data source
        val contacts = DataGenerator.getPeopleData(this).toMutableList()

        // TODO 07: Get a reference to the RecyclerView in the layout
        contactsRecyclerView = findViewById(R.id.contacts_list)

        // TODO 08: Create a LayoutManager and plug it into RecyclerView
        contactsRecyclerView.layoutManager = LinearLayoutManager(this)
        // TODO 09: Create a new adapter class: AdapterListBasic class

        // TODO 22: Instantiate the adapter (pass its data source) and plug the new instance into the RecyclerView.
        contactsAdapter = AdapterListBasic(contacts)
        contactsRecyclerView.adapter = contactsAdapter
    }

    private fun initFab() {
        val fab = findViewById<FloatingActionButton>(R.id.add_contact_fab)
        fab.setOnClickListener {
            val newPerson = DataGenerator.getRandomPerson(this)
            contactsAdapter.addPersonAtTop(newPerson)
            contactsRecyclerView.smoothScrollToPosition(0)
        }
    }
}
