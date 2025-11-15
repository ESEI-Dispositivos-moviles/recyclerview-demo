package gal.uvigo.recyclerviewdemo.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import gal.uvigo.recyclerviewdemo.R
import gal.uvigo.recyclerviewdemo.model.Person

// TODO 1. Change the base class to ListAdapter<Person, AdapterListBasic.ContactVH>(PersonDiff)
//  Remove the people constructor parameter.

class AdapterListBasic :
    ListAdapter<Person, AdapterListBasic.ContactVH>(PersonDiff) {

    class ContactVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.image)
        val fullName: TextView = itemView.findViewById(R.id.full_name)
        val email: TextView = itemView.findViewById(R.id.email)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ContactVH {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_people_chat, parent, false)
        return ContactVH(itemView)
    }

    override fun onBindViewHolder(holder: ContactVH, position: Int) {
        // TODO 2. Replace direct list access with getItem(position)
        val person = getItem(position)
        holder.fullName.text = person.name
        holder.email.text = person.email
        holder.image.setImageResource(person.imageResId!!)
    }

    // TODO 3. Remove this override.
    //  ListAdapter manages item count automatically.


    // TODO 5. Call adapter.submitList(newList) wherever we want to trigger a list update
    // Delete any methods that manually update `people` and call `notifyDataSetChanged()`.

    companion object {
        // TODO 4. Define a DiffUtil.ItemCallback<Person> implementation.
        private val PersonDiff = object : DiffUtil.ItemCallback<Person>() {
            override fun areItemsTheSame(oldItem: Person, newItem: Person): Boolean {
                return oldItem.email == newItem.email
            }

            override fun areContentsTheSame(oldItem: Person, newItem: Person): Boolean {
                return oldItem == newItem
            }
        }
    }
}
