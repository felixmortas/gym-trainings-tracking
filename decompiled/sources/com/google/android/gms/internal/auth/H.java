package com.google.android.gms.internal.auth;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class H extends M {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ J1 f21112m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    H(I i10, String str, Object obj, boolean z10, J1 j10, byte[] bArr) {
        super(i10, "getTokenRefactor__blocked_packages", obj, true, null);
        this.f21112m = j10;
    }

    @Override // com.google.android.gms.internal.auth.M
    final Object a(Object obj) {
        try {
            return G1.m(Base64.decode((String) obj, 3));
        } catch (IOException | IllegalArgumentException unused) {
            Log.e("PhenotypeFlag", "Invalid byte[] value for " + super.c() + ": " + ((String) obj));
            return null;
        }
    }
}
