package com.oblador.keychain.cipherStorage;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class CipherCache {
    public static final CipherCache INSTANCE = new CipherCache();
    private static final String LOG_TAG = CipherCache.class.getSimpleName();
    private static final ThreadLocal<Map<String, Cipher>> cipherCache = new ThreadLocal<>();

    private CipherCache() {
    }

    public final void clearCache() {
        try {
            cipherCache.remove();
        } catch (Exception e10) {
            Log.w(LOG_TAG, "Failed to clear cipher cache: " + e10.getMessage());
        }
    }

    public final Cipher getCipher(String transformation) {
        Cipher cipher;
        q.g(transformation, "transformation");
        synchronized (this) {
            try {
                ThreadLocal<Map<String, Cipher>> threadLocal = cipherCache;
                Map<String, Cipher> linkedHashMap = threadLocal.get();
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                    threadLocal.set(linkedHashMap);
                }
                Cipher cipher2 = linkedHashMap.get(transformation);
                if (cipher2 == null) {
                    cipher2 = Cipher.getInstance(transformation);
                    q.f(cipher2, "getInstance(...)");
                    linkedHashMap.put(transformation, cipher2);
                }
                cipher = cipher2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cipher;
    }
}
