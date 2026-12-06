package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class K0 extends O0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class f21127c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* synthetic */ K0(J0 j10) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.O0
    final void a(Object obj, long j10) {
        Object objUnmodifiableList;
        List list = (List) z1.f(obj, j10);
        if (list instanceof I0) {
            objUnmodifiableList = ((I0) list).o();
        } else if (f21127c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        z1.p(obj, j10, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.auth.O0
    final void b(Object obj, Object obj2, long j10) {
        List list;
        List list2;
        List list3 = (List) z1.f(obj2, j10);
        int size = list3.size();
        List list4 = (List) z1.f(obj, j10);
        if (list4.isEmpty()) {
            List h10 = list4 instanceof I0 ? new H0(size) : new ArrayList(size);
            z1.p(obj, j10, h10);
            list2 = h10;
        } else {
            if (f21127c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                z1.p(obj, j10, arrayList);
                list = arrayList;
            } else {
                boolean z10 = list4 instanceof u1;
                list2 = list4;
                if (z10) {
                    H0 h11 = new H0(list4.size() + size);
                    h11.addAll(h11.size(), (u1) list4);
                    z1.p(obj, j10, h11);
                    list = h11;
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        z1.p(obj, j10, list3);
    }
}
