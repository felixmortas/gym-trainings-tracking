package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1727y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f21830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21831b;

    C1727y1(Object obj, int i10) {
        this.f21830a = obj;
        this.f21831b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1727y1)) {
            return false;
        }
        C1727y1 c1727y1 = (C1727y1) obj;
        return this.f21830a == c1727y1.f21830a && this.f21831b == c1727y1.f21831b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f21830a) * 65535) + this.f21831b;
    }
}
