package com.facebook.react.views.view;

import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1127p0;
import androidx.core.view.m1;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class WindowUtilKt {
    public static final void setStatusBarTranslucency(Window window, boolean z10) {
        q.g(window, "<this>");
        if (z10) {
            window.getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.facebook.react.views.view.f
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return WindowUtilKt.setStatusBarTranslucency$lambda$0(view, windowInsets);
                }
            });
        } else {
            window.getDecorView().setOnApplyWindowInsetsListener(null);
        }
        AbstractC1099b0.k0(window.getDecorView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets setStatusBarTranslucency$lambda$0(View v10, WindowInsets insets) {
        q.g(v10, "v");
        q.g(insets, "insets");
        WindowInsets windowInsetsOnApplyWindowInsets = v10.onApplyWindowInsets(insets);
        return windowInsetsOnApplyWindowInsets.replaceSystemWindowInsets(windowInsetsOnApplyWindowInsets.getSystemWindowInsetLeft(), 0, windowInsetsOnApplyWindowInsets.getSystemWindowInsetRight(), windowInsetsOnApplyWindowInsets.getSystemWindowInsetBottom());
    }

    public static final void setStatusBarVisibility(Window window, boolean z10) {
        q.g(window, "<this>");
        if (z10) {
            statusBarHide(window);
        } else {
            statusBarShow(window);
        }
    }

    public static final void setSystemBarsTranslucency(Window window, boolean z10) {
        q.g(window, "<this>");
        AbstractC1127p0.b(window, !z10);
        if (z10) {
            int iArgb = 0;
            boolean z11 = (window.getContext().getResources().getConfiguration().uiMode & 48) == 32;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 29) {
                window.setStatusBarContrastEnforced(false);
                window.setNavigationBarContrastEnforced(true);
            }
            window.setStatusBarColor(0);
            if (i10 < 29) {
                iArgb = (i10 < 27 || z11) ? Color.argb(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, 27, 27, 27) : Color.argb(230, SetSpanOperation.SPAN_MAX_PRIORITY, SetSpanOperation.SPAN_MAX_PRIORITY, SetSpanOperation.SPAN_MAX_PRIORITY);
            }
            window.setNavigationBarColor(iArgb);
            new m1(window, window.getDecorView()).d(!z11);
            if (i10 >= 28) {
                window.getAttributes().layoutInDisplayCutoutMode = i10 >= 30 ? 3 : 1;
            }
        }
    }

    private static final void statusBarHide(Window window) {
        if (Build.VERSION.SDK_INT >= 30) {
            window.getAttributes().layoutInDisplayCutoutMode = 1;
            window.setDecorFitsSystemWindows(false);
        }
        window.addFlags(1024);
        window.clearFlags(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
    }

    private static final void statusBarShow(Window window) {
        if (Build.VERSION.SDK_INT >= 30) {
            window.getAttributes().layoutInDisplayCutoutMode = 0;
            window.setDecorFitsSystemWindows(true);
        }
        window.addFlags(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
        window.clearFlags(1024);
    }
}
