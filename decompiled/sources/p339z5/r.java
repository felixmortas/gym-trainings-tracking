package p339z5;

import A5.AbstractC0694k;
import A5.InterfaceC0686c;
import A5.InterfaceC0687d;
import B5.b;
import C5.a;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p248s5.h;
import p248s5.i;
import p248s5.o;
import p261t5.e;
import p261t5.f;
import p261t5.g;
import p261t5.m;
import p287v5.c;

/* JADX INFO: loaded from: classes2.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f39178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f39179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0687d f39180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f39181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f39182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f39183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f39184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f39185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0686c f39186i;

    public r(Context context, e eVar, InterfaceC0687d interfaceC0687d, x xVar, Executor executor, b bVar, a aVar, a aVar2, InterfaceC0686c interfaceC0686c) {
        this.f39178a = context;
        this.f39179b = eVar;
        this.f39180c = interfaceC0687d;
        this.f39181d = xVar;
        this.f39182e = executor;
        this.f39183f = bVar;
        this.f39184g = aVar;
        this.f39185h = aVar2;
        this.f39186i = interfaceC0686c;
    }

    public static /* synthetic */ Object b(r rVar, Iterable iterable, o oVar, long j10) {
        rVar.f39180c.k0(iterable);
        rVar.f39180c.r0(oVar, rVar.f39184g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object c(r rVar) {
        rVar.f39186i.a();
        return null;
    }

    public static /* synthetic */ Object e(r rVar, Iterable iterable) {
        rVar.f39180c.r(iterable);
        return null;
    }

    public static /* synthetic */ Object f(r rVar, o oVar, int i10) {
        rVar.f39181d.a(oVar, i10 + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, o oVar, long j10) {
        rVar.f39180c.r0(oVar, rVar.f39184g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            rVar.f39186i.b(((Integer) entry.getValue()).intValue(), c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final o oVar, final int i10, Runnable runnable) {
        rVar.getClass();
        try {
            b bVar = rVar.f39183f;
            final InterfaceC0687d interfaceC0687d = rVar.f39180c;
            Objects.requireNonNull(interfaceC0687d);
            bVar.d(new b.a() { // from class: z5.i
                @Override // B5.b.a
                public final Object execute() {
                    return Integer.valueOf(interfaceC0687d.e());
                }
            });
            if (rVar.k()) {
                rVar.l(oVar, i10);
            } else {
                rVar.f39183f.d(new b.a() { // from class: z5.j
                    @Override // B5.b.a
                    public final Object execute() {
                        return r.f(this.f39159a, oVar, i10);
                    }
                });
            }
        } catch (B5.a unused) {
            rVar.f39181d.a(oVar, i10 + 1);
        } finally {
            runnable.run();
        }
    }

    public i j(m mVar) {
        b bVar = this.f39183f;
        final InterfaceC0686c interfaceC0686c = this.f39186i;
        Objects.requireNonNull(interfaceC0686c);
        return mVar.a(i.a().i(this.f39184g.a()).k(this.f39185h.a()).j("GDT_CLIENT_METRICS").h(new h(p222q5.c.b("proto"), ((p287v5.a) bVar.d(new b.a() { // from class: z5.h
            @Override // B5.b.a
            public final Object execute() {
                return interfaceC0686c.i();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f39178a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public g l(final o oVar, int i10) {
        g gVarB;
        m mVarB = this.f39179b.b(oVar.b());
        g gVarE = g.e(0L);
        final long j10 = 0;
        while (((Boolean) this.f39183f.d(new b.a() { // from class: z5.k
            @Override // B5.b.a
            public final Object execute() {
                return Boolean.valueOf(this.f39162a.f39180c.X0(oVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f39183f.d(new b.a() { // from class: z5.l
                @Override // B5.b.a
                public final Object execute() {
                    return this.f39164a.f39180c.y0(oVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return gVarE;
            }
            if (mVarB == null) {
                p300w5.a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                gVarB = g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC0694k) it.next()).b());
                }
                if (oVar.e()) {
                    arrayList.add(j(mVarB));
                }
                gVarB = mVarB.b(f.a().b(arrayList).c(oVar.c()).a());
            }
            gVarE = gVarB;
            if (gVarE.c() == g.a.TRANSIENT_ERROR) {
                final o oVar2 = oVar;
                this.f39183f.d(new b.a() { // from class: z5.m
                    @Override // B5.b.a
                    public final Object execute() {
                        return r.b(this.f39166a, iterable, oVar2, j10);
                    }
                });
                this.f39181d.b(oVar2, i10 + 1, true);
                return gVarE;
            }
            o oVar3 = oVar;
            this.f39183f.d(new b.a() { // from class: z5.n
                @Override // B5.b.a
                public final Object execute() {
                    return r.e(this.f39170a, iterable);
                }
            });
            if (gVarE.c() == g.a.OK) {
                long jMax = Math.max(j10, gVarE.b());
                if (oVar3.e()) {
                    this.f39183f.d(new b.a() { // from class: z5.o
                        @Override // B5.b.a
                        public final Object execute() {
                            return r.c(this.f39172a);
                        }
                    });
                }
                j10 = jMax;
            } else if (gVarE.c() == g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((AbstractC0694k) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                this.f39183f.d(new b.a() { // from class: z5.p
                    @Override // B5.b.a
                    public final Object execute() {
                        return r.h(this.f39173a, map);
                    }
                });
            }
            oVar = oVar3;
        }
        final o oVar4 = oVar;
        this.f39183f.d(new b.a() { // from class: z5.q
            @Override // B5.b.a
            public final Object execute() {
                return r.g(this.f39175a, oVar4, j10);
            }
        });
        return gVarE;
    }

    public void m(final o oVar, final int i10, final Runnable runnable) {
        this.f39182e.execute(new Runnable() { // from class: z5.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(this.f39153a, oVar, i10, runnable);
            }
        });
    }
}
