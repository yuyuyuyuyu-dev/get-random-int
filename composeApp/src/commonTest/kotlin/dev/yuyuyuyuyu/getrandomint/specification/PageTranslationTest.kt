package dev.yuyuyuyuyu.getrandomint.specification

import kotlinx.browser.window
import kotlinx.coroutines.await
import kotlinx.coroutines.test.runTest
import org.w3c.dom.Document
import org.w3c.dom.HTMLElement
import org.w3c.dom.parsing.DOMParser
import org.w3c.fetch.Response
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class PageTranslationTest {
    @Test
    fun `should not offer to translate the page`() =
        runTest {
            // Act
            val entryPage = fetchEntryPage()

            // Assert
            assertFalse((entryPage.documentElement as HTMLElement).translate)
            assertEquals(
                "notranslate",
                entryPage.querySelector("meta[name=google]")?.getAttribute("content"),
            )
        }

    private suspend fun fetchEntryPage(): Document {
        val response = window.fetch("/base/kotlin/index.html").await<Response>()
        val html = response.text().await<JsString>().toString()
        return DOMParser().parseFromString(html, "text/html".toJsString())
    }
}
