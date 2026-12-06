package F1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f2150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f2151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f2152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o.c f2154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k f2155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j f2156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f2157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ServiceConnection f2158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f2159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Runnable f2160l;

    public static final class a extends o.c {
        a(String[] strArr) {
            super(strArr);
        }

        @Override // F1.o.c
        public boolean b() {
            return true;
        }

        @Override // F1.o.c
        public void c(Set tables) {
            kotlin.jvm.internal.q.g(tables, "tables");
            if (r.this.j().get()) {
                return;
            }
            try {
                k kVarH = r.this.h();
                if (kVarH != null) {
                    int iC = r.this.c();
                    Object[] array = tables.toArray(new String[0]);
                    kotlin.jvm.internal.q.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    kVarH.I(iC, (String[]) array);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    public static final class b extends j.a {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(r this$0, String[] tables) {
            kotlin.jvm.internal.q.g(this$0, "this$0");
            kotlin.jvm.internal.q.g(tables, "$tables");
            this$0.e().j((String[]) Arrays.copyOf(tables, tables.length));
        }

        @Override // F1.j
        public void n(final String[] tables) {
            kotlin.jvm.internal.q.g(tables, "tables");
            Executor executorD = r.this.d();
            final r rVar = r.this;
            executorD.execute(new Runnable() { // from class: F1.s
                @Override // java.lang.Runnable
                public final void run() {
                    r.b.c(rVar, tables);
                }
            });
        }
    }

    public static final class c implements ServiceConnection {
        c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            kotlin.jvm.internal.q.g(name, "name");
            kotlin.jvm.internal.q.g(service, "service");
            r.this.m(k.a.a(service));
            r.this.d().execute(r.this.i());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            kotlin.jvm.internal.q.g(name, "name");
            r.this.d().execute(r.this.g());
            r.this.m(null);
        }
    }

    public r(Context context, String name, Intent serviceIntent, o invalidationTracker, Executor executor) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(serviceIntent, "serviceIntent");
        kotlin.jvm.internal.q.g(invalidationTracker, "invalidationTracker");
        kotlin.jvm.internal.q.g(executor, "executor");
        this.f2149a = name;
        this.f2150b = invalidationTracker;
        this.f2151c = executor;
        Context applicationContext = context.getApplicationContext();
        this.f2152d = applicationContext;
        this.f2156h = new b();
        this.f2157i = new AtomicBoolean(false);
        c cVar = new c();
        this.f2158j = cVar;
        this.f2159k = new Runnable() { // from class: F1.p
            @Override // java.lang.Runnable
            public final void run() {
                r.n(this.f2147a);
            }
        };
        this.f2160l = new Runnable() { // from class: F1.q
            @Override // java.lang.Runnable
            public final void run() {
                r.k(this.f2148a);
            }
        };
        Object[] array = invalidationTracker.h().keySet().toArray(new String[0]);
        kotlin.jvm.internal.q.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        l(new a((String[]) array));
        applicationContext.bindService(serviceIntent, cVar, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(r this$0) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        this$0.f2150b.m(this$0.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(r this$0) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        try {
            k kVar = this$0.f2155g;
            if (kVar != null) {
                this$0.f2153e = kVar.t(this$0.f2156h, this$0.f2149a);
                this$0.f2150b.b(this$0.f());
            }
        } catch (RemoteException e10) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
        }
    }

    public final int c() {
        return this.f2153e;
    }

    public final Executor d() {
        return this.f2151c;
    }

    public final o e() {
        return this.f2150b;
    }

    public final o.c f() {
        o.c cVar = this.f2154f;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.q.v("observer");
        return null;
    }

    public final Runnable g() {
        return this.f2160l;
    }

    public final k h() {
        return this.f2155g;
    }

    public final Runnable i() {
        return this.f2159k;
    }

    public final AtomicBoolean j() {
        return this.f2157i;
    }

    public final void l(o.c cVar) {
        kotlin.jvm.internal.q.g(cVar, "<set-?>");
        this.f2154f = cVar;
    }

    public final void m(k kVar) {
        this.f2155g = kVar;
    }
}
