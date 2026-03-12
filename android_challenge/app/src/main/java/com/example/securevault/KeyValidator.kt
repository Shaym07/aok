package com.example.securevault

object KeyValidator {
    private const val SECRET_KEY_V1 = "RCSC_ADMIN_2024"
    
    fun validate(input: String): Boolean {
        // Simple logic: check if input matches the secret key
        // In a real CTF, this could be a more complex algorithm
        return input == SECRET_KEY_V1
    }

    fun getEncryptionKey(): Int {
        // Returns 0x55 (85) which is the XOR key used in SecretManager
        return 85
    }
}
