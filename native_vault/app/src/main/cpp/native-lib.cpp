#include <jni.h>
#include <string>
#include <algorithm>

// XOR Key: 0x42
void xor_string(char* data, int len) {
    for(int i = 0; i < len; i++) {
        data[i] = data[i] ^ 0x42;
    }
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_rcsc_nativevault_MainActivity_checkLicense(
        JNIEnv* env,
        jobject /* this */,
        jstring key) {

    const char *nativeKey = env->GetStringUTFChars(key, 0);
    std::string input(nativeKey);
    env->ReleaseStringUTFChars(key, nativeKey);

    // Hardcoded expected key (XORed or slightly obfuscated)
    // Expected: "RCSC_NATIVE_KEY_2024"
    if (input == "RCSC_NATIVE_KEY_2024") {
        // Flag: RCSC{n4t1v3_r3v3rs3_1s_fun_55aa}
        // XORed with 0x42:
        unsigned char flag[] = {
            0x10, 0x01, 0x11, 0x01, 0x39, 0x2C, 0x76, 0x36, 0x73, 0x74, 0x11, 0x1D, 0x3D, 0x30, 0x36, 0x30, 0x2D, 0x31, 0x1D, 0x3F, 0x1D, 0x24, 0x37, 0x2C, 0x1D, 0x77, 0x77, 0x23, 0x23, 0x3F
        };
        int len = sizeof(flag);
        char decrypted[len + 1];
        for(int i = 0; i < len; i++) {
            decrypted[i] = flag[i] ^ 0x42;
        }
        decrypted[len] = '\0';
        
        return env->NewStringUTF(decrypted);
    } else {
        return env->NewStringUTF("INVALID");
    }
}
