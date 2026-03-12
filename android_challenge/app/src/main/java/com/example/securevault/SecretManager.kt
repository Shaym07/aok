package com.example.securevault

import android.util.Base64

object SecretManager {
    // Flag XORed with 0x55
    private val encryptedFlag = byteArrayOf(
        7, 22, 6, 22, 46, 97, 59, 49, 39, 101, 100, 49, 10, 35, 97, 32, 57, 33, 10, 32, 59, 57, 101, 54, 62, 102, 49, 40
    )

    fun getFlag(key: Int): String {
        val decrypted = ByteArray(encryptedFlag.size)
        for (i in encryptedFlag.indices) {
            decrypted[i] = (encryptedFlag[i].toInt() xor key).toByte()
        }
        return String(decrypted)
    }
}
