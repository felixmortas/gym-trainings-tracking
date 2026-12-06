package com.google.android.gms.internal.auth;

import android.os.Binder;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC1591s {
    public static Object a(InterfaceC1594t interfaceC1594t) {
        try {
            return interfaceC1594t.a();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return interfaceC1594t.a();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }
}
