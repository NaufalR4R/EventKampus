package com.eventKampus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.eventKampus.model.EventItem
import com.eventKampus.R

class EventAdapter(
    context: Context,
    private val events: List<EventItem>
) : ArrayAdapter<EventItem>(context, 0, events) {

    private data class ViewHolder(
        val imgEvent: ImageView,
        val tvNamaEvent: TextView,
        val tvKategori: TextView,
        val tvTanggal: TextView,
        val tvLokasi: TextView,
        val tvPenyelenggara: TextView
    )

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val holder: ViewHolder
        val view: View

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_event, parent, false)
            holder = ViewHolder(
                imgEvent       = view.findViewById(R.id.imgEvent),
                tvNamaEvent    = view.findViewById(R.id.tvNamaEvent),
                tvKategori     = view.findViewById(R.id.tvKategori),
                tvTanggal      = view.findViewById(R.id.tvTanggal),
                tvLokasi       = view.findViewById(R.id.tvLokasi),
                tvPenyelenggara = view.findViewById(R.id.tvPenyelenggara)
            )
            view.tag = holder
        } else {
            view = convertView
            holder = convertView.tag as ViewHolder
        }

        val event = events[position]

        holder.imgEvent.setImageResource(event.imageResId)
        holder.tvNamaEvent.text = event.namaEvent
        holder.tvKategori.text = event.kategori
        holder.tvTanggal.text = event.tanggal
        holder.tvLokasi.text = event.lokasi
        holder.tvPenyelenggara.text = event.penyelenggara

        // Warna badge kategori
        val badgeColor = when (event.kategori) {
            "Seminar"  -> context.getColor(R.color.badge_seminar)
            "Lomba"    -> context.getColor(R.color.badge_lomba)
            "Workshop" -> context.getColor(R.color.badge_workshop)
            else       -> context.getColor(R.color.badge_default)
        }
        holder.tvKategori.backgroundTintList =
            android.content.res.ColorStateList.valueOf(badgeColor)

        return view
    }
}
