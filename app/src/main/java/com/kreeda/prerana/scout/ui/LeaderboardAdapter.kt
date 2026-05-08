package com.kreeda.prerana.scout.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.graphics.ColorUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.color.MaterialColors
import com.kreeda.prerana.scout.data.local.PerformanceDao
import com.kreeda.prerana.scout.databinding.ItemLeaderboardBinding
import java.util.Locale

class LeaderboardAdapter : ListAdapter<PerformanceDao.LeaderboardRow, LeaderboardAdapter.VH>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemLeaderboardBinding.inflate(inflater, parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position), position)
    }

    class VH(private val binding: ItemLeaderboardBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: PerformanceDao.LeaderboardRow, position: Int) {
            binding.textRank.text = (position + 1).toString()
            binding.textName.text = item.athleteName
            binding.textBestTime.text = String.format(Locale.US, "%.2f s", item.bestTimeMillis / 1000.0)

            binding.chipBestBadge.text = item.bestBadge
            styleBadgeChip(item.bestBadge)
        }

        private fun styleBadgeChip(badge: String) {
            val primary = MaterialColors.getColor(binding.root, com.google.android.material.R.attr.colorPrimary)
            val secondary = MaterialColors.getColor(binding.root, com.google.android.material.R.attr.colorSecondary)
            val error = MaterialColors.getColor(binding.root, com.google.android.material.R.attr.colorError)

            val tint = when (badge) {
                "State Level Ready" -> primary
                "District Level Ready" -> secondary
                else -> error
            }

            binding.chipBestBadge.chipBackgroundColor = android.content.res.ColorStateList.valueOf(
                ColorUtils.setAlphaComponent(tint, (0.16f * 255).toInt())
            )
            binding.chipBestBadge.setTextColor(tint)
            binding.chipBestBadge.isClickable = false
            binding.chipBestBadge.isCheckable = false
            binding.chipBestBadge.isCloseIconVisible = false
            binding.chipBestBadge.setRippleColorResource(android.R.color.transparent)
        }
    }

    private companion object Diff : DiffUtil.ItemCallback<PerformanceDao.LeaderboardRow>() {
        override fun areItemsTheSame(
            oldItem: PerformanceDao.LeaderboardRow,
            newItem: PerformanceDao.LeaderboardRow
        ): Boolean = oldItem.athleteId == newItem.athleteId

        override fun areContentsTheSame(
            oldItem: PerformanceDao.LeaderboardRow,
            newItem: PerformanceDao.LeaderboardRow
        ): Boolean = oldItem == newItem
    }
}

