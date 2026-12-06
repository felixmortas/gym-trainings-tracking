package com.google.android.gms.common.api.internal;

import P5.C0838b;
import R5.InterfaceC0859l;
import S5.AbstractC0905q;
import S5.C0893e;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.revenuecat.purchases.common.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1519g implements R5.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f21014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D f21015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Looper f21016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G f21017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final G f21018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f21019f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Q5.a.f f21021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bundle f21022i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Lock f21026o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f21020g = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C0838b f21023j = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C0838b f21024m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f21025n = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f21027p = 0;

    /* JADX WARN: Multi-variable type inference failed */
    private C1519g(Context context, D d10, Lock lock, Looper looper, P5.i iVar, Map map, Map map2, C0893e c0893e, Q5.a.AbstractC0132a abstractC0132a, Q5.a.f fVar, ArrayList arrayList, ArrayList arrayList2, Map map3, Map map4) {
        this.f21014a = context;
        this.f21015b = d10;
        this.f21026o = lock;
        this.f21016c = looper;
        this.f21021h = fVar;
        this.f21017d = new G(context, d10, lock, looper, iVar, map2, null, map4, null, arrayList2, new k0(this, null));
        this.f21018e = new G(context, d10, lock, looper, iVar, map, c0893e, map3, abstractC0132a, arrayList, new l0(this, 0 == true ? 1 : 0));
        p242s.a aVar = new p242s.a();
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            aVar.put((Q5.a.c) it.next(), this.f21017d);
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            aVar.put((Q5.a.c) it2.next(), this.f21018e);
        }
        this.f21019f = Collections.unmodifiableMap(aVar);
    }

    private final PendingIntent B() {
        Q5.a.f fVar = this.f21021h;
        if (fVar == null) {
            return null;
        }
        return PendingIntent.getActivity(this.f21014a, System.identityHashCode(this.f21015b), fVar.s(), p063e6.g.f27668a | 134217728);
    }

    private final void b(C0838b c0838b) {
        int i10 = this.f21027p;
        if (i10 == 1) {
            c();
        } else if (i10 != 2) {
            Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        } else {
            this.f21015b.b(c0838b);
            c();
        }
        this.f21027p = 0;
    }

    private final void c() {
        Iterator it = this.f21020g.iterator();
        while (it.hasNext()) {
            ((InterfaceC0859l) it.next()).a();
        }
        this.f21020g.clear();
    }

    private final boolean l() {
        C0838b c0838b = this.f21024m;
        return c0838b != null && c0838b.d() == 4;
    }

    private final boolean m(AbstractC1514b abstractC1514b) {
        G g10 = (G) this.f21019f.get(abstractC1514b.r());
        AbstractC0905q.m(g10, "GoogleApiClient is not configured to use the API required for this call.");
        return g10.equals(this.f21018e);
    }

    private static boolean n(C0838b c0838b) {
        return c0838b != null && c0838b.w();
    }

    public static C1519g p(Context context, D d10, Lock lock, Looper looper, P5.i iVar, Map map, C0893e c0893e, Map map2, Q5.a.AbstractC0132a abstractC0132a, ArrayList arrayList) {
        p242s.a aVar = new p242s.a();
        p242s.a aVar2 = new p242s.a();
        Q5.a.f fVar = null;
        for (Map.Entry entry : map.entrySet()) {
            Q5.a.f fVar2 = (Q5.a.f) entry.getValue();
            if (true == fVar2.b()) {
                fVar = fVar2;
            }
            if (fVar2.j()) {
                aVar.put((Q5.a.c) entry.getKey(), fVar2);
            } else {
                aVar2.put((Q5.a.c) entry.getKey(), fVar2);
            }
        }
        AbstractC0905q.o(!aVar.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        p242s.a aVar3 = new p242s.a();
        p242s.a aVar4 = new p242s.a();
        for (Q5.a aVar5 : map2.keySet()) {
            Q5.a.c cVarB = aVar5.b();
            if (aVar.containsKey(cVarB)) {
                aVar3.put(aVar5, (Boolean) map2.get(aVar5));
            } else {
                if (!aVar2.containsKey(cVarB)) {
                    throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                }
                aVar4.put(aVar5, (Boolean) map2.get(aVar5));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            R5.I i11 = (R5.I) arrayList.get(i10);
            if (aVar3.containsKey(i11.f6432a)) {
                arrayList2.add(i11);
            } else {
                if (!aVar4.containsKey(i11.f6432a)) {
                    throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                }
                arrayList3.add(i11);
            }
        }
        return new C1519g(context, d10, lock, looper, iVar, aVar, aVar2, c0893e, abstractC0132a, fVar, arrayList2, arrayList3, aVar3, aVar4);
    }

    static /* bridge */ /* synthetic */ void w(C1519g c1519g, int i10, boolean z10) {
        c1519g.f21015b.c(i10, z10);
        c1519g.f21024m = null;
        c1519g.f21023j = null;
    }

    static /* bridge */ /* synthetic */ void x(C1519g c1519g, Bundle bundle) {
        Bundle bundle2 = c1519g.f21022i;
        if (bundle2 == null) {
            c1519g.f21022i = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    static /* bridge */ /* synthetic */ void y(C1519g c1519g) {
        C0838b c0838b;
        if (!n(c1519g.f21023j)) {
            if (c1519g.f21023j != null && n(c1519g.f21024m)) {
                c1519g.f21018e.g();
                c1519g.b((C0838b) AbstractC0905q.l(c1519g.f21023j));
                return;
            }
            C0838b c0838b2 = c1519g.f21023j;
            if (c0838b2 == null || (c0838b = c1519g.f21024m) == null) {
                return;
            }
            if (c1519g.f21018e.f20910o < c1519g.f21017d.f20910o) {
                c0838b2 = c0838b;
            }
            c1519g.b(c0838b2);
            return;
        }
        if (n(c1519g.f21024m) || c1519g.l()) {
            int i10 = c1519g.f21027p;
            if (i10 == 1) {
                c1519g.c();
            } else if (i10 != 2) {
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
            } else {
                ((D) AbstractC0905q.l(c1519g.f21015b)).a(c1519g.f21022i);
                c1519g.c();
            }
            c1519g.f21027p = 0;
            return;
        }
        C0838b c0838b3 = c1519g.f21024m;
        if (c0838b3 != null) {
            if (c1519g.f21027p == 1) {
                c1519g.c();
            } else {
                c1519g.b(c0838b3);
                c1519g.f21017d.g();
            }
        }
    }

    public final boolean A() {
        this.f21026o.lock();
        try {
            return this.f21027p == 2;
        } finally {
            this.f21026o.unlock();
        }
    }

    @Override // R5.B
    public final C0838b a() {
        throw new UnsupportedOperationException();
    }

    @Override // R5.B
    public final void d() {
        this.f21027p = 2;
        this.f21025n = false;
        this.f21024m = null;
        this.f21023j = null;
        this.f21017d.d();
        this.f21018e.d();
    }

    @Override // R5.B
    public final boolean e(InterfaceC0859l interfaceC0859l) {
        this.f21026o.lock();
        try {
            boolean z10 = false;
            if (A() || j()) {
                if (!this.f21018e.j()) {
                    this.f21020g.add(interfaceC0859l);
                    z10 = true;
                    if (this.f21027p == 0) {
                        this.f21027p = 1;
                    }
                    this.f21024m = null;
                    this.f21018e.d();
                }
            }
            return z10;
        } finally {
            this.f21026o.unlock();
        }
    }

    @Override // R5.B
    public final void f() {
        this.f21026o.lock();
        try {
            boolean zA = A();
            this.f21018e.g();
            this.f21024m = new C0838b(4);
            if (zA) {
                new p063e6.l(this.f21016c).post(new j0(this));
            } else {
                c();
            }
        } finally {
            this.f21026o.unlock();
        }
    }

    @Override // R5.B
    public final void g() {
        this.f21024m = null;
        this.f21023j = null;
        this.f21027p = 0;
        this.f21017d.g();
        this.f21018e.g();
        c();
    }

    @Override // R5.B
    public final void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
        this.f21018e.h(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
        this.f21017d.h(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // R5.B
    public final AbstractC1514b i(AbstractC1514b abstractC1514b) {
        if (!m(abstractC1514b)) {
            this.f21017d.i(abstractC1514b);
            return abstractC1514b;
        }
        if (l()) {
            abstractC1514b.v(new Status(4, (String) null, B()));
            return abstractC1514b;
        }
        this.f21018e.i(abstractC1514b);
        return abstractC1514b;
    }

    @Override // R5.B
    public final boolean j() {
        this.f21026o.lock();
        try {
            boolean z10 = false;
            if (this.f21017d.j() && (this.f21018e.j() || l() || this.f21027p == 1)) {
                z10 = true;
            }
            return z10;
        } finally {
            this.f21026o.unlock();
        }
    }

    @Override // R5.B
    public final AbstractC1514b k(AbstractC1514b abstractC1514b) {
        if (!m(abstractC1514b)) {
            return this.f21017d.k(abstractC1514b);
        }
        if (!l()) {
            return this.f21018e.k(abstractC1514b);
        }
        abstractC1514b.v(new Status(4, (String) null, B()));
        return abstractC1514b;
    }
}
