package A2;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class c implements f, com.bumptech.glide.load.data.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.a f248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p323y2.f f250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile E2.n.a f253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f254i;

    c(g gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean a() {
        return this.f252g < this.f251f.size();
    }

    @Override // A2.f
    public boolean b() {
        T2.b.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z10 = false;
                if (this.f251f != null && a()) {
                    this.f253h = null;
                    while (!z10 && a()) {
                        List list = this.f251f;
                        int i10 = this.f252g;
                        this.f252g = i10 + 1;
                        this.f253h = ((E2.n) list.get(i10)).b(this.f254i, this.f247b.t(), this.f247b.f(), this.f247b.k());
                        if (this.f253h != null && this.f247b.u(this.f253h.f1931c.a())) {
                            this.f253h.f1931c.e(this.f247b.l(), this);
                            z10 = true;
                        }
                    }
                    T2.b.e();
                    return z10;
                }
                int i11 = this.f249d + 1;
                this.f249d = i11;
                if (i11 >= this.f246a.size()) {
                    T2.b.e();
                    return false;
                }
                p323y2.f fVar = (p323y2.f) this.f246a.get(this.f249d);
                File fileB = this.f247b.d().b(new d(fVar, this.f247b.p()));
                this.f254i = fileB;
                if (fileB != null) {
                    this.f250e = fVar;
                    this.f251f = this.f247b.j(fileB);
                    this.f252g = 0;
                }
            } catch (Throwable th) {
                T2.b.e();
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f248c.a(this.f250e, exc, this.f253h.f1931c, p323y2.a.DATA_DISK_CACHE);
    }

    @Override // A2.f
    public void cancel() {
        E2.n.a aVar = this.f253h;
        if (aVar != null) {
            aVar.f1931c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f248c.c(this.f250e, obj, this.f253h.f1931c, p323y2.a.DATA_DISK_CACHE, this.f250e);
    }

    c(List list, g gVar, f.a aVar) {
        this.f249d = -1;
        this.f246a = list;
        this.f247b = gVar;
        this.f248c = aVar;
    }
}
