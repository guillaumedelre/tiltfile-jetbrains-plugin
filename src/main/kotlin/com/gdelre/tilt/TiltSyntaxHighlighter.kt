package com.gdelre.tilt

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighter
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.openapi.fileTypes.SyntaxHighlighterFactory
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.psi.tree.IElementType

object TiltSyntaxHighlighterKeys {
    val KEYWORD: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_KEYWORD",
        DefaultLanguageHighlighterColors.KEYWORD
    )
    val STRING: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_STRING",
        DefaultLanguageHighlighterColors.STRING
    )
    val NUMBER: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_NUMBER",
        DefaultLanguageHighlighterColors.NUMBER
    )
    val COMMENT: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_COMMENT",
        DefaultLanguageHighlighterColors.LINE_COMMENT
    )
    val OPERATOR: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_OPERATOR",
        DefaultLanguageHighlighterColors.OPERATION_SIGN
    )
    val BRACES: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_BRACES",
        DefaultLanguageHighlighterColors.BRACES
    )
    val PARENTHESES: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_PARENTHESES",
        DefaultLanguageHighlighterColors.PARENTHESES
    )
    val BRACKETS: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_BRACKETS",
        DefaultLanguageHighlighterColors.BRACKETS
    )
    val COMMA: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_COMMA",
        DefaultLanguageHighlighterColors.COMMA
    )
    val DOT: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_DOT",
        DefaultLanguageHighlighterColors.DOT
    )
    val COLON: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_COLON",
        DefaultLanguageHighlighterColors.OPERATION_SIGN
    )
    val SEMICOLON: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_SEMICOLON",
        DefaultLanguageHighlighterColors.SEMICOLON
    )
    val IDENTIFIER: TextAttributesKey = TextAttributesKey.createTextAttributesKey(
        "TILT_IDENTIFIER",
        DefaultLanguageHighlighterColors.IDENTIFIER
    )
}

class TiltSyntaxHighlighter : SyntaxHighlighterBase() {
    override fun getHighlightingLexer(): Lexer = TiltLexer()

    override fun getTokenHighlights(tokenType: IElementType): Array<TextAttributesKey> {
        return when (tokenType) {
            TiltTokenTypes.KEYWORD -> arrayOf(TiltSyntaxHighlighterKeys.KEYWORD)
            TiltTokenTypes.STRING -> arrayOf(TiltSyntaxHighlighterKeys.STRING)
            TiltTokenTypes.NUMBER -> arrayOf(TiltSyntaxHighlighterKeys.NUMBER)
            TiltTokenTypes.COMMENT -> arrayOf(TiltSyntaxHighlighterKeys.COMMENT)
            TiltTokenTypes.OPERATOR -> arrayOf(TiltSyntaxHighlighterKeys.OPERATOR)
            TiltTokenTypes.BRACES -> arrayOf(TiltSyntaxHighlighterKeys.BRACES)
            TiltTokenTypes.PARENTHESES -> arrayOf(TiltSyntaxHighlighterKeys.PARENTHESES)
            TiltTokenTypes.BRACKETS -> arrayOf(TiltSyntaxHighlighterKeys.BRACKETS)
            TiltTokenTypes.COMMA -> arrayOf(TiltSyntaxHighlighterKeys.COMMA)
            TiltTokenTypes.DOT -> arrayOf(TiltSyntaxHighlighterKeys.DOT)
            TiltTokenTypes.COLON -> arrayOf(TiltSyntaxHighlighterKeys.COLON)
            TiltTokenTypes.SEMICOLON -> arrayOf(TiltSyntaxHighlighterKeys.SEMICOLON)
            TiltTokenTypes.IDENTIFIER -> arrayOf(TiltSyntaxHighlighterKeys.IDENTIFIER)
            else -> emptyArray()
        }
    }
}

class TiltSyntaxHighlighterFactory : SyntaxHighlighterFactory() {
    override fun getSyntaxHighlighter(project: Project?, virtualFile: VirtualFile?): SyntaxHighlighter {
        return TiltSyntaxHighlighter()
    }
}
