package com.google.android.gms.internal.auth;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class F extends M {
    F(I i10, String str, Boolean bool, boolean z10) {
        super(i10, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.M
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        if (AbstractC1571l.f21297c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (AbstractC1571l.f21298d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + super.c() + ": " + ((String) obj));
        return null;
    }
}
