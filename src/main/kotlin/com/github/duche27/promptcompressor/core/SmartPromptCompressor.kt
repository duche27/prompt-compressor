package com.github.duche27.promptcompressor.core

class SmartPromptCompressor {

    fun compress(prompt: String): String {
        val segments = splitByCodeBlocks(prompt)

        return segments.joinToString("") { segment ->
            if (segment.isCode) segment.text
            else compressText(segment.text)
        }
    }

    private fun compressText(text: String): String = text
        .replace(Regex("\\s+"), " ")
        .replace(Regex("(?i)please|could you|would you|kindly"), "")
        .replace(Regex("(?i)i would like you to|can you"), "")
        .replace(Regex("(?i)help me understand"), "explain")
        .replace(Regex("(?i)in order to"), "to")
        .trim()

    private fun splitByCodeBlocks(input: String): List<Segment> {
        val regex = Regex("```[\\s\\S]*?```|`[^`]*`|\\{[\\s\\S]*?\\}")

        val result = mutableListOf<Segment>()
        var lastIndex = 0

        for (match in regex.findAll(input)) {
            if (match.range.first > lastIndex) {
                result.add(Segment(input.substring(lastIndex, match.range.first), false))
            }
            result.add(Segment(match.value, true))
            lastIndex = match.range.last + 1
        }

        if (lastIndex < input.length) {
            result.add(Segment(input.substring(lastIndex), false))
        }

        return result
    }

    private data class Segment(val text: String, val isCode: Boolean)
}