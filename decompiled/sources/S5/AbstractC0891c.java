package S5;

import P5.C0838b;
import P5.C0840d;
import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: S5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0891c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f7104e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    y0 f7106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f7107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Looper f7108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC0897i f7109j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final P5.i f7110k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Handler f7111l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private InterfaceC0901m f7114o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected InterfaceC0150c f7115p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IInterface f7116q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private k0 f7118s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f7120u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b f7121v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f7122w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f7123x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile String f7124y;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final C0840d[] f7096E = new C0840d[0];

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String[] f7095D = {"service_esmobile", "service_googleme"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile String f7105f = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f7112m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f7113n = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList f7117r = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f7119t = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C0838b f7125z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f7097A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private volatile n0 f7098B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected AtomicInteger f7099C = new AtomicInteger(0);

    /* JADX INFO: renamed from: S5.c$a */
    public interface a {
        void b(Bundle bundle);

        void c(int i10);
    }

    /* JADX INFO: renamed from: S5.c$b */
    public interface b {
        void a(C0838b c0838b);
    }

    /* JADX INFO: renamed from: S5.c$c, reason: collision with other inner class name */
    public interface InterfaceC0150c {
        void c(C0838b c0838b);
    }

    /* JADX INFO: renamed from: S5.c$d */
    protected class d implements InterfaceC0150c {
        public d() {
        }

        @Override // S5.AbstractC0891c.InterfaceC0150c
        public final void c(C0838b c0838b) {
            if (c0838b.w()) {
                AbstractC0891c abstractC0891c = AbstractC0891c.this;
                abstractC0891c.p(null, abstractC0891c.E());
            } else if (AbstractC0891c.this.f7121v != null) {
                AbstractC0891c.this.f7121v.a(c0838b);
            }
        }
    }

    /* JADX INFO: renamed from: S5.c$e */
    public interface e {
        void a();
    }

    protected AbstractC0891c(Context context, Looper looper, AbstractC0897i abstractC0897i, P5.i iVar, int i10, a aVar, b bVar, String str) {
        AbstractC0905q.m(context, "Context must not be null");
        this.f7107h = context;
        AbstractC0905q.m(looper, "Looper must not be null");
        this.f7108i = looper;
        AbstractC0905q.m(abstractC0897i, "Supervisor must not be null");
        this.f7109j = abstractC0897i;
        AbstractC0905q.m(iVar, "API availability must not be null");
        this.f7110k = iVar;
        this.f7111l = new h0(this, looper);
        this.f7122w = i10;
        this.f7120u = aVar;
        this.f7121v = bVar;
        this.f7123x = str;
    }

    static /* bridge */ /* synthetic */ void d0(AbstractC0891c abstractC0891c, n0 n0Var) {
        abstractC0891c.f7098B = n0Var;
        if (abstractC0891c.T()) {
            C0894f c0894f = n0Var.f7204d;
            r.b().c(c0894f == null ? null : c0894f.x());
        }
    }

    static /* bridge */ /* synthetic */ void e0(AbstractC0891c abstractC0891c, int i10) {
        int i11;
        int i12;
        synchronized (abstractC0891c.f7112m) {
            i11 = abstractC0891c.f7119t;
        }
        if (i11 == 3) {
            abstractC0891c.f7097A = true;
            i12 = 5;
        } else {
            i12 = 4;
        }
        Handler handler = abstractC0891c.f7111l;
        handler.sendMessage(handler.obtainMessage(i12, abstractC0891c.f7099C.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean h0(AbstractC0891c abstractC0891c, int i10, int i11, IInterface iInterface) {
        synchronized (abstractC0891c.f7112m) {
            try {
                if (abstractC0891c.f7119t != i10) {
                    return false;
                }
                abstractC0891c.j0(i11, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean i0(AbstractC0891c abstractC0891c) {
        if (abstractC0891c.f7097A || TextUtils.isEmpty(abstractC0891c.G()) || TextUtils.isEmpty(abstractC0891c.D())) {
            return false;
        }
        try {
            Class.forName(abstractC0891c.G());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0(int i10, IInterface iInterface) {
        y0 y0Var;
        AbstractC0905q.a((i10 == 4) == (iInterface != null));
        synchronized (this.f7112m) {
            try {
                this.f7119t = i10;
                this.f7116q = iInterface;
                if (i10 == 1) {
                    k0 k0Var = this.f7118s;
                    if (k0Var != null) {
                        AbstractC0897i abstractC0897i = this.f7109j;
                        String strB = this.f7106g.b();
                        AbstractC0905q.l(strB);
                        abstractC0897i.f(strB, this.f7106g.a(), 4225, k0Var, Y(), this.f7106g.c());
                        this.f7118s = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    k0 k0Var2 = this.f7118s;
                    if (k0Var2 != null && (y0Var = this.f7106g) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + y0Var.b() + " on " + y0Var.a());
                        AbstractC0897i abstractC0897i2 = this.f7109j;
                        String strB2 = this.f7106g.b();
                        AbstractC0905q.l(strB2);
                        abstractC0897i2.f(strB2, this.f7106g.a(), 4225, k0Var2, Y(), this.f7106g.c());
                        this.f7099C.incrementAndGet();
                    }
                    k0 k0Var3 = new k0(this, this.f7099C.get());
                    this.f7118s = k0Var3;
                    y0 y0Var2 = (this.f7119t != 3 || D() == null) ? new y0(I(), H(), false, 4225, K()) : new y0(A().getPackageName(), D(), true, 4225, false);
                    this.f7106g = y0Var2;
                    if (y0Var2.c() && n() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f7106g.b())));
                    }
                    AbstractC0897i abstractC0897i3 = this.f7109j;
                    String strB3 = this.f7106g.b();
                    AbstractC0905q.l(strB3);
                    if (!abstractC0897i3.g(new r0(strB3, this.f7106g.a(), 4225, this.f7106g.c()), k0Var3, Y(), y())) {
                        Log.w("GmsClient", "unable to connect to service: " + this.f7106g.b() + " on " + this.f7106g.a());
                        f0(16, null, this.f7099C.get());
                    }
                } else if (i10 == 4) {
                    AbstractC0905q.l(iInterface);
                    M(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Context A() {
        return this.f7107h;
    }

    public int B() {
        return this.f7122w;
    }

    protected Bundle C() {
        return new Bundle();
    }

    protected String D() {
        return null;
    }

    protected abstract Set E();

    public final IInterface F() {
        IInterface iInterface;
        synchronized (this.f7112m) {
            try {
                if (this.f7119t == 5) {
                    throw new DeadObjectException();
                }
                t();
                iInterface = this.f7116q;
                AbstractC0905q.m(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    protected abstract String G();

    protected abstract String H();

    protected String I() {
        return "com.google.android.gms";
    }

    public C0894f J() {
        n0 n0Var = this.f7098B;
        if (n0Var == null) {
            return null;
        }
        return n0Var.f7204d;
    }

    protected boolean K() {
        return n() >= 211700000;
    }

    public boolean L() {
        return this.f7098B != null;
    }

    protected void M(IInterface iInterface) {
        this.f7102c = System.currentTimeMillis();
    }

    protected void N(C0838b c0838b) {
        this.f7103d = c0838b.d();
        this.f7104e = System.currentTimeMillis();
    }

    protected void O(int i10) {
        this.f7100a = i10;
        this.f7101b = System.currentTimeMillis();
    }

    protected void P(int i10, IBinder iBinder, Bundle bundle, int i11) {
        this.f7111l.sendMessage(this.f7111l.obtainMessage(1, i11, -1, new l0(this, i10, iBinder, bundle)));
    }

    public boolean Q() {
        return false;
    }

    public void R(String str) {
        this.f7124y = str;
    }

    public void S(int i10) {
        this.f7111l.sendMessage(this.f7111l.obtainMessage(6, this.f7099C.get(), i10));
    }

    public boolean T() {
        return false;
    }

    protected final String Y() {
        String str = this.f7123x;
        return str == null ? this.f7107h.getClass().getName() : str;
    }

    public boolean b() {
        return false;
    }

    public void c(String str) {
        this.f7105f = str;
        disconnect();
    }

    public boolean d() {
        boolean z10;
        synchronized (this.f7112m) {
            int i10 = this.f7119t;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    public void disconnect() {
        this.f7099C.incrementAndGet();
        synchronized (this.f7117r) {
            try {
                int size = this.f7117r.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((i0) this.f7117r.get(i10)).d();
                }
                this.f7117r.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f7113n) {
            this.f7114o = null;
        }
        j0(1, null);
    }

    public String e() {
        y0 y0Var;
        if (!isConnected() || (y0Var = this.f7106g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return y0Var.a();
    }

    protected final void f0(int i10, Bundle bundle, int i11) {
        this.f7111l.sendMessage(this.f7111l.obtainMessage(7, i11, -1, new m0(this, i10, null)));
    }

    public boolean g() {
        return true;
    }

    public void h(InterfaceC0150c interfaceC0150c) {
        AbstractC0905q.m(interfaceC0150c, "Connection progress callbacks cannot be null.");
        this.f7115p = interfaceC0150c;
        j0(2, null);
    }

    public boolean isConnected() {
        boolean z10;
        synchronized (this.f7112m) {
            z10 = this.f7119t == 4;
        }
        return z10;
    }

    public boolean j() {
        return false;
    }

    public void m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i10;
        IInterface iInterface;
        InterfaceC0901m interfaceC0901m;
        synchronized (this.f7112m) {
            i10 = this.f7119t;
            iInterface = this.f7116q;
        }
        synchronized (this.f7113n) {
            interfaceC0901m = this.f7114o;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i10 == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i10 == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i10 == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i10 == 4) {
            printWriter.print("CONNECTED");
        } else if (i10 != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) G()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (interfaceC0901m == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(interfaceC0901m.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f7102c > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j10 = this.f7102c;
            printWriterAppend.println(j10 + " " + simpleDateFormat.format(new Date(j10)));
        }
        if (this.f7101b > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i11 = this.f7100a;
            if (i11 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i11 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i11 != 3) {
                printWriter.append((CharSequence) String.valueOf(i11));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j11 = this.f7101b;
            printWriterAppend2.println(j11 + " " + simpleDateFormat.format(new Date(j11)));
        }
        if (this.f7104e > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) Q5.c.a(this.f7103d));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j12 = this.f7104e;
            printWriterAppend3.println(j12 + " " + simpleDateFormat.format(new Date(j12)));
        }
    }

    public abstract int n();

    public final C0840d[] o() {
        n0 n0Var = this.f7098B;
        if (n0Var == null) {
            return null;
        }
        return n0Var.f7202b;
    }

    public void p(InterfaceC0899k interfaceC0899k, Set set) {
        Bundle bundleC = C();
        String str = this.f7124y;
        int i10 = P5.i.f5757a;
        Scope[] scopeArr = C0895g.f7155o;
        Bundle bundle = new Bundle();
        int i11 = this.f7122w;
        C0840d[] c0840dArr = C0895g.f7156p;
        C0895g c0895g = new C0895g(6, i11, i10, null, null, scopeArr, bundle, null, c0840dArr, c0840dArr, true, 0, false, str);
        c0895g.f7160d = this.f7107h.getPackageName();
        c0895g.f7163g = bundleC;
        if (set != null) {
            c0895g.f7162f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (j()) {
            Account accountW = w();
            if (accountW == null) {
                accountW = new Account("<<default account>>", "com.google");
            }
            c0895g.f7164h = accountW;
            if (interfaceC0899k != null) {
                c0895g.f7161e = interfaceC0899k.asBinder();
            }
        } else if (Q()) {
            c0895g.f7164h = w();
        }
        c0895g.f7165i = f7096E;
        c0895g.f7166j = x();
        if (T()) {
            c0895g.f7169m = true;
        }
        try {
            synchronized (this.f7113n) {
                try {
                    InterfaceC0901m interfaceC0901m = this.f7114o;
                    if (interfaceC0901m != null) {
                        interfaceC0901m.E(new j0(this, this.f7099C.get()), c0895g);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            S(3);
        } catch (RemoteException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            P(8, null, null, this.f7099C.get());
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            P(8, null, null, this.f7099C.get());
        }
    }

    public String q() {
        return this.f7105f;
    }

    public void r(e eVar) {
        eVar.a();
    }

    public Intent s() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    protected final void t() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract IInterface u(IBinder iBinder);

    protected boolean v() {
        return false;
    }

    public abstract Account w();

    public C0840d[] x() {
        return f7096E;
    }

    protected abstract Executor y();

    public Bundle z() {
        return null;
    }
}
