package com.gdelre.tilt

import com.intellij.lexer.LexerBase
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IElementType

class TiltLexer : LexerBase() {
    private lateinit var buffer: CharSequence
    private var bufferEnd: Int = 0
    private var tokenStart: Int = 0
    private var tokenEnd: Int = 0
    private var tokenType: IElementType? = null

    override fun start(buffer: CharSequence, startOffset: Int, endOffset: Int, initialState: Int) {
        this.buffer = buffer
        this.bufferEnd = endOffset
        this.tokenStart = startOffset
        this.tokenEnd = startOffset
        this.tokenType = null
        advance()
    }

    override fun getState(): Int = 0

    override fun getTokenType(): IElementType? = tokenType

    override fun getTokenStart(): Int = tokenStart

    override fun getTokenEnd(): Int = tokenEnd

    override fun getBufferSequence(): CharSequence = buffer

    override fun getBufferEnd(): Int = bufferEnd

    override fun advance() {
        if (tokenEnd >= bufferEnd) {
            tokenType = null
            return
        }

        tokenStart = tokenEnd
        val c = buffer[tokenStart]

        if (c.isWhitespace()) {
            tokenEnd = tokenStart + 1
            while (tokenEnd < bufferEnd && buffer[tokenEnd].isWhitespace()) {
                tokenEnd++
            }
            tokenType = TokenType.WHITE_SPACE
            return
        }

        if (c == '#') {
            tokenEnd = tokenStart + 1
            while (tokenEnd < bufferEnd) {
                val ch = buffer[tokenEnd]
                if (ch == '\n' || ch == '\r') {
                    break
                }
                tokenEnd++
            }
            tokenType = TiltTokenTypes.COMMENT
            return
        }

        if (c == '"' || c == '\'') {
            val quote = c
            var escaped = false
            tokenEnd = tokenStart + 1
            while (tokenEnd < bufferEnd) {
                val ch = buffer[tokenEnd]
                tokenEnd++
                if (escaped) {
                    escaped = false
                    continue
                }
                if (ch == '\\') {
                    escaped = true
                    continue
                }
                if (ch == quote) {
                    break
                }
            }
            tokenType = TiltTokenTypes.STRING
            return
        }

        if (c.isDigit()) {
            tokenEnd = tokenStart + 1
            while (tokenEnd < bufferEnd && buffer[tokenEnd].isDigit()) {
                tokenEnd++
            }
            if (tokenEnd < bufferEnd && buffer[tokenEnd] == '.') {
                tokenEnd++
                while (tokenEnd < bufferEnd && buffer[tokenEnd].isDigit()) {
                    tokenEnd++
                }
            }
            tokenType = TiltTokenTypes.NUMBER
            return
        }

        if (isIdentifierStart(c)) {
            tokenEnd = tokenStart + 1
            while (tokenEnd < bufferEnd && isIdentifierPart(buffer[tokenEnd])) {
                tokenEnd++
            }
            val text = buffer.subSequence(tokenStart, tokenEnd).toString()
            tokenType = if (TiltKeywords.ALL.contains(text)) {
                TiltTokenTypes.KEYWORD
            } else {
                TiltTokenTypes.IDENTIFIER
            }
            return
        }

        when (c) {
            '{', '}' -> {
                tokenEnd = tokenStart + 1
                tokenType = TiltTokenTypes.BRACES
                return
            }
            '(', ')' -> {
                tokenEnd = tokenStart + 1
                tokenType = TiltTokenTypes.PARENTHESES
                return
            }
            '[', ']' -> {
                tokenEnd = tokenStart + 1
                tokenType = TiltTokenTypes.BRACKETS
                return
            }
            ',' -> {
                tokenEnd = tokenStart + 1
                tokenType = TiltTokenTypes.COMMA
                return
            }
            '.' -> {
                tokenEnd = tokenStart + 1
                tokenType = TiltTokenTypes.DOT
                return
            }
            ':' -> {
                tokenEnd = tokenStart + 1
                tokenType = TiltTokenTypes.COLON
                return
            }
            ';' -> {
                tokenEnd = tokenStart + 1
                tokenType = TiltTokenTypes.SEMICOLON
                return
            }
        }

        if (isOperatorChar(c)) {
            tokenEnd = tokenStart + 1
            while (tokenEnd < bufferEnd && isOperatorChar(buffer[tokenEnd])) {
                tokenEnd++
            }
            tokenType = TiltTokenTypes.OPERATOR
            return
        }

        tokenEnd = tokenStart + 1
        tokenType = TokenType.BAD_CHARACTER
    }

    private fun isIdentifierStart(c: Char): Boolean {
        return c == '_' || c.isLetter()
    }

    private fun isIdentifierPart(c: Char): Boolean {
        return c == '_' || c.isLetterOrDigit()
    }

    private fun isOperatorChar(c: Char): Boolean {
        return c == '+' ||
            c == '-' ||
            c == '*' ||
            c == '/' ||
            c == '%' ||
            c == '=' ||
            c == '!' ||
            c == '<' ||
            c == '>' ||
            c == '&' ||
            c == '|' ||
            c == '^' ||
            c == '~'
    }
}
