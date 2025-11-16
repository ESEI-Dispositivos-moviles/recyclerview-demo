package gal.uvigo.recyclerviewdemo.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import gal.uvigo.recyclerviewdemo.databinding.ItemPeopleChatBinding
import gal.uvigo.recyclerviewdemo.model.Person


class AdapterListBasic :
    ListAdapter<Person, AdapterListBasic.ContactVH>(PersonDiff) {

    class ContactVH(val binding: ItemPeopleChatBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ContactVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemPeopleChatBinding.inflate(inflater, parent, false)
        return ContactVH(binding)
    }

    override fun onBindViewHolder(holder: ContactVH, position: Int) {
        val person = getItem(position)
        holder.binding.person = person
        holder.binding.image.setImageResource(person.imageResId!!)
        holder.binding.executePendingBindings()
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
