package io.gitlab.arturbosch.detekt.idea.config.ui

import com.intellij.openapi.fileChooser.FileChooserDescriptorFactory

object FileChooserDescriptorUtil {

    fun createJarsChooserDescriptor() =
        FileChooserDescriptorFactory.multiFiles()
            .withExtensionFilter("JAR", "jar")

    fun createYamlChooserDescriptor() =
        FileChooserDescriptorFactory.multiFiles()
            .withExtensionFilter("YAML", "yml", "yaml")

    fun createSingleXmlChooserDescriptor() =
        FileChooserDescriptorFactory.singleFile()
            .withExtensionFilter("XML", "xml")
}
