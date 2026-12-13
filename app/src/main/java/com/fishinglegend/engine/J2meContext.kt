package com.fishinglegend.engine

import android.content.Context
import android.content.res.AssetFileDescriptor
import android.content.res.AssetManager
import org.json.JSONObject
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.util.concurrent.ConcurrentHashMap

/**
 * Global runtime bridge providing Android Context, AssetManager,
 * RMS storage directory, and HD asset scale factor to the J2ME shim.
 */
object J2meContext {
    @Volatile
    private var appContext: Context? = null

    @Volatile
    var assetScale: Int = 1
        private set

    private val datOffsets = ConcurrentHashMap<String, IntArray>()

    fun init(context: Context) {
        if (appContext == null) {
            appContext = context.applicationContext
            assetScale = detectAssetScale(appContext!!.assets)
            loadDatOffsets(appContext!!.assets)
        }
    }

    fun getDatOffsets(path: String): IntArray? {
        return datOffsets[normalizeAssetPath(path)]
    }

    fun requireContext(): Context {
        return appContext ?: throw IllegalStateException("J2meContext.init() must be called first")
    }

    fun getAssets(): AssetManager = requireContext().assets

    fun normalizeAssetPath(path: String): String {
        return if (path.startsWith("/")) path.substring(1) else path
    }

    @Throws(IOException::class)
    fun openAsset(path: String): InputStream {
        return getAssets().open(normalizeAssetPath(path))
    }

    @Throws(IOException::class)
    fun openAssetFd(path: String): AssetFileDescriptor {
        return getAssets().openFd(normalizeAssetPath(path))
    }

    fun getRmsDir(storeName: String): File {
        val dir = File(requireContext().filesDir, "rms/$storeName")
        if (!dir.exists()) {
            dir.mkdirs()
        }
        return dir
    }

    private fun detectAssetScale(assets: AssetManager): Int {
        return try {
            assets.open("asset_scale.txt").bufferedReader().use { reader ->
                val parsed = reader.readText().trim().toIntOrNull()
                if (parsed != null && parsed >= 1) parsed else 1
            }
        } catch (_: Exception) {
            1
        }
    }

    private fun loadDatOffsets(assets: AssetManager) {
        try {
            val jsonText = assets.open("asset_manifest.json").bufferedReader().use { it.readText() }
            val root = JSONObject(jsonText)
            val archives = root.optJSONObject("dat_archives") ?: return
            val keys = archives.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                val obj = archives.optJSONObject(key) ?: continue
                val arr = obj.optJSONArray("offsets") ?: continue
                val offsets = IntArray(arr.length()) { idx -> arr.getInt(idx) }
                datOffsets[normalizeAssetPath(key)] = offsets
            }
        } catch (_: Exception) {
        }
    }
}
