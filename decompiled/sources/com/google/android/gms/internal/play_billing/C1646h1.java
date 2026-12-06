package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1646h1 extends AbstractC1651i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC1681o1 f21709c;

    C1646h1(AbstractC1681o1 abstractC1681o1) {
        Objects.requireNonNull(abstractC1681o1);
        this.f21709c = abstractC1681o1;
        this.f21707a = 0;
        this.f21708b = abstractC1681o1.e();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1661k1
    public final byte a() {
        int i10 = this.f21707a;
        if (i10 >= this.f21708b) {
            throw new NoSuchElementException();
        }
        this.f21707a = i10 + 1;
        return this.f21709c.c(i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21707a < this.f21708b;
    }
}
