package p026bb;

import Ya.f;
import p011aa.b;
import p067ea.d;
import p067ea.e;
import p067ea.g;

/* JADX INFO: loaded from: classes2.dex */
class r implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e f17034d = g.a().b("noop");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f17035e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f17036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f17037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f17038c;

    static {
        boolean z10;
        try {
            int i10 = b.f10324c;
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f17035e = z10;
    }

    r(l lVar, f fVar, p082fb.b bVar) {
        this.f17036a = lVar;
        this.f17037b = fVar;
        this.f17038c = bVar.c();
    }

    static r b(l lVar, f fVar, p082fb.b bVar) {
        return f17035e ? h.b(lVar, fVar, bVar) : new r(lVar, fVar, bVar);
    }

    @Override // p067ea.e
    public d a() {
        if (this.f17038c) {
            return f17035e ? h.a(this.f17036a, this.f17037b) : new p(this.f17036a, this.f17037b);
        }
        return f17034d.a();
    }
}
