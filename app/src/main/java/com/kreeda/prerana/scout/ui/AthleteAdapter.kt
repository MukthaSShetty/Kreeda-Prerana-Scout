package com.kreeda.prerana.scout.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.kreeda.prerana.scout.data.local.AthleteEntity
import com.kreeda.prerana.scout.databinding.ItemAthleteBinding

class AthleteAdapter(
    private val onClick: (AthleteEntity) -> Unit = {}
) : ListAdapter<AthleteEntity, AthleteAdapter.VH>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemAthleteBinding.inflate(inflater, parent, false)
        return VH(binding, onClick)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }

    class VH(
        private val binding: ItemAthleteBinding,
        private val onClick: (AthleteEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: AthleteEntity) {
            binding.textName.text = item.name
            binding.textMeta.text =
                binding.root.context.getString(
                    com.kreeda.prerana.scout.R.string.athlete_list_meta_template,
                    item.age,
                    item.gender,
                    item.primarySport
                )
            binding.root.setOnClickListener { onClick(item) }
        }
    }

    private companion object Diff : DiffUtil.ItemCallback<AthleteEntity>() {
        override fun areItemsTheSame(oldItem: AthleteEntity, newItem: AthleteEntity): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: AthleteEntity, newItem: AthleteEntity): Boolean =
            oldItem == newItem
    }
}
