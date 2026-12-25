package app.anter.motion.ui.home

import androidx.compose.material3.Text
import app.anter.motion.ui.AppDialog
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import app.anter.motion.R
import app.anter.motion.effects.AddedEffectStore
import app.anter.motion.effects.EffectCatalog
import app.anter.motion.engine.EngineThread
import app.anter.motion.library.AppSettings
import app.anter.motion.library.CommunityClient
import app.anter.motion.library.PackUpdate
import app.anter.motion.library.PackUpdates
import app.anter.motion.ui.editor.effects.AddedEffectDialogs
import app.anter.motion.ui.editor.effects.AddedEffectImport
import app.anter.motion.ui.theme.Am
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
internal fun PackUpdateAlert(settings: AppSettings, engine: (() -> EngineThread)?) {
    if (engine == null || !settings.autoUpdateCheck) return
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val importer = remember(context) { AddedEffectImport(context, engine) }
    var update by remember { mutableStateOf<PackUpdate?>(null) }
    LaunchedEffect(Unit) {
        update = withContext(Dispatchers.IO) {
            runCatching { PackUpdates.check(context, EffectCatalog(AddedEffectStore(context).definitions())) }.getOrNull()
        }
    }
    val unreachable = stringResource(R.string.added_effect_community_unreachable)
    update?.let { found ->
        AppDialog(
            onDismissRequest = { update = null },
            title = { Text(stringResource(R.string.pack_update_title, found.item.title), color = Am.Navy) },
            text = { Text(pluralStringResource(R.plurals.pack_update_body, found.changed.size, found.changed.size), color = Am.HomeMid) },
            confirmButton = {
                DialogPill(stringResource(R.string.added_effect_update)) {
                    update = null
                    scope.launch {
                        try {
                            val file = withContext(Dispatchers.IO) { CommunityClient(context.cacheDir).download(found.item) }
                            importer.pickCommunity(file, found.item, found.changed.map { it.id }.toSet())
                        } catch (e: CancellationException) {
                            throw e
                        } catch (_: Exception) {
                            android.widget.Toast.makeText(context, unreachable, android.widget.Toast.LENGTH_LONG).show()
                        }
                    }
                }
            },
            dismissButton = { DialogPill(stringResource(R.string.update_later), primary = false) { PackUpdates.skip(context, found.item); update = null } },
            containerColor = Am.Card,
        )
    }
    AddedEffectDialogs(importer)
}
