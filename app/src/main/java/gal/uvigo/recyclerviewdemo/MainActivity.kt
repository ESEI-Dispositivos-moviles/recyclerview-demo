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
import gal.uvigo.recyclerviewdemo.model.ListItem
import gal.uvigo.recyclerviewdemo.model.Person
import java.util.Locale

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
        contactsAdapter.submitList(buildListItems())
    }

    private fun initFab() {
        val fab = findViewById<FloatingActionButton>(R.id.add_contact_fab)
        fab.setOnClickListener {
            val newPerson = DataGenerator.getRandomPerson(this)
            contacts.add(newPerson)
            contactsAdapter.submitList(buildListItems())
            contactsRecyclerView.smoothScrollToPosition(0)
        }
    }

    // TODO 3. We define a buildListItem function that builds a list of ListItem objects.
    // It groups people alphabetically and emit headers + rows so the adapter can render both.
    private fun buildListItems(): List<ListItem> {
        if (contacts.isEmpty()) {
            return emptyList()
        }
        val sorted = contacts.sortedBy { it.name.lowercase() }
        val items = mutableListOf<ListItem>()
        var currentHeader: Char? = null
        for (person in sorted) {
            val headerChar = person.name.firstOrNull()?.uppercaseChar() ?: '#'
            if (headerChar != currentHeader) {
                items.add(ListItem.Header(headerChar.toString()))
                currentHeader = headerChar
            }
            items.add(ListItem.PersonRow(person))
        }
        return items
    }
}
