package app.anter.motion.ui.home

import java.io.File

internal enum class InstallKind { Msi, Setup, MacApp, Tarball, AppImage, Deb }

internal const val SETUP_EXE = "AnterMotionSetup.exe"

internal data class InstallSite(val kind: InstallKind, val target: File)

internal fun installSite(
    os: String = System.getProperty("os.name").orEmpty(),
    home: String = System.getProperty("user.home").orEmpty(),
    javaHome: String = System.getProperty("java.home").orEmpty(),
    appPath: String? = System.getProperty("jpackage.app-path"),
    appImage: String? = System.getenv("APPIMAGE"),
    appDir: String? = System.getenv("APPDIR"),
    debInstalled: Boolean = File("/usr/bin/apt-get").canExecute() && File("/var/lib/dpkg/info").listFiles { f -> f.name.startsWith("AnterMotion") && f.name.endsWith(".list") }.orEmpty().isNotEmpty(),
): InstallSite? = when {
    os.startsWith("windows", ignoreCase = true) ->
        appPath?.let(::File)?.takeIf { it.isFile && it.name.endsWith(".exe", ignoreCase = true) }
            ?.let { InstallSite(if (File(it.parentFile, SETUP_EXE).isFile) InstallKind.Setup else InstallKind.Msi, it) }
    os.startsWith("mac", ignoreCase = true) -> {
        val bundle = generateSequence(appPath?.let(::File)) { it.parentFile }.firstOrNull { it.name.endsWith(".app") }
        bundle?.takeIf { "AppTranslocation" !in it.path && it.isDirectory && it.canWrite() && it.parentFile?.canWrite() == true }?.let { InstallSite(InstallKind.MacApp, it) }
    }
    !appImage.isNullOrBlank() && !appDir.isNullOrBlank() && javaHome.startsWith(appDir.trimEnd('/') + "/") ->
        File(appImage).takeIf { it.isFile && it.parentFile?.canWrite() == true }?.let { InstallSite(InstallKind.AppImage, it) }
    javaHome.startsWith("/opt/anter-motion/") && debInstalled -> InstallSite(InstallKind.Deb, File("/opt/anter-motion"))
    home.isNotEmpty() && javaHome.startsWith("$home/.local/opt/anter-motion/") ->
        File(home, ".local/opt/anter-motion").takeIf { it.isDirectory && it.parentFile?.canWrite() == true }?.let { InstallSite(InstallKind.Tarball, it) }
    else -> null
}
