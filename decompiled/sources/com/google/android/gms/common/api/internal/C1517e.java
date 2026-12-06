package com.google.android.gms.common.api.internal;

import S5.AbstractC0905q;
import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1517e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f21002a = Collections.newSetFromMap(new WeakHashMap());

    public static C1516d a(Object obj, Looper looper, String str) {
        AbstractC0905q.m(obj, "Listener must not be null");
        AbstractC0905q.m(looper, "Looper must not be null");
        AbstractC0905q.m(str, "Listener type must not be null");
        return new C1516d(looper, obj, str);
    }

    public static C1516d.a b(Object obj, String str) {
        AbstractC0905q.m(obj, "Listener must not be null");
        AbstractC0905q.m(str, "Listener type must not be null");
        AbstractC0905q.g(str, "Listener type must not be empty");
        return new C1516d.a(obj, str);
    }

    public final void c() {
        Iterator it = this.f21002a.iterator();
        while (it.hasNext()) {
            ((C1516d) it.next()).a();
        }
        this.f21002a.clear();
    }
}
