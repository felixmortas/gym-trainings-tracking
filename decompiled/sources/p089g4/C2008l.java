package p089g4;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import p207p3.d;
import p207p3.f;
import p207p3.g;
import p207p3.k;

/* JADX INFO: renamed from: g4.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2008l implements InterfaceC2013q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC2009m f28467a;

    public C2008l(InterfaceC2009m interfaceC2009m) {
        this.f28467a = interfaceC2009m;
    }

    private static g b(d dVar, f fVar) {
        return c(dVar, fVar, Executors.newSingleThreadExecutor());
    }

    private static g c(d dVar, f fVar, Executor executor) {
        return new g(fVar, dVar.h(), new g.c(dVar.k(), dVar.j(), dVar.f()), dVar.e(), dVar.d(), dVar.g(), executor, dVar.i());
    }

    @Override // p089g4.InterfaceC2013q
    public k a(d dVar) {
        return b(dVar, this.f28467a.a(dVar));
    }
}
