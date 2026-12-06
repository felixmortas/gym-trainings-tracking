package C7;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private B7.b f1346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private B7.a f1347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private B7.c f1348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1349d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f1350e;

    public static boolean b(int i10) {
        return i10 >= 0 && i10 < 8;
    }

    public b a() {
        return this.f1350e;
    }

    public void c(B7.a aVar) {
        this.f1347b = aVar;
    }

    public void d(int i10) {
        this.f1349d = i10;
    }

    public void e(b bVar) {
        this.f1350e = bVar;
    }

    public void f(B7.b bVar) {
        this.f1346a = bVar;
    }

    public void g(B7.c cVar) {
        this.f1348c = cVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f1346a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f1347b);
        sb2.append("\n version: ");
        sb2.append(this.f1348c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f1349d);
        if (this.f1350e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f1350e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}
