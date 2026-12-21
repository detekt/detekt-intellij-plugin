package io.gitlab.arturbosch.detekt.idea.webviews

import com.intellij.ui.jcef.JBCefApp

/**
 * Returns `true` when the embedded browser (JCEF) can be used in the running IDE.
 *
 * Since IntelliJ Platform 2026.2, JCEF is provided by the bundled "Web Browser (JCEF)" plugin, which this
 * plugin depends on optionally. When that plugin is disabled, the JCEF classes are not on the class path and
 * referencing them throws a [LinkageError], which is reported here as "not supported" instead of propagating.
 */
fun isJcefSupported(): Boolean =
    try {
        JBCefApp.isSupported()
    } catch (_: LinkageError) {
        false
    }
