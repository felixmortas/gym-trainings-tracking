package p248s5;

import C5.a;
import android.content.Context;
import java.util.Collections;
import java.util.Set;
import p222q5.c;
import p222q5.i;
import p222q5.j;
import p326y5.e;
import p339z5.r;
import p339z5.v;

/* JADX INFO: loaded from: classes2.dex */
public class t implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile u f35653e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f35654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f35655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f35656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f35657d;

    t(a aVar, a aVar2, e eVar, r rVar, v vVar) {
        this.f35654a = aVar;
        this.f35655b = aVar2;
        this.f35656c = eVar;
        this.f35657d = rVar;
        vVar.c();
    }

    private i b(n nVar) {
        return i.a().i(this.f35654a.a()).k(this.f35655b.a()).j(nVar.g()).h(new h(nVar.b(), nVar.d())).g(nVar.c().a()).d();
    }

    public static t c() {
        u uVar = f35653e;
        if (uVar != null) {
            return uVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(c.b("proto"));
    }

    public static void f(Context context) {
        if (f35653e == null) {
            synchronized (t.class) {
                try {
                    if (f35653e == null) {
                        f35653e = e.d().b(context).a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p248s5.s
    public void a(n nVar, j jVar) {
        this.f35656c.a(nVar.f().f(nVar.c().c()), b(nVar), jVar);
    }

    public r e() {
        return this.f35657d;
    }

    public i g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
