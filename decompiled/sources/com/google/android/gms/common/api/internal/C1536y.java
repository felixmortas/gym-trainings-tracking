package com.google.android.gms.common.api.internal;

import P5.C0838b;
import S5.AbstractC0905q;
import S5.C0893e;
import S5.InterfaceC0899k;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1536y implements R5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f21065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f21066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f21067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final P5.i f21068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C0838b f21069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21070f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f21072h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p158l6.e f21075k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f21076l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f21077m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f21078n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private InterfaceC0899k f21079o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f21080p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f21081q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C0893e f21082r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Map f21083s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Q5.a.AbstractC0132a f21084t;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f21071g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Bundle f21073i = new Bundle();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Set f21074j = new HashSet();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ArrayList f21085u = new ArrayList();

    public C1536y(G g10, C0893e c0893e, Map map, P5.i iVar, Q5.a.AbstractC0132a abstractC0132a, Lock lock, Context context) {
        this.f21065a = g10;
        this.f21082r = c0893e;
        this.f21083s = map;
        this.f21068d = iVar;
        this.f21084t = abstractC0132a;
        this.f21066b = lock;
        this.f21067c = context;
    }

    static /* bridge */ /* synthetic */ void B(C1536y c1536y, p171m6.l lVar) {
        if (c1536y.o(0)) {
            C0838b c0838bD = lVar.d();
            if (!c0838bD.w()) {
                if (!c1536y.q(c0838bD)) {
                    c1536y.l(c0838bD);
                    return;
                } else {
                    c1536y.i();
                    c1536y.n();
                    return;
                }
            }
            S5.V v10 = (S5.V) AbstractC0905q.l(lVar.j());
            C0838b c0838bD2 = v10.d();
            if (!c0838bD2.w()) {
                String strValueOf = String.valueOf(c0838bD2);
                Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                c1536y.l(c0838bD2);
                return;
            }
            c1536y.f21078n = true;
            c1536y.f21079o = (InterfaceC0899k) AbstractC0905q.l(v10.j());
            c1536y.f21080p = v10.o();
            c1536y.f21081q = v10.v();
            c1536y.n();
        }
    }

    private final void J() {
        ArrayList arrayList = this.f21085u;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Future) arrayList.get(i10)).cancel(true);
        }
        this.f21085u.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        this.f21077m = false;
        this.f21065a.f20911p.f20886p = Collections.EMPTY_SET;
        for (Q5.a.c cVar : this.f21074j) {
            if (!this.f21065a.f20904g.containsKey(cVar)) {
                G g10 = this.f21065a;
                g10.f20904g.put(cVar, new C0838b(17, null));
            }
        }
    }

    private final void j(boolean z10) {
        p158l6.e eVar = this.f21075k;
        if (eVar != null) {
            if (eVar.isConnected() && z10) {
                eVar.i();
            }
            eVar.disconnect();
            this.f21079o = null;
        }
    }

    private final void k() {
        this.f21065a.n();
        R5.t.a().execute(new RunnableC1527o(this));
        p158l6.e eVar = this.f21075k;
        if (eVar != null) {
            if (this.f21080p) {
                eVar.l((InterfaceC0899k) AbstractC0905q.l(this.f21079o), this.f21081q);
            }
            j(false);
        }
        Iterator it = this.f21065a.f20904g.keySet().iterator();
        while (it.hasNext()) {
            ((Q5.a.f) AbstractC0905q.l((Q5.a.f) this.f21065a.f20903f.get((Q5.a.c) it.next()))).disconnect();
        }
        this.f21065a.f20912q.a(this.f21073i.isEmpty() ? null : this.f21073i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(C0838b c0838b) {
        J();
        j(!c0838b.v());
        this.f21065a.p(c0838b);
        this.f21065a.f20912q.b(c0838b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(C0838b c0838b, Q5.a aVar, boolean z10) {
        int iB = aVar.c().b();
        if ((!z10 || c0838b.v() || this.f21068d.b(c0838b.d()) != null) && (this.f21069e == null || iB < this.f21070f)) {
            this.f21069e = c0838b;
            this.f21070f = iB;
        }
        G g10 = this.f21065a;
        g10.f20904g.put(aVar.b(), c0838b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        if (this.f21072h != 0) {
            return;
        }
        if (!this.f21077m || this.f21078n) {
            ArrayList arrayList = new ArrayList();
            this.f21071g = 1;
            this.f21072h = this.f21065a.f20903f.size();
            for (Q5.a.c cVar : this.f21065a.f20903f.keySet()) {
                if (!this.f21065a.f20904g.containsKey(cVar)) {
                    arrayList.add((Q5.a.f) this.f21065a.f20903f.get(cVar));
                } else if (p()) {
                    k();
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f21085u.add(R5.t.a().submit(new C1531t(this, arrayList)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(int i10) {
        if (this.f21071g == i10) {
            return true;
        }
        Log.w("GACConnecting", this.f21065a.f20911p.r());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        Log.w("GACConnecting", "mRemainingConnections=" + this.f21072h);
        Log.e("GACConnecting", "GoogleApiClient connecting is in step " + r(this.f21071g) + " but received callback for step " + r(i10), new Exception());
        l(new C0838b(8, null));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p() {
        int i10 = this.f21072h - 1;
        this.f21072h = i10;
        if (i10 > 0) {
            return false;
        }
        if (i10 < 0) {
            Log.w("GACConnecting", this.f21065a.f20911p.r());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            l(new C0838b(8, null));
            return false;
        }
        C0838b c0838b = this.f21069e;
        if (c0838b == null) {
            return true;
        }
        this.f21065a.f20910o = this.f21070f;
        l(c0838b);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(C0838b c0838b) {
        return this.f21076l && !c0838b.v();
    }

    private static final String r(int i10) {
        return i10 != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
    }

    static /* bridge */ /* synthetic */ Set y(C1536y c1536y) {
        C0893e c0893e = c1536y.f21082r;
        if (c0893e == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(c0893e.g());
        Map mapK = c1536y.f21082r.k();
        for (Q5.a aVar : mapK.keySet()) {
            G g10 = c1536y.f21065a;
            if (!g10.f20904g.containsKey(aVar.b())) {
                android.support.v4.media.session.b.a(mapK.get(aVar));
                throw null;
            }
        }
        return hashSet;
    }

    @Override // R5.s
    public final void a(Bundle bundle) {
        if (o(1)) {
            if (bundle != null) {
                this.f21073i.putAll(bundle);
            }
            if (p()) {
                k();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [Q5.a$f, l6.e] */
    @Override // R5.s
    public final void b() {
        this.f21065a.f20904g.clear();
        this.f21077m = false;
        R5.q qVar = null;
        this.f21069e = null;
        this.f21071g = 0;
        this.f21076l = true;
        this.f21078n = false;
        this.f21080p = false;
        HashMap map = new HashMap();
        boolean z10 = false;
        for (Q5.a aVar : this.f21083s.keySet()) {
            Q5.a.f fVar = (Q5.a.f) AbstractC0905q.l((Q5.a.f) this.f21065a.f20903f.get(aVar.b()));
            z10 |= aVar.c().b() == 1;
            boolean zBooleanValue = ((Boolean) this.f21083s.get(aVar)).booleanValue();
            if (fVar.j()) {
                this.f21077m = true;
                if (zBooleanValue) {
                    this.f21074j.add(aVar.b());
                } else {
                    this.f21076l = false;
                }
            }
            map.put(fVar, new C1528p(this, aVar, zBooleanValue));
        }
        if (z10) {
            this.f21077m = false;
        }
        if (this.f21077m) {
            AbstractC0905q.l(this.f21082r);
            AbstractC0905q.l(this.f21084t);
            this.f21082r.l(Integer.valueOf(System.identityHashCode(this.f21065a.f20911p)));
            C1534w c1534w = new C1534w(this, qVar);
            Q5.a.AbstractC0132a abstractC0132a = this.f21084t;
            Context context = this.f21067c;
            G g10 = this.f21065a;
            C0893e c0893e = this.f21082r;
            this.f21075k = abstractC0132a.c(context, g10.f20911p.j(), c0893e, c0893e.h(), c1534w, c1534w);
        }
        this.f21072h = this.f21065a.f20903f.size();
        this.f21085u.add(R5.t.a().submit(new C1530s(this, map)));
    }

    @Override // R5.s
    public final void c(C0838b c0838b, Q5.a aVar, boolean z10) {
        if (o(1)) {
            m(c0838b, aVar, z10);
            if (p()) {
                k();
            }
        }
    }

    @Override // R5.s
    public final void d() {
    }

    @Override // R5.s
    public final void e(int i10) {
        l(new C0838b(8, null));
    }

    @Override // R5.s
    public final AbstractC1514b f(AbstractC1514b abstractC1514b) {
        this.f21065a.f20911p.f20878h.add(abstractC1514b);
        return abstractC1514b;
    }

    @Override // R5.s
    public final boolean g() {
        J();
        j(true);
        this.f21065a.p(null);
        return true;
    }

    @Override // R5.s
    public final AbstractC1514b h(AbstractC1514b abstractC1514b) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}
