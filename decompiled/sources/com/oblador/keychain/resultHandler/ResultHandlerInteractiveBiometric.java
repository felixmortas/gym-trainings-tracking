package com.oblador.keychain.resultHandler;

import Rb.C0867d;
import android.app.Activity;
import android.os.Looper;
import android.util.Log;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.AbstractActivityC1191u;
import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.DeviceAvailability;
import com.oblador.keychain.cipherStorage.CipherStorage;
import com.oblador.keychain.cipherStorage.CipherStorageBase;
import com.oblador.keychain.exceptions.CryptoFailedException;
import java.nio.charset.Charset;
import java.security.Key;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.o;

/* JADX INFO: loaded from: classes2.dex */
public class ResultHandlerInteractiveBiometric extends BiometricPrompt.a implements ResultHandler {
    private final String LOG_TAG;
    private final Condition condition;
    private CryptoContext context;
    private CipherStorage.DecryptionResult decryptionResult;
    private CipherStorage.EncryptionResult encryptionResult;
    private Throwable error;
    private final Executor executor;
    private final ReentrantLock lock;
    private BiometricPrompt.d promptInfo;
    private final ReactApplicationContext reactContext;
    private final CipherStorageBase storage;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CryptoOperation.values().length];
            try {
                iArr[CryptoOperation.ENCRYPT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CryptoOperation.DECRYPT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ResultHandlerInteractiveBiometric(ReactApplicationContext reactContext, CipherStorage storage, BiometricPrompt.d promptInfo) {
        q.g(reactContext, "reactContext");
        q.g(storage, "storage");
        q.g(promptInfo, "promptInfo");
        this.reactContext = reactContext;
        this.promptInfo = promptInfo;
        this.storage = (CipherStorageBase) storage;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        q.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.executor = executorServiceNewSingleThreadExecutor;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
        this.LOG_TAG = ResultHandlerInteractiveBiometric.class.getSimpleName();
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandler
    public void askAccessPermissions(CryptoContext context) {
        q.g(context, "context");
        this.context = context;
        if (DeviceAvailability.isPermissionsGranted(this.reactContext)) {
            startAuthentication();
            return;
        }
        CryptoFailedException cryptoFailedException = new CryptoFailedException("Could not start biometric Authentication. No permissions granted.");
        int i10 = WhenMappings.$EnumSwitchMapping$0[context.getOperation().ordinal()];
        if (i10 == 1) {
            onEncrypt(null, cryptoFailedException);
        } else {
            if (i10 != 2) {
                throw new o();
            }
            onDecrypt(null, cryptoFailedException);
        }
    }

    protected final BiometricPrompt authenticateWithPrompt(AbstractActivityC1191u activity) {
        q.g(activity, "activity");
        BiometricPrompt biometricPrompt = new BiometricPrompt(activity, this.executor, this);
        biometricPrompt.a(this.promptInfo);
        return biometricPrompt;
    }

    protected final CryptoContext getContext() {
        return this.context;
    }

    protected final AbstractActivityC1191u getCurrentActivity() {
        Activity currentActivity = this.reactContext.getCurrentActivity();
        AbstractActivityC1191u abstractActivityC1191u = currentActivity instanceof AbstractActivityC1191u ? (AbstractActivityC1191u) currentActivity : null;
        if (abstractActivityC1191u != null) {
            return abstractActivityC1191u;
        }
        throw new NullPointerException("Not assigned current activity");
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandler
    public CipherStorage.DecryptionResult getDecryptionResult() {
        return this.decryptionResult;
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandler
    public CipherStorage.EncryptionResult getEncryptionResult() {
        return this.encryptionResult;
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandler
    public Throwable getError() {
        return this.error;
    }

    protected final Executor getExecutor() {
        return this.executor;
    }

    protected final String getLOG_TAG() {
        return this.LOG_TAG;
    }

    protected final BiometricPrompt.d getPromptInfo() {
        return this.promptInfo;
    }

    protected final ReactApplicationContext getReactContext() {
        return this.reactContext;
    }

    protected final CipherStorageBase getStorage() {
        return this.storage;
    }

    @Override // androidx.biometric.BiometricPrompt.a
    public void onAuthenticationError(int i10, CharSequence errString) {
        q.g(errString, "errString");
        CryptoFailedException cryptoFailedException = new CryptoFailedException("code: " + i10 + ", msg: " + ((Object) errString));
        CryptoContext cryptoContext = this.context;
        CryptoOperation operation = cryptoContext != null ? cryptoContext.getOperation() : null;
        int i11 = operation == null ? -1 : WhenMappings.$EnumSwitchMapping$0[operation.ordinal()];
        if (i11 == -1) {
            Log.e(this.LOG_TAG, "No operation context available");
        } else if (i11 == 1) {
            onEncrypt(null, cryptoFailedException);
        } else {
            if (i11 != 2) {
                throw new o();
            }
            onDecrypt(null, cryptoFailedException);
        }
    }

    @Override // androidx.biometric.BiometricPrompt.a
    public void onAuthenticationSucceeded(BiometricPrompt.b result) {
        q.g(result, "result");
        try {
            CryptoContext cryptoContext = this.context;
            if (cryptoContext == null) {
                throw new NullPointerException("Crypto context is not assigned yet.");
            }
            CryptoOperation operation = cryptoContext != null ? cryptoContext.getOperation() : null;
            int i10 = operation == null ? -1 : WhenMappings.$EnumSwitchMapping$0[operation.ordinal()];
            if (i10 == -1) {
                Log.e(this.LOG_TAG, "No operation context available");
                return;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new o();
                }
                CipherStorageBase cipherStorageBase = this.storage;
                CryptoContext cryptoContext2 = this.context;
                q.d(cryptoContext2);
                Key key = cryptoContext2.getKey();
                CryptoContext cryptoContext3 = this.context;
                q.d(cryptoContext3);
                String strDecryptBytes = cipherStorageBase.decryptBytes(key, cryptoContext3.getUsername());
                CipherStorageBase cipherStorageBase2 = this.storage;
                CryptoContext cryptoContext4 = this.context;
                q.d(cryptoContext4);
                Key key2 = cryptoContext4.getKey();
                CryptoContext cryptoContext5 = this.context;
                q.d(cryptoContext5);
                onDecrypt(new CipherStorage.DecryptionResult(strDecryptBytes, cipherStorageBase2.decryptBytes(key2, cryptoContext5.getPassword()), null, 4, null), null);
                return;
            }
            CipherStorageBase cipherStorageBase3 = this.storage;
            CryptoContext cryptoContext6 = this.context;
            q.d(cryptoContext6);
            Key key3 = cryptoContext6.getKey();
            CryptoContext cryptoContext7 = this.context;
            q.d(cryptoContext7);
            byte[] username = cryptoContext7.getUsername();
            Charset charset = C0867d.f6524b;
            byte[] bArrEncryptString = cipherStorageBase3.encryptString(key3, new String(username, charset));
            CipherStorageBase cipherStorageBase4 = this.storage;
            CryptoContext cryptoContext8 = this.context;
            q.d(cryptoContext8);
            Key key4 = cryptoContext8.getKey();
            CryptoContext cryptoContext9 = this.context;
            q.d(cryptoContext9);
            onEncrypt(new CipherStorage.EncryptionResult(bArrEncryptString, cipherStorageBase4.encryptString(key4, new String(cryptoContext9.getPassword(), charset)), this.storage), null);
        } catch (Throwable th) {
            CryptoContext cryptoContext10 = this.context;
            CryptoOperation operation2 = cryptoContext10 != null ? cryptoContext10.getOperation() : null;
            int i11 = operation2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[operation2.ordinal()];
            if (i11 == -1) {
                Log.e(this.LOG_TAG, "No operation context available");
            } else if (i11 == 1) {
                onEncrypt(null, th);
            } else {
                if (i11 != 2) {
                    throw new o();
                }
                onDecrypt(null, th);
            }
        }
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandler
    public void onDecrypt(CipherStorage.DecryptionResult decryptionResult, Throwable th) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            setDecryptionResult(decryptionResult);
            setError(th);
            this.condition.signalAll();
            H h10 = H.f36859a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandler
    public void onEncrypt(CipherStorage.EncryptionResult encryptionResult, Throwable th) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            setEncryptionResult(encryptionResult);
            setError(th);
            this.condition.signalAll();
            H h10 = H.f36859a;
        } finally {
            reentrantLock.unlock();
        }
    }

    protected final void setContext(CryptoContext cryptoContext) {
        this.context = cryptoContext;
    }

    public void setDecryptionResult(CipherStorage.DecryptionResult decryptionResult) {
        this.decryptionResult = decryptionResult;
    }

    public void setEncryptionResult(CipherStorage.EncryptionResult encryptionResult) {
        this.encryptionResult = encryptionResult;
    }

    public void setError(Throwable th) {
        this.error = th;
    }

    protected final void setPromptInfo(BiometricPrompt.d dVar) {
        q.g(dVar, "<set-?>");
        this.promptInfo = dVar;
    }

    public void startAuthentication() {
        AbstractActivityC1191u currentActivity = getCurrentActivity();
        if (q.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            authenticateWithPrompt(currentActivity);
        } else {
            currentActivity.runOnUiThread(new Runnable() { // from class: com.oblador.keychain.resultHandler.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23631a.startAuthentication();
                }
            });
            waitResult();
        }
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandler
    public void waitResult() {
        if (q.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new AssertionException("method should not be executed from MAIN thread");
        }
        Log.i(this.LOG_TAG, "blocking thread. waiting for done UI operation.");
        try {
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                this.condition.await();
                H h10 = H.f36859a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (InterruptedException unused) {
        }
        Log.i(this.LOG_TAG, "unblocking thread.");
    }
}
