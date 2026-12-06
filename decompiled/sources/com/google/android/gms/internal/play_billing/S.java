package com.google.android.gms.internal.play_billing;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class S extends K implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient N f21636b;

    S() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    public N f() {
        N n10 = this.f21636b;
        if (n10 != null) {
            return n10;
        }
        N nI = i();
        this.f21636b = nI;
        return nI;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AbstractC1620c0.a(this);
    }

    N i() {
        Object[] array = toArray();
        int i10 = N.f21471c;
        return N.l(array, array.length);
    }
}
