package gal.uvigo.recyclerviewdemo.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import gal.uvigo.recyclerviewdemo.R
import gal.uvigo.recyclerviewdemo.model.Person

// TODO 10: The new Adapter class must be derived from RecyclerView.Adapter.
// We will have to implement the onCreateViewHolder, onBindViewHolder, and getItemCount methods from the RecyclerView.Adapter class

class AdapterListBasic(private val people: MutableList<Person>) :
    RecyclerView.Adapter<AdapterListBasic.ContactVH>() {

    // TODO 11: Constructor to initialize the data source
    class ContactVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.image)
        val fullName: TextView = itemView.findViewById(R.id.full_name)
        val email: TextView = itemView.findViewById(R.id.email)
    }

    // TODO 12: Need to define the item layout

    // TODO 13: Typically, we'll define the ViewHolder class as an inner class.
    // Each instance holds references to the ImageView and TextView of an associated row item

    // TODO 14: Add the onCreateViewHolder method
    // This method is called by the layout manager when the RecyclerView needs a new view holder to represent an item
    // So,it inflates the item view from the view's layout file and wraps the view in a new ViewHolder instance

    // TODO 15: Inflate the view for a row item
    // TODO 16: Create a ViewHolder to hold view references inside the view

    // TODO 17: Add the onBindViewHolder method
    // This method is called when the layout manager is ready to display a particular view in the Recycler's view
    // visible screen area
    // Basically, the method fills the item at the specified row position with content from the data source
    // Gets the person information for the specified row position (and the corresponding image) and copies this data to the associated views.
    // Views are located via references stored in the view holder object (passed in through the holder parameter)

    // TODO 18: We add the getItemCount method
    // It returns the number of items in the data collection

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ContactVH {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_people_chat, parent, false)
        return ContactVH(itemView)
    }

    override fun onBindViewHolder(holder: ContactVH, position: Int) {
        val person = people[position]
        holder.fullName.text = person.name
        holder.email.text = person.email
        holder.image.setImageResource(person.imageResId!!)
    }

    override fun getItemCount(): Int = people.size

    fun addPersonAtTop(person: Person) {
        people.add(0, person)
        notifyItemInserted(0)
    }

}
