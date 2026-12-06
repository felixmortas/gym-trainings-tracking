package com.google.android.gms.internal.auth;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1557g0 implements Comparator {
    C1557g0() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        AbstractC1584p0 abstractC1584p0 = (AbstractC1584p0) obj;
        AbstractC1584p0 abstractC1584p1 = (AbstractC1584p0) obj2;
        C1554f0 c1554f0 = new C1554f0(abstractC1584p0);
        C1554f0 c1554f1 = new C1554f0(abstractC1584p1);
        while (c1554f0.hasNext() && c1554f1.hasNext()) {
            int iCompareTo = Integer.valueOf(c1554f0.a() & 255).compareTo(Integer.valueOf(c1554f1.a() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(abstractC1584p0.e()).compareTo(Integer.valueOf(abstractC1584p1.e()));
    }
}
