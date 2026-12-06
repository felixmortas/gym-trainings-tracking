package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class X extends N {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Y f21657d;

    X(Y y10) {
        Objects.requireNonNull(y10);
        this.f21657d = y10;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        Y y10 = this.f21657d;
        A.a(i10, y10.f21663e, "index");
        int i11 = i10 + i10;
        Object obj = y10.f21662d[i11];
        Objects.requireNonNull(obj);
        Object obj2 = y10.f21662d[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21657d.f21663e;
    }
}
