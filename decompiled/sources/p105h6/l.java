package p105h6;

import S5.AbstractC0905q;
import android.content.Context;
import android.location.Location;
import android.support.v4.media.session.b;
import com.google.android.gms.common.api.internal.C1516d;
import com.google.android.gms.location.LocationRequest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f29376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f29377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29378c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f29379d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f29380e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f29381f = new HashMap();

    public l(Context context, s sVar) {
        this.f29377b = context;
        this.f29376a = sVar;
    }

    public final Location a(String str) {
        ((w) this.f29376a).f29402a.t();
        return ((w) this.f29376a).a().s(str);
    }

    public final Location b() {
        ((w) this.f29376a).f29402a.t();
        return ((w) this.f29376a).a().B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(LocationRequest locationRequest, C1516d c1516d, g gVar) {
        k kVar;
        k kVar2;
        ((w) this.f29376a).f29402a.t();
        C1516d.a aVarB = c1516d.b();
        if (aVarB == null) {
            kVar2 = null;
        } else {
            synchronized (this.f29379d) {
                try {
                    kVar = (k) this.f29379d.get(aVarB);
                    if (kVar == null) {
                        kVar = new k(c1516d);
                    }
                    this.f29379d.put(aVarB, kVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            kVar2 = kVar;
        }
        if (kVar2 == null) {
            return;
        }
        ((w) this.f29376a).a().q(new q(1, o.d(null, locationRequest), kVar2, null, null, gVar));
    }

    public final void d(C1516d.a aVar, g gVar) {
        ((w) this.f29376a).f29402a.t();
        AbstractC0905q.m(aVar, "Invalid null listener key");
        synchronized (this.f29379d) {
            try {
                k kVar = (k) this.f29379d.remove(aVar);
                if (kVar != null) {
                    kVar.j();
                    ((w) this.f29376a).a().q(q.d(kVar, gVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(boolean z10) {
        ((w) this.f29376a).f29402a.t();
        ((w) this.f29376a).a().k0(z10);
        this.f29378c = z10;
    }

    public final void f() {
        synchronized (this.f29379d) {
            try {
                for (k kVar : this.f29379d.values()) {
                    if (kVar != null) {
                        ((w) this.f29376a).a().q(q.d(kVar, null));
                    }
                }
                this.f29379d.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f29381f) {
            try {
                Iterator it = this.f29381f.values().iterator();
                while (it.hasNext()) {
                    b.a(it.next());
                }
                this.f29381f.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f29380e) {
            try {
                Iterator it2 = this.f29380e.values().iterator();
                while (it2.hasNext()) {
                    b.a(it2.next());
                }
                this.f29380e.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void g() {
        if (this.f29378c) {
            e(false);
        }
    }
}
