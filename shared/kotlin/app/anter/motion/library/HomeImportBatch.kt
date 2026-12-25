package app.anter.motion.library

import android.provider.OpenableColumns
import app.anter.motion.R
import app.anter.motion.i18n.UiText
import app.anter.motion.i18n.txt
import app.anter.motion.platform.Context
import app.anter.motion.platform.Uri

internal class HomeImportBatch(val assets: Boolean, private val context: Context) {
    private val failures = ArrayList<UiText>()
    private var imported = 0
    private var firstName = ""

    fun success(uri: Uri) {
        if (imported == 0) firstName = fileName(uri)
        imported++
    }

    fun failure(uri: Uri, reason: String) {
        failures += txt(R.string.home_import_pill_failure, fileName(uri), reason)
    }

    private fun fileName(uri: Uri): String =
        runCatching {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
                ?.use { if (it.moveToFirst()) it.getString(0) else null }
        }.getOrNull()?.takeIf { it.isNotBlank() } ?: uri.lastPathSegment ?: uri.toString()

    fun messages(): List<UiText> {
        val total = imported + failures.size
        val summary = when {
            total == 0 || total == 1 && imported == 0 -> null
            total == 1 -> txt(R.string.home_import_pill_one, firstName)
            imported == total -> txt(R.string.home_import_pill_all, imported.toString())
            else -> txt(R.string.home_import_pill_partial, imported.toString(), total.toString())
        }
        return listOfNotNull(summary) + failures
    }
}
