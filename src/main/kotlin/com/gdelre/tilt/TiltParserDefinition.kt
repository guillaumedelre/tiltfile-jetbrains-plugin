package com.gdelre.tilt

import com.intellij.lang.ASTNode
import com.intellij.lang.ParserDefinition
import com.intellij.lang.PsiParser
import com.intellij.openapi.project.Project
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.TokenType
import com.intellij.extapi.psi.ASTWrapperPsiElement
import com.intellij.extapi.psi.PsiFileBase
import com.intellij.psi.tree.IFileElementType
import com.intellij.psi.tree.IElementType
import com.intellij.psi.tree.TokenSet

class TiltParserDefinition : ParserDefinition {
    override fun createLexer(project: Project?) = TiltLexer()

    override fun createParser(project: Project?): PsiParser = TiltParser()

    override fun getFileNodeType(): IFileElementType = TiltElementTypes.FILE

    override fun getWhitespaceTokens(): TokenSet = TokenSet.create(TokenType.WHITE_SPACE)

    override fun getCommentTokens(): TokenSet = TokenSet.create(TiltTokenTypes.COMMENT)

    override fun getStringLiteralElements(): TokenSet = TokenSet.create(TiltTokenTypes.STRING)

    override fun createElement(node: ASTNode): PsiElement = TiltPsiElement(node)

    override fun createFile(viewProvider: FileViewProvider): PsiFile = TiltFile(viewProvider)

    override fun spaceExistenceTypeBetweenTokens(left: ASTNode, right: ASTNode): ParserDefinition.SpaceRequirements {
        return ParserDefinition.SpaceRequirements.MAY
    }
}

class TiltParser : PsiParser {
    override fun parse(root: IElementType, builder: com.intellij.lang.PsiBuilder): ASTNode {
        val rootMarker = builder.mark()
        while (!builder.eof()) {
            builder.advanceLexer()
        }
        rootMarker.done(root)
        return builder.treeBuilt
    }
}

class TiltFile(viewProvider: FileViewProvider) : PsiFileBase(viewProvider, TiltLanguage) {
    override fun getFileType() = TiltFileType.INSTANCE

    override fun toString(): String = "Tiltfile"
}

class TiltPsiElement(node: ASTNode) : ASTWrapperPsiElement(node)
