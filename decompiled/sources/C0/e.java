package C0;

import O0.n;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f962b;

    public e(j jVar, List list) {
        this.f961a = jVar;
        this.f962b = list;
    }

    @Override // C0.j
    public n.a a(g gVar, f fVar) {
        return new G0.b(this.f961a.a(gVar, fVar), this.f962b);
    }

    @Override // C0.j
    public n.a b() {
        return new G0.b(this.f961a.b(), this.f962b);
    }
}
