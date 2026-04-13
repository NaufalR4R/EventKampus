package com.eventKampus.ui

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.eventKampus.adapter.EventAdapter
import com.eventKampus.data.EventRepository
import com.eventKampus.R

class EventListActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_EVENT_ID = "extra_event_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_list)

        // Ambil data dari Repository (bukan di-hardcode di sini)
        val events  = EventRepository.getEvents()
        val adapter = EventAdapter(this, events)

        val listViewEvents = findViewById<ListView>(R.id.listViewEvents)
        listViewEvents.adapter = adapter

        // Navigasi ke EventDetailActivity, kirim hanya ID event via Intent Extras
        listViewEvents.setOnItemClickListener { _, _, position, _ ->
            val selectedEvent = events[position]
            val intent = Intent(this, EventDetailActivity::class.java).apply {
                putExtra(EXTRA_EVENT_ID, selectedEvent.id)
            }
            startActivity(intent)
        }
    }
}
