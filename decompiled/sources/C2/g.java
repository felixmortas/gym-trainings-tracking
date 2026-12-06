package C2;

import A2.v;

/* JADX INFO: loaded from: classes.dex */
public class g extends S2.h implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f1305e;

    public g(long j10) {
        super(j10);
    }

    @Override // C2.h
    public void a(int i10) {
        if (i10 >= 40) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            m(h() / 2);
        }
    }

    @Override // C2.h
    public /* bridge */ /* synthetic */ v c(p323y2.f fVar, v vVar) {
        return (v) super.k(fVar, vVar);
    }

    @Override // C2.h
    public void d(h.a aVar) {
        this.f1305e = aVar;
    }

    @Override // C2.h
    public /* bridge */ /* synthetic */ v e(p323y2.f fVar) {
        return (v) super.l(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // S2.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(v vVar) {
        return vVar == null ? super.i(null) : vVar.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // S2.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(p323y2.f fVar, v vVar) {
        h.a aVar = this.f1305e;
        if (aVar == null || vVar == null) {
            return;
        }
        aVar.b(vVar);
    }
}
