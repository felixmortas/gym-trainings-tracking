package J0;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends AbstractC0805w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p152l0.x f4041f;

    public j0(p152l0.K k10, p152l0.x xVar) {
        super(k10);
        this.f4041f = xVar;
    }

    @Override // J0.AbstractC0805w, p152l0.K
    public l0.K.c o(int i10, l0.K.c cVar, long j10) {
        super.o(i10, cVar, j10);
        p152l0.x xVar = this.f4041f;
        cVar.f31106c = xVar;
        l0.x.h hVar = xVar.f31494b;
        cVar.f31105b = hVar != null ? hVar.f31595i : null;
        return cVar;
    }
}
