package com.gdelre.tilt

import com.intellij.codeInsight.completion.CompletionContributor
import com.intellij.codeInsight.completion.CompletionParameters
import com.intellij.codeInsight.completion.CompletionProvider
import com.intellij.codeInsight.completion.CompletionResultSet
import com.intellij.codeInsight.completion.CompletionType
import com.intellij.codeInsight.lookup.LookupElementBuilder
import com.intellij.patterns.PlatformPatterns
import com.intellij.util.ProcessingContext

class TiltCompletionContributor : CompletionContributor() {
    init {
        extend(
            CompletionType.BASIC,
            PlatformPatterns.psiElement().withLanguage(TiltLanguage),
            TiltCompletionProvider()
        )
    }
}

private class TiltCompletionProvider : CompletionProvider<CompletionParameters>() {
    override fun addCompletions(
        parameters: CompletionParameters,
        context: ProcessingContext,
        result: CompletionResultSet
    ) {
        val candidates = (TiltKeywords.ALL + TiltBuiltins.all()).sorted()
        for (candidate in candidates) {
            result.addElement(LookupElementBuilder.create(candidate))
        }
    }
}

object TiltBuiltins {
    private val cached: Set<String> by lazy { loadBuiltins() }

    fun all(): Set<String> = cached

    private fun loadBuiltins(): Set<String> {
        val stream = TiltBuiltins::class.java.classLoader.getResourceAsStream("tilt/builtins.txt")
            ?: return emptySet()
        return stream.bufferedReader().useLines { lines ->
            lines
                .map { it.trim() }
                .filter { it.isNotEmpty() && !it.startsWith("#") }
                .toSet()
        }
    }
}
