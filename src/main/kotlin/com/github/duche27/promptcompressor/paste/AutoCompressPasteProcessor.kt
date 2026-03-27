package com.github.duche27.promptcompressor.paste

import com.github.duche27.promptcompressor.core.SmartPromptCompressor
import com.intellij.codeInsight.editorActions.CopyPastePreProcessor
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.project.Project
import com.intellij.openapi.editor.RawText
import com.intellij.psi.PsiFile

class AutoCompressPasteProcessor : CopyPastePreProcessor {

    private val compressor = SmartPromptCompressor()

    override fun preprocessOnPaste(
        project: Project,
        file: PsiFile,
        editor: Editor,
        text: String,
        rawText: RawText
    ): String {

        // 🔒 Safety filters
        if (text.length < 50) return text
        if (looksLikeCode(text)) return text

        return compressor.compress(text)
    }

    override fun preprocessOnCopy(
        file: PsiFile,
        startOffsets: IntArray,
        endOffsets: IntArray,
        text: String
    ): String = text

    // 🧠 Heuristic: detect code-like content
    private fun looksLikeCode(text: String): Boolean {
        return text.contains("class ") ||
                text.contains("fun ") ||
                text.contains("{") && text.contains("}") ||
                text.contains(";") ||
                text.contains("import ")
    }
}