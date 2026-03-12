# CTF Challenge: NativeLock

## Description
We've encountered a high-security lock mechanism that supposedly uses "hardware-level" native verification. Our intelligence suggests the logic isn't in the Java layer at all. Can you penetrate the binary and find the secret?

**Difficulty**: Hard 
**Category**: Android / Reverse Engineering / JNI

## Flag
`RCSC{n4t1v3_r3v3rs3_1s_fun_55aa}`

## Technical Details
- **Architecture**: Android (Kotlin + C++ NDK)
- **Mechanism**: The application sends the user input to a native library (`libnative-lib.so`) via JNI.
- **Verification**: The C++ code checks if the input matches a secret key and returns the XOR-encrypted flag if valid.

## Solution Guide
1. **Unzip/Unpack the APK**: Extract `libnative-lib.so` from the `lib/` directory (check folders like `arm64-v8a` or `x86_64`).
2. **Reverse the Shared Library**:
   - Open `libnative-lib.so` in **Ghidra**, **IDA Pro**, or **Binary Ninja**.
   - Search for the exported function `Java_com_rcsc_nativevault_MainActivity_checkLicense`.
3. **Analyze the Verification**:
   - Identify the string comparison logic. The key is `RCSC_NATIVE_KEY_2024`.
   - Observe the XOR loop (using key `0x42`).
4. **Retrieve the Flag**:
   - Either run the app and enter the key.
   - Or extract the encrypted bytes from the binary and manually XOR them with `0x42`.

## Project Structure
- `native_vault/`: Complete Android Studio project.
- `app/src/main/cpp/native-lib.cpp`: The core "secret" logic.
- `app/src/main/java/.../MainActivity.kt`: The bridge to the native layer.
