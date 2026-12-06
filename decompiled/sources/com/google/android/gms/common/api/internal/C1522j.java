package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1522j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f21038a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f21039b = Collections.synchronizedMap(new WeakHashMap());

    private final void h(boolean z10, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f21038a) {
            map = new HashMap(this.f21038a);
        }
        synchronized (this.f21039b) {
            map2 = new HashMap(this.f21039b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z10 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).f(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z10 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((p197o6.j) entry2.getKey()).d(new Q5.b(status));
            }
        }
    }

    final void c(BasePendingResult basePendingResult, boolean z10) {
        this.f21038a.put(basePendingResult, Boolean.valueOf(z10));
        basePendingResult.b(new C1520h(this, basePendingResult));
    }

    final void d(p197o6.j jVar, boolean z10) {
        this.f21039b.put(jVar, Boolean.valueOf(z10));
        jVar.a().c(new C1521i(this, jVar));
    }

    final void e(int i10, String str) {
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (str != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(str);
        }
        h(true, new Status(20, sb2.toString()));
    }

    public final void f() {
        h(false, C1515c.f20973p);
    }

    final boolean g() {
        return (this.f21038a.isEmpty() && this.f21039b.isEmpty()) ? false : true;
    }
}
