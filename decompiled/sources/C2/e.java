package C2;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f1299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f1300c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p258t2.b f1302e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f1301d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f1298a = new j();

    protected e(File file, long j10) {
        this.f1299b = file;
        this.f1300c = j10;
    }

    public static a c(File file, long j10) {
        return new e(file, j10);
    }

    private synchronized p258t2.b d() {
        try {
            if (this.f1302e == null) {
                this.f1302e = p258t2.b.j0(this.f1299b, 1, 1, this.f1300c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f1302e;
    }

    private synchronized void e() {
        this.f1302e = null;
    }

    @Override // C2.a
    public void a(p323y2.f fVar, a.b bVar) {
        String strB = this.f1298a.b(fVar);
        this.f1301d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + fVar);
            }
            try {
                p258t2.b bVarD = d();
                if (bVarD.f0(strB) != null) {
                    this.f1301d.b(strB);
                    return;
                }
                t2.b.c cVarA0 = bVarD.a0(strB);
                if (cVarA0 == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                }
                try {
                    if (bVar.a(cVarA0.f(0))) {
                        cVarA0.e();
                    }
                    cVarA0.b();
                    this.f1301d.b(strB);
                } catch (Throwable th) {
                    cVarA0.b();
                    throw th;
                }
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
        } catch (Throwable th2) {
            this.f1301d.b(strB);
            throw th2;
        }
    }

    @Override // C2.a
    public File b(p323y2.f fVar) {
        String strB = this.f1298a.b(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + fVar);
        }
        try {
            t2.b.e eVarF0 = d().f0(strB);
            if (eVarF0 != null) {
                return eVarF0.a(0);
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }

    @Override // C2.a
    public synchronized void clear() {
        try {
            try {
                d().p();
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e10);
                }
            }
            e();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }
}
