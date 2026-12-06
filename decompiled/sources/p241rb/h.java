package p241rb;

import Ya.f;
import p039ca.b;
import p095ga.o;
import p095ga.q;
import p254sb.c;

/* JADX INFO: loaded from: classes2.dex */
class h implements o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final o f35339d = q.a().b("noop");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f35340e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f35341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f35342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f35343c;

    static {
        boolean z10;
        try {
            int i10 = b.f17190b;
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f35340e = z10;
    }

    h(q qVar, f fVar, c cVar) {
        this.f35341a = qVar;
        this.f35342b = fVar;
        this.f35343c = cVar.c();
    }

    static h a(q qVar, f fVar, c cVar) {
        return f35340e ? d.a(qVar, fVar, cVar) : new h(qVar, fVar, cVar);
    }
}
