package com.google.android.gms.common.api.internal;

import P5.C0838b;
import P5.C0840d;
import R5.C0849b;
import S5.AbstractC0903o;
import S5.AbstractC0905q;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class M implements Q5.f.b, Q5.f.c, R5.J {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q5.a.f f20921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0849b f20922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1522j f20923d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f20926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final R5.G f20927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20928i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ C1515c f20932o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f20920a = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f20924e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f20925f = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f20929j = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C0838b f20930m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f20931n = 0;

    public M(C1515c c1515c, Q5.e eVar) {
        this.f20932o = c1515c;
        Q5.a.f fVarU = eVar.u(c1515c.f20990n.getLooper(), this);
        this.f20921b = fVarU;
        this.f20922c = eVar.o();
        this.f20923d = new C1522j();
        this.f20926g = eVar.t();
        if (fVarU.j()) {
            this.f20927h = eVar.v(c1515c.f20981e, c1515c.f20990n);
        } else {
            this.f20927h = null;
        }
    }

    static /* bridge */ /* synthetic */ void B(M m10, N n10) {
        if (m10.f20929j.contains(n10) && !m10.f20928i) {
            if (m10.f20921b.isConnected()) {
                m10.j();
            } else {
                m10.E();
            }
        }
    }

    static /* bridge */ /* synthetic */ void C(M m10, N n10) {
        C0840d[] c0840dArrG;
        if (m10.f20929j.remove(n10)) {
            m10.f20932o.f20990n.removeMessages(15, n10);
            m10.f20932o.f20990n.removeMessages(16, n10);
            C0840d c0840d = n10.f20934b;
            ArrayList arrayList = new ArrayList(m10.f20920a.size());
            for (b0 b0Var : m10.f20920a) {
                if ((b0Var instanceof R5.A) && (c0840dArrG = ((R5.A) b0Var).g(m10)) != null && X5.b.b(c0840dArrG, c0840d)) {
                    arrayList.add(b0Var);
                }
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                b0 b0Var2 = (b0) arrayList.get(i10);
                m10.f20920a.remove(b0Var2);
                b0Var2.b(new Q5.l(c0840d));
            }
        }
    }

    private final C0840d f(C0840d[] c0840dArr) {
        if (c0840dArr != null && c0840dArr.length != 0) {
            C0840d[] c0840dArrO = this.f20921b.o();
            if (c0840dArrO == null) {
                c0840dArrO = new C0840d[0];
            }
            p242s.a aVar = new p242s.a(c0840dArrO.length);
            for (C0840d c0840d : c0840dArrO) {
                aVar.put(c0840d.getName(), Long.valueOf(c0840d.d()));
            }
            for (C0840d c0840d2 : c0840dArr) {
                Long l10 = (Long) aVar.get(c0840d2.getName());
                if (l10 == null || l10.longValue() < c0840d2.d()) {
                    return c0840d2;
                }
            }
        }
        return null;
    }

    private final void g(C0838b c0838b) {
        Iterator it = this.f20924e.iterator();
        if (!it.hasNext()) {
            this.f20924e.clear();
            return;
        }
        android.support.v4.media.session.b.a(it.next());
        if (AbstractC0903o.a(c0838b, C0838b.f5742e)) {
            this.f20921b.e();
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(Status status) {
        AbstractC0905q.d(this.f20932o.f20990n);
        i(status, null, false);
    }

    private final void i(Status status, Exception exc, boolean z10) {
        AbstractC0905q.d(this.f20932o.f20990n);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f20920a.iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) it.next();
            if (!z10 || b0Var.f20972a == 2) {
                if (status != null) {
                    b0Var.a(status);
                } else {
                    b0Var.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void j() {
        ArrayList arrayList = new ArrayList(this.f20920a);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b0 b0Var = (b0) arrayList.get(i10);
            if (!this.f20921b.isConnected()) {
                return;
            }
            if (p(b0Var)) {
                this.f20920a.remove(b0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        D();
        g(C0838b.f5742e);
        o();
        Iterator it = this.f20925f.values().iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        j();
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(int i10) {
        D();
        this.f20928i = true;
        this.f20923d.e(i10, this.f20921b.q());
        C0849b c0849b = this.f20922c;
        C1515c c1515c = this.f20932o;
        c1515c.f20990n.sendMessageDelayed(Message.obtain(c1515c.f20990n, 9, c0849b), HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS);
        C0849b c0849b2 = this.f20922c;
        C1515c c1515c2 = this.f20932o;
        c1515c2.f20990n.sendMessageDelayed(Message.obtain(c1515c2.f20990n, 11, c0849b2), 120000L);
        this.f20932o.f20983g.c();
        Iterator it = this.f20925f.values().iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private final void m() {
        this.f20932o.f20990n.removeMessages(12, this.f20922c);
        C0849b c0849b = this.f20922c;
        C1515c c1515c = this.f20932o;
        c1515c.f20990n.sendMessageDelayed(c1515c.f20990n.obtainMessage(12, c0849b), this.f20932o.f20977a);
    }

    private final void n(b0 b0Var) {
        b0Var.d(this.f20923d, d());
        try {
            b0Var.c(this);
        } catch (DeadObjectException unused) {
            c(1);
            this.f20921b.c("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void o() {
        if (this.f20928i) {
            C1515c c1515c = this.f20932o;
            c1515c.f20990n.removeMessages(11, this.f20922c);
            C1515c c1515c2 = this.f20932o;
            c1515c2.f20990n.removeMessages(9, this.f20922c);
            this.f20928i = false;
        }
    }

    private final boolean p(b0 b0Var) {
        if (!(b0Var instanceof R5.A)) {
            n(b0Var);
            return true;
        }
        R5.A a10 = (R5.A) b0Var;
        C0840d c0840dF = f(a10.g(this));
        if (c0840dF == null) {
            n(b0Var);
            return true;
        }
        Log.w("GoogleApiManager", this.f20921b.getClass().getName() + " could not execute call because it requires feature (" + c0840dF.getName() + ", " + c0840dF.d() + ").");
        if (!this.f20932o.f20991o || !a10.f(this)) {
            a10.b(new Q5.l(c0840dF));
            return true;
        }
        N n10 = new N(this.f20922c, c0840dF, null);
        int iIndexOf = this.f20929j.indexOf(n10);
        if (iIndexOf >= 0) {
            N n11 = (N) this.f20929j.get(iIndexOf);
            this.f20932o.f20990n.removeMessages(15, n11);
            C1515c c1515c = this.f20932o;
            c1515c.f20990n.sendMessageDelayed(Message.obtain(c1515c.f20990n, 15, n11), HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS);
            return false;
        }
        this.f20929j.add(n10);
        C1515c c1515c2 = this.f20932o;
        c1515c2.f20990n.sendMessageDelayed(Message.obtain(c1515c2.f20990n, 15, n10), HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS);
        C1515c c1515c3 = this.f20932o;
        c1515c3.f20990n.sendMessageDelayed(Message.obtain(c1515c3.f20990n, 16, n10), 120000L);
        C0838b c0838b = new C0838b(2, null);
        if (q(c0838b)) {
            return false;
        }
        this.f20932o.f(c0838b, this.f20926g);
        return false;
    }

    private final boolean q(C0838b c0838b) {
        synchronized (C1515c.f20975r) {
            try {
                C1515c c1515c = this.f20932o;
                if (c1515c.f20987k == null || !c1515c.f20988l.contains(this.f20922c)) {
                    return false;
                }
                this.f20932o.f20987k.s(c0838b, this.f20926g);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean r(boolean z10) {
        AbstractC0905q.d(this.f20932o.f20990n);
        if (!this.f20921b.isConnected() || !this.f20925f.isEmpty()) {
            return false;
        }
        if (!this.f20923d.g()) {
            this.f20921b.c("Timing out service connection.");
            return true;
        }
        if (!z10) {
            return false;
        }
        m();
        return false;
    }

    public final void D() {
        AbstractC0905q.d(this.f20932o.f20990n);
        this.f20930m = null;
    }

    public final void E() {
        AbstractC0905q.d(this.f20932o.f20990n);
        if (this.f20921b.isConnected() || this.f20921b.d()) {
            return;
        }
        try {
            C1515c c1515c = this.f20932o;
            int iB = c1515c.f20983g.b(c1515c.f20981e, this.f20921b);
            if (iB == 0) {
                C1515c c1515c2 = this.f20932o;
                Q5.a.f fVar = this.f20921b;
                P p10 = new P(c1515c2, fVar, this.f20922c);
                if (fVar.j()) {
                    ((R5.G) AbstractC0905q.l(this.f20927h)).o0(p10);
                }
                try {
                    this.f20921b.h(p10);
                    return;
                } catch (SecurityException e10) {
                    H(new C0838b(10), e10);
                    return;
                }
            }
            C0838b c0838b = new C0838b(iB, null);
            Log.w("GoogleApiManager", "The service for " + this.f20921b.getClass().getName() + " is not available: " + c0838b.toString());
            H(c0838b, null);
        } catch (IllegalStateException e11) {
            H(new C0838b(10), e11);
        }
    }

    public final void F(b0 b0Var) {
        AbstractC0905q.d(this.f20932o.f20990n);
        if (this.f20921b.isConnected()) {
            if (p(b0Var)) {
                m();
                return;
            } else {
                this.f20920a.add(b0Var);
                return;
            }
        }
        this.f20920a.add(b0Var);
        C0838b c0838b = this.f20930m;
        if (c0838b == null || !c0838b.v()) {
            E();
        } else {
            H(this.f20930m, null);
        }
    }

    final void G() {
        this.f20931n++;
    }

    public final void H(C0838b c0838b, Exception exc) {
        AbstractC0905q.d(this.f20932o.f20990n);
        R5.G g10 = this.f20927h;
        if (g10 != null) {
            g10.p0();
        }
        D();
        this.f20932o.f20983g.c();
        g(c0838b);
        if ((this.f20921b instanceof U5.e) && c0838b.d() != 24) {
            this.f20932o.f20978b = true;
            C1515c c1515c = this.f20932o;
            c1515c.f20990n.sendMessageDelayed(c1515c.f20990n.obtainMessage(19), 300000L);
        }
        if (c0838b.d() == 4) {
            h(C1515c.f20974q);
            return;
        }
        if (this.f20920a.isEmpty()) {
            this.f20930m = c0838b;
            return;
        }
        if (exc != null) {
            AbstractC0905q.d(this.f20932o.f20990n);
            i(null, exc, false);
            return;
        }
        if (!this.f20932o.f20991o) {
            h(C1515c.g(this.f20922c, c0838b));
            return;
        }
        i(C1515c.g(this.f20922c, c0838b), null, true);
        if (this.f20920a.isEmpty() || q(c0838b) || this.f20932o.f(c0838b, this.f20926g)) {
            return;
        }
        if (c0838b.d() == 18) {
            this.f20928i = true;
        }
        if (!this.f20928i) {
            h(C1515c.g(this.f20922c, c0838b));
            return;
        }
        C1515c c1515c2 = this.f20932o;
        c1515c2.f20990n.sendMessageDelayed(Message.obtain(c1515c2.f20990n, 9, this.f20922c), HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS);
    }

    public final void I(C0838b c0838b) {
        AbstractC0905q.d(this.f20932o.f20990n);
        Q5.a.f fVar = this.f20921b;
        fVar.c("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(c0838b));
        H(c0838b, null);
    }

    public final void J() {
        AbstractC0905q.d(this.f20932o.f20990n);
        if (this.f20928i) {
            E();
        }
    }

    public final void K() {
        AbstractC0905q.d(this.f20932o.f20990n);
        h(C1515c.f20973p);
        this.f20923d.f();
        for (C1516d.a aVar : (C1516d.a[]) this.f20925f.keySet().toArray(new C1516d.a[0])) {
            F(new a0(aVar, new p197o6.j()));
        }
        g(new C0838b(4));
        if (this.f20921b.isConnected()) {
            this.f20921b.r(new L(this));
        }
    }

    public final void L() {
        AbstractC0905q.d(this.f20932o.f20990n);
        if (this.f20928i) {
            o();
            C1515c c1515c = this.f20932o;
            h(c1515c.f20982f.h(c1515c.f20981e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f20921b.c("Timing out connection while resuming.");
        }
    }

    @Override // R5.InterfaceC0856i
    public final void a(C0838b c0838b) {
        H(c0838b, null);
    }

    @Override // R5.InterfaceC0851d
    public final void b(Bundle bundle) {
        if (Looper.myLooper() == this.f20932o.f20990n.getLooper()) {
            k();
        } else {
            this.f20932o.f20990n.post(new I(this));
        }
    }

    @Override // R5.InterfaceC0851d
    public final void c(int i10) {
        if (Looper.myLooper() == this.f20932o.f20990n.getLooper()) {
            l(i10);
        } else {
            this.f20932o.f20990n.post(new J(this, i10));
        }
    }

    public final boolean d() {
        return this.f20921b.j();
    }

    public final boolean e() {
        return r(true);
    }

    @Override // R5.J
    public final void i0(C0838b c0838b, Q5.a aVar, boolean z10) {
        throw null;
    }

    public final int s() {
        return this.f20926g;
    }

    final int t() {
        return this.f20931n;
    }

    public final Q5.a.f v() {
        return this.f20921b;
    }

    public final Map x() {
        return this.f20925f;
    }
}
