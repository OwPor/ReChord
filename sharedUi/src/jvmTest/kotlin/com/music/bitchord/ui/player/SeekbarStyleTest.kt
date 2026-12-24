package com.music.bitchord.ui.player

import androidx.compose.ui.unit.dp
import com.music.bitchord.data.settings.SeekbarStyle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SeekbarStyleTest {

    @Test
    fun capsuleKeepsTheExistingHeights() {
        assertEquals(7.dp, seekbarTrackHeight(SeekbarStyle.CAPSULE, dragging = false, idleHeight = 7.dp, activeHeight = 12.dp))
        assertEquals(12.dp, seekbarTrackHeight(SeekbarStyle.CAPSULE, dragging = true, idleHeight = 7.dp, activeHeight = 12.dp))
        assertEquals(0.dp, seekbarThumbRadius(SeekbarStyle.CAPSULE, dragging = false))
    }

    @Test
    fun boldTrackIsThickerAtRest() {
        val bold = seekbarTrackHeight(SeekbarStyle.BOLD, dragging = false, idleHeight = 7.dp, activeHeight = 12.dp)
        val capsule = seekbarTrackHeight(SeekbarStyle.CAPSULE, dragging = false, idleHeight = 7.dp, activeHeight = 12.dp)
        assertTrue(bold > capsule)
    }

    @Test
    fun classicDrawsThinTrackWithAThumb() {
        val track = seekbarTrackHeight(SeekbarStyle.CLASSIC, dragging = false, idleHeight = 7.dp, activeHeight = 12.dp)
        assertEquals(4.dp, track)
        assertEquals(6.dp, seekbarThumbRadius(SeekbarStyle.CLASSIC, dragging = false))
        assertEquals(8.dp, seekbarThumbRadius(SeekbarStyle.CLASSIC, dragging = true))
    }
}
