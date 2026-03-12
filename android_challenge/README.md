# CTF Challenge: SecureKeyVault

## Description
Our intelligence team intercepted a secure vault application used by a high-ranking official. We believe it contains a secret flag, but it's protected by a "Serial Key" validation system. Can you bypass the security and retrieve the flag?

**Difficulty**: Medium
**Category**: Android / Reverse Engineering

## Flag
`RCSC{4ndr01d_v4ult_unl0ck3d}`

## Solution
1. **Decompile the APK**: Use `jadx-gui` or `apktool` to decompile the provided APK.
2. **Analyze the Package**: Look into `com.example.securevault`.
3. **Find the Validator**: Open `KeyValidator.kt`. You will see a hardcoded string `SECRET_KEY_V1 = "RCSC_ADMIN_2024"`.
4. **Find the Decryption Logic**: Open `SecretManager.kt`. You'll see an array of encrypted bytes and a XOR decryption loop.
5. **Solve**:
   - Enter `RCSC_ADMIN_2024` into the app's input field to see the flag.
   - Alternatively, write a simple script to XOR the byte array in `SecretManager` with the key `85` (0x55).

## Files Created
- `MainActivity.kt`: UI Controller.
- `KeyValidator.kt`: Key checking logic.
- `SecretManager.kt`: Flag obfuscation and decryption.
- `activity_main.xml`: The interface.
- `AndroidManifest.xml`: App configuration.
