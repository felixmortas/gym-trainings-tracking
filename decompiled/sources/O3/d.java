package O3;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5434c;

    public d() {
        a();
    }

    public void a() {
        this.f5432a = false;
        this.f5433b = 4;
        c();
    }

    public void b() {
        this.f5434c++;
    }

    public void c() {
        this.f5434c = 0;
    }

    public void d(boolean z10) {
        this.f5432a = z10;
    }

    public boolean e() {
        return this.f5432a && this.f5434c < this.f5433b;
    }
}
