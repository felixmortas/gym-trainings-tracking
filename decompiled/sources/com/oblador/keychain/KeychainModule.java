package com.oblador.keychain;

import Bb.b;
import Tb.AbstractC0932i;
import Tb.J;
import Tb.K;
import Tb.R0;
import Tb.Y;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.biometric.BiometricPrompt;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.oblador.keychain.cipherStorage.CipherCache;
import com.oblador.keychain.cipherStorage.CipherStorage;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesCbc;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.oblador.keychain.exceptions.CryptoFailedException;
import com.oblador.keychain.exceptions.EmptyParameterException;
import com.oblador.keychain.exceptions.KeyStoreAccessException;
import com.oblador.keychain.resultHandler.ResultHandler;
import com.oblador.keychain.resultHandler.ResultHandlerProvider;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import p041cc.a;
import p041cc.c;
import p293vb.H;
import p293vb.s;
import p306wb.AbstractC2399p;
import p306wb.U;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = KeychainModule.KEYCHAIN_MODULE)
public final class KeychainModule extends ReactContextBaseJavaModule {
    public static final String EMPTY_STRING = "";
    public static final String FACE_SUPPORTED_NAME = "Face";
    public static final String FINGERPRINT_SUPPORTED_NAME = "Fingerprint";
    public static final String IRIS_SUPPORTED_NAME = "Iris";
    public static final String KEYCHAIN_MODULE = "RNKeychainManager";
    private final Map<String, CipherStorage> cipherStorageMap;
    private final J coroutineScope;
    private final a mutex;
    private final PrefsStorageBase prefsStorage;
    public static final Companion Companion = new Companion(null);
    private static final String LOG_TAG = KeychainModule.class.getSimpleName();

    @Retention(RetentionPolicy.RUNTIME)
    public @interface AccessControl {
        public static final String APPLICATION_PASSWORD = "ApplicationPassword";
        public static final String BIOMETRY_ANY = "BiometryAny";
        public static final String BIOMETRY_ANY_OR_DEVICE_PASSCODE = "BiometryAnyOrDevicePasscode";
        public static final String BIOMETRY_CURRENT_SET = "BiometryCurrentSet";
        public static final String BIOMETRY_CURRENT_SET_OR_DEVICE_PASSCODE = "BiometryCurrentSetOrDevicePasscode";
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String DEVICE_PASSCODE = "DevicePasscode";
        public static final String NONE = "None";
        public static final String USER_PRESENCE = "UserPresence";

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String APPLICATION_PASSWORD = "ApplicationPassword";
            public static final String BIOMETRY_ANY = "BiometryAny";
            public static final String BIOMETRY_ANY_OR_DEVICE_PASSCODE = "BiometryAnyOrDevicePasscode";
            public static final String BIOMETRY_CURRENT_SET = "BiometryCurrentSet";
            public static final String BIOMETRY_CURRENT_SET_OR_DEVICE_PASSCODE = "BiometryCurrentSetOrDevicePasscode";
            public static final String DEVICE_PASSCODE = "DevicePasscode";
            public static final String NONE = "None";
            public static final String USER_PRESENCE = "UserPresence";

