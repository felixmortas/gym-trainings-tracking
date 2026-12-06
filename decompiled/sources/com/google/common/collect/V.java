package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
final class V extends O implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final O f23118a;

    V(O o10) {
        this.f23118a = (O) K6.m.j(o10);
    }

    @Override // com.google.common.collect.O, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f23118a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof V) {
            return this.f23118a.equals(((V) obj).f23118a);
        }
        return false;
    }

    @Override // com.google.common.collect.O
    public O g() {
        return this.f23118a;
    }

    public int hashCode() {
        return -this.f23118a.hashCode();
    }

    public String toString() {
        return this.f23118a + ".reverse()";
    }
}
