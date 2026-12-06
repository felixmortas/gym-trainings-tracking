package com.google.android.gms.common.api.internal;

import P5.C0838b;
import R5.InterfaceC0859l;
import S5.AbstractC0905q;
import S5.C0893e;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.revenuecat.purchases.common.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes2.dex */
public final class G implements R5.B, R5.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f20898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Condition f20899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f20900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final P5.i f20901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final F f20902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map f20903f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final C0893e f20905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Map f20906i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Q5.a.AbstractC0132a f20907j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile R5.s f20908m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f20910o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final D f20911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final R5.z f20912q;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map f20904g = new HashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C0838b f20909n = null;

    public G(Context context, D d10, Lock lock, Looper looper, P5.i iVar, Map map, C0893e c0893e, Map map2, Q5.a.AbstractC0132a abstractC0132a, ArrayList arrayList, R5.z zVar) {
        this.f20900c = context;
        this.f20898a = lock;
        this.f20901d = iVar;
        this.f20903f = map;
        this.f20905h = c0893e;
        this.f20906i = map2;
        this.f20907j = abstractC0132a;
        this.f20911p = d10;
        this.f20912q = zVar;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((R5.I) arrayList.get(i10)).d(this);
        }
        this.f20902e = new F(this, looper);
        this.f20899b = lock.newCondition();
        this.f20908m = new C1537z(this);
    }

    @Override // R5.B
    public final C0838b a() {
        d();
        while (this.f20908m instanceof C1536y) {
            try {
                this.f20899b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new C0838b(15, null);
            }
        }
        if (this.f20908m instanceof C1526n) {
            return C0838b.f5742e;
        }
        C0838b c0838b = this.f20909n;
        return c0838b != null ? c0838b : new C0838b(13, null);
    }

    @Override // R5.InterfaceC0851d
    public final void b(Bundle bundle) {
        this.f20898a.lock();
        try {
            this.f20908m.a(bundle);
        } finally {
            this.f20898a.unlock();
        }
    }

    @Override // R5.InterfaceC0851d
    public final void c(int i10) {
        this.f20898a.lock();
        try {
            this.f20908m.e(i10);
        } finally {
            this.f20898a.unlock();
        }
    }

    @Override // R5.B
    public final void d() {
        this.f20908m.d();
    }

    @Override // R5.B
    public final boolean e(InterfaceC0859l interfaceC0859l) {
        return false;
    }

    @Override // R5.B
    public final void f() {
    }

    @Override // R5.B
    public final void g() {
        if (this.f20908m.g()) {
            this.f20904g.clear();
        }
    }

    @Override // R5.B
    public final void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.f20908m);
        for (Q5.a aVar : this.f20906i.keySet()) {
            String strValueOf = String.valueOf(str);
            printWriter.append((CharSequence) str).append((CharSequence) aVar.d()).println(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
            ((Q5.a.f) AbstractC0905q.l((Q5.a.f) this.f20903f.get(aVar.b()))).m(strValueOf.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // R5.B
    public final AbstractC1514b i(AbstractC1514b abstractC1514b) {
        abstractC1514b.l();
        this.f20908m.f(abstractC1514b);
        return abstractC1514b;
    }

    @Override // R5.J
    public final void i0(C0838b c0838b, Q5.a aVar, boolean z10) {
        this.f20898a.lock();
        try {
            this.f20908m.c(c0838b, aVar, z10);
        } finally {
            this.f20898a.unlock();
        }
    }

    @Override // R5.B
    public final boolean j() {
        return this.f20908m instanceof C1526n;
    }

    @Override // R5.B
    public final AbstractC1514b k(AbstractC1514b abstractC1514b) {
        abstractC1514b.l();
        return this.f20908m.h(abstractC1514b);
    }

    final void n() {
        this.f20898a.lock();
        try {
            this.f20911p.v();
            this.f20908m = new C1526n(this);
            this.f20908m.b();
            this.f20899b.signalAll();
        } finally {
            this.f20898a.unlock();
        }
    }

    final void o() throws Throwable {
        G g10;
        this.f20898a.lock();
        try {
            g10 = this;
            try {
                g10.f20908m = new C1536y(g10, this.f20905h, this.f20906i, this.f20901d, this.f20907j, this.f20898a, this.f20900c);
                g10.f20908m.b();
                g10.f20899b.signalAll();
                g10.f20898a.unlock();
            } catch (Throwable th) {
                th = th;
                g10.f20898a.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            g10 = this;
        }
    }

    final void p(C0838b c0838b) {
        this.f20898a.lock();
        try {
            this.f20909n = c0838b;
            this.f20908m = new C1537z(this);
            this.f20908m.b();
            this.f20899b.signalAll();
        } finally {
            this.f20898a.unlock();
        }
    }

    final void q(E e10) {
        F f10 = this.f20902e;
        f10.sendMessage(f10.obtainMessage(1, e10));
    }

    final void r(RuntimeException runtimeException) {
        F f10 = this.f20902e;
        f10.sendMessage(f10.obtainMessage(2, runtimeException));
    }
}
