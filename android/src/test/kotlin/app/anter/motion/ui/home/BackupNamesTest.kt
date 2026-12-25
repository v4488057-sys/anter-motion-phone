package app.anter.motion.ui.home

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BackupNamesTest {
    @Test fun onlyTheAppsOwnWeeklyBackupsMayBeReplaced() {
        assertTrue(isWeeklyBackupName("AnterMotion-weekly-2026-10-22-1030.absbackup"))
        assertTrue(isWeeklyBackupName("AnterMotion-weekly-2026-10-22-1030 (1).absbackup"))
        assertFalse(isWeeklyBackupName("AnterMotion-weekly-2026-10-22-1030.absbackup copy.zip"))
        assertFalse(isWeeklyBackupName("AnterMotion-backup-2026-10-22-1030.absbackup"))
        assertFalse(isWeeklyBackupName("AnterMotion 20261022_101010.mp4"))
        assertFalse(isWeeklyBackupName("holiday.mp4"))
        assertFalse(isWeeklyBackupName(""))
        assertFalse(isWeeklyBackupName(null))
    }
}
