package p241rb;

import X9.g;
import p012ab.n;
import p095ga.o;
import p095ga.p;

/* JADX INFO: loaded from: classes2.dex */
class i implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f35344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f35345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f35346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f35347d;

    i(n nVar, String str) {
        this.f35344a = nVar;
        this.f35345b = str;
    }

    @Override // p095ga.p
    public o a() {
        return (o) this.f35344a.j(this.f35345b, this.f35346c, this.f35347d, g.b());
    }
}
