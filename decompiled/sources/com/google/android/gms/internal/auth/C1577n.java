package com.google.android.gms.internal.auth;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1577n extends K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f21315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U f21316b;

    C1577n(Context context, U u10) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.f21315a = context;
        this.f21316b = u10;
    }

    @Override // com.google.android.gms.internal.auth.K
    final Context a() {
        return this.f21315a;
    }

    @Override // com.google.android.gms.internal.auth.K
    final U b() {
        return this.f21316b;
    }

    public final boolean equals(Object obj) {
        U u10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof K) {
            K k10 = (K) obj;
            if (this.f21315a.equals(k10.a()) && ((u10 = this.f21316b) != null ? u10.equals(k10.b()) : k10.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f21315a.hashCode() ^ 1000003) * 1000003;
        U u10 = this.f21316b;
        return iHashCode ^ (u10 == null ? 0 : u10.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.f21315a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.f21316b) + "}";
    }
}