            private Companion() {
            }
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface AuthPromptOptions {
        public static final String CANCEL = "cancel";
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String DESCRIPTION = "description";
        public static final String SUBTITLE = "subtitle";
        public static final String TITLE = "title";

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String CANCEL = "cancel";
            public static final String DESCRIPTION = "description";
            public static final String SUBTITLE = "subtitle";
            public static final String TITLE = "title";

            private Companion() {
            }
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @AccessControl
        public final String getAccessControlOrDefault(ReadableMap readableMap) {
            return getAccessControlOrDefault(readableMap, "None");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getAliasOrDefault(String str) {
            return str == null ? "" : str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final BiometricPrompt.d getPromptInfo(ReadableMap readableMap, boolean z10, boolean z11) {
            String string;
            String string2;
            String string3;
            String string4;
            Integer num = null;
            ReadableMap map = (readableMap == null || !readableMap.hasKey("authenticationPrompt")) ? null : readableMap.getMap("authenticationPrompt");
            BiometricPrompt.d.a aVar = new BiometricPrompt.d.a();
            if (map != null && (string4 = map.getString("title")) != null) {
                aVar.g(string4);
            }
            if (map != null && (string3 = map.getString("subtitle")) != null) {
                aVar.f(string3);
            }
            if (map != null && (string2 = map.getString("description")) != null) {
                aVar.d(string2);
            }
            if (z10 && z11) {
                num = 32783;
            } else if (z10) {
                num = 32768;
            }
            if (num != null) {
                aVar.b(num.intValue());
            }
            if (!z10 && map != null && (string = map.getString("cancel")) != null) {
                aVar.e(string);
            }
            aVar.c(false);
            BiometricPrompt.d dVarA = aVar.a();
            q.f(dVarA, "build(...)");
            return dVarA;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final SecurityLevel getSecurityLevelOrDefault(ReadableMap readableMap) {
            return getSecurityLevelOrDefault(readableMap, "ANY");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getServiceOrDefault(ReadableMap readableMap) {
            return getAliasOrDefault((readableMap == null || !readableMap.hasKey("service")) ? null : readableMap.getString("service"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        @KnownCiphers
        public final String getSpecificStorageOrDefault(ReadableMap readableMap) {
            if (readableMap == null || !readableMap.hasKey("storage")) {
                return null;
            }
            return readableMap.getString("storage");
        }

        public final boolean getUseBiometry(@AccessControl String str) {
            return AbstractC2399p.V(U.i("BiometryAny", "BiometryCurrentSet", "BiometryAnyOrDevicePasscode", "BiometryCurrentSetOrDevicePasscode"), str);
        }

        public final boolean getUsePasscode(@AccessControl String str) {
            return AbstractC2399p.V(U.i("DevicePasscode", "BiometryAnyOrDevicePasscode", "BiometryCurrentSetOrDevicePasscode"), str);
        }

        public final void throwIfEmptyLoginPassword(String str, String str2) throws EmptyParameterException {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                throw new EmptyParameterException("you passed empty or null username/password");
            }
        }

        public final void throwIfInsufficientLevel(CipherStorage storage, SecurityLevel level) throws CryptoFailedException {
            q.g(storage, "storage");
            q.g(level, "level");
            if (storage.securityLevel().satisfiesSafetyThreshold(level)) {
                return;
            }
            N n10 = N.f30998a;
            String str = String.format("Cipher Storage is too weak. Required security level is: %s, but only %s is provided", Arrays.copyOf(new Object[]{level.name(), storage.securityLevel().name()}, 2));
            q.f(str, "format(...)");
            throw new CryptoFailedException(str);
        }

        private Companion() {
        }

        @AccessControl
        private final String getAccessControlOrDefault(ReadableMap readableMap, @AccessControl String str) {
            String string = (readableMap == null || !readableMap.hasKey("accessControl")) ? null : readableMap.getString("accessControl");
            return string == null ? str : string;
        }

        private final SecurityLevel getSecurityLevelOrDefault(ReadableMap readableMap, String str) {
            String string = (readableMap == null || !readableMap.hasKey("securityLevel")) ? null : readableMap.getString("securityLevel");
            if (string != null) {
                str = string;
            }
            return SecurityLevel.valueOf(str);
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface Errors {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String E_CRYPTO_FAILED = "E_CRYPTO_FAILED";
        public static final String E_EMPTY_PARAMETERS = "E_EMPTY_PARAMETERS";
        public static final String E_KEYSTORE_ACCESS_ERROR = "E_KEYSTORE_ACCESS_ERROR";
        public static final String E_SUPPORTED_BIOMETRY_ERROR = "E_SUPPORTED_BIOMETRY_ERROR";
        public static final String E_UNKNOWN_ERROR = "E_UNKNOWN_ERROR";

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String E_CRYPTO_FAILED = "E_CRYPTO_FAILED";
            public static final String E_EMPTY_PARAMETERS = "E_EMPTY_PARAMETERS";
            public static final String E_KEYSTORE_ACCESS_ERROR = "E_KEYSTORE_ACCESS_ERROR";
            public static final String E_SUPPORTED_BIOMETRY_ERROR = "E_SUPPORTED_BIOMETRY_ERROR";
            public static final String E_UNKNOWN_ERROR = "E_UNKNOWN_ERROR";

            private Companion() {
            }
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface KnownCiphers {
        public static final String AES_CBC = "KeystoreAESCBC";
        public static final String AES_GCM = "KeystoreAESGCM";
        public static final String AES_GCM_NO_AUTH = "KeystoreAESGCM_NoAuth";
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String RSA = "KeystoreRSAECB";

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String AES_CBC = "KeystoreAESCBC";
            public static final String AES_GCM = "KeystoreAESGCM";
            public static final String AES_GCM_NO_AUTH = "KeystoreAESGCM_NoAuth";
            public static final String RSA = "KeystoreRSAECB";

            private Companion() {
            }
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface Maps {
        public static final String ACCESSIBLE = "accessible";
        public static final String ACCESS_CONTROL = "accessControl";
        public static final String ACCESS_GROUP = "accessGroup";
        public static final String AUTH_PROMPT = "authenticationPrompt";
        public static final String AUTH_TYPE = "authenticationType";
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String PASSWORD = "password";
        public static final String RULES = "rules";
        public static final String SECURITY_LEVEL = "securityLevel";
        public static final String SERVER = "server";
        public static final String SERVICE = "service";
        public static final String STORAGE = "storage";
        public static final String USERNAME = "username";

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String ACCESSIBLE = "accessible";
            public static final String ACCESS_CONTROL = "accessControl";
            public static final String ACCESS_GROUP = "accessGroup";
            public static final String AUTH_PROMPT = "authenticationPrompt";
            public static final String AUTH_TYPE = "authenticationType";
            public static final String PASSWORD = "password";
            public static final String RULES = "rules";
            public static final String SECURITY_LEVEL = "securityLevel";
            public static final String SERVER = "server";
            public static final String SERVICE = "service";
            public static final String STORAGE = "storage";
            public static final String USERNAME = "username";

            private Companion() {
            }
        }
    }

    /* JADX INFO: renamed from: com.oblador.keychain.KeychainModule$decryptCredentials$1, reason: invalid class name */
    @f(c = "com.oblador.keychain.KeychainModule", f = "KeychainModule.kt", l = {457, 470}, m = "decryptCredentials")
    static final class AnonymousClass1 extends d {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= androidx.customview.widget.a.INVALID_ID;
            return KeychainModule.this.decryptCredentials(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.oblador.keychain.KeychainModule$getGenericPassword$1, reason: invalid class name and case insensitive filesystem */
    @f(c = "com.oblador.keychain.KeychainModule$getGenericPassword$1", f = "KeychainModule.kt", l = {824, 263}, m = "invokeSuspend")
    static final class C17981 extends l implements Function2 {
        final /* synthetic */ String $alias;
        final /* synthetic */ ReadableMap $options;
        final /* synthetic */ Promise $promise;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17981(String str, Promise promise, ReadableMap readableMap, Ab.d dVar) {
            super(2, dVar);
            this.$alias = str;
            this.$promise = promise;
            this.$options = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return KeychainModule.this.new C17981(this.$alias, this.$promise, this.$options, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((C17981) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:58:0x0139 A[Catch: all -> 0x013e, CryptoFailedException -> 0x0141, KeyStoreAccessException -> 0x0144, TryCatch #6 {CryptoFailedException -> 0x0141, KeyStoreAccessException -> 0x0144, all -> 0x013e, blocks: (B:56:0x0114, B:58:0x0139, B:66:0x0148), top: B:89:0x0114 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0147  */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            a aVar;
            KeychainModule keychainModule;
            String str;
            Promise promise;
            a aVar2;
            ReadableMap readableMap;
            KeychainModule keychainModule2;
            Promise promise2;
            Promise promise3;
            CipherStorage cipherStorageByName;
            Object objDecryptCredentials;
            String str2;
            String cipherStorageName;
            Object objE = b.e();
            int i10 = this.label;
            boolean z10 = true;
            try {
                try {
                    if (i10 == 0) {
                        s.b(obj);
                        a aVar3 = KeychainModule.this.mutex;
                        keychainModule = KeychainModule.this;
                        str = this.$alias;
                        promise = this.$promise;
                        ReadableMap readableMap2 = this.$options;
                        this.L$0 = aVar3;
                        this.L$1 = keychainModule;
                        this.L$2 = str;
                        this.L$3 = promise;
                        this.L$4 = readableMap2;
                        this.label = 1;
                        if (aVar3.a(null, this) != objE) {
                            aVar2 = aVar3;
                            readableMap = readableMap2;
                        }
                        return objE;
                    }
                    if (i10 == 1) {
                        readableMap = (ReadableMap) this.L$4;
                        promise = (Promise) this.L$3;
                        str = (String) this.L$2;
                        keychainModule = (KeychainModule) this.L$1;
                        aVar2 = (a) this.L$0;
                        s.b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        CipherStorage cipherStorage = (CipherStorage) this.L$3;
                        promise3 = (Promise) this.L$2;
                        String str3 = (String) this.L$1;
                        aVar = (a) this.L$0;
                        try {
                            s.b(obj);
                            aVar2 = aVar;
                            str2 = str3;
                            cipherStorageByName = cipherStorage;
                            objDecryptCredentials = obj;
                        } catch (CryptoFailedException e10) {
                            e = e10;
                            String message = e.getMessage();
                            q.d(message);
                            Log.e(KeychainModule.KEYCHAIN_MODULE, message);
                            promise3.reject("E_CRYPTO_FAILED", e);
                            aVar2 = aVar;
                        } catch (KeyStoreAccessException e11) {
                            e = e11;
                            String message2 = e.getMessage();
                            q.d(message2);
                            Log.e(KeychainModule.KEYCHAIN_MODULE, message2);
                            promise3.reject("E_KEYSTORE_ACCESS_ERROR", e);
                            aVar2 = aVar;
                        } catch (Throwable th) {
                            th = th;
                            Log.e(KeychainModule.KEYCHAIN_MODULE, th.getMessage(), th);
                            promise3.reject("E_UNKNOWN_ERROR", th);
                            aVar2 = aVar;
                        }
                    }
                    try {
                        CipherStorage.DecryptionResult decryptionResult = (CipherStorage.DecryptionResult) objDecryptCredentials;
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putString("service", str2);
                        writableMapCreateMap.putString("username", decryptionResult.getUsername());
                        writableMapCreateMap.putString("password", decryptionResult.getPassword());
                        if (cipherStorageByName != null) {
                            cipherStorageName = cipherStorageByName.getCipherStorageName();
                        } else {
                            cipherStorageName = null;
                        }
                        writableMapCreateMap.putString("storage", cipherStorageName);
                        promise3.resolve(writableMapCreateMap);
                    } catch (CryptoFailedException e12) {
                        e = e12;
                        aVar = aVar2;
                        String message3 = e.getMessage();
                        q.d(message3);
                        Log.e(KeychainModule.KEYCHAIN_MODULE, message3);
                        promise3.reject("E_CRYPTO_FAILED", e);
                        aVar2 = aVar;
                    } catch (KeyStoreAccessException e13) {
                        e = e13;
                        aVar = aVar2;
                        String message4 = e.getMessage();
                        q.d(message4);
                        Log.e(KeychainModule.KEYCHAIN_MODULE, message4);
                        promise3.reject("E_KEYSTORE_ACCESS_ERROR", e);
                        aVar2 = aVar;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar = aVar2;
                        Log.e(KeychainModule.KEYCHAIN_MODULE, th.getMessage(), th);
                        promise3.reject("E_UNKNOWN_ERROR", th);
                        aVar2 = aVar;
                    }
                    try {
                        H h10 = H.f36859a;
                        aVar2.c(null);
                        return H.f36859a;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar = aVar2;
                        aVar.c(null);
                        throw th;
                    }
                    PrefsStorageBase.ResultSet encryptedEntry = keychainModule2.prefsStorage.getEncryptedEntry(str);
                    boolean z11 = false;
                    if (encryptedEntry == null) {
                        Log.e(KeychainModule.KEYCHAIN_MODULE, "No entry found for service: " + str);
                        promise2.resolve(kotlin.coroutines.jvm.internal.b.a(false));
                        H h11 = H.f36859a;
                        aVar2.c(null);
                        return h11;
                    }
                    String str4 = encryptedEntry.cipherStorageName;
                    Companion companion = KeychainModule.Companion;
                    String accessControlOrDefault = companion.getAccessControlOrDefault(readableMap);
                    if (!companion.getUsePasscode(accessControlOrDefault) || !keychainModule2.isPasscodeAvailable()) {
                        z10 = false;
                    }
                    if (companion.getUseBiometry(accessControlOrDefault) && (keychainModule2.isFingerprintAuthAvailable() || keychainModule2.isFaceAuthAvailable() || keychainModule2.isIrisAuthAvailable())) {
                        z11 = true;
                    }
                    BiometricPrompt.d promptInfo = companion.getPromptInfo(readableMap, z10, z11);
                    cipherStorageByName = keychainModule2.getCipherStorageByName(str4);
                    q.d(cipherStorageByName);
                    this.L$0 = aVar2;
                    this.L$1 = str;
                    this.L$2 = promise2;
                    this.L$3 = cipherStorageByName;
                    this.L$4 = null;
                    this.label = 2;
                    String str5 = str;
                    objDecryptCredentials = keychainModule2.decryptCredentials(str5, cipherStorageByName, encryptedEntry, promptInfo, this);
                    if (objDecryptCredentials != objE) {
                        str2 = str5;
                        promise3 = promise2;
                        CipherStorage.DecryptionResult decryptionResult2 = (CipherStorage.DecryptionResult) objDecryptCredentials;
                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                        writableMapCreateMap2.putString("service", str2);
                        writableMapCreateMap2.putString("username", decryptionResult2.getUsername());
                        writableMapCreateMap2.putString("password", decryptionResult2.getPassword());
                        if (cipherStorageByName != null) {
                            cipherStorageName = cipherStorageByName.getCipherStorageName();
                        } else {
                            cipherStorageName = null;
                        }
                        writableMapCreateMap2.putString("storage", cipherStorageName);
                        promise3.resolve(writableMapCreateMap2);
                        H h12 = H.f36859a;
                        aVar2.c(null);
                        return H.f36859a;
                    }
                    return objE;
                } catch (CryptoFailedException e14) {
                    e = e14;
                    promise3 = promise2;
                    aVar = aVar2;
                    String message5 = e.getMessage();
                    q.d(message5);
                    Log.e(KeychainModule.KEYCHAIN_MODULE, message5);
                    promise3.reject("E_CRYPTO_FAILED", e);
                    aVar2 = aVar;
                    H h13 = H.f36859a;
                    aVar2.c(null);
                    return H.f36859a;
                } catch (KeyStoreAccessException e15) {
                    e = e15;
                    promise3 = promise2;
                    aVar = aVar2;
                    String message6 = e.getMessage();
                    q.d(message6);
                    Log.e(KeychainModule.KEYCHAIN_MODULE, message6);
                    promise3.reject("E_KEYSTORE_ACCESS_ERROR", e);
                    aVar2 = aVar;
                    H h14 = H.f36859a;
                    aVar2.c(null);
                    return H.f36859a;
                } catch (Throwable th4) {
                    th = th4;
                    promise3 = promise2;
                    aVar = aVar2;
                    Log.e(KeychainModule.KEYCHAIN_MODULE, th.getMessage(), th);
                    promise3.reject("E_UNKNOWN_ERROR", th);
                    aVar2 = aVar;
                    H h15 = H.f36859a;
                    aVar2.c(null);
                    return H.f36859a;
                }
                keychainModule2 = keychainModule;
                promise2 = promise;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX INFO: renamed from: com.oblador.keychain.KeychainModule$migrateCipherStorage$1, reason: invalid class name and case insensitive filesystem */
    @f(c = "com.oblador.keychain.KeychainModule", f = "KeychainModule.kt", l = {546}, m = "migrateCipherStorage")
    static final class C17991 extends d {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C17991(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= androidx.customview.widget.a.INVALID_ID;
            return KeychainModule.this.migrateCipherStorage(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.oblador.keychain.KeychainModule$setGenericPassword$1, reason: invalid class name and case insensitive filesystem */
    @f(c = "com.oblador.keychain.KeychainModule$setGenericPassword$1", f = "KeychainModule.kt", l = {824, 195}, m = "invokeSuspend")
    static final class C18001 extends l implements Function2 {
        final /* synthetic */ String $alias;
        final /* synthetic */ ReadableMap $options;
        final /* synthetic */ String $password;
        final /* synthetic */ Promise $promise;
        final /* synthetic */ String $username;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18001(String str, String str2, ReadableMap readableMap, String str3, Promise promise, Ab.d dVar) {
            super(2, dVar);
            this.$username = str;
            this.$password = str2;
            this.$options = readableMap;
            this.$alias = str3;
            this.$promise = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return KeychainModule.this.new C18001(this.$username, this.$password, this.$options, this.$alias, this.$promise, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((C18001) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            a aVar;
            ReadableMap readableMap;
            String str;
            Promise promise;
            a aVar2;
            KeychainModule keychainModule;
            String str2;
            String str3;
            Promise promise2;
            Object objEncryptToResult;
            KeychainModule keychainModule2;
            CipherStorage cipherStorage;
            String str4;
            Object objE = b.e();
            int i10 = this.label;
            try {
                try {
                    if (i10 == 0) {
                        s.b(obj);
                        a aVar3 = KeychainModule.this.mutex;
                        String str5 = this.$username;
                        String str6 = this.$password;
                        readableMap = this.$options;
                        KeychainModule keychainModule3 = KeychainModule.this;
                        str = this.$alias;
                        promise = this.$promise;
                        this.L$0 = aVar3;
                        this.L$1 = str5;
                        this.L$2 = str6;
                        this.L$3 = readableMap;
                        this.L$4 = keychainModule3;
                        this.L$5 = str;
                        this.L$6 = promise;
                        this.label = 1;
                        if (aVar3.a(null, this) != objE) {
                            aVar2 = aVar3;
                            keychainModule = keychainModule3;
                            str2 = str6;
                            str3 = str5;
                        }
                        return objE;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        cipherStorage = (CipherStorage) this.L$4;
                        promise2 = (Promise) this.L$3;
                        str4 = (String) this.L$2;
                        KeychainModule keychainModule4 = (KeychainModule) this.L$1;
                        aVar = (a) this.L$0;
                        try {
                            try {
                                s.b(obj);
                                aVar2 = aVar;
                                keychainModule2 = keychainModule4;
                                objEncryptToResult = obj;
                                try {
                                    keychainModule2.prefsStorage.storeEncryptedEntry(str4, (CipherStorage.EncryptionResult) objEncryptToResult);
                                    WritableMap writableMapCreateMap = Arguments.createMap();
                                    writableMapCreateMap.putString("service", str4);
                                    writableMapCreateMap.putString("storage", cipherStorage.getCipherStorageName());
                                    promise2.resolve(writableMapCreateMap);
                                } catch (CryptoFailedException e10) {
                                    e = e10;
                                    aVar = aVar2;
                                    Log.e(KeychainModule.KEYCHAIN_MODULE, e.getMessage(), e);
                                    promise2.reject("E_CRYPTO_FAILED", e);
                                    aVar2 = aVar;
                                } catch (EmptyParameterException e11) {
                                    e = e11;
                                    aVar = aVar2;
                                    Log.e(KeychainModule.KEYCHAIN_MODULE, e.getMessage(), e);
                                    promise2.reject("E_EMPTY_PARAMETERS", e);
                                    aVar2 = aVar;
                                } catch (Throwable th) {
                                    th = th;
                                    aVar = aVar2;
                                    Log.e(KeychainModule.KEYCHAIN_MODULE, th.getMessage(), th);
                                    promise2.reject("E_UNKNOWN_ERROR", th);
                                    aVar2 = aVar;
                                }
                            } catch (CryptoFailedException e12) {
                                e = e12;
                                Log.e(KeychainModule.KEYCHAIN_MODULE, e.getMessage(), e);
                                promise2.reject("E_CRYPTO_FAILED", e);
                                aVar2 = aVar;
                                H h10 = H.f36859a;
                                aVar2.c(null);
                                return H.f36859a;
                            } catch (EmptyParameterException e13) {
                                e = e13;
                                Log.e(KeychainModule.KEYCHAIN_MODULE, e.getMessage(), e);
                                promise2.reject("E_EMPTY_PARAMETERS", e);
                                aVar2 = aVar;
                                H h11 = H.f36859a;
                                aVar2.c(null);
                                return H.f36859a;
                            } catch (Throwable th2) {
                                th = th2;
                                Log.e(KeychainModule.KEYCHAIN_MODULE, th.getMessage(), th);
                                promise2.reject("E_UNKNOWN_ERROR", th);
                                aVar2 = aVar;
                                H h12 = H.f36859a;
                                aVar2.c(null);
                                return H.f36859a;
                            }
                            H h13 = H.f36859a;
                            aVar2.c(null);
                            return H.f36859a;
                        } catch (Throwable th3) {
                            th = th3;
                            aVar = aVar2;
                            aVar.c(null);
                            throw th;
                        }
                    }
                    Promise promise3 = (Promise) this.L$6;
                    str = (String) this.L$5;
                    KeychainModule keychainModule5 = (KeychainModule) this.L$4;
                    readableMap = (ReadableMap) this.L$3;
                    String str7 = (String) this.L$2;
                    String str8 = (String) this.L$1;
                    a aVar4 = (a) this.L$0;
                    s.b(obj);
                    promise = promise3;
                    keychainModule = keychainModule5;
                    str2 = str7;
                    str3 = str8;
                    aVar2 = aVar4;
                    Companion companion = KeychainModule.Companion;
                    companion.throwIfEmptyLoginPassword(str3, str2);
                    SecurityLevel securityLevelOrDefault = companion.getSecurityLevelOrDefault(readableMap);
                    CipherStorage selectedStorage = keychainModule.getSelectedStorage(readableMap);
                    companion.throwIfInsufficientLevel(selectedStorage, securityLevelOrDefault);
                    String accessControlOrDefault = companion.getAccessControlOrDefault(readableMap);
                    BiometricPrompt.d promptInfo = companion.getPromptInfo(readableMap, companion.getUsePasscode(accessControlOrDefault) && keychainModule.isPasscodeAvailable(), companion.getUseBiometry(accessControlOrDefault) && (keychainModule.isFingerprintAuthAvailable() || keychainModule.isFaceAuthAvailable() || keychainModule.isIrisAuthAvailable()));
                    this.L$0 = aVar2;
                    this.L$1 = keychainModule;
                    this.L$2 = str;
                    this.L$3 = promise;
                    this.L$4 = selectedStorage;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.label = 2;
                    String str9 = str;
                    objEncryptToResult = keychainModule.encryptToResult(str9, selectedStorage, str3, str2, securityLevelOrDefault, promptInfo, this);
                    if (objEncryptToResult != objE) {
                        keychainModule2 = keychainModule;
                        cipherStorage = selectedStorage;
                        str4 = str9;
                        promise2 = promise;
                        keychainModule2.prefsStorage.storeEncryptedEntry(str4, (CipherStorage.EncryptionResult) objEncryptToResult);
                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                        writableMapCreateMap2.putString("service", str4);
                        writableMapCreateMap2.putString("storage", cipherStorage.getCipherStorageName());
                        promise2.resolve(writableMapCreateMap2);
                        H h14 = H.f36859a;
                        aVar2.c(null);
                        return H.f36859a;
                    }
                    return objE;
                } catch (CryptoFailedException e14) {
                    e = e14;
                    aVar = aVar2;
                    promise2 = promise;
                    Log.e(KeychainModule.KEYCHAIN_MODULE, e.getMessage(), e);
                    promise2.reject("E_CRYPTO_FAILED", e);
                    aVar2 = aVar;
                    H h15 = H.f36859a;
                    aVar2.c(null);
                    return H.f36859a;
                } catch (EmptyParameterException e15) {
                    e = e15;
                    aVar = aVar2;
                    promise2 = promise;
                    Log.e(KeychainModule.KEYCHAIN_MODULE, e.getMessage(), e);
                    promise2.reject("E_EMPTY_PARAMETERS", e);
                    aVar2 = aVar;
                    H h16 = H.f36859a;
                    aVar2.c(null);
                    return H.f36859a;
                } catch (Throwable th4) {
                    th = th4;
                    aVar = aVar2;
                    promise2 = promise;
                    Log.e(KeychainModule.KEYCHAIN_MODULE, th.getMessage(), th);
                    promise2.reject("E_UNKNOWN_ERROR", th);
                    aVar2 = aVar;
                    H h17 = H.f36859a;
                    aVar2.c(null);
                    return H.f36859a;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeychainModule(ReactApplicationContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        this.cipherStorageMap = new HashMap();
        J jA = K.a(Y.a().i0(R0.b(null, 1, null)));
        this.coroutineScope = jA;
        this.mutex = c.b(false, 1, null);
        this.prefsStorage = new DataStorePrefsStorage(reactContext, jA);
        addCipherStorageToMap(new CipherStorageKeystoreAesCbc(reactContext));
        addCipherStorageToMap(new CipherStorageKeystoreAesGcm(reactContext, false));
        addCipherStorageToMap(new CipherStorageKeystoreAesGcm(reactContext, true));
        addCipherStorageToMap(new CipherStorageKeystoreRsaEcb(reactContext));
    }

    private final void addCipherStorageToMap(CipherStorage cipherStorage) {
        this.cipherStorageMap.put(cipherStorage.getCipherStorageName(), cipherStorage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        if (r12 == r0) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object decryptCredentials(java.lang.String r8, com.oblador.keychain.cipherStorage.CipherStorage r9, com.oblador.keychain.PrefsStorageBase.ResultSet r10, androidx.biometric.BiometricPrompt.d r11, Ab.d r12) throws com.oblador.keychain.exceptions.CryptoFailedException, com.oblador.keychain.exceptions.KeyStoreAccessException {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.oblador.keychain.KeychainModule.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r12
            com.oblador.keychain.KeychainModule$decryptCredentials$1 r0 = (com.oblador.keychain.KeychainModule.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.oblador.keychain.KeychainModule$decryptCredentials$1 r0 = new com.oblador.keychain.KeychainModule$decryptCredentials$1
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            java.lang.Object r0 = Bb.b.e()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            p293vb.s.b(r12)
            goto L6d
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            p293vb.s.b(r12)
            return r12
        L3a:
            p293vb.s.b(r12)
            java.lang.String r12 = r10.cipherStorageName
            java.lang.String r1 = r9.getCipherStorageName()
            boolean r1 = kotlin.jvm.internal.q.b(r12, r1)
            if (r1 == 0) goto L58
            r6.label = r3
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            java.lang.Object r8 = r1.decryptToResult(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L57
            goto L6c
        L57:
            return r8
        L58:
            r1 = r2
            r2 = r8
            r8 = r1
            r1 = r7
            r4 = r10
            r5 = r11
            com.oblador.keychain.cipherStorage.CipherStorage r3 = r7.getCipherStorageByName(r12)
            if (r3 == 0) goto L70
            r6.label = r8
            java.lang.Object r12 = r1.decryptToResult(r2, r3, r4, r5, r6)
            if (r12 != r0) goto L6d
        L6c:
            return r0
        L6d:
            com.oblador.keychain.cipherStorage.CipherStorage$DecryptionResult r12 = (com.oblador.keychain.cipherStorage.CipherStorage.DecryptionResult) r12
            return r12
        L70:
            com.oblador.keychain.exceptions.KeyStoreAccessException r8 = new com.oblador.keychain.exceptions.KeyStoreAccessException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Wrong cipher storage name '"
            r9.append(r10)
            r9.append(r12)
            java.lang.String r10 = "' or cipher not available"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oblador.keychain.KeychainModule.decryptCredentials(java.lang.String, com.oblador.keychain.cipherStorage.CipherStorage, com.oblador.keychain.PrefsStorageBase$ResultSet, androidx.biometric.BiometricPrompt$d, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object decryptToResult(String str, CipherStorage cipherStorage, PrefsStorageBase.ResultSet resultSet, BiometricPrompt.d dVar, Ab.d dVar2) throws CryptoFailedException {
        ResultHandler interactiveHandler = getInteractiveHandler(cipherStorage, dVar);
        byte[] username = resultSet.getUsername();
        q.d(username);
        byte[] password = resultSet.getPassword();
        q.d(password);
        cipherStorage.decrypt(interactiveHandler, str, username, password, SecurityLevel.ANY);
        CryptoFailedException.Companion.reThrowOnError(interactiveHandler.getError());
        if (interactiveHandler.getDecryptionResult() == null) {
            throw new CryptoFailedException("No decryption results and no error. Something deeply wrong!");
        }
        CipherStorage.DecryptionResult decryptionResult = interactiveHandler.getDecryptionResult();
        q.d(decryptionResult);
        return decryptionResult;
    }

    private final Collection<String> doGetAllGenericPasswordServices() {
        Set<String> usedCipherNames = this.prefsStorage.getUsedCipherNames();
        ArrayList<CipherStorage> arrayList = new ArrayList(usedCipherNames.size());
        for (String str : usedCipherNames) {
            q.d(str);
            arrayList.add(getCipherStorageByName(str));
        }
        HashSet hashSet = new HashSet();
        for (CipherStorage cipherStorage : arrayList) {
            q.d(cipherStorage);
            Iterator<String> it = cipherStorage.getAllKeys().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next());
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object encryptToResult(String str, CipherStorage cipherStorage, String str2, String str3, SecurityLevel securityLevel, BiometricPrompt.d dVar, Ab.d dVar2) throws CryptoFailedException {
        ResultHandler interactiveHandler = getInteractiveHandler(cipherStorage, dVar);
        cipherStorage.encrypt(interactiveHandler, str, str2, str3, securityLevel);
        CryptoFailedException.Companion.reThrowOnError(interactiveHandler.getError());
        if (interactiveHandler.getEncryptionResult() == null) {
            throw new CryptoFailedException("No decryption results and no error. Something deeply wrong!");
        }
        CipherStorage.EncryptionResult encryptionResult = interactiveHandler.getEncryptionResult();
        q.d(encryptionResult);
        return encryptionResult;
    }

    private final void getGenericPassword(String str, ReadableMap readableMap, Promise promise) {
        AbstractC0932i.d(this.coroutineScope, null, null, new C17981(str, promise, readableMap, null), 3, null);
    }

    private final ResultHandler getInteractiveHandler(CipherStorage cipherStorage, BiometricPrompt.d dVar) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        ResultHandlerProvider resultHandlerProvider = ResultHandlerProvider.INSTANCE;
        q.d(reactApplicationContext);
        return resultHandlerProvider.getHandler(reactApplicationContext, cipherStorage, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CipherStorage getSelectedStorage(ReadableMap readableMap) {
        Companion companion = Companion;
        String accessControlOrDefault = companion.getAccessControlOrDefault(readableMap);
        boolean useBiometry = companion.getUseBiometry(accessControlOrDefault);
        boolean usePasscode = companion.getUsePasscode(accessControlOrDefault);
        String specificStorageOrDefault = companion.getSpecificStorageOrDefault(readableMap);
        CipherStorage cipherStorageByName = specificStorageOrDefault != null ? getCipherStorageByName(specificStorageOrDefault) : null;
        return cipherStorageByName == null ? getCipherStorageForCurrentAPILevel(useBiometry, usePasscode) : cipherStorageByName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object migrateCipherStorage(String str, CipherStorage cipherStorage, CipherStorage cipherStorage2, CipherStorage.DecryptionResult decryptionResult, BiometricPrompt.d dVar, Ab.d dVar2) throws CryptoFailedException {
        C17991 c17991;
        KeychainModule keychainModule;
        String str2;
        if (dVar2 instanceof C17991) {
            c17991 = (C17991) dVar2;
            int i10 = c17991.label;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c17991.label = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c17991 = new C17991(dVar2);
            }
        } else {
            c17991 = new C17991(dVar2);
        }
        C17991 c17992 = c17991;
        Object objEncryptToResult = c17992.result;
        Object objE = b.e();
        int i11 = c17992.label;
        if (i11 == 0) {
            s.b(objEncryptToResult);
            String username = decryptionResult.getUsername();
            if (username == null) {
                throw new IllegalArgumentException("Username cannot be null");
            }
            String password = decryptionResult.getPassword();
            if (password == null) {
                throw new IllegalArgumentException("Password cannot be null");
            }
            SecurityLevel securityLevel = decryptionResult.getSecurityLevel();
            c17992.L$0 = this;
            c17992.L$1 = str;
            c17992.L$2 = cipherStorage2;
            c17992.label = 1;
            objEncryptToResult = encryptToResult(str, cipherStorage, username, password, securityLevel, dVar, c17992);
            if (objEncryptToResult == objE) {
                return objE;
            }
            keychainModule = this;
            str2 = str;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cipherStorage2 = (CipherStorage) c17992.L$2;
            str2 = (String) c17992.L$1;
            keychainModule = (KeychainModule) c17992.L$0;
            s.b(objEncryptToResult);
        }
        keychainModule.prefsStorage.storeEncryptedEntry(str2, (CipherStorage.EncryptionResult) objEncryptToResult);
        cipherStorage2.removeKey(str2);
        return H.f36859a;
    }

    private final void resetGenericPassword(String str, Promise promise) {
        CipherStorage cipherStorageByName;
        try {
            PrefsStorageBase.ResultSet encryptedEntry = this.prefsStorage.getEncryptedEntry(str);
            if (encryptedEntry != null && (cipherStorageByName = getCipherStorageByName(encryptedEntry.cipherStorageName)) != null) {
                cipherStorageByName.removeKey(str);
            }
            this.prefsStorage.removeEntry(str);
            promise.resolve(Boolean.TRUE);
        } catch (KeyStoreAccessException e10) {
            String message = e10.getMessage();
            q.d(message);
            Log.e(KEYCHAIN_MODULE, message);
            promise.reject("E_KEYSTORE_ACCESS_ERROR", e10);
        } catch (Throwable th) {
            Log.e(KEYCHAIN_MODULE, th.getMessage(), th);
            promise.reject("E_UNKNOWN_ERROR", th);
        }
    }

    private final void setGenericPassword(String str, String str2, String str3, ReadableMap readableMap, Promise promise) {
        AbstractC0932i.d(this.coroutineScope, null, null, new C18001(str2, str3, readableMap, str, promise, null), 3, null);
    }

    @ReactMethod
    public final void getAllGenericPasswordServices(ReadableMap readableMap, Promise promise) {
        q.g(promise, "promise");
        try {
            promise.resolve(Arguments.makeNativeArray(doGetAllGenericPasswordServices().toArray(new String[0])));
        } catch (KeyStoreAccessException e10) {
            promise.reject("E_KEYSTORE_ACCESS_ERROR", e10);
        }
    }

    public final CipherStorage getCipherStorageByName(@KnownCiphers String knownName) {
        q.g(knownName, "knownName");
        return this.cipherStorageMap.get(knownName);
    }

    public final CipherStorage getCipherStorageForCurrentAPILevel(boolean z10, boolean z11) throws CryptoFailedException {
        int i10 = Build.VERSION.SDK_INT;
        boolean z12 = false;
        boolean z13 = z10 && (isFingerprintAuthAvailable() || isFaceAuthAvailable() || isIrisAuthAvailable());
        if (z11 && isPasscodeAvailable()) {
            z12 = true;
        }
        CipherStorage cipherStorage = null;
        for (CipherStorage cipherStorage2 : this.cipherStorageMap.values()) {
            Log.d(KEYCHAIN_MODULE, "Probe cipher storage: " + cipherStorage2.getCipherStorageName());
            int minSupportedApiLevel = cipherStorage2.getMinSupportedApiLevel();
            int capabilityLevel = cipherStorage2.getCapabilityLevel();
            if (minSupportedApiLevel <= i10 && (cipherStorage == null || capabilityLevel >= cipherStorage.getCapabilityLevel())) {
                if (!cipherStorage2.isAuthSupported() || z13 || z12) {
                    cipherStorage = cipherStorage2;
                }
            }
        }
        if (cipherStorage == null) {
            throw new CryptoFailedException("Unsupported Android SDK " + Build.VERSION.SDK_INT);
        }
        Log.d(KEYCHAIN_MODULE, "Selected storage: " + cipherStorage.getCipherStorageName());
        return cipherStorage;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put(SecurityLevel.ANY.jsName(), "ANY");
        map.put(SecurityLevel.SECURE_SOFTWARE.jsName(), "SECURE_SOFTWARE");
        map.put(SecurityLevel.SECURE_HARDWARE.jsName(), "SECURE_HARDWARE");
        return map;
    }

    @ReactMethod
    public final void getGenericPasswordForOptions(ReadableMap readableMap, Promise promise) {
        q.g(promise, "promise");
        getGenericPassword(Companion.getServiceOrDefault(readableMap), readableMap, promise);
    }

    @ReactMethod
    public final void getInternetCredentialsForServer(String server, ReadableMap readableMap, Promise promise) {
        q.g(server, "server");
        q.g(promise, "promise");
        getGenericPassword(server, readableMap, promise);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return KEYCHAIN_MODULE;
    }

    @ReactMethod
    public final void getSecurityLevel(ReadableMap readableMap, Promise promise) {
        q.g(promise, "promise");
        Companion companion = Companion;
        String accessControlOrDefault = companion.getAccessControlOrDefault(readableMap);
        promise.resolve(getSecurityLevel(companion.getUseBiometry(accessControlOrDefault), companion.getUsePasscode(accessControlOrDefault)).name());
    }

    @ReactMethod
    public final void getSupportedBiometryType(Promise promise) {
        q.g(promise, "promise");
        try {
            DeviceAvailability deviceAvailability = DeviceAvailability.INSTANCE;
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            q.f(reactApplicationContext, "getReactApplicationContext(...)");
            boolean zIsStrongBiometricAuthAvailable = deviceAvailability.isStrongBiometricAuthAvailable(reactApplicationContext);
            String str = null;
            if (zIsStrongBiometricAuthAvailable) {
                if (isFingerprintAuthAvailable()) {
                    str = FINGERPRINT_SUPPORTED_NAME;
                } else if (isFaceAuthAvailable()) {
                    str = FACE_SUPPORTED_NAME;
                } else if (isIrisAuthAvailable()) {
                    str = IRIS_SUPPORTED_NAME;
                }
            }
            promise.resolve(str);
        } catch (Exception e10) {
            Log.e(KEYCHAIN_MODULE, e10.getMessage(), e10);
            promise.reject("E_SUPPORTED_BIOMETRY_ERROR", e10);
        } catch (Throwable th) {
            Log.e(KEYCHAIN_MODULE, th.getMessage(), th);
            promise.reject("E_UNKNOWN_ERROR", th);
        }
    }

    @ReactMethod
    public final void hasGenericPasswordForOptions(ReadableMap readableMap, Promise promise) {
        q.g(promise, "promise");
        String serviceOrDefault = Companion.getServiceOrDefault(readableMap);
        if (this.prefsStorage.getEncryptedEntry(serviceOrDefault) != null) {
            promise.resolve(Boolean.TRUE);
            return;
        }
        Log.e(KEYCHAIN_MODULE, "No entry found for service: " + serviceOrDefault);
        promise.resolve(Boolean.FALSE);
    }

    @ReactMethod
    public final void hasInternetCredentialsForOptions(ReadableMap options, Promise promise) {
        q.g(options, "options");
        q.g(promise, "promise");
        String aliasOrDefault = Companion.getAliasOrDefault(options.getString("server"));
        if (this.prefsStorage.getEncryptedEntry(aliasOrDefault) != null) {
            promise.resolve(Boolean.TRUE);
            return;
        }
        Log.e(KEYCHAIN_MODULE, "No entry found for service: " + aliasOrDefault);
        promise.resolve(Boolean.FALSE);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        if (K.h(this.coroutineScope)) {
            K.e(this.coroutineScope, "RNKeychainManager has been destroyed.", null, 2, null);
        }
        CipherCache.INSTANCE.clearCache();
    }

    public final boolean isFaceAuthAvailable() {
        DeviceAvailability deviceAvailability = DeviceAvailability.INSTANCE;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        q.f(reactApplicationContext, "getReactApplicationContext(...)");
        if (!deviceAvailability.isStrongBiometricAuthAvailable(reactApplicationContext)) {
            return false;
        }
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
        q.f(reactApplicationContext2, "getReactApplicationContext(...)");
        return deviceAvailability.isFaceAuthAvailable(reactApplicationContext2);
    }

    public final boolean isFingerprintAuthAvailable() {
        DeviceAvailability deviceAvailability = DeviceAvailability.INSTANCE;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        q.f(reactApplicationContext, "getReactApplicationContext(...)");
        if (!deviceAvailability.isStrongBiometricAuthAvailable(reactApplicationContext)) {
            return false;
        }
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
        q.f(reactApplicationContext2, "getReactApplicationContext(...)");
        return deviceAvailability.isFingerprintAuthAvailable(reactApplicationContext2);
    }

    public final boolean isIrisAuthAvailable() {
        DeviceAvailability deviceAvailability = DeviceAvailability.INSTANCE;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        q.f(reactApplicationContext, "getReactApplicationContext(...)");
        if (!deviceAvailability.isStrongBiometricAuthAvailable(reactApplicationContext)) {
            return false;
        }
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
        q.f(reactApplicationContext2, "getReactApplicationContext(...)");
        return deviceAvailability.isIrisAuthAvailable(reactApplicationContext2);
    }

    @ReactMethod
    public final void isPasscodeAuthAvailable(Promise promise) {
        q.g(promise, "promise");
        try {
            DeviceAvailability deviceAvailability = DeviceAvailability.INSTANCE;
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            q.f(reactApplicationContext, "getReactApplicationContext(...)");
            promise.resolve(Boolean.valueOf(deviceAvailability.isDevicePasscodeAvailable(reactApplicationContext)));
        } catch (Throwable th) {
            Log.e(KEYCHAIN_MODULE, th.getMessage(), th);
            promise.reject("E_UNKNOWN_ERROR", th);
        }
    }

    public final boolean isPasscodeAvailable() {
        DeviceAvailability deviceAvailability = DeviceAvailability.INSTANCE;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        q.f(reactApplicationContext, "getReactApplicationContext(...)");
        return deviceAvailability.isDevicePasscodeAvailable(reactApplicationContext);
    }

    public final boolean isSecureHardwareAvailable() {
        DeviceAvailability deviceAvailability = DeviceAvailability.INSTANCE;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        q.f(reactApplicationContext, "getReactApplicationContext(...)");
        return deviceAvailability.isStrongboxAvailable(reactApplicationContext);
    }

    @ReactMethod
    public final void resetGenericPasswordForOptions(ReadableMap readableMap, Promise promise) {
        q.g(promise, "promise");
        resetGenericPassword(Companion.getServiceOrDefault(readableMap), promise);
    }

    @ReactMethod
    public final void resetInternetCredentialsForOptions(ReadableMap options, Promise promise) {
        q.g(options, "options");
        q.g(promise, "promise");
        resetGenericPassword(Companion.getAliasOrDefault(options.getString("server")), promise);
    }

    @ReactMethod
    public final void setGenericPasswordForOptions(ReadableMap readableMap, String username, String password, Promise promise) {
        q.g(username, "username");
        q.g(password, "password");
        q.g(promise, "promise");
        setGenericPassword(Companion.getServiceOrDefault(readableMap), username, password, readableMap, promise);
    }

    @ReactMethod
    public final void setInternetCredentialsForServer(String server, String username, String password, ReadableMap readableMap, Promise promise) {
        q.g(server, "server");
        q.g(username, "username");
        q.g(password, "password");
        q.g(promise, "promise");
        setGenericPassword(server, username, password, readableMap, promise);
    }

    private final SecurityLevel getSecurityLevel(boolean z10, boolean z11) {
        try {
            SecurityLevel securityLevel = getCipherStorageForCurrentAPILevel(z10, z11).securityLevel();
            SecurityLevel securityLevel2 = SecurityLevel.SECURE_SOFTWARE;
            if (securityLevel.satisfiesSafetyThreshold(securityLevel2)) {
                return isSecureHardwareAvailable() ? SecurityLevel.SECURE_HARDWARE : securityLevel2;
            }
            return SecurityLevel.ANY;
        } catch (CryptoFailedException e10) {
            Log.w(KEYCHAIN_MODULE, "Security Level Exception: " + e10.getMessage(), e10);
            return SecurityLevel.ANY;
        }
    }
}
