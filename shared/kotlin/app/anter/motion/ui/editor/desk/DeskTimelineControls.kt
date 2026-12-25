package app.anter.motion.ui.editor

object DeskTimelineControls {
    var zoom: ((Float) -> Unit)? = null
    var fit: (() -> Unit)? = null
    var slide: ((Boolean) -> Unit)? = null
    var headerDp = 180f
}
