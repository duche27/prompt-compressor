package com.github.duche27.promptcompressor.actions

import com.github.duche27.promptcompressor.core.SmartPromptCompressor
import com.github.duche27.promptcompressor.ui.DiffPreviewDialog
import com.intellij.openapi.actionSystem.*
import com.intellij.openapi.command.WriteCommandAction

class CompressSelectionAction : AnAction("Compress Prompt") {

    private val compressor = SmartPromptCompressor()

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val editor = e.getData(CommonDataKeys.EDITOR) ?: return

        val selectionModel = editor.selectionModel
        val original = selectionModel.selectedText ?: return
        val compressed = compressor.compress(original)

        val dialog = DiffPreviewDialog(project, original, compressed)

        if (dialog.showAndGet()) {
            WriteCommandAction.runWriteCommandAction(project) {
                editor.document.replaceString(
                    selectionModel.selectionStart,
                    selectionModel.selectionEnd,
                    compressed
                )
            }
        }
    }

    override fun update(e: AnActionEvent) {
        val editor = e.getData(CommonDataKeys.EDITOR)
        e.presentation.isEnabledAndVisible =
            editor != null && editor.selectionModel.hasSelection()
    }
}