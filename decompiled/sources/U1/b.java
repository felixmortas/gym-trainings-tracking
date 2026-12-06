package U1;

import T1.k;
import V1.c;
import V1.d;
import V1.e;
import X1.n;
import Y1.m;
import Y1.u;
import Y1.x;
import Z1.r;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.impl.E;
import androidx.work.impl.InterfaceC1273e;
import androidx.work.impl.t;
import androidx.work.impl.v;
import androidx.work.impl.w;
import com.amazon.a.a.o.b.f;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class b implements t, c, InterfaceC1273e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f7835j = k.i("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f7837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f7838c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f7840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7841f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Boolean f7844i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f7839d = new HashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f7843h = new w();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f7842g = new Object();

    public b(Context context, androidx.work.a aVar, n nVar, E e10) {
        this.f7836a = context;
        this.f7837b = e10;
        this.f7838c = new e(nVar, this);
        this.f7840e = new a(this, aVar.k());
    }

    private void g() {
        this.f7844i = Boolean.valueOf(r.b(this.f7836a, this.f7837b.o()));
    }

    private void h() {
        if (this.f7841f) {
            return;
        }
        this.f7837b.s().g(this);
        this.f7841f = true;
    }

    private void i(m mVar) {
        synchronized (this.f7842g) {
            try {
                for (u uVar : this.f7839d) {
                    if (x.a(uVar).equals(mVar)) {
                        k.e().a(f7835j, "Stopping tracking for " + mVar);
                        this.f7839d.remove(uVar);
                        this.f7838c.a(this.f7839d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // V1.c
    public void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m mVarA = x.a((u) it.next());
            k.e().a(f7835j, "Constraints not met: Cancelling work ID " + mVarA);
            v vVarB = this.f7843h.b(mVarA);
            if (vVarB != null) {
                this.f7837b.E(vVarB);
            }
        }
    }

    @Override // androidx.work.impl.t
    public void b(String str) {
        if (this.f7844i == null) {
            g();
        }
        if (!this.f7844i.booleanValue()) {
            k.e().f(f7835j, "Ignoring schedule request in non-main process");
            return;
        }
        h();
        k.e().a(f7835j, "Cancelling work ID " + str);
        a aVar = this.f7840e;
        if (aVar != null) {
            aVar.b(str);
        }
        Iterator it = this.f7843h.c(str).iterator();
        while (it.hasNext()) {
            this.f7837b.E((v) it.next());
        }
    }

    @Override // androidx.work.impl.t
    public boolean c() {
        return false;
    }

    @Override // androidx.work.impl.InterfaceC1273e
    public void d(m mVar, boolean z10) {
        this.f7843h.b(mVar);
        i(mVar);
    }

    @Override // V1.c
    public void e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m mVarA = x.a((u) it.next());
            if (!this.f7843h.a(mVarA)) {
                k.e().a(f7835j, "Constraints met: Scheduling work ID " + mVarA);
                this.f7837b.B(this.f7843h.d(mVarA));
            }
        }
    }

    @Override // androidx.work.impl.t
    public void f(u... uVarArr) {
        if (this.f7844i == null) {
            g();
        }
        if (!this.f7844i.booleanValue()) {
            k.e().f(f7835j, "Ignoring schedule request in a secondary process");
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (u uVar : uVarArr) {
            if (!this.f7843h.a(x.a(uVar))) {
                long jC = uVar.c();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (uVar.f9709b == T1.u.ENQUEUED) {
                    if (jCurrentTimeMillis < jC) {
                        a aVar = this.f7840e;
                        if (aVar != null) {
                            aVar.a(uVar);
                        }
                    } else if (uVar.h()) {
                        if (uVar.f9717j.h()) {
                            k.e().a(f7835j, "Ignoring " + uVar + ". Requires device idle.");
                        } else if (uVar.f9717j.e()) {
                            k.e().a(f7835j, "Ignoring " + uVar + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(uVar);
                            hashSet2.add(uVar.f9708a);
                        }
                    } else if (!this.f7843h.a(x.a(uVar))) {
                        k.e().a(f7835j, "Starting work for " + uVar.f9708a);
                        this.f7837b.B(this.f7843h.e(uVar));
                    }
                }
            }
        }
        synchronized (this.f7842g) {
            try {
                if (!hashSet.isEmpty()) {
                    k.e().a(f7835j, "Starting tracking for " + TextUtils.join(f.f17904a, hashSet2));
                    this.f7839d.addAll(hashSet);
                    this.f7838c.a(this.f7839d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
