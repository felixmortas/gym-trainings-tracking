package U2;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b.r f7956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f7957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f7958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    g.C0968b f7959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f7960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g.C0968b f7961f;

    public f() {
        this.f7956a = null;
        this.f7957b = null;
        this.f7958c = null;
        this.f7959d = null;
        this.f7960e = null;
        this.f7961f = null;
    }

    public boolean a() {
        b.r rVar = this.f7956a;
        return rVar != null && rVar.f() > 0;
    }

    public boolean b() {
        return this.f7957b != null;
    }

    public boolean c() {
        return this.f7958c != null;
    }

    public boolean d() {
        return this.f7960e != null;
    }

    public boolean e() {
        return this.f7959d != null;
    }

    public boolean f() {
        return this.f7961f != null;
    }

    public f g(float f10, float f11, float f12, float f13) {
        this.f7961f = new g.C0968b(f10, f11, f12, f13);
        return this;
    }

    public f(f fVar) {
        this.f7956a = null;
        this.f7957b = null;
        this.f7958c = null;
        this.f7959d = null;
        this.f7960e = null;
        this.f7961f = null;
        if (fVar == null) {
            return;
        }
        this.f7956a = fVar.f7956a;
        this.f7957b = fVar.f7957b;
        this.f7959d = fVar.f7959d;
        this.f7960e = fVar.f7960e;
        this.f7961f = fVar.f7961f;
    }
}
