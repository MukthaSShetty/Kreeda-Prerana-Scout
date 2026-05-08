package com.kreeda.prerana.scout.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.graphics.ColorUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.color.MaterialColors
import com.kreeda.prerana.scout.data.local.PerformanceEntity
import com.kreeda.prerana.scout.databinding.ItemPerformanceBinding
import java.time.LocalDate
import java.util.Locale

class PerformanceAdapter : ListAdapter<PerformanceEntity, PerformanceAdapter.VH>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemPerformanceBinding.inflate(inflater, parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }

    class VH(private val binding: ItemPerformanceBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: PerformanceEntity) {
            val seconds = item.timeMillis / 1000.0
            binding.textTime.text = String.format(Locale.US, "%.2f s", seconds)

            val date = LocalDate.ofEpochDay(item.dateEpochDay)
            binding.textDate.text = date.toString()

            binding.textDistance.text = item.distanceMeters?.let(::formatDistanceMeters) ?: "—"

            binding.chipBadge.text = item.badge
            styleBadgeChip(item.badge)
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

            binding.chipBadge.chipBackgroundColor = android.content.res.ColorStateList.valueOf(
                ColorUtils.setAlphaComponent(tint, (0.16f * 255).toInt())
            )
            binding.chipBadge.setTextColor(tint)
            binding.chipBadge.isClickable = false
            binding.chipBadge.isCheckable = false
            binding.chipBadge.isCloseIconVisible = false
            binding.chipBadge.setChipStrokeColorResource(android.R.color.transparent)
            binding.chipBadge.setEnsureMinTouchTargetSize(false)
            binding.chipBadge.setRippleColorResource(android.R.color.transparent)
            binding.chipBadge.setChipIconVisible(false)
            binding.chipBadge.setTextColor(tint)
        }

        private fun formatDistanceMeters(meters: Double): String {
            val normalized = if (meters % 1.0 == 0.0) {
                meters.toLong().toString()
            } else {
                String.format(Locale.US, "%.2f", meters).trimEnd('0').trimEnd('.')
            }
            return "${normalized}m"
        }
    }

    private companion object Diff : DiffUtil.ItemCallback<PerformanceEntity>() {
        override fun areItemsTheSame(oldItem: PerformanceEntity, newItem: PerformanceEntity): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: PerformanceEntity, newItem: PerformanceEntity): Boolean =
            oldItem == newItem
    }
}

