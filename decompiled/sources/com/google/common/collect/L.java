package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
final class L extends O implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final L f23092a = new L();
    private static final long serialVersionUID = 0;

    private L() {
    }

    private Object readResolve() {
        return f23092a;
    }

    @Override // com.google.common.collect.O
    public O g() {
        return U.f23117a;
    }

    @Override // com.google.common.collect.O, java.util.Comparator
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        K6.m.j(comparable);
        K6.m.j(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
