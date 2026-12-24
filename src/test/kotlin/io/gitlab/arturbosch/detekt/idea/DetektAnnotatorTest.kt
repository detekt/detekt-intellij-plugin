package io.gitlab.arturbosch.detekt.idea

import com.intellij.openapi.components.service
import io.github.detekt.test.utils.resourceAsPath
import io.gitlab.arturbosch.detekt.api.Finding
import io.gitlab.arturbosch.detekt.idea.config.DetektPluginSettings
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import kotlin.io.path.readText

class DetektAnnotatorTest : KotlinParsingTestCase() {

    @Test
    fun `test returns empty list when detekt is disabled`() {
        assertThat(runAnnotator(enabled = false)).isEmpty()
    }

    @Test
    fun `test report issues when detekt is enabled`() {
        assertThat(runAnnotator(enabled = true)).isNotEmpty
    }

    @ParameterizedTest
    @ValueSource(strings = ["AIAssistantSnippet.", "AIAssistantSnippet..", "fragment.kt", "Snippet.kt"])
    fun `test files that only exist in memory are not analyzed`(fileName: String) {
        project.service<DetektPluginSettings>().enableDetekt = true
        val psi = inMemoryFile(name = fileName, content = resourceAsPath("testData/Poko.kt").readText())

        assertThat(ConfiguredService(project).execute(psi, autoCorrect = false))
            .describedAs("findings of the direct analysis of in-memory file '%s'", fileName)
            .isEmpty()
        assertThat(DetektAnnotator().doAnnotate(psi))
            .describedAs("findings of the annotator for in-memory file '%s'", fileName)
            .isEmpty()
    }

    private fun runAnnotator(enabled: Boolean): List<Finding> {
        project.service<DetektPluginSettings>().enableDetekt = enabled
        val psi = parseFile(resourceAsPath("testData/Poko.kt"))
        return DetektAnnotator().doAnnotate(psi)
    }
}
