package com.github.duche27.promptcompressor.ui

import com.github.duche27.promptcompressor.core.SmartPromptCompressor
import com.intellij.notification.Notification
import com.intellij.notification.NotificationType
import com.intellij.notification.Notifications
import com.intellij.ui.JBColor
import com.intellij.ui.components.*
import javax.swing.event.DocumentEvent
import javax.swing.event.DocumentListener
import java.awt.BorderLayout
import java.awt.Color
import javax.swing.Timer

class PromptPanel : JBPanel<PromptPanel>(BorderLayout()) {

    private val inputArea = JBTextArea(8, 50)
    private val outputArea = JBTextArea(8, 50)
    private val statsLabel = JBLabel("")

    private val compressor = SmartPromptCompressor()

    private val debounceTimer = Timer(300) { compressNow() }

    init {
        debounceTimer.isRepeats = false

        setupInputListener()
        setupOutputBehavior()
        setupLayout()
    }

    // ---------------------------
    // 🧠 Reactive compression
    // ---------------------------
    private fun setupInputListener() {
        inputArea.document.addDocumentListener(object : DocumentListener {
            override fun insertUpdate(e: DocumentEvent) = schedule()
            override fun removeUpdate(e: DocumentEvent) = schedule()
            override fun changedUpdate(e: DocumentEvent) = schedule()
        })
    }

    private fun schedule() {
        debounceTimer.restart()
    }

    private fun compressNow() {
        val original = inputArea.text
        val compressed = compressor.compress(original)

        outputArea.text = compressed
        updateStats(original, compressed)
    }

    // ---------------------------
    // 📊 Stats + color feedback
    // ---------------------------
    private fun updateStats(original: String, compressed: String) {
        val savedChars = original.length - compressed.length
        val savedTokens = savedChars / 4

        statsLabel.text = "Saved: $savedChars chars (~$savedTokens tokens)"

        statsLabel.foreground = when {
            savedChars > 0 -> JBColor.GREEN
            savedChars < 0 -> JBColor.RED
            else -> JBColor.GRAY
        }
    }

    // ---------------------------
    // 🖱 Click-to-copy behavior
    // ---------------------------
    private fun setupOutputBehavior() {
        outputArea.isEditable = false
        outputArea.lineWrap = true
        outputArea.wrapStyleWord = true

        outputArea.addMouseListener(object : java.awt.event.MouseAdapter() {

            override fun mouseClicked(e: java.awt.event.MouseEvent) {
                if (e.clickCount == 2) {
                    val text = outputArea.text
                    if (text.isNotBlank()) {
                        outputArea.selectAll()
                        copyToClipboard(text)
                        showCopiedNotification()
                    }
                }
            }
        })
    }

    private fun copyToClipboard(text: String) {
        val clipboard = java.awt.Toolkit.getDefaultToolkit().systemClipboard
        val selection = java.awt.datatransfer.StringSelection(text)
        clipboard.setContents(selection, selection)
    }

    private fun showCopiedNotification() {
        Notifications.Bus.notify(
            Notification(
                "PromptCompressor",
                "Copied",
                "Compressed prompt copied to clipboard",
                NotificationType.INFORMATION
            )
        )
    }

    // ---------------------------
    // 🧱 Layout
    // ---------------------------
    private fun setupLayout() {
        val topPanel = JBPanel<JBPanel<*>>(BorderLayout()).apply {
            add(JBLabel("Input"), BorderLayout.NORTH)
            add(JBScrollPane(inputArea), BorderLayout.CENTER)
        }

        val bottomPanel = JBPanel<JBPanel<*>>(BorderLayout()).apply {
            add(JBLabel("Compressed (double-click to copy)"), BorderLayout.NORTH)
            add(JBScrollPane(outputArea), BorderLayout.CENTER)
        }

        add(topPanel, BorderLayout.NORTH)
        add(bottomPanel, BorderLayout.CENTER)
        add(statsLabel, BorderLayout.SOUTH)
    }
}