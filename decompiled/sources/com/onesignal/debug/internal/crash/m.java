package com.onesignal.debug.internal.crash;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f24210a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f24211b;

    static {
        f24211b = Build.VERSION.SDK_INT >= 26;
    }

    private m() {
    }

    public final boolean a() {
        return f24211b;
    }
}
