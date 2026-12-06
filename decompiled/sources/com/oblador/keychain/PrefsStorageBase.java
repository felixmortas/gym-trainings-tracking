package com.oblador.keychain;

import Rb.m;
import com.oblador.keychain.cipherStorage.CipherStorage;
import java.util.Set;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public interface PrefsStorageBase {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String KEYCHAIN_DATA = "RN_KEYCHAIN";

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String KEYCHAIN_DATA = "RN_KEYCHAIN";

        private Companion() {
        }

        public final String getKeyForCipherStorage(String service) {
            q.g(service, "service");
            return service + ":c";
        }

        public final String getKeyForPassword(String service) {
            q.g(service, "service");
            return service + ":p";
        }

        public final String getKeyForUsername(String service) {
            q.g(service, "service");
            return service + ":u";
        }

        public final boolean isKeyForCipherStorage(String key) {
            q.g(key, "key");
            return m.w(key, ":c", false, 2, null);
        }
    }

    public static final class ResultSet extends CipherStorage.CipherResult<byte[]> {

        @KeychainModule.KnownCiphers
        public final String cipherStorageName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResultSet(@KeychainModule.KnownCiphers String cipherStorageName, byte[] bArr, byte[] bArr2) {
            super(bArr, bArr2);
            q.g(cipherStorageName, "cipherStorageName");
            this.cipherStorageName = cipherStorageName;
        }
    }

    ResultSet getEncryptedEntry(String str);

    Set<String> getUsedCipherNames();

    void removeEntry(String str);

    void storeEncryptedEntry(String str, CipherStorage.EncryptionResult encryptionResult);
}
