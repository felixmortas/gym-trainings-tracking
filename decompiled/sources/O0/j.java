package O0;

import java.io.FileNotFoundException;
import java.io.IOException;
import p152l0.C;
import p230r0.u;

/* JADX INFO: loaded from: classes.dex */
public class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5326a;

    public j() {
        this(-1);
    }

    @Override // O0.k
    public k.b a(k.a aVar, k.c cVar) {
        if (!e(cVar.f5335c)) {
            return null;
        }
        if (aVar.a(1)) {
            return new k.b(1, 300000L);
        }
        if (aVar.a(2)) {
            return new k.b(2, 60000L);
        }
        return null;
    }

    @Override // O0.k
    public int b(int i10) {
        int i11 = this.f5326a;
        if (i11 == -1) {
            return i10 == 7 ? 6 : 3;
        }
        return i11;
    }

    @Override // O0.k
    public long d(k.c cVar) {
        IOException iOException = cVar.f5335c;
        if ((iOException instanceof C) || (iOException instanceof FileNotFoundException) || (iOException instanceof p230r0.q) || (iOException instanceof l.h) || p230r0.h.a(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.f5336d - 1) * 1000, 5000);
    }

    protected boolean e(IOException iOException) {
        if (!(iOException instanceof u)) {
            return false;
        }
        int i10 = ((u) iOException).f35000d;
        return i10 == 403 || i10 == 404 || i10 == 410 || i10 == 416 || i10 == 500 || i10 == 503;
    }

    public j(int i10) {
        this.f5326a = i10;
    }
}
