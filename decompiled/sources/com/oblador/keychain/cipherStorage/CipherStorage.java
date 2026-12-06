package com.oblador.keychain.cipherStorage;

import com.oblador.keychain.SecurityLevel;
import com.oblador.keychain.resultHandler.ResultHandler;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public interface CipherStorage {

    public static abstract class CipherResult<T> {
        private final T password;
        private final T username;

        public CipherResult(T t10, T t11) {
            this.username = t10;
            this.password = t11;
        }

        public final T getPassword() {
            return this.password;
        }

        public final T getUsername() {
            return this.username;
        }
    }

    void decrypt(ResultHandler resultHandler, String str, byte[] bArr, byte[] bArr2, SecurityLevel securityLevel);

    void encrypt(ResultHandler resultHandler, String str, String str2, String str3, SecurityLevel securityLevel);

    Set<String> getAllKeys();

    int getCapabilityLevel();

    String getCipherStorageName();

    String getDefaultAliasServiceName();

    int getMinSupportedApiLevel();

    boolean isAuthSupported();

    void removeKey(String str);

    SecurityLevel securityLevel();

    public static final class DecryptionResult extends CipherResult<String> {
        private final SecurityLevel securityLevel;

        public /* synthetic */ DecryptionResult(String str, String str2, SecurityLevel securityLevel, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? SecurityLevel.ANY : securityLevel);
        }

        public final SecurityLevel getSecurityLevel() {
            return this.securityLevel;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DecryptionResult(String username, String password, SecurityLevel securityLevel) {
            super(username, password);
            q.g(username, "username");
            q.g(password, "password");
            q.g(securityLevel, "securityLevel");
            this.securityLevel = securityLevel;
        }
    }

    public static final class EncryptionResult extends CipherResult<byte[]> {
        private final String cipherName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EncryptionResult(byte[] username, byte[] password, String cipherName) {
            super(username, password);
            q.g(username, "username");
            q.g(password, "password");
            q.g(cipherName, "cipherName");
            this.cipherName = cipherName;
        }

        public final String getCipherName() {
            return this.cipherName;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public EncryptionResult(byte[] username, byte[] password, CipherStorage cipherStorage) {
            this(username, password, cipherStorage.getCipherStorageName());
            q.g(username, "username");
            q.g(password, "password");
            q.g(cipherStorage, "cipherStorage");
        }
    }
}
