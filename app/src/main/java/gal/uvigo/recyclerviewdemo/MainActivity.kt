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

        // TODO 1: Instantiate an ItemTouchHelper.SimpleCallback with dragDirs = 0 and swipeDirs = ItemTouchHelper.LEFT.
        // TODO 2: In onSwiped, map the adapter position back to a ListItem.PersonRow, remove that Person from contacts, and resubmit buildListItems().
        // TODO 3: In onMove simply return false because drag-and-drop reordering isn't supported in this list.
        // TODO 4: Call ItemTouchHelper(callback).attachToRecyclerView(contactsRecyclerView) so the swipe left gesture becomes active.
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
