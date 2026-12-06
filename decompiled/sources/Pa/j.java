package Pa;

import Ma.AbstractC0818f;
import Ma.C;
import Ma.w;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends AbstractC0818f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Ma.k.b f5880d = Ma.k.n();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Ma.k.b f5881e = Ma.k.n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ma.k f5882a = new Ma.k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f5883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5884c;

    private static int e(Ma.k kVar, Map map) {
        return C.p(Ta.a.f7655a, map, m.f5888a, kVar, f5880d);
    }

    private static Map f(Ma.k kVar, Collection collection) {
        return collection.isEmpty() ? Collections.EMPTY_MAP : C.j(collection, new h(), new i(), kVar);
    }

    @Override // Ma.AbstractC0818f
    public int a() {
        return this.f5884c;
    }

    @Override // Ma.AbstractC0818f
    public void d(w wVar) throws IOException {
        this.f5882a.r();
        wVar.b0(Ta.a.f7655a, this.f5883b, m.f5888a, this.f5882a, f5881e);
    }

    public void g(Collection collection) {
        Map mapF = f(this.f5882a, collection);
        this.f5883b = mapF;
        this.f5884c = e(this.f5882a, mapF);
    }

    public void h() {
        this.f5882a.q();
    }
}
