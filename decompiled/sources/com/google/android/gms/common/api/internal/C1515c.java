package com.google.android.gms.common.api.internal;

import P5.C0838b;
import R5.C0849b;
import R5.InterfaceC0860m;
import S5.AbstractC0897i;
import S5.AbstractC0909v;
import S5.C0902n;
import S5.C0906s;
import S5.C0908u;
import S5.InterfaceC0910w;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.facebook.react.uimanager.Spacing;
import com.google.android.gms.common.api.Status;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p197o6.AbstractC2263i;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1515c implements Handler.Callback {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Status f20973p = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Status f20974q = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f20975r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static C1515c f20976s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0908u f20979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC0910w f20980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f20981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final P5.h f20982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final S5.L f20983g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Handler f20990n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile boolean f20991o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f20977a = 10000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20978b = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicInteger f20984h = new AtomicInteger(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f20985i = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f20986j = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C1523k f20987k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f20988l = new p242s.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f20989m = new p242s.b();

    private C1515c(Context context, Looper looper, P5.h hVar) {
        this.f20991o = true;
        this.f20981e = context;
        p063e6.l lVar = new p063e6.l(looper, this);
        this.f20990n = lVar;
        this.f20982f = hVar;
        this.f20983g = new S5.L(hVar);
        if (X5.g.a(context)) {
            this.f20991o = false;
        }
        lVar.sendMessage(lVar.obtainMessage(6));
    }

    public static void a() {
        synchronized (f20975r) {
            try {
                C1515c c1515c = f20976s;
                if (c1515c != null) {
                    c1515c.f20985i.incrementAndGet();
                    Handler handler = c1515c.f20990n;
                    handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status g(C0849b c0849b, C0838b c0838b) {
        return new Status(c0838b, "API: " + c0849b.b() + " is not available on this device. Connection failed with: " + String.valueOf(c0838b));
    }

    private final M h(Q5.e eVar) {
        Map map = this.f20986j;
        C0849b c0849bO = eVar.o();
        M m10 = (M) map.get(c0849bO);
        if (m10 == null) {
            m10 = new M(this, eVar);
            this.f20986j.put(c0849bO, m10);
        }
        if (m10.d()) {
            this.f20989m.add(c0849bO);
        }
        m10.E();
        return m10;
    }

    private final InterfaceC0910w i() {
        if (this.f20980d == null) {
            this.f20980d = AbstractC0909v.a(this.f20981e);
        }
        return this.f20980d;
    }

    private final void j() {
        C0908u c0908u = this.f20979c;
        if (c0908u != null) {
            if (c0908u.d() > 0 || e()) {
                i().e(c0908u);
            }
            this.f20979c = null;
        }
    }

    private final void k(p197o6.j jVar, int i10, Q5.e eVar) {
        S sB;
        if (i10 == 0 || (sB = S.b(this, i10, eVar.o())) == null) {
            return;
        }
        AbstractC2263i abstractC2263iA = jVar.a();
        final Handler handler = this.f20990n;
        handler.getClass();
        abstractC2263iA.b(new Executor() { // from class: R5.u
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, sB);
    }

    public static C1515c u(Context context) {
        C1515c c1515c;
        synchronized (f20975r) {
            try {
                if (f20976s == null) {
                    f20976s = new C1515c(context.getApplicationContext(), AbstractC0897i.c().getLooper(), P5.h.p());
                }
                c1515c = f20976s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1515c;
    }

    public final void A(Q5.e eVar, int i10, AbstractC1514b abstractC1514b) {
        this.f20990n.sendMessage(this.f20990n.obtainMessage(4, new R5.C(new Y(i10, abstractC1514b), this.f20985i.get(), eVar)));
    }

    public final void B(Q5.e eVar, int i10, AbstractC1518f abstractC1518f, p197o6.j jVar, InterfaceC0860m interfaceC0860m) {
        k(jVar, abstractC1518f.d(), eVar);
        this.f20990n.sendMessage(this.f20990n.obtainMessage(4, new R5.C(new Z(i10, abstractC1518f, jVar, interfaceC0860m), this.f20985i.get(), eVar)));
    }

    final void C(C0902n c0902n, int i10, long j10, int i11) {
        this.f20990n.sendMessage(this.f20990n.obtainMessage(18, new T(c0902n, i10, j10, i11)));
    }

    public final void D(C0838b c0838b, int i10) {
        if (f(c0838b, i10)) {
            return;
        }
        Handler handler = this.f20990n;
        handler.sendMessage(handler.obtainMessage(5, i10, 0, c0838b));
    }

    public final void E() {
        Handler handler = this.f20990n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void F(Q5.e eVar) {
        Handler handler = this.f20990n;
        handler.sendMessage(handler.obtainMessage(7, eVar));
    }

    public final void b(C1523k c1523k) {
        synchronized (f20975r) {
            try {
                if (this.f20987k != c1523k) {
                    this.f20987k = c1523k;
                    this.f20988l.clear();
                }
                this.f20988l.addAll(c1523k.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void c(C1523k c1523k) {
        synchronized (f20975r) {
            try {
                if (this.f20987k == c1523k) {
                    this.f20987k = null;
                    this.f20988l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean e() {
        if (this.f20978b) {
            return false;
        }
        C0906s c0906sA = S5.r.b().a();
        if (c0906sA != null && !c0906sA.o()) {
            return false;
        }
        int iA = this.f20983g.a(this.f20981e, 203400000);
        return iA == -1 || iA == 0;
    }

    final boolean f(C0838b c0838b, int i10) {
        return this.f20982f.z(this.f20981e, c0838b, i10);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ff  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01c1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01ff, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        M m10 = null;
        switch (i10) {
            case 1:
                this.f20977a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f20990n.removeMessages(12);
                for (C0849b c0849b : this.f20986j.keySet()) {
                    Handler handler = this.f20990n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c0849b), this.f20977a);
                }
                return true;
            case 2:
                android.support.v4.media.session.b.a(message.obj);
                throw null;
            case 3:
                for (M m11 : this.f20986j.values()) {
                    m11.D();
                    m11.E();
                }
                return true;
            case 4:
            case 8:
            case 13:
                R5.C c10 = (R5.C) message.obj;
                M mH = (M) this.f20986j.get(c10.f6420c.o());
                if (mH == null) {
                    mH = h(c10.f6420c);
                }
                if (!mH.d() || this.f20985i.get() == c10.f6419b) {
                    mH.F(c10.f6418a);
                } else {
                    c10.f6418a.a(f20973p);
                    mH.K();
                }
                return true;
            case 5:
                int i11 = message.arg1;
                C0838b c0838b = (C0838b) message.obj;
                for (M m12 : this.f20986j.values()) {
                    if (m12.s() == i11) {
                        m10 = m12;
                        if (m10 != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i11 + " while trying to fail enqueued calls.", new Exception());
                        } else if (c0838b.d() == 13) {
                            m10.h(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f20982f.f(c0838b.d()) + ": " + c0838b.j()));
                        } else {
                            m10.h(g(m10.f20922c, c0838b));
                        }
                        return true;
                    }
                }
                if (m10 != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i11 + " while trying to fail enqueued calls.", new Exception());
                } else if (c0838b.d() == 13) {
                    m10.h(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f20982f.f(c0838b.d()) + ": " + c0838b.j()));
                } else {
                    m10.h(g(m10.f20922c, c0838b));
                }
                return true;
            case 6:
                if (this.f20981e.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C1513a.c((Application) this.f20981e.getApplicationContext());
                    ComponentCallbacks2C1513a.b().a(new H(this));
                    if (!ComponentCallbacks2C1513a.b().e(true)) {
                        this.f20977a = 300000L;
                    }
                }
                return true;
            case 7:
                h((Q5.e) message.obj);
                return true;
            case Spacing.BLOCK /* 9 */:
                if (this.f20986j.containsKey(message.obj)) {
                    ((M) this.f20986j.get(message.obj)).J();
                }
                return true;
            case Spacing.BLOCK_END /* 10 */:
                Iterator it = this.f20989m.iterator();
                while (it.hasNext()) {
                    M m13 = (M) this.f20986j.remove((C0849b) it.next());
                    if (m13 != null) {
                        m13.K();
                    }
                }
                this.f20989m.clear();
                return true;
            case Spacing.BLOCK_START /* 11 */:
                if (this.f20986j.containsKey(message.obj)) {
                    ((M) this.f20986j.get(message.obj)).L();
                }
                return true;
            case 12:
                if (this.f20986j.containsKey(message.obj)) {
                    ((M) this.f20986j.get(message.obj)).e();
                }
                return true;
            case 14:
                android.support.v4.media.session.b.a(message.obj);
                throw null;
            case SentryLockReason.ANY /* 15 */:
                N n10 = (N) message.obj;
                if (this.f20986j.containsKey(n10.f20933a)) {
                    M.B((M) this.f20986j.get(n10.f20933a), n10);
                }
                return true;
            case 16:
                N n11 = (N) message.obj;
                if (this.f20986j.containsKey(n11.f20933a)) {
                    M.C((M) this.f20986j.get(n11.f20933a), n11);
                }
                return true;
            case 17:
                j();
                return true;
            case 18:
                T t10 = (T) message.obj;
                if (t10.f20952c == 0) {
                    i().e(new C0908u(t10.f20951b, Arrays.asList(t10.f20950a)));
                } else {
                    C0908u c0908u = this.f20979c;
                    if (c0908u != null) {
                        List listJ = c0908u.j();
                        if (c0908u.d() != t10.f20951b || (listJ != null && listJ.size() >= t10.f20953d)) {
                            this.f20990n.removeMessages(17);
                            j();
                        } else {
                            this.f20979c.o(t10.f20950a);
                        }
                    }
                    if (this.f20979c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(t10.f20950a);
                        this.f20979c = new C0908u(t10.f20951b, arrayList);
                        Handler handler2 = this.f20990n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), t10.f20952c);
                    }
                }
                return true;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.f20978b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i10);
                return false;
        }
    }

    public final int l() {
        return this.f20984h.getAndIncrement();
    }

    final M t(C0849b c0849b) {
        return (M) this.f20986j.get(c0849b);
    }
}
