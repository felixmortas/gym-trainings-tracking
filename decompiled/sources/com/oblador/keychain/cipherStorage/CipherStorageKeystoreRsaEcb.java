package com.oblador.keychain.cipherStorage;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.UserNotAuthenticatedException;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.SecurityLevel;
import com.oblador.keychain.exceptions.CryptoFailedException;
import com.oblador.keychain.exceptions.KeyStoreAccessException;
import com.oblador.keychain.resultHandler.CryptoContext;
import com.oblador.keychain.resultHandler.CryptoOperation;
import com.oblador.keychain.resultHandler.ResultHandler;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class CipherStorageKeystoreRsaEcb extends CipherStorageBase {
    public static final String ALGORITHM_RSA = "RSA";
    public static final String BLOCK_MODE_ECB = "ECB";
    public static final Companion Companion = new Companion(null);
    public static final int ENCRYPTION_KEY_SIZE = 2048;
    public static final String PADDING_PKCS1 = "PKCS1Padding";
    public static final String TRANSFORMATION_RSA_ECB_PKCS1 = "RSA/ECB/PKCS1Padding";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CipherStorageKeystoreRsaEcb(ReactApplicationContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
    }

    private final CipherStorage.EncryptionResult innerEncryptedCredentials(String str, String str2, String str3) throws GeneralSecurityException {
        Certificate certificate = getKeyStoreAndLoad().getCertificate(str);
        if (certificate != null) {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(ALGORITHM_RSA).generatePublic(new X509EncodedKeySpec(certificate.getPublicKey().getEncoded()));
            q.d(publicKeyGeneratePublic);
            return new CipherStorage.EncryptionResult(encryptString(publicKeyGeneratePublic, str3), encryptString(publicKeyGeneratePublic, str2), this);
        }
        throw new GeneralSecurityException("Certificate is null for alias " + str);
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

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public void encrypt(ResultHandler handler, String alias, String username, String password, SecurityLevel level) throws CryptoFailedException {
        q.g(handler, "handler");
        q.g(alias, "alias");
        q.g(username, "username");
        q.g(password, "password");
        q.g(level, "level");
        throwIfInsufficientLevel(level);
        String defaultAliasIfEmpty = CipherStorageBase.Companion.getDefaultAliasIfEmpty(alias, getDefaultAliasServiceName());
        try {
            extractGeneratedKey(defaultAliasIfEmpty, level, new AtomicInteger(1));
            handler.onEncrypt(innerEncryptedCredentials(defaultAliasIfEmpty, password, username), null);
        } catch (Exception e10) {
            if ((e10 instanceof NoSuchAlgorithmException) || (e10 instanceof InvalidKeySpecException) || (e10 instanceof NoSuchPaddingException) || (e10 instanceof InvalidKeyException)) {
                throw new CryptoFailedException("Could not encrypt data for service " + alias, e10);
            }
            if ((e10 instanceof KeyStoreException) || (e10 instanceof KeyStoreAccessException)) {
                throw new CryptoFailedException("Could not access Keystore for service " + alias, e10);
            }
            if (e10 instanceof IOException) {
                throw new CryptoFailedException("I/O error: " + e10.getMessage(), e10);
            }
            throw new CryptoFailedException("Unknown error: " + e10.getMessage(), e10);
        }
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    protected Key generateKey(KeyGenParameterSpec spec) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        q.g(spec, "spec");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(getEncryptionAlgorithm(), CipherStorageBase.KEYSTORE_TYPE);
        keyPairGenerator.initialize(spec);
        PrivateKey privateKey = keyPairGenerator.generateKeyPair().getPrivate();
        q.f(privateKey, "getPrivate(...)");
        return privateKey;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public String getCipherStorageName() {
        return "KeystoreRSAECB";
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    protected String getEncryptionAlgorithm() {
        return ALGORITHM_RSA;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    protected String getEncryptionTransformation() {
        return TRANSFORMATION_RSA_ECB_PKCS1;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    protected KeyGenParameterSpec.Builder getKeyGenSpecBuilder(String alias) {
        q.g(alias, "alias");
        KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(alias, 3).setBlockModes(BLOCK_MODE_ECB).setEncryptionPaddings(PADDING_PKCS1).setRandomizedEncryptionRequired(true).setUserAuthenticationRequired(true).setKeySize(ENCRYPTION_KEY_SIZE);
        q.f(keySize, "setKeySize(...)");
        if (Build.VERSION.SDK_INT >= 30) {
            keySize.setUserAuthenticationParameters(5, 3);
            return keySize;
        }
        keySize.setUserAuthenticationValidityDurationSeconds(5);
        return keySize;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorageBase
    protected KeyInfo getKeyInfo(Key key) throws InvalidKeySpecException {
        q.g(key, "key");
        KeySpec keySpec = KeyFactory.getInstance(key.getAlgorithm(), CipherStorageBase.KEYSTORE_TYPE).getKeySpec(key, KeyInfo.class);
        q.f(keySpec, "getKeySpec(...)");
        return (KeyInfo) keySpec;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public int getMinSupportedApiLevel() {
        return 23;
    }

    @Override // com.oblador.keychain.cipherStorage.CipherStorage
    public boolean isAuthSupported() {
        return true;
    }
}
