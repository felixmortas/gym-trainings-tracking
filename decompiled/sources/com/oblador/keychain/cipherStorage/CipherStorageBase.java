package com.oblador.keychain.cipherStorage;

import Rb.m;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.UserNotAuthenticatedException;
import android.util.Log;
import com.oblador.keychain.DeviceAvailability;
import com.oblador.keychain.SecurityLevel;
import com.oblador.keychain.exceptions.CryptoFailedException;
import com.oblador.keychain.exceptions.KeyStoreAccessException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.UnrecoverableKeyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CipherStorageBase implements CipherStorage {
    private static final int BUFFER_READ_WRITE_SIZE = 16384;
    private static final int BUFFER_SIZE = 4096;
    public static final Companion Companion = new Companion(null);
    public static final String KEYSTORE_TYPE = "AndroidKeyStore";
    private static final Charset UTF8;
    private final String LOG_TAG;
    private final Context applicationContext;
    private transient KeyStore cachedKeyStore;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void copy(InputStream input, OutputStream output) throws IOException {
            q.g(input, "input");
            q.g(output, "output");
            byte[] bArr = new byte[CipherStorageBase.BUFFER_READ_WRITE_SIZE];
            while (true) {
                int i10 = input.read(bArr);
                if (i10 <= 0) {
                    return;
                } else {
                    output.write(bArr, 0, i10);
                }
            }
        }

        public final String getDefaultAliasIfEmpty(String str, String fallback) {
            q.g(fallback, "fallback");
            return (str == null || str.length() == 0) ? fallback : str;
        }

        public final Charset getUTF8() {
            return CipherStorageBase.UTF8;
        }

        private Companion() {
        }
    }

    public interface DecryptBytesHandler {
        void initialize(Cipher cipher, Key key, InputStream inputStream);
    }

    public static final class Defaults {
        public static final Defaults INSTANCE = new Defaults();
        private static final EncryptStringHandler encrypt = new EncryptStringHandler() { // from class: com.oblador.keychain.cipherStorage.c
            @Override // com.oblador.keychain.cipherStorage.CipherStorageBase.EncryptStringHandler
            public final void initialize(Cipher cipher, Key key, OutputStream outputStream) throws InvalidKeyException {
                CipherStorageBase.Defaults.encrypt$lambda$0(cipher, key, outputStream);
            }
        };
        private static final DecryptBytesHandler decrypt = new DecryptBytesHandler() { // from class: com.oblador.keychain.cipherStorage.d
            @Override // com.oblador.keychain.cipherStorage.CipherStorageBase.DecryptBytesHandler
            public final void initialize(Cipher cipher, Key key, InputStream inputStream) throws InvalidKeyException {
                CipherStorageBase.Defaults.decrypt$lambda$1(cipher, key, inputStream);
            }
        };

        private Defaults() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void decrypt$lambda$1(Cipher cipher, Key key, InputStream inputStream) throws InvalidKeyException {
            q.g(cipher, "cipher");
            q.g(key, "key");
            q.g(inputStream, "<unused var>");
            cipher.init(2, key);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void encrypt$lambda$0(Cipher cipher, Key key, OutputStream outputStream) throws InvalidKeyException {
            q.g(cipher, "cipher");
            q.g(key, "key");
            q.g(outputStream, "<unused var>");
            cipher.init(1, key);
        }

        public final DecryptBytesHandler getDecrypt() {
            return decrypt;
        }

        public final EncryptStringHandler getEncrypt() {
            return encrypt;
        }
    }

    public interface EncryptStringHandler {
        void initialize(Cipher cipher, Key key, OutputStream outputStream);
    }

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        q.f(charsetForName, "forName(...)");
        UTF8 = charsetForName;
    }

    public CipherStorageBase(Context applicationContext) {
        q.g(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
        this.LOG_TAG = CipherStorageBase.class.getSimpleName();
    }

    public String decryptBytes(Key key, byte[] bytes) {
        q.g(key, "key");
        q.g(bytes, "bytes");
        return decryptBytes(key, bytes, Defaults.INSTANCE.getDecrypt());
    }

    public byte[] encryptString(Key key, String value) {
        q.g(key, "key");
        q.g(value, "value");
        return encryptString(key, value, Defaults.INSTANCE.getEncrypt());
    }

    protected final Key extractGeneratedKey(String safeAlias, SecurityLevel level, AtomicInteger retries) throws GeneralSecurityException {
        Key keyExtractKey;
        q.g(safeAlias, "safeAlias");
        q.g(level, "level");
        q.g(retries, "retries");
        do {
            KeyStore keyStoreAndLoad = getKeyStoreAndLoad();
            if (keyStoreAndLoad.containsAlias(safeAlias)) {
                keyExtractKey = null;
                Key key = keyStoreAndLoad.getKey(safeAlias, null);
                if (key != null && !isKeyAlgorithmSupported(key, getEncryptionAlgorithm())) {
                    Log.w(this.LOG_TAG, "Incompatible key found for alias: " + safeAlias + ". Expected cipher: " + getEncryptionTransformation() + ". This can happen if you try to overwrite credentials that were previously saved with a different encryption algorithm.");
                    keyStoreAndLoad.deleteEntry(safeAlias);
                    generateKeyAndStoreUnderAlias(safeAlias, level);
                }
            } else {
                generateKeyAndStoreUnderAlias(safeAlias, level);
            }
            keyExtractKey = extractKey(keyStoreAndLoad, safeAlias, retries);
        } while (keyExtractKey == null);
        return keyExtractKey;
    }

    protected final Key extractKey(KeyStore keyStore, String safeAlias, AtomicInteger retry) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException, KeyStoreAccessException {
        q.g(keyStore, "keyStore");
        q.g(safeAlias, "safeAlias");
        q.g(retry, "retry");
        try {
            Key key = keyStore.getKey(safeAlias, null);
            if (key != null) {
                return key;
            }
            throw new KeyStoreAccessException("Empty key extracted!");
        } catch (UnrecoverableKeyException e10) {
            if (retry.getAndDecrement() <= 0) {
                throw e10;
            }
            keyStore.deleteEntry(safeAlias);
            return null;
        }
    }

    protected abstract Key generateKey(KeyGenParameterSpec keyGenParameterSpec);

    public final void generateKeyAndStoreUnderAlias(String alias, SecurityLevel requiredLevel) throws GeneralSecurityException {
        Key keyTryGenerateStrongBoxSecurityKey;
        q.g(alias, "alias");
        q.g(requiredLevel, "requiredLevel");
        boolean zIsStrongboxAvailable = DeviceAvailability.INSTANCE.isStrongboxAvailable(this.applicationContext);
        if (zIsStrongboxAvailable) {
            try {
                keyTryGenerateStrongBoxSecurityKey = tryGenerateStrongBoxSecurityKey(alias);
            } catch (GeneralSecurityException e10) {
                Log.w(this.LOG_TAG, "StrongBox security storage is not available.", e10);
                keyTryGenerateStrongBoxSecurityKey = null;
            } catch (ProviderException e11) {
                Log.w(this.LOG_TAG, "StrongBox security storage is not available.", e11);
                keyTryGenerateStrongBoxSecurityKey = null;
            }
        } else {
            keyTryGenerateStrongBoxSecurityKey = null;
        }
        if (keyTryGenerateStrongBoxSecurityKey == null || !zIsStrongboxAvailable) {
            try {
                keyTryGenerateStrongBoxSecurityKey = tryGenerateRegularSecurityKey(alias);
            } catch (GeneralSecurityException e12) {
                Log.e(this.LOG_TAG, "Regular security storage is not available.", e12);
                throw e12;
            }
        }
        q.d(keyTryGenerateStrongBoxSecurityKey);
        if (!validateKeySecurityLevel(requiredLevel, keyTryGenerateStrongBoxSecurityKey)) {
            throw new CryptoFailedException("Cannot generate keys with required security guarantees");
        }
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public Set<String> getAllKeys() throws KeyStoreAccessException {
        KeyStore keyStoreAndLoad = getKeyStoreAndLoad();
        try {
            return new HashSet(Collections.list(keyStoreAndLoad.aliases()));
        } catch (KeyStoreException e10) {
            throw new KeyStoreAccessException("Error accessing aliases in keystore " + keyStoreAndLoad, e10);
        }
    }

    protected final Context getApplicationContext() {
        return this.applicationContext;
    }

    public final Cipher getCachedInstance() {
        return CipherCache.INSTANCE.getCipher(getEncryptionTransformation());
    }

    protected final KeyStore getCachedKeyStore() {
        return this.cachedKeyStore;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public int getCapabilityLevel() {
        return ((isAuthSupported() ? 1 : 0) * 1000) + getMinSupportedApiLevel();
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public String getDefaultAliasServiceName() {
        return getCipherStorageName();
    }

    protected abstract String getEncryptionAlgorithm();

    protected abstract String getEncryptionTransformation();

    protected abstract KeyGenParameterSpec.Builder getKeyGenSpecBuilder(String str);

    protected abstract KeyInfo getKeyInfo(Key key);

    public final KeyStore getKeyStoreAndLoad() {
        if (this.cachedKeyStore == null) {
            synchronized (this) {
                try {
                    if (this.cachedKeyStore == null) {
                        try {
                            KeyStore keyStore = KeyStore.getInstance(KEYSTORE_TYPE);
                            keyStore.load(null);
                            this.cachedKeyStore = keyStore;
                        } catch (Throwable th) {
                            throw new KeyStoreAccessException("Could not access Keystore", th);
                        }
                    }
                    H h10 = H.f36859a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        KeyStore keyStore2 = this.cachedKeyStore;
        q.d(keyStore2);
        return keyStore2;
    }

    protected final String getLOG_TAG() {
        return this.LOG_TAG;
    }

    protected final SecurityLevel getSecurityLevel(Key key) {
        q.g(key, "key");
        return getKeyInfo(key).isInsideSecureHardware() ? SecurityLevel.SECURE_HARDWARE : SecurityLevel.SECURE_SOFTWARE;
    }

    protected final boolean isKeyAlgorithmSupported(Key key, String expectedAlgorithm) {
        q.g(key, "key");
        q.g(expectedAlgorithm, "expectedAlgorithm");
        if (!m.x(key.getAlgorithm(), expectedAlgorithm, true)) {
            return false;
        }
        try {
            KeyInfo keyInfo = getKeyInfo(key);
            String[] blockModes = keyInfo.getBlockModes();
            q.f(blockModes, "getBlockModes(...)");
            if (keyInfo.isUserAuthenticationRequired() != isAuthSupported()) {
                return false;
            }
            String str = (String) m.z0(getEncryptionTransformation(), new String[]{"/"}, false, 0, 6, null).get(1);
            for (String str2 : blockModes) {
                if (m.x(str2, str, true)) {
                    return true;
                }
            }
            return false;
        } catch (GeneralSecurityException e10) {
            Log.w(this.LOG_TAG, "Failed to check cipher configuration: " + e10.getMessage());
            return false;
        }
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public void removeKey(String alias) {
        q.g(alias, "alias");
        String defaultAliasIfEmpty = Companion.getDefaultAliasIfEmpty(alias, getDefaultAliasServiceName());
        KeyStore keyStoreAndLoad = getKeyStoreAndLoad();
        try {
            if (keyStoreAndLoad.containsAlias(defaultAliasIfEmpty)) {
                keyStoreAndLoad.deleteEntry(defaultAliasIfEmpty);
            }
        } catch (GeneralSecurityException unused) {
        }
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public SecurityLevel securityLevel() {
        return SecurityLevel.SECURE_HARDWARE;
    }

    protected final void setCachedKeyStore(KeyStore keyStore) {
        this.cachedKeyStore = keyStore;
    }

    protected final void throwIfInsufficientLevel(SecurityLevel level) throws CryptoFailedException {
        q.g(level, "level");
        if (securityLevel().satisfiesSafetyThreshold(level)) {
            return;
        }
        throw new CryptoFailedException("Insufficient security level (wants " + level + "; got " + securityLevel() + ")");
    }

    protected final Key tryGenerateRegularSecurityKey(String alias) {
        q.g(alias, "alias");
        KeyGenParameterSpec keyGenParameterSpecBuild = getKeyGenSpecBuilder(alias).build();
        q.f(keyGenParameterSpecBuild, "build(...)");
        return generateKey(keyGenParameterSpecBuild);
    }

    protected final Key tryGenerateStrongBoxSecurityKey(String alias) throws KeyStoreAccessException {
        q.g(alias, "alias");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            KeyGenParameterSpec keyGenParameterSpecBuild = getKeyGenSpecBuilder(alias).setIsStrongBoxBacked(true).build();
            q.f(keyGenParameterSpecBuild, "build(...)");
            return generateKey(keyGenParameterSpecBuild);
        }
        throw new KeyStoreAccessException("Strong box security keystore is not supported for old API" + i10 + ".");
    }

    protected final boolean validateKeySecurityLevel(SecurityLevel level, Key key) {
        q.g(level, "level");
        q.g(key, "key");
        return getSecurityLevel(key).satisfiesSafetyThreshold(level);
    }

    @SuppressLint({"NewApi"})
    protected String decryptBytes(Key key, byte[] bytes, DecryptBytesHandler decryptBytesHandler) {
        Throwable cause;
        String message;
        q.g(key, "key");
        q.g(bytes, "bytes");
        Cipher cachedInstance = getCachedInstance();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (decryptBytesHandler != null) {
                    try {
                        decryptBytesHandler.initialize(cachedInstance, key, byteArrayInputStream);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Gb.c.a(byteArrayOutputStream, th);
                            throw th2;
                        }
                    }
                }
                try {
                    byteArrayOutputStream.write(cachedInstance.doFinal(Gb.b.c(byteArrayInputStream)));
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    q.f(byteArray, "toByteArray(...)");
                    String str = new String(byteArray, UTF8);
                    Gb.c.a(byteArrayOutputStream, null);
                    Gb.c.a(byteArrayInputStream, null);
                    return str;
                } catch (Exception e10) {
                    if (e10 instanceof UserNotAuthenticatedException) {
                        throw e10;
                    }
                    if (b.a(e10.getCause()) && (cause = e10.getCause()) != null && (message = cause.getMessage()) != null && m.N(message, "Key user not authenticated", false, 2, null)) {
                        throw new UserNotAuthenticatedException();
                    }
                    if (e10 instanceof AEADBadTagException) {
                        throw new CryptoFailedException("Decryption failed: Authentication tag verification failed. This usually indicates that the encrypted data was modified, corrupted, or is being decrypted with the wrong key.", e10);
                    }
                    throw e10;
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    Gb.c.a(byteArrayInputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            Log.w(this.LOG_TAG, th5.getMessage(), th5);
            throw th5;
        }
    }

    protected final byte[] encryptString(Key key, String value, EncryptStringHandler encryptStringHandler) {
        q.g(key, "key");
        q.g(value, "value");
        Cipher cachedInstance = getCachedInstance();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (encryptStringHandler != null) {
                try {
                    encryptStringHandler.initialize(cachedInstance, key, byteArrayOutputStream);
                    byteArrayOutputStream.flush();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Gb.c.a(byteArrayOutputStream, th);
                        throw th2;
                    }
                }
            }
            CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, cachedInstance);
            try {
                byte[] bytes = value.getBytes(UTF8);
                q.f(bytes, "getBytes(...)");
                cipherOutputStream.write(bytes);
                H h10 = H.f36859a;
                Gb.c.a(cipherOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                q.f(byteArray, "toByteArray(...)");
                Gb.c.a(byteArrayOutputStream, null);
                return byteArray;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    Gb.c.a(cipherOutputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            Log.e(this.LOG_TAG, th5.getMessage(), th5);
            throw th5;
        }
    }
}
