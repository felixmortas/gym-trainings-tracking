package com.oblador.keychain.cipherStorage;

import Rb.C0867d;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.UserNotAuthenticatedException;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.SecurityLevel;
import com.oblador.keychain.exceptions.CryptoFailedException;
import com.oblador.keychain.resultHandler.CryptoContext;
import com.oblador.keychain.resultHandler.CryptoOperation;
import com.oblador.keychain.resultHandler.ResultHandler;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.o;

/* JADX INFO: loaded from: classes2.dex */
public final class CipherStorageKeystoreAesGcm extends CipherStorageBase {
    public static final String ALGORITHM_AES = "AES";
    public static final String BLOCK_MODE_GCM = "GCM";
    public static final Companion Companion = new Companion(null);
    public static final int ENCRYPTION_KEY_SIZE = 256;
    public static final String ENCRYPTION_TRANSFORMATION = "AES/GCM/NoPadding";
    public static final String PADDING_NONE = "NoPadding";
    private final boolean requiresAuth;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public static final class IV {
        public static final int IV_LENGTH = 12;
        public static final int TAG_LENGTH = 128;
        public static final IV INSTANCE = new IV();
        private static final CipherStorageBase.EncryptStringHandler encrypt = new CipherStorageBase.EncryptStringHandler() { // from class: com.oblador.keychain.cipherStorage.h
            @Override // com.oblador.keychain.cipherStorage.CipherStorageBase.EncryptStringHandler
            public final void initialize(Cipher cipher, Key key, OutputStream outputStream) throws InvalidKeyException, IOException {
                CipherStorageKeystoreAesGcm.IV.encrypt$lambda$0(cipher, key, outputStream);
            }
        };
        private static final CipherStorageBase.DecryptBytesHandler decrypt = new CipherStorageBase.DecryptBytesHandler() { // from class: com.oblador.keychain.cipherStorage.i
            @Override // com.oblador.keychain.cipherStorage.CipherStorageBase.DecryptBytesHandler
            public final void initialize(Cipher cipher, Key key, InputStream inputStream) throws InvalidKeyException, IOException, InvalidAlgorithmParameterException {
                CipherStorageKeystoreAesGcm.IV.decrypt$lambda$1(cipher, key, inputStream);
            }
        };

        private IV() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void decrypt$lambda$1(Cipher cipher, Key key, InputStream input) throws InvalidKeyException, IOException, InvalidAlgorithmParameterException {
            q.g(cipher, "cipher");
            q.g(key, "key");
            q.g(input, "input");
            byte[] bArr = new byte[12];
            if (input.read(bArr, 0, 12) != 12) {
                throw new IOException("Input stream has insufficient data.");
            }
            cipher.init(2, key, new GCMParameterSpec(TAG_LENGTH, bArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void encrypt$lambda$0(Cipher cipher, Key key, OutputStream output) throws InvalidKeyException, IOException {
            q.g(cipher, "cipher");
            q.g(key, "key");
            q.g(output, "output");
            cipher.init(1, key);
            byte[] iv = cipher.getIV();
            output.write(iv, 0, iv.length);
        }

        public final CipherStorageBase.DecryptBytesHandler getDecrypt() {
            return decrypt;
        }

        public final CipherStorageBase.EncryptStringHandler getEncrypt() {
            return encrypt;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CipherStorageKeystoreAesGcm(ReactApplicationContext reactContext, boolean z10) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        this.requiresAuth = z10;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public void decrypt(ResultHandler handler, String alias, byte[] username, byte[] password, SecurityLevel level) throws CryptoFailedException {
        UserNotAuthenticatedException userNotAuthenticatedException;
        Key key;
        q.g(handler, "handler");
        q.g(alias, "alias");
        q.g(username, "username");
        q.g(password, "password");
        q.g(level, "level");
        throwIfInsufficientLevel(level);
        String defaultAliasIfEmpty = CipherStorageBase.Companion.getDefaultAliasIfEmpty(alias, getDefaultAliasServiceName());
        try {
            try {
                Key keyExtractGeneratedKey = extractGeneratedKey(defaultAliasIfEmpty, level, new AtomicInteger(1));
                try {
                    handler.onDecrypt(new CipherStorage.DecryptionResult(decryptBytes(keyExtractGeneratedKey, username), decryptBytes(keyExtractGeneratedKey, password), null, 4, null), null);
                } catch (UserNotAuthenticatedException e10) {
                    userNotAuthenticatedException = e10;
                    key = keyExtractGeneratedKey;
                    Log.d(getLOG_TAG(), "Unlock of keystore is needed. Error: " + userNotAuthenticatedException.getMessage(), userNotAuthenticatedException);
                    q.d(key);
                    handler.askAccessPermissions(new CryptoContext(defaultAliasIfEmpty, key, password, username, CryptoOperation.DECRYPT));
                }
            } catch (UserNotAuthenticatedException e11) {
                userNotAuthenticatedException = e11;
                key = null;
            }
        } catch (Throwable th) {
            handler.onDecrypt(null, th);
        }
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    public String decryptBytes(Key key, byte[] bytes) {
        q.g(key, "key");
        q.g(bytes, "bytes");
        return decryptBytes(key, bytes, IV.INSTANCE.getDecrypt());
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public void encrypt(ResultHandler handler, String alias, String username, String password, SecurityLevel level) throws CryptoFailedException {
        UserNotAuthenticatedException userNotAuthenticatedException;
        Key key;
        q.g(handler, "handler");
        q.g(alias, "alias");
        q.g(username, "username");
        q.g(password, "password");
        q.g(level, "level");
        throwIfInsufficientLevel(level);
        String defaultAliasIfEmpty = CipherStorageBase.Companion.getDefaultAliasIfEmpty(alias, getDefaultAliasServiceName());
        try {
            try {
                Key keyExtractGeneratedKey = extractGeneratedKey(defaultAliasIfEmpty, level, new AtomicInteger(1));
                try {
                    handler.onEncrypt(new CipherStorage.EncryptionResult(encryptString(keyExtractGeneratedKey, username), encryptString(keyExtractGeneratedKey, password), this), null);
                } catch (UserNotAuthenticatedException e10) {
                    userNotAuthenticatedException = e10;
                    key = keyExtractGeneratedKey;
                    Log.d(getLOG_TAG(), "Unlock of keystore is needed. Error: " + userNotAuthenticatedException.getMessage(), userNotAuthenticatedException);
                    q.d(key);
                    Charset charset = C0867d.f6524b;
                    byte[] bytes = password.getBytes(charset);
                    q.f(bytes, "getBytes(...)");
                    byte[] bytes2 = username.getBytes(charset);
                    q.f(bytes2, "getBytes(...)");
                    handler.askAccessPermissions(new CryptoContext(defaultAliasIfEmpty, key, bytes, bytes2, CryptoOperation.ENCRYPT));
                }
            } catch (UserNotAuthenticatedException e11) {
                userNotAuthenticatedException = e11;
                key = null;
            }
        } catch (Throwable th) {
            handler.onEncrypt(null, th);
        }
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    public byte[] encryptString(Key key, String value) {
        q.g(key, "key");
        q.g(value, "value");
        return encryptString(key, value, IV.INSTANCE.getEncrypt());
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    protected Key generateKey(KeyGenParameterSpec spec) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        q.g(spec, "spec");
        KeyGenerator keyGenerator = KeyGenerator.getInstance(getEncryptionAlgorithm(), CipherStorageBase.KEYSTORE_TYPE);
        keyGenerator.init(spec);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        q.f(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public String getCipherStorageName() {
        boolean z10 = this.requiresAuth;
        if (z10) {
            return "KeystoreAESGCM";
        }
        if (z10) {
            throw new o();
        }
        return "KeystoreAESGCM_NoAuth";
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    protected String getEncryptionAlgorithm() {
        return "AES";
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    protected String getEncryptionTransformation() {
        return ENCRYPTION_TRANSFORMATION;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    protected KeyGenParameterSpec.Builder getKeyGenSpecBuilder(String alias) {
        q.g(alias, "alias");
        KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(alias, 3).setBlockModes(BLOCK_MODE_GCM).setEncryptionPaddings(PADDING_NONE).setRandomizedEncryptionRequired(true).setKeySize(256);
        q.f(keySize, "setKeySize(...)");
        if (this.requiresAuth) {
            keySize.setUserAuthenticationRequired(true);
            if (Build.VERSION.SDK_INT >= 30) {
                keySize.setUserAuthenticationParameters(5, 3);
                return keySize;
            }
            keySize.setUserAuthenticationValidityDurationSeconds(5);
        }
        return keySize;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    protected KeyInfo getKeyInfo(Key key) throws InvalidKeySpecException {
        q.g(key, "key");
        KeySpec keySpec = SecretKeyFactory.getInstance(key.getAlgorithm(), CipherStorageBase.KEYSTORE_TYPE).getKeySpec((SecretKey) key, KeyInfo.class);
        q.f(keySpec, "getKeySpec(...)");
        return (KeyInfo) keySpec;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public int getMinSupportedApiLevel() {
        return 23;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public boolean isAuthSupported() {
        return this.requiresAuth;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase, com.oblador.keychain.cipherStorage.CipherStorage
    public SecurityLevel securityLevel() {
        return SecurityLevel.SECURE_HARDWARE;
    }
}
