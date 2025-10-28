package com.truth.app

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ConversationAdapter(private val conversations: List<SmsConversation>) : RecyclerView.Adapter<ConversationAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val address: TextView = view.findViewById(R.id.textViewAddress)
        val snippet: TextView = view.findViewById(R.id.textViewSnippet)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_conversation, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val conversation = conversations[position]
        holder.address.text = conversation.address
        holder.snippet.text = conversation.snippet

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, SmsConversationActivity::class.java).apply {
                putExtra(SmsConversationActivity.EXTRA_THREAD_ID, conversation.threadId)
                putExtra(SmsConversationActivity.EXTRA_ADDRESS, conversation.address)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = conversations.size
}
