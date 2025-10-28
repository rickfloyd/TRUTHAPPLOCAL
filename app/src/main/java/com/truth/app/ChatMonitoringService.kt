package com.truth.app

import android.accessibilityservice.AccessibilityService
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class ChatMonitoringService : AccessibilityService() {

    private val TAG = "ChatMonitoringService"

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        event?.let {
            if (it.eventType == AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED || it.eventType == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
                val parentNodeInfo = it.source ?: return
                findAndProcessChatMessages(parentNodeInfo)
                parentNodeInfo.recycle()
            }
        }
    }

    private fun findAndProcessChatMessages(nodeInfo: AccessibilityNodeInfo) {
        if (nodeInfo.className.contains("RecyclerView") || nodeInfo.className.contains("ListView")) {
            processChildTextViews(nodeInfo)
        }

        for (i in 0 until nodeInfo.childCount) {
            val child = nodeInfo.getChild(i)
            if (child != null) {
                findAndProcessChatMessages(child)
                child.recycle()
            }
        }
    }

    private fun processChildTextViews(nodeInfo: AccessibilityNodeInfo) {
        for (i in 0 until nodeInfo.childCount) {
            val child = nodeInfo.getChild(i)
            if (child != null && child.className.contains("TextView")) {
                val text = child.text?.toString()
                if (!text.isNullOrEmpty()) {
                    // Send the extracted text and the service context to the AiAnalyzer
                    AiAnalyzer.analyzeText(this, text)
                }
            }
            child?.recycle()
        }
    }

    override fun onInterrupt() {
        Log.e(TAG, "Accessibility service interrupted.")
    }
}
