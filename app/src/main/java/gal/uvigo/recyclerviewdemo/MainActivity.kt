package gal.uvigo.recyclerviewdemo

import android.graphics.Canvas
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.ItemTouchHelper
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
        val swipeCallback = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            private val deleteIcon = ContextCompat.getDrawable(this@MainActivity, R.drawable.ic_delete_white_24)
            private val background = ColorDrawable(ContextCompat.getColor(this@MainActivity, R.color.dark_red))

            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false
            }

            override fun getSwipeDirs(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder): Int {
                val position = viewHolder.bindingAdapterPosition
                val item = contactsAdapter.currentList.getOrNull(position)
                return if (item is ListItem.PersonRow) {
                    super.getSwipeDirs(recyclerView, viewHolder)
                } else {
                    0
                }
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.bindingAdapterPosition
                val item = contactsAdapter.currentList.getOrNull(position)
                if (item is ListItem.PersonRow) {
                    contacts.remove(item.person)
                    contactsAdapter.submitList(buildListItems())
                } else {
                    contactsAdapter.notifyItemChanged(position)
                }
            }

            override fun onChildDraw(
                c: Canvas,
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                dX: Float,
                dY: Float,
                actionState: Int,
                isCurrentlyActive: Boolean
            ) {
                if (actionState == ItemTouchHelper.ACTION_STATE_SWIPE && dX < 0) {
                    val itemView = viewHolder.itemView
                    background.setBounds(
                        itemView.right + dX.toInt(),
                        itemView.top,
                        itemView.right,
                        itemView.bottom
                    )
                    background.draw(c)

                    deleteIcon?.let { icon ->
                        val iconMargin = (itemView.height - icon.intrinsicHeight) / 2
                        val iconTop = itemView.top + iconMargin
                        val iconBottom = iconTop + icon.intrinsicHeight
                        val iconRight = itemView.right - iconMargin
                        val iconLeft = iconRight - icon.intrinsicWidth
                        icon.setBounds(iconLeft, iconTop, iconRight, iconBottom)
                        icon.draw(c)
                    }
                } else {
                    background.setBounds(0, 0, 0, 0)
                }
                super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive)
            }
        }
        ItemTouchHelper(swipeCallback).attachToRecyclerView(contactsRecyclerView)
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
