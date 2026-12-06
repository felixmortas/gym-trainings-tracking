package com.google.android.gms.common.api.internal;

import P5.C0838b;
import R5.InterfaceC0859l;
import S5.AbstractC0905q;
import S5.C0893e;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.api.Status;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends Q5.f implements R5.z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f20872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S5.K f20873c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f20876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Looper f20877g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f20879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f20880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f20881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final B f20882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final P5.h f20883m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    R5.y f20884n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final Map f20885o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Set f20886p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final C0893e f20887q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final Map f20888r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final Q5.a.AbstractC0132a f20889s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C1517e f20890t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ArrayList f20891u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Integer f20892v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Set f20893w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final X f20894x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final S5.J f20895y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private R5.B f20874d = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Queue f20878h = new LinkedList();

    public D(Context context, Lock lock, Looper looper, C0893e c0893e, P5.h hVar, Q5.a.AbstractC0132a abstractC0132a, Map map, List list, List list2, Map map2, int i10, int i11, ArrayList arrayList) {
        this.f20880j = true != X5.d.a() ? 120000L : 10000L;
        this.f20881k = HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS;
        this.f20886p = new HashSet();
        this.f20890t = new C1517e();
        this.f20892v = null;
        this.f20893w = null;
        A a10 = new A(this);
        this.f20895y = a10;
        this.f20876f = context;
        this.f20872b = lock;
        this.f20873c = new S5.K(looper, a10);
        this.f20877g = looper;
        this.f20882l = new B(this, looper);
        this.f20883m = hVar;
        this.f20875e = i10;
        if (i10 >= 0) {
            this.f20892v = Integer.valueOf(i11);
        }
        this.f20888r = map;
        this.f20885o = map2;
        this.f20891u = arrayList;
        this.f20894x = new X();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f20873c.f((Q5.f.b) it.next());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            this.f20873c.g((Q5.f.c) it2.next());
        }
        this.f20887q = c0893e;
        this.f20889s = abstractC0132a;
    }

    public static int q(Iterable iterable, boolean z10) {
        Iterator it = iterable.iterator();
        boolean zJ = false;
        boolean zB = false;
        while (it.hasNext()) {
            Q5.a.f fVar = (Q5.a.f) it.next();
            zJ |= fVar.j();
            zB |= fVar.b();
        }
        if (zJ) {
            return (zB && z10) ? 2 : 1;
        }
        return 3;
    }

    static String s(int i10) {
        if (i10 == 1) {
            return "SIGN_IN_MODE_REQUIRED";
        }
        if (i10 != 2) {
            return i10 != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE";
        }
        return "SIGN_IN_MODE_OPTIONAL";
    }

    static /* bridge */ /* synthetic */ void t(D d10) {
        d10.f20872b.lock();
        try {
            if (d10.f20879i) {
                d10.x();
            }
        } finally {
            d10.f20872b.unlock();
        }
    }

    static /* bridge */ /* synthetic */ void u(D d10) {
        d10.f20872b.lock();
        try {
            if (d10.v()) {
                d10.x();
            }
        } finally {
            d10.f20872b.unlock();
        }
    }

    private final void w(int i10) {
        Integer num = this.f20892v;
        if (num == null) {
            this.f20892v = Integer.valueOf(i10);
        } else if (num.intValue() != i10) {
            throw new IllegalStateException("Cannot use sign-in mode: " + s(i10) + ". Mode was already set to " + s(this.f20892v.intValue()));
        }
        if (this.f20874d != null) {
            return;
        }
        boolean zJ = false;
        boolean zB = false;
        for (Q5.a.f fVar : this.f20885o.values()) {
            zJ |= fVar.j();
            zB |= fVar.b();
        }
        int iIntValue = this.f20892v.intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2 && zJ) {
                this.f20874d = C1519g.p(this.f20876f, this, this.f20872b, this.f20877g, this.f20883m, this.f20885o, this.f20887q, this.f20888r, this.f20889s, this.f20891u);
                return;
            }
        } else {
            if (!zJ) {
                throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
            }
            if (zB) {
                throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
        }
        this.f20874d = new G(this.f20876f, this, this.f20872b, this.f20877g, this.f20883m, this.f20885o, this.f20887q, this.f20888r, this.f20889s, this.f20891u, this);
    }

    private final void x() {
        this.f20873c.b();
        ((R5.B) AbstractC0905q.l(this.f20874d)).d();
    }

    @Override // R5.z
    public final void a(Bundle bundle) {
        while (!this.f20878h.isEmpty()) {
            f((AbstractC1514b) this.f20878h.remove());
        }
        this.f20873c.d(bundle);
    }

    @Override // R5.z
    public final void b(C0838b c0838b) {
        if (!this.f20883m.j(this.f20876f, c0838b.d())) {
            v();
        }
        if (this.f20879i) {
            return;
        }
        this.f20873c.c(c0838b);
        this.f20873c.a();
    }

    @Override // Q5.f
    public final C0838b blockingConnect() {
        boolean z10 = true;
        AbstractC0905q.o(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        this.f20872b.lock();
        try {
            if (this.f20875e >= 0) {
                if (this.f20892v == null) {
                    z10 = false;
                }
                AbstractC0905q.o(z10, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.f20892v;
                if (num == null) {
                    this.f20892v = Integer.valueOf(q(this.f20885o.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            w(((Integer) AbstractC0905q.l(this.f20892v)).intValue());
            this.f20873c.b();
            C0838b c0838bA = ((R5.B) AbstractC0905q.l(this.f20874d)).a();
            this.f20872b.unlock();
            return c0838bA;
        } catch (Throwable th) {
            this.f20872b.unlock();
            throw th;
        }
    }

    @Override // R5.z
    public final void c(int i10, boolean z10) {
        if (i10 == 1) {
            if (!z10 && !this.f20879i) {
                this.f20879i = true;
                if (this.f20884n == null && !X5.d.a()) {
                    try {
                        this.f20884n = this.f20883m.u(this.f20876f.getApplicationContext(), new C(this));
                    } catch (SecurityException unused) {
                    }
                }
                B b10 = this.f20882l;
                b10.sendMessageDelayed(b10.obtainMessage(1), this.f20880j);
                B b11 = this.f20882l;
                b11.sendMessageDelayed(b11.obtainMessage(2), this.f20881k);
            }
            i10 = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f20894x.f20958a.toArray(new BasePendingResult[0])) {
            basePendingResult.f(X.f20957c);
        }
        this.f20873c.e(i10);
        this.f20873c.a();
        if (i10 == 2) {
            x();
        }
    }

    @Override // Q5.f
    public final void connect() {
        this.f20872b.lock();
        try {
            int i10 = 2;
            boolean z10 = false;
            if (this.f20875e >= 0) {
                AbstractC0905q.o(this.f20892v != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.f20892v;
                if (num == null) {
                    this.f20892v = Integer.valueOf(q(this.f20885o.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            int iIntValue = ((Integer) AbstractC0905q.l(this.f20892v)).intValue();
            this.f20872b.lock();
            try {
                if (iIntValue != 3 && iIntValue != 1) {
                    if (iIntValue != 2) {
                        i10 = iIntValue;
                    }
                    AbstractC0905q.b(z10, "Illegal sign-in mode: " + i10);
                    w(i10);
                    x();
                    this.f20872b.unlock();
                    return;
                }
                i10 = iIntValue;
                AbstractC0905q.b(z10, "Illegal sign-in mode: " + i10);
                w(i10);
                x();
                this.f20872b.unlock();
                return;
            } finally {
                this.f20872b.unlock();
            }
            z10 = true;
        } catch (Throwable th) {
            this.f20872b.unlock();
            throw th;
        }
    }

    @Override // Q5.f
    public final void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f20876f);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.f20879i);
        printWriter.append(" mWorkQueue.size()=").print(this.f20878h.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.f20894x.f20958a.size());
        R5.B b10 = this.f20874d;
        if (b10 != null) {
            b10.h(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // Q5.f
    public final void disconnect() {
        this.f20872b.lock();
        try {
            this.f20894x.b();
            R5.B b10 = this.f20874d;
            if (b10 != null) {
                b10.g();
            }
            this.f20890t.c();
            for (AbstractC1514b abstractC1514b : this.f20878h) {
                abstractC1514b.o(null);
                abstractC1514b.d();
            }
            this.f20878h.clear();
            if (this.f20874d != null) {
                v();
                this.f20873c.a();
            }
        } finally {
            this.f20872b.unlock();
        }
    }

    @Override // Q5.f
    public final AbstractC1514b e(AbstractC1514b abstractC1514b) {
        Q5.a aVarQ = abstractC1514b.q();
        AbstractC0905q.b(this.f20885o.containsKey(abstractC1514b.r()), "GoogleApiClient is not configured to use " + (aVarQ != null ? aVarQ.d() : "the API") + " required for this call.");
        this.f20872b.lock();
        try {
            R5.B b10 = this.f20874d;
            if (b10 == null) {
                this.f20878h.add(abstractC1514b);
            } else {
                abstractC1514b = b10.i(abstractC1514b);
            }
            return abstractC1514b;
        } finally {
            this.f20872b.unlock();
        }
    }

    @Override // Q5.f
    public final AbstractC1514b f(AbstractC1514b abstractC1514b) {
        Map map = this.f20885o;
        Q5.a aVarQ = abstractC1514b.q();
        AbstractC0905q.b(map.containsKey(abstractC1514b.r()), "GoogleApiClient is not configured to use " + (aVarQ != null ? aVarQ.d() : "the API") + " required for this call.");
        this.f20872b.lock();
        try {
            R5.B b10 = this.f20874d;
            if (b10 == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if (this.f20879i) {
                this.f20878h.add(abstractC1514b);
                while (!this.f20878h.isEmpty()) {
                    AbstractC1514b abstractC1514b2 = (AbstractC1514b) this.f20878h.remove();
                    this.f20894x.a(abstractC1514b2);
                    abstractC1514b2.v(Status.f20847h);
                }
            } else {
                abstractC1514b = b10.k(abstractC1514b);
            }
            this.f20872b.unlock();
            return abstractC1514b;
        } catch (Throwable th) {
            this.f20872b.unlock();
            throw th;
        }
    }

    @Override // Q5.f
    public final Q5.a.f h(Q5.a.c cVar) {
        Q5.a.f fVar = (Q5.a.f) this.f20885o.get(cVar);
        AbstractC0905q.m(fVar, "Appropriate Api was not requested.");
        return fVar;
    }

    @Override // Q5.f
    public final Context i() {
        return this.f20876f;
    }

    @Override // Q5.f
    public final Looper j() {
        return this.f20877g;
    }

    @Override // Q5.f
    public final boolean k() {
        R5.B b10 = this.f20874d;
        return b10 != null && b10.j();
    }

    @Override // Q5.f
    public final boolean l(InterfaceC0859l interfaceC0859l) {
        R5.B b10 = this.f20874d;
        return b10 != null && b10.e(interfaceC0859l);
    }

    @Override // Q5.f
    public final void m() {
        R5.B b10 = this.f20874d;
        if (b10 != null) {
            b10.f();
        }
    }

    @Override // Q5.f
    public final void n(Q5.f.c cVar) {
        this.f20873c.g(cVar);
    }

    @Override // Q5.f
    public final void o(Q5.f.c cVar) {
        this.f20873c.h(cVar);
    }

    final String r() {
        StringWriter stringWriter = new StringWriter();
        d("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    final boolean v() {
        if (!this.f20879i) {
            return false;
        }
        this.f20879i = false;
        this.f20882l.removeMessages(2);
        this.f20882l.removeMessages(1);
        R5.y yVar = this.f20884n;
        if (yVar != null) {
            yVar.b();
            this.f20884n = null;
        }
        return true;
    }
}
