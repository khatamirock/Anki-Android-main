// SPDX-License-Identifier: GPL-3.0-or-later

package com.ichi2.anki

import anki.import_export.ExportLimit
import com.ichi2.anki.CollectionManager.TR
import com.ichi2.anki.CollectionManager.withCol
import com.ichi2.anki.dialogs.viewmodel.ExportReadyViewModel.ExportReadyParams
import com.ichi2.anki.libanki.Collection
import com.ichi2.anki.libanki.exportAnkiPackage
import com.ichi2.anki.libanki.exportCardsCsv
import com.ichi2.anki.libanki.exportNotesCsv
import net.ankiweb.rsdroid.exceptions.BackendInvalidInputException

fun AnkiActivity.exportApkgPackage(
    exportPath: String,
    withScheduling: Boolean,
    withDeckConfigs: Boolean,
    withMedia: Boolean,
    limit: ExportLimit,
    legacy: Boolean,
) {
    throw UnsupportedOperationException("Export is disabled in this build")
}

fun AnkiActivity.exportCollectionPackage(
    exportPath: String,
    withMedia: Boolean,
    legacy: Boolean,
) {
    throw UnsupportedOperationException("Export is disabled in this build")
}

fun AnkiActivity.exportSelectedNotes(
    exportPath: String,
    withHtml: Boolean,
    withTags: Boolean,
    withDeck: Boolean,
    withNotetype: Boolean,
    withGuid: Boolean,
    limit: ExportLimit,
) {
    throw UnsupportedOperationException("Export is disabled in this build")
}

fun AnkiActivity.exportSelectedCards(
    exportPath: String,
    withHtml: Boolean,
    limit: ExportLimit,
) {
    throw UnsupportedOperationException("Export is disabled in this build")
}

/**
 * Export the collection into a .colpkg file.
 * If legacy=false, a file targeting Anki 2.1.50+ is created. It compresses better and is faster to
 * create, but older clients can not read it.
 *
 * @throws BackendInvalidInputException - 'Check Media' required.
 *  See [anki.i18n.GeneratedTranslations.errorsPleaseCheckMedia]
 */
private fun Collection.exportCollectionPackage(
    outPath: String,
    includeMedia: Boolean,
    legacy: Boolean,
) {
    throw UnsupportedOperationException("Export is disabled in this build")
}
