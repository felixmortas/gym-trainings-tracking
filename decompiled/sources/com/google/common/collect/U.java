package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
final class U extends O implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final U f23117a = new U();
    private static final long serialVersionUID = 0;

    private U() {
    }

    private Object readResolve() {
        return f23117a;
    }

    @Override // com.google.common.collect.O
    public O g() {
        return O.d();
    }

    @Override // com.google.common.collect.O, java.util.Comparator
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        K6.m.j(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
