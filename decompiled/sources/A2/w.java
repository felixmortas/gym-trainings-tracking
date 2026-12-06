package A2;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class w implements f, com.bumptech.glide.load.data.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.a f437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f440d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p323y2.f f441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile E2.n.a f444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private x f446j;

    w(g gVar, f.a aVar) {
        this.f438b = gVar;
        this.f437a = aVar;
    }

    private boolean a() {
        return this.f443g < this.f442f.size();
    }

    @Override // A2.f
    public boolean b() {
        T2.b.a("ResourceCacheGenerator.startNext");
        try {
            List listC = this.f438b.c();
            boolean z10 = false;
            if (listC.isEmpty()) {
                T2.b.e();
                return false;
            }
            List listM = this.f438b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.f438b.r())) {
                    T2.b.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f438b.i() + " to " + this.f438b.r());
            }
            while (true) {
                if (this.f442f != null && a()) {
                    this.f444h = null;
                    while (!z10 && a()) {
                        List list = this.f442f;
                        int i10 = this.f443g;
                        this.f443g = i10 + 1;
                        this.f444h = ((E2.n) list.get(i10)).b(this.f445i, this.f438b.t(), this.f438b.f(), this.f438b.k());
                        if (this.f444h != null && this.f438b.u(this.f444h.f1931c.a())) {
                            this.f444h.f1931c.e(this.f438b.l(), this);
                            z10 = true;
                        }
                    }
                    T2.b.e();
                    return z10;
                }
                int i11 = this.f440d + 1;
                this.f440d = i11;
                if (i11 >= listM.size()) {
                    int i12 = this.f439c + 1;
                    this.f439c = i12;
                    if (i12 >= listC.size()) {
                        T2.b.e();
                        return false;
                    }
                    this.f440d = 0;
                }
                p323y2.f fVar = (p323y2.f) listC.get(this.f439c);
                Class cls = (Class) listM.get(this.f440d);
                this.f446j = new x(this.f438b.b(), fVar, this.f438b.p(), this.f438b.t(), this.f438b.f(), this.f438b.s(cls), cls, this.f438b.k());
                File fileB = this.f438b.d().b(this.f446j);
                this.f445i = fileB;
                if (fileB != null) {
                    this.f441e = fVar;
                    this.f442f = this.f438b.j(fileB);
                    this.f443g = 0;
                }
            }
        } catch (Throwable th) {
            T2.b.e();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f437a.a(this.f446j, exc, this.f444h.f1931c, p323y2.a.RESOURCE_DISK_CACHE);
    }

    @Override // A2.f
    public void cancel() {
        E2.n.a aVar = this.f444h;
        if (aVar != null) {
            aVar.f1931c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f437a.c(this.f441e, obj, this.f444h.f1931c, p323y2.a.RESOURCE_DISK_CACHE, this.f446j);
    }
}
