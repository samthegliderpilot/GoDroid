package com.samthegliderpilot.godroid

import com.samthegliderpilot.godroid.BoardGeometry.BoardLayout
import org.junit.Assert.assertEquals
import org.junit.Test

class BoardLayoutTest {

    // A phone in portrait: the width is the limit, so edge tap padding comes out
    // of the grid's size, and the spare height is split above and below.
    @Test
    fun tallViewKeepsSideMarginsAndCentersVertically() {
        val layout = BoardGeometry.layoutBoard(1000, 1600, sideMargin = 50, topGap = 10, bottomGap = 6)
        assertEquals(BoardLayout(900, 50, 352), layout)
    }

    // Landscape: the sides already have more room than the padding asks for, so
    // padding must not shrink the board and leave dead space underneath it.
    @Test
    fun wideViewUsesAllTheHeightEvenWithPadding() {
        val padded = BoardGeometry.layoutBoard(2000, 600, sideMargin = 50, topGap = 10, bottomGap = 6)
        val unpadded = BoardGeometry.layoutBoard(2000, 600, sideMargin = 0, topGap = 10, bottomGap = 6)
        assertEquals(BoardLayout(584, 708, 10), padded)
        assertEquals(unpadded, padded)
    }

    // A nearly square view (an unfolded foldable): whichever of the two limits
    // is tighter wins, and the grid never touches the score panel above.
    @Test
    fun nearlySquareViewRespectsBothTheSideMarginAndTheTopGap() {
        val heightLimited = BoardGeometry.layoutBoard(1000, 960, sideMargin = 10, topGap = 10, bottomGap = 6)
        assertEquals(BoardLayout(944, 28, 10), heightLimited)
        val widthLimited = BoardGeometry.layoutBoard(1000, 960, sideMargin = 50, topGap = 10, bottomGap = 6)
        assertEquals(BoardLayout(900, 50, 32), widthLimited)
    }
}
