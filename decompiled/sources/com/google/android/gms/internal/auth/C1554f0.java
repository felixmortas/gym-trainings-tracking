package com.google.android.gms.internal.auth;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1554f0 extends AbstractC1560h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21214a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC1584p0 f21216c;

    C1554f0(AbstractC1584p0 abstractC1584p0) {
        this.f21216c = abstractC1584p0;
        this.f21215b = abstractC1584p0.e();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1566j0
    public final byte a() {
        int i10 = this.f21214a;
        if (i10 >= this.f21215b) {
            throw new NoSuchElementException();
        }
        this.f21214a = i10 + 1;
        return this.f21216c.c(i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21214a < this.f21215b;
    }
}
