package gal.uvigo.recyclerviewdemo.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import gal.uvigo.recyclerviewdemo.R
import gal.uvigo.recyclerviewdemo.model.Person

class AdapterListBasic(val people: List<Person>) : RecyclerView.Adapter<AdapterListBasic.ContactVH>() {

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
        val person = people[position]
        holder.fullName.text = person.name
        holder.email.text = person.email
        holder.image.setImageResource(person.imageResId!!)
    }

    override fun getItemCount(): Int {
        return people.size
    }

}