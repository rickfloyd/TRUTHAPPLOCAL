package com.truth.app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class QuarantineAdapter(private var messages: List<QuarantinedMessage>) : RecyclerView.Adapter<QuarantineAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val sender: TextView = view.findViewById(R.id.textViewAddress) // Reusing the same ID
        val messageBody: TextView = view.findViewById(R.id.textViewSnippet) // Reusing the same ID
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_conversation, parent, false) // Reusing the same layout
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val message = messages[position]
        holder.sender.text = message.sender
        holder.messageBody.text = message.messageBody
    }

    override fun getItemCount() = messages.size

    fun updateMessages(newMessages: List<QuarantinedMessage>) {
        messages = newMessages
        notifyDataSetChanged()
    }
}
