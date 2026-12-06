package p248s5;

import p222q5.c;
import p222q5.d;
import p222q5.g;
import p222q5.h;
import p222q5.j;

/* JADX INFO: loaded from: classes2.dex */
final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f35648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f35649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f35650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f35651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f35652e;

    r(o oVar, String str, c cVar, g gVar, s sVar) {
        this.f35648a = oVar;
        this.f35649b = str;
        this.f35650c = cVar;
        this.f35651d = gVar;
        this.f35652e = sVar;
    }

    public static /* synthetic */ void b(Exception exc) {
    }

    @Override // p222q5.h
    public void a(d dVar) {
        c(dVar, new j() { // from class: s5.q
            @Override // p222q5.j
            public final void a(Exception exc) {
                r.b(exc);
            }
        });
    }

    public void c(d dVar, j jVar) {
        this.f35652e.a(n.a().e(this.f35648a).c(dVar).f(this.f35649b).d(this.f35651d).b(this.f35650c).a(), jVar);
    }
}
