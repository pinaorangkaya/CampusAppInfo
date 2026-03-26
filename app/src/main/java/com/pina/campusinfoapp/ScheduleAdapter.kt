package com.pina.campusinfoapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.pina.campusinfoapp.databinding.ItemScheduleContentBinding
import com.pina.campusinfoapp.databinding.ItemScheduleHeaderBinding

class ScheduleAdapter : ListAdapter<ScheduleItem, RecyclerView.ViewHolder>(DiffCallback) {

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_CONTENT = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is ScheduleItem.Header -> TYPE_HEADER
            is ScheduleItem.Content -> TYPE_CONTENT
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_HEADER) {
            HeaderViewHolder(ItemScheduleHeaderBinding.inflate(inflater, parent, false))
        } else {
            ContentViewHolder(ItemScheduleContentBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        if (holder is HeaderViewHolder && item is ScheduleItem.Header) {
            holder.bind(item)
        } else if (holder is ContentViewHolder && item is ScheduleItem.Content) {
            holder.bind(item)
        }
    }

    class HeaderViewHolder(private val binding: ItemScheduleHeaderBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(header: ScheduleItem.Header) {
            binding.tvHeaderDay.text = header.day
        }
    }

    class ContentViewHolder(private val binding: ItemScheduleContentBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(content: ScheduleItem.Content) {
            binding.tvSubject.text = content.subject
            binding.tvTime.text = content.time
        }
    }

    object DiffCallback : DiffUtil.ItemCallback<ScheduleItem>() {
        override fun areItemsTheSame(oldItem: ScheduleItem, newItem: ScheduleItem): Boolean {
            return if (oldItem is ScheduleItem.Header && newItem is ScheduleItem.Header) {
                oldItem.day == newItem.day
            } else if (oldItem is ScheduleItem.Content && newItem is ScheduleItem.Content) {
                oldItem.id == newItem.id
            } else false
        }

        override fun areContentsTheSame(oldItem: ScheduleItem, newItem: ScheduleItem): Boolean {
            return oldItem == newItem
        }
    }
}
