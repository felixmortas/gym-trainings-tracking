package com.oblador.keychain;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import androidx.biometric.e;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class DeviceAvailability {
    public static final DeviceAvailability INSTANCE = new DeviceAvailability();

    private DeviceAvailability() {
    }

    public static final boolean isPermissionsGranted(Context context) {
        q.g(context, "context");
        Object systemService = context.getSystemService("keyguard");
        q.e(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        if (!((KeyguardManager) systemService).isKeyguardSecure()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return context.checkSelfPermission("android.permission.USE_BIOMETRIC") == 0;
        }
        return context.checkSelfPermission("android.permission.USE_FINGERPRINT") == 0;
    }

    public final boolean isDevicePasscodeAvailable(Context context) {
        q.g(context, "context");
        return Build.VERSION.SDK_INT >= 30 && e.g(context).a(32768) == 0;
    }

    public final boolean isFaceAuthAvailable(Context context) {
        q.g(context, "context");
        return context.getPackageManager().hasSystemFeature("android.hardware.biometrics.face");
    }

    public final boolean isFingerprintAuthAvailable(Context context) {
        q.g(context, "context");
        return context.getPackageManager().hasSystemFeature("android.hardware.fingerprint");
    }

    public final boolean isIrisAuthAvailable(Context context) {
        q.g(context, "context");
        return context.getPackageManager().hasSystemFeature("android.hardware.biometrics.iris");
    }

    public final boolean isStrongBiometricAuthAvailable(Context context) {
        q.g(context, "context");
        return e.g(context).a(15) == 0;
    }

    public final boolean isStrongboxAvailable(Context context) {
        q.g(context, "context");
        if (Build.VERSION.SDK_INT >= 28) {
            return context.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore");
        }
        return false;
    }
}
