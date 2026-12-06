package p207p3;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import p272u3.c;
import p285v3.k;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public class h implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class f33838f = h.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f33840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f33841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p194o3.a f33842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile a f33843e = new a(null, null);

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f33844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final File f33845b;

        a(File file, f fVar) {
            this.f33844a = fVar;
            this.f33845b = file;
        }
    }

    public h(int i10, n nVar, String str, p194o3.a aVar) {
        this.f33839a = i10;
        this.f33842d = aVar;
        this.f33840b = nVar;
        this.f33841c = str;
    }

    private void k() throws c.a {
        File file = new File((File) this.f33840b.get(), this.f33841c);
        j(file);
        this.f33843e = new a(file, new p207p3.a(file, this.f33839a, this.f33842d));
    }

    private boolean n() {
        File file;
        a aVar = this.f33843e;
        return aVar.f33844a == null || (file = aVar.f33845b) == null || !file.exists();
    }

    @Override // p207p3.f
    public void a() {
        m().a();
    }

    @Override // p207p3.f
    public void b() {
        try {
            m().b();
        } catch (IOException e10) {
            p298w3.a.j(f33838f, "purgeUnexpectedResources", e10);
        }
    }

    @Override // p207p3.f
    public boolean c(String str, Object obj) {
        return m().c(str, obj);
    }

    @Override // p207p3.f
    public f.b d(String str, Object obj) {
        return m().d(str, obj);
    }

    @Override // p207p3.f
    public boolean e(String str, Object obj) {
        return m().e(str, obj);
    }

    @Override // p207p3.f
    public p181n3.a f(String str, Object obj) {
        return m().f(str, obj);
    }

    @Override // p207p3.f
    public Collection g() {
        return m().g();
    }

    @Override // p207p3.f
    public long h(f.a aVar) {
        return m().h(aVar);
    }

    @Override // p207p3.f
    public long i(String str) {
        return m().i(str);
    }

    @Override // p207p3.f
    public boolean isExternal() {
        try {
            return m().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }

    void j(File file) throws c.a {
        try {
            c.a(file);
            p298w3.a.a(f33838f, "Created cache directory %s", file.getAbsolutePath());
        } catch (c.a e10) {
            this.f33842d.a(p194o3.a.EnumC0603a.WRITE_CREATE_DIR, f33838f, "createRootDirectoryIfNecessary", e10);
            throw e10;
        }
    }

    void l() {
        if (this.f33843e.f33844a == null || this.f33843e.f33845b == null) {
            return;
        }
        p272u3.a.b(this.f33843e.f33845b);
    }

    synchronized f m() {
        try {
            if (n()) {
                l();
                k();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (f) k.g(this.f33843e.f33844a);
    }
}
