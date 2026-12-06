package androidx.work.impl.background.systemalarm;

import T1.k;
import X1.n;
import Y1.m;
import Y1.u;
import Y1.x;
import Z1.D;
import android.content.Context;
import android.os.PowerManager;
import androidx.work.impl.v;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class f implements V1.c, D.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f16602m = k.i("DelayMetCommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f16605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f16606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final V1.e f16607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f16608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f16610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f16611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PowerManager.WakeLock f16612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f16613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final v f16614l;

    f(Context context, int i10, g gVar, v vVar) {
        this.f16603a = context;
        this.f16604b = i10;
        this.f16606d = gVar;
        this.f16605c = vVar.a();
        this.f16614l = vVar;
        n nVarU = gVar.g().u();
        this.f16610h = gVar.f().b();
        this.f16611i = gVar.f().a();
        this.f16607e = new V1.e(nVarU, this);
        this.f16613k = false;
        this.f16609g = 0;
        this.f16608f = new Object();
    }

    private void f() {
        synchronized (this.f16608f) {
            try {
                this.f16607e.reset();
                this.f16606d.h().b(this.f16605c);
                PowerManager.WakeLock wakeLock = this.f16612j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    k.e().a(f16602m, "Releasing wakelock " + this.f16612j + "for WorkSpec " + this.f16605c);
                    this.f16612j.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f16609g != 0) {
            k.e().a(f16602m, "Already started work for " + this.f16605c);
            return;
        }
        this.f16609g = 1;
        k.e().a(f16602m, "onAllConstraintsMet for " + this.f16605c);
        if (this.f16606d.e().n(this.f16614l)) {
            this.f16606d.h().a(this.f16605c, HTTPTimeoutManager.TIMEOUT_RESET_INTERVAL_MS, this);
        } else {
            f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        String strB = this.f16605c.b();
        if (this.f16609g >= 2) {
            k.e().a(f16602m, "Already stopped work for " + strB);
            return;
        }
        this.f16609g = 2;
        k kVarE = k.e();
        String str = f16602m;
        kVarE.a(str, "Stopping work for WorkSpec " + strB);
        this.f16611i.execute(new g.b(this.f16606d, b.f(this.f16603a, this.f16605c), this.f16604b));
        if (!this.f16606d.e().k(this.f16605c.b())) {
            k.e().a(str, "Processor does not have WorkSpec " + strB + ". No need to reschedule");
            return;
        }
        k.e().a(str, "WorkSpec " + strB + " needs to be rescheduled");
        this.f16611i.execute(new g.b(this.f16606d, b.e(this.f16603a, this.f16605c), this.f16604b));
    }

    @Override // V1.c
    public void a(List list) {
        this.f16610h.execute(new d(this));
    }

    @Override // Z1.D.a
    public void b(m mVar) {
        k.e().a(f16602m, "Exceeded time limits on execution for " + mVar);
        this.f16610h.execute(new d(this));
    }

    @Override // V1.c
    public void e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (x.a((u) it.next()).equals(this.f16605c)) {
                this.f16610h.execute(new Runnable() { // from class: androidx.work.impl.background.systemalarm.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16601a.i();
                    }
                });
                return;
            }
        }
    }

    void g() {
        String strB = this.f16605c.b();
        this.f16612j = Z1.x.b(this.f16603a, strB + " (" + this.f16604b + ")");
        k kVarE = k.e();
        String str = f16602m;
        kVarE.a(str, "Acquiring wakelock " + this.f16612j + "for WorkSpec " + strB);
        this.f16612j.acquire();
        u uVarI = this.f16606d.g().v().J().i(strB);
        if (uVarI == null) {
            this.f16610h.execute(new d(this));
            return;
        }
        boolean zH = uVarI.h();
        this.f16613k = zH;
        if (zH) {
            this.f16607e.a(Collections.singletonList(uVarI));
            return;
        }
        k.e().a(str, "No constraints for " + strB);
        e(Collections.singletonList(uVarI));
    }

    void h(boolean z10) {
        k.e().a(f16602m, "onExecuted " + this.f16605c + ", " + z10);
        f();
        if (z10) {
            this.f16611i.execute(new g.b(this.f16606d, b.e(this.f16603a, this.f16605c), this.f16604b));
        }
        if (this.f16613k) {
            this.f16611i.execute(new g.b(this.f16606d, b.a(this.f16603a), this.f16604b));
        }
    }
}
