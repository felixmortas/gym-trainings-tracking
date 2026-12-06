package com.google.android.gms.internal.auth;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class X implements Serializable, U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f21180a;

    X(Object obj) {
        this.f21180a = obj;
    }

    @Override // com.google.android.gms.internal.auth.U
    public final Object a() {
        return this.f21180a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof X)) {
            return false;
        }
        Object obj2 = this.f21180a;
        Object obj3 = ((X) obj).f21180a;
        return obj2 == obj3 || obj2.equals(obj3);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21180a});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f21180a + ")";
    }
}
