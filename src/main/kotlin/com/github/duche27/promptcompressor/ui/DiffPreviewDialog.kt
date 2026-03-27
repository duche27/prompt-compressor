package com.github.duche27.promptcompressor.ui

import com.intellij.diff.DiffContentFactory
import com.intellij.diff.DiffManager
import com.intellij.diff.requests.SimpleDiffRequest
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.DialogWrapper
import javax.swing.JComponent
import javax.swing.JPanel
import java.awt.BorderLayout

class DiffPreviewDialog(
    private val project: Project,
    private val original: String,
    private val compressed: String
) : DialogWrapper(project) {

    init {
        title = "Preview Prompt Compression"
        init()
    }

    override fun createCenterPanel(): JComponent {
        val panel = JPanel(BorderLayout())

        val factory = DiffContentFactory.getInstance()
        val request = SimpleDiffRequest(
            title,
            factory.create(original),
            factory.create(compressed),
            "Original",
            "Compressed"
        )

        val diffPanel = DiffManager.getInstance()
            .createRequestPanel(project, disposable, null)

        diffPanel.setRequest(request)

        panel.add(diffPanel.component, BorderLayout.CENTER)
        return panel
    }
}