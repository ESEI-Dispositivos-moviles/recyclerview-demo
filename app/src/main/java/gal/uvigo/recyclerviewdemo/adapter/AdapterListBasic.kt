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
        val person = getItem(position)
        holder.fullName.text = person.name
        holder.email.text = person.email
        holder.image.setImageResource(person.imageResId!!)
    }

    companion object {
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
