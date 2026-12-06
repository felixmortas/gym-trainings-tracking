package H2;

import android.content.res.Resources;

/* JADX INFO: renamed from: H2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0772a implements p323y2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p323y2.k f3400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f3401b;

    public C0772a(Resources resources, p323y2.k kVar) {
        this.f3401b = (Resources) S2.k.d(resources);
        this.f3400a = (p323y2.k) S2.k.d(kVar);
    }

    @Override // p323y2.k
    public boolean a(Object obj, p323y2.i iVar) {
        return this.f3400a.a(obj, iVar);
    }

    @Override // p323y2.k
    public A2.v b(Object obj, int i10, int i11, p323y2.i iVar) {
        return D.d(this.f3401b, this.f3400a.b(obj, i10, i11, iVar));
    }
}
