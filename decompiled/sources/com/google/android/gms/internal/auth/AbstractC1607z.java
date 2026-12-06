package com.google.android.gms.internal.auth;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1607z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile S f21360a = S.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f21361b = new Object();

    public static boolean a(Context context, Uri uri) {
        String authority = uri.getAuthority();
        boolean z10 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", String.valueOf(authority).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
            return false;
        }
        if (f21360a.b()) {
            return ((Boolean) f21360a.a()).booleanValue();
        }
        synchronized (f21361b) {
            try {
                if (f21360a.b()) {
                    return ((Boolean) f21360a.a()).booleanValue();
                }
                try {
                    if (!"com.google.android.gms".equals(context.getPackageName())) {
                        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                        if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                        }
                        f21360a = S.d(Boolean.valueOf(z10));
                        return ((Boolean) f21360a.a()).booleanValue();
                    }
                    if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                        z10 = true;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                f21360a = S.d(Boolean.valueOf(z10));
                return ((Boolean) f21360a.a()).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
