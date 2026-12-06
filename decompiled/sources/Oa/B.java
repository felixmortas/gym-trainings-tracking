package Oa;

/* JADX INFO: loaded from: classes2.dex */
public final class B implements Ma.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f5529a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f5530b = new byte[0];

    private B() {
    }

    @Override // Ma.y
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(X9.j jVar, Ma.k kVar) {
        String key = jVar.getKey();
        return (!key.isEmpty() ? Ma.C.q(Ua.d.f8525a, key, kVar) : 0) + Ma.C.l(Ua.d.f8526b, jVar.getValue(), C0833b.f5538a, kVar);
    }

    @Override // Ma.y
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(Ma.w wVar, X9.j jVar, Ma.k kVar) {
        String key = jVar.getKey();
        if (key.isEmpty()) {
            wVar.i0(Ua.d.f8525a, f5530b);
        } else {
            wVar.j0(Ua.d.f8525a, key, kVar);
        }
        wVar.v(Ua.d.f8526b, jVar.getValue(), C0833b.f5538a, kVar);
    }
}
