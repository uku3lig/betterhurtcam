object BuildConfig {
    const val MINECRAFT_VERSION: String = "26.4"
    const val FABRIC_LOADER_VERSION: String = "0.20.1"
    const val NEOFORGE_VERSION: String = "26.4.0.0-beta"
    const val UKULIB_VERSION: String = "2.2.1+26.4-build.363"

    const val MOD_VERSION: String = "1.15.0"

    const val MODRINTH_PROJECT_ID: String = "o4y0N2hu"

    fun createVersionString(): String {
        return "$MOD_VERSION+mc$MINECRAFT_VERSION"
    }
}