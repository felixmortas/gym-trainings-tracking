package p183n5;

import p196o5.a;

/* JADX INFO: loaded from: classes2.dex */
public class c extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f32553m = e.a("ANMF");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f32554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f32555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f32556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f32557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f32558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    byte f32559i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f32560j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    i f32561k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    j f32562l;

    @Override // p183n5.e
    void b(a aVar) {
        int iAvailable = aVar.available();
        this.f32554d = aVar.d();
        this.f32555e = aVar.d();
        this.f32556f = aVar.a();
        this.f32557g = aVar.a();
        this.f32558h = aVar.d();
        this.f32559i = aVar.peek();
        long j10 = iAvailable - this.f32571b;
        while (aVar.available() > j10) {
            e eVarC = m.c(aVar);
            if (eVarC instanceof a) {
                this.f32560j = (a) eVarC;
            } else if (eVarC instanceof i) {
                this.f32561k = (i) eVarC;
            } else if (eVarC instanceof j) {
                this.f32562l = (j) eVarC;
            }
        }
    }

    boolean d() {
        return (this.f32559i & 2) == 2;
    }

    boolean e() {
        return (this.f32559i & 1) == 1;
    }
}
