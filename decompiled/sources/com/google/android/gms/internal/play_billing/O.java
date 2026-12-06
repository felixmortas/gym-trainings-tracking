package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f21479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f21480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f21481c;

    O(Object obj, Object obj2, Object obj3) {
        this.f21479a = obj;
        this.f21480b = obj2;
        this.f21481c = obj3;
    }

    final IllegalArgumentException a() {
        Object obj = this.f21481c;
        Object obj2 = this.f21480b;
        Object obj3 = this.f21479a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + com.amazon.a.a.o.b.f.f17905b + String.valueOf(obj2) + " and " + String.valueOf(obj3) + com.amazon.a.a.o.b.f.f17905b + String.valueOf(obj));
    }
}
