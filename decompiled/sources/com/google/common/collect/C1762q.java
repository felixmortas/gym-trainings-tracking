package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.common.collect.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1762q extends O implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator[] f23209a;

    C1762q(Comparator comparator, Comparator comparator2) {
        this.f23209a = new Comparator[]{comparator, comparator2};
    }

    @Override // com.google.common.collect.O, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i10 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f23209a;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i10].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1762q) {
            return Arrays.equals(this.f23209a, ((C1762q) obj).f23209a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f23209a);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f23209a) + ")";
    }
}
