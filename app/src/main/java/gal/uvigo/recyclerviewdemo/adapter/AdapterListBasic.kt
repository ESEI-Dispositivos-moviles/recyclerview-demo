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

    // TODO 4: Define dedicated ViewHolder implementations for header and person view types.
    class ContactVH(val binding: ItemPeopleChatBinding) : RecyclerView.ViewHolder(binding.root)

    // TODO 5: Inflate either the header or person layout depending on the requested view type.
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ContactVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemPeopleChatBinding.inflate(inflater, parent, false)
        return ContactVH(binding)
    }

    // TODO 6: Bind header data or person data based on the actual holder instance.
    override fun onBindViewHolder(holder: ContactVH, position: Int) {
        val person = getItem(position)
        holder.binding.person = person
        holder.binding.executePendingBindings()
    }

    // TODO 7: Override getItemViewType to return the appropriate view type for each item so
    //  ListAdapter knows which layout to reuse

    companion object {
        // TODO 8: Provide a DiffUtil callback that compares headers and person rows appropriately.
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
