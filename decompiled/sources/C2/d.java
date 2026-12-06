package C2;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements C2.a.InterfaceC0022a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f1296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f1297b;

    public interface a {
        File a();
    }

    public d(a aVar, long j10) {
        this.f1296a = j10;
        this.f1297b = aVar;
    }

    @Override // C2.a.InterfaceC0022a
    public C2.a a() {
        File fileA = this.f1297b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.f1296a);
        }
        return null;
    }
}
