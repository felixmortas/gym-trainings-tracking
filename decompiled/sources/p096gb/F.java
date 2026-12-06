package p096gb;

import X9.g;
import p012ab.n;
import p081fa.r;
import p081fa.s;

/* JADX INFO: loaded from: classes2.dex */
class F implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f28710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f28712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f28713d;

    F(n nVar, String str) {
        this.f28710a = nVar;
        this.f28711b = str;
    }

    @Override // p081fa.s
    public r a() {
        return (r) this.f28710a.j(this.f28711b, this.f28712c, this.f28713d, g.b());
    }
}
