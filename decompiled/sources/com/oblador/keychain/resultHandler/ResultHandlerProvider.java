package com.oblador.keychain.resultHandler;

import Rb.m;
import android.os.Build;
import androidx.biometric.BiometricPrompt;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.cipherStorage.CipherStorage;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes2.dex */
public final class ResultHandlerProvider {
    private static final String ONE_PLUS_BRAND = "oneplus";
    public static final ResultHandlerProvider INSTANCE = new ResultHandlerProvider();
    private static final String[] ONE_PLUS_MODELS_WITHOUT_BIOMETRIC_BUG = {"A0001", "ONE A2001", "ONE A2003", "ONE A2005", "ONE E1001", "ONE E1003", "ONE E1005", "ONEPLUS A3000", "ONEPLUS SM-A3000", "ONEPLUS A3003", "ONEPLUS A3010", "ONEPLUS A5000", "ONEPLUS A5010", "ONEPLUS A6000", "ONEPLUS A6003"};

    private ResultHandlerProvider() {
    }

    private final boolean hasOnePlusBiometricBug() {
        return m.x(Build.BRAND, ONE_PLUS_BRAND, true) && !AbstractC2392i.x(ONE_PLUS_MODELS_WITHOUT_BIOMETRIC_BUG, Build.MODEL);
    }

    public final ResultHandler getHandler(ReactApplicationContext reactContext, CipherStorage storage, BiometricPrompt.d promptInfo) {
        q.g(reactContext, "reactContext");
        q.g(storage, "storage");
        q.g(promptInfo, "promptInfo");
        if (storage.isAuthSupported()) {
            return hasOnePlusBiometricBug() ? new ResultHandlerInteractiveBiometricManualRetry(reactContext, storage, promptInfo) : new ResultHandlerInteractiveBiometric(reactContext, storage, promptInfo);
        }
        return new ResultHandlerNonInteractive();
    }
}
