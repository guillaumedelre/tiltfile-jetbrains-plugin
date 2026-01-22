package com.gdelre.tilt

import com.intellij.icons.AllIcons
import com.intellij.openapi.fileTypes.LanguageFileType
import javax.swing.Icon

class TiltFileType private constructor() : LanguageFileType(TiltLanguage) {
    override fun getName(): String = "Tiltfile"

    override fun getDescription(): String = "Tiltfile"

    override fun getDefaultExtension(): String = "tilt"

    override fun getIcon(): Icon = AllIcons.FileTypes.Text

    companion object {
        @JvmField
        val INSTANCE: TiltFileType = TiltFileType()
    }
}
