package com.truth.app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

private const val VIEW_TYPE_SENT_TEXT = 1
private const val VIEW_TYPE_RECEIVED_TEXT = 2
private const val VIEW_TYPE_SENT_IMAGE = 3
private const val VIEW_TYPE_RECEIVED_IMAGE = 4

class MessageAdapter(private val messages: List<Message>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun getItemViewType(position: Int): Int {
        val message = messages[position]
        return when {
            message.isSentByUser && message.text != null -> VIEW_TYPE_SENT_TEXT
            !message.isSentByUser && message.text != null -> VIEW_TYPE_RECEIVED_TEXT
            message.isSentByUser && message.imageUri != null -> VIEW_TYPE_SENT_IMAGE
            else -> VIEW_TYPE_RECEIVED_IMAGE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_SENT_TEXT -> {
                val view = LayoutInflater.from(parent.context).inflate(R.layout.item_message_sent, parent, false)
                SentTextViewHolder(view)
            }
            VIEW_TYPE_RECEIVED_TEXT -> {
                val view = LayoutInflater.from(parent.context).inflate(R.layout.item_message_received, parent, false)
                ReceivedTextViewHolder(view)
            }
            VIEW_TYPE_SENT_IMAGE -> {
                val view = LayoutInflater.from(parent.context).inflate(R.layout.item_message_sent_image, parent, false)
                SentImageViewHolder(view)
            }
            else -> {
                val view = LayoutInflater.from(parent.context).inflate(R.layout.item_message_received_image, parent, false)
                ReceivedImageViewHolder(view)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val message = messages[position]
        when (holder.itemViewType) {
            VIEW_TYPE_SENT_TEXT -> (holder as SentTextViewHolder).bind(message)
            VIEW_TYPE_RECEIVED_TEXT -> (holder as ReceivedTextViewHolder).bind(message)
            VIEW_TYPE_SENT_IMAGE -> (holder as SentImageViewHolder).bind(message)
            VIEW_TYPE_RECEIVED_IMAGE -> (holder as ReceivedImageViewHolder).bind(message)
        }
    }

    override fun getItemCount(): Int {
        return messages.size
    }

    inner class SentTextViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val messageText: TextView = itemView.findViewById(R.id.textViewMessage)

        fun bind(message: Message) {
            messageText.text = message.text
        }
    }

    inner class ReceivedTextViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val messageText: TextView = itemView.findViewById(R.id.textViewMessage)

        fun bind(message: Message) {
            messageText.text = message.text
        }
    }

    inner class SentImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val messageImage: ImageView = itemView.findViewById(R.id.imageViewMessage)

        fun bind(message: Message) {
            messageImage.setImageURI(message.imageUri)
        }
    }

    inner class ReceivedImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val messageImage: ImageView = itemView.findViewById(R.id.imageViewMessage)

        fun bind(message: Message) {
            messageImage.setImageURI(message.imageUri)
        }
    }
}
