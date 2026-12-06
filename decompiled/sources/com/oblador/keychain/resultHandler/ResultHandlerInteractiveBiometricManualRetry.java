package com.oblador.keychain.resultHandler;

import android.os.Looper;
import android.util.Log;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.AbstractActivityC1191u;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.cipherStorage.CipherStorage;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ResultHandlerInteractiveBiometricManualRetry extends ResultHandlerInteractiveBiometric implements ResultHandler {
    private CipherStorage.DecryptionResult decryptionResult;
    private boolean didFailBiometric;
    private CipherStorage.EncryptionResult encryptionResult;
    private Throwable error;
    private BiometricPrompt presentedPrompt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultHandlerInteractiveBiometricManualRetry(ReactApplicationContext reactContext, CipherStorage storage, BiometricPrompt.d promptInfo) {
        super(reactContext, storage, promptInfo);
        q.g(reactContext, "reactContext");
        q.g(storage, "storage");
        q.g(promptInfo, "promptInfo");
    }

    private final void cancelPresentedAuthentication() {
        Log.d(getLOG_TAG(), "Cancelling authentication");
        BiometricPrompt biometricPrompt = this.presentedPrompt;
        if (biometricPrompt == null) {
            return;
        }
        try {
            if (biometricPrompt != null) {
                biometricPrompt.c();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        } finally {
            this.presentedPrompt = null;
        }
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandlerInteractiveBiometric, com.oblador.keychain.resultHandler.ResultHandler
    public CipherStorage.DecryptionResult getDecryptionResult() {
        return this.decryptionResult;
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandlerInteractiveBiometric, com.oblador.keychain.resultHandler.ResultHandler
    public CipherStorage.EncryptionResult getEncryptionResult() {
        return this.encryptionResult;
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandlerInteractiveBiometric, com.oblador.keychain.resultHandler.ResultHandler
    public Throwable getError() {
        return this.error;
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandlerInteractiveBiometric, androidx.biometric.BiometricPrompt.a
    public void onAuthenticationError(int i10, CharSequence errString) {
        q.g(errString, "errString");
        if (!this.didFailBiometric) {
            super.onAuthenticationError(i10, errString);
            return;
        }
        this.presentedPrompt = null;
        this.didFailBiometric = false;
        retryAuthentication();
    }

    @Override // androidx.biometric.BiometricPrompt.a
    public void onAuthenticationFailed() {
        Log.d(getLOG_TAG(), "Authentication failed: biometric not recognized.");
        if (this.presentedPrompt != null) {
            this.didFailBiometric = true;
            cancelPresentedAuthentication();
        }
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandlerInteractiveBiometric, androidx.biometric.BiometricPrompt.a
    public void onAuthenticationSucceeded(BiometricPrompt.b result) {
        q.g(result, "result");
        this.presentedPrompt = null;
        this.didFailBiometric = false;
        super.onAuthenticationSucceeded(result);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void retryAuthentication() {
        Log.d(getLOG_TAG(), "Retrying biometric authentication.");
        AbstractActivityC1191u currentActivity = getCurrentActivity();
        if (q.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            this.presentedPrompt = authenticateWithPrompt(currentActivity);
        } else {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
            currentActivity.runOnUiThread(new Runnable() { // from class: com.oblador.keychain.resultHandler.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23632a.retryAuthentication();
                }
            });
        }
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandlerInteractiveBiometric
    public void setDecryptionResult(CipherStorage.DecryptionResult decryptionResult) {
        this.decryptionResult = decryptionResult;
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandlerInteractiveBiometric
    public void setEncryptionResult(CipherStorage.EncryptionResult encryptionResult) {
        this.encryptionResult = encryptionResult;
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandlerInteractiveBiometric
    public void setError(Throwable th) {
        this.error = th;
    }

    @Override // com.oblador.keychain.resultHandler.ResultHandlerInteractiveBiometric
    public void startAuthentication() {
        AbstractActivityC1191u currentActivity = getCurrentActivity();
        if (q.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            this.presentedPrompt = authenticateWithPrompt(currentActivity);
        } else {
            currentActivity.runOnUiThread(new Runnable() { // from class: com.oblador.keychain.resultHandler.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23633a.startAuthentication();
                }
            });
            waitResult();
        }
    }
}
