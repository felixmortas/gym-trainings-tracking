package p026bb;

import X9.g;
import p012ab.n;
import p067ea.f;

/* JADX INFO: loaded from: classes2.dex */
final class s implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f17039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f17042d;

    s(n nVar, String str) {
        this.f17039a = nVar;
        this.f17040b = str;
    }

    @Override // p067ea.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r a() {
        return (r) this.f17039a.j(this.f17040b, this.f17041c, this.f17042d, g.b());
    }
}
