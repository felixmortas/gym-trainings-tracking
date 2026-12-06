package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.common.collect.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1755j extends O implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final K6.f f23177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final O f23178b;

    C1755j(K6.f fVar, O o10) {
        this.f23177a = (K6.f) K6.m.j(fVar);
        this.f23178b = (O) K6.m.j(o10);
    }

    @Override // com.google.common.collect.O, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f23178b.compare(this.f23177a.apply(obj), this.f23177a.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1755j) {
            C1755j c1755j = (C1755j) obj;
            if (this.f23177a.equals(c1755j.f23177a) && this.f23178b.equals(c1755j.f23178b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return K6.j.b(this.f23177a, this.f23178b);
    }

    public String toString() {
        return this.f23178b + ".onResultOf(" + this.f23177a + ")";
    }
}
