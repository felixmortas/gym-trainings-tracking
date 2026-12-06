package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.common.collect.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1760o extends O implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator f23204a;

    C1760o(Comparator comparator) {
        this.f23204a = (Comparator) K6.m.j(comparator);
    }

    @Override // com.google.common.collect.O, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f23204a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1760o) {
            return this.f23204a.equals(((C1760o) obj).f23204a);
        }
        return false;
    }

    public int hashCode() {
        return this.f23204a.hashCode();
    }

    public String toString() {
        return this.f23204a.toString();
    }
}
