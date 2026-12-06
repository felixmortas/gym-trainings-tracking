package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class Y extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient Q f21661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f21662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f21663e;

    Y(Q q10, Object[] objArr, int i10, int i11) {
        this.f21661c = q10;
        this.f21662d = objArr;
        this.f21663e = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final int b(Object[] objArr, int i10) {
        return f().b(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.K, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f21661c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.S
    final N i() {
        return new X(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f21663e;
    }
}
