package gal.uvigo.recyclerviewdemo.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import gal.uvigo.recyclerviewdemo.databinding.ItemPeopleChatBinding
import gal.uvigo.recyclerviewdemo.databinding.ItemPeopleHeaderBinding
import gal.uvigo.recyclerviewdemo.model.ListItem


class AdapterListBasic :
    ListAdapter<ListItem, RecyclerView.ViewHolder>(ItemDiff) {

    class PersonVH(val binding: ItemPeopleChatBinding) : RecyclerView.ViewHolder(binding.root)
    class HeaderVH(val binding: ItemPeopleHeaderBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_HEADER -> {
                val binding = ItemPeopleHeaderBinding.inflate(inflater, parent, false)
                HeaderVH(binding)
            }
            else -> {
                val binding = ItemPeopleChatBinding.inflate(inflater, parent, false)
                PersonVH(binding)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is HeaderVH -> {
                val header = getItem(position) as ListItem.Header
                holder.binding.title = header.title
                holder.binding.executePendingBindings()
            }
            is PersonVH -> {
                val personItem = getItem(position) as ListItem.PersonRow
                holder.binding.person = personItem.person
                holder.binding.executePendingBindings()
            }
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is ListItem.Header -> TYPE_HEADER
            is ListItem.PersonRow -> TYPE_PERSON
        }
    }

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_PERSON = 1

        private val ItemDiff = object : DiffUtil.ItemCallback<ListItem>() {
            override fun areItemsTheSame(oldItem: ListItem, newItem: ListItem): Boolean {
                return when {
                    oldItem is ListItem.Header && newItem is ListItem.Header -> oldItem.title == newItem.title
                    oldItem is ListItem.PersonRow && newItem is ListItem.PersonRow -> oldItem.person.email == newItem.person.email
                    else -> false
                }
            }

            override fun areContentsTheSame(oldItem: ListItem, newItem: ListItem): Boolean {
                return oldItem == newItem
            }
        }
    }
}
