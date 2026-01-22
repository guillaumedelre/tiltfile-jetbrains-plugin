package com.gdelre.tilt

import com.intellij.psi.tree.IElementType

class TiltTokenType(debugName: String) : IElementType(debugName, TiltLanguage)

object TiltTokenTypes {
    val KEYWORD: IElementType = TiltTokenType("KEYWORD")
    val IDENTIFIER: IElementType = TiltTokenType("IDENTIFIER")
    val STRING: IElementType = TiltTokenType("STRING")
    val NUMBER: IElementType = TiltTokenType("NUMBER")
    val COMMENT: IElementType = TiltTokenType("COMMENT")
    val OPERATOR: IElementType = TiltTokenType("OPERATOR")
    val BRACES: IElementType = TiltTokenType("BRACES")
    val PARENTHESES: IElementType = TiltTokenType("PARENTHESES")
    val BRACKETS: IElementType = TiltTokenType("BRACKETS")
    val COMMA: IElementType = TiltTokenType("COMMA")
    val DOT: IElementType = TiltTokenType("DOT")
    val COLON: IElementType = TiltTokenType("COLON")
    val SEMICOLON: IElementType = TiltTokenType("SEMICOLON")
}
