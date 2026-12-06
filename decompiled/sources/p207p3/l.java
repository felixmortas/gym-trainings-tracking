package p207p3;

import java.io.IOException;
import p194o3.b;
import p194o3.c;
import p194o3.d;

/* JADX INFO: loaded from: classes.dex */
public class l implements b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f33846i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static l f33847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f33848k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f33849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f33850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f33851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f33852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f33853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IOException f33854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c.a f33855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l f33856h;

    private l() {
    }

    public static l a() {
        synchronized (f33846i) {
            try {
                l lVar = f33847j;
                if (lVar == null) {
                    return new l();
                }
                f33847j = lVar.f33856h;
                lVar.f33856h = null;
                f33848k--;
                return lVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void c() {
        this.f33849a = null;
        this.f33850b = null;
        this.f33851c = 0L;
        this.f33852d = 0L;
        this.f33853e = 0L;
        this.f33854f = null;
        this.f33855g = null;
    }

    public void b() {
        synchronized (f33846i) {
            try {
                if (f33848k < 5) {
                    c();
                    f33848k++;
                    l lVar = f33847j;
                    if (lVar != null) {
                        this.f33856h = lVar;
                    }
                    f33847j = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public l d(d dVar) {
        this.f33849a = dVar;
        return this;
    }

    public l e(long j10) {
        this.f33852d = j10;
        return this;
    }

    public l f(long j10) {
        this.f33853e = j10;
        return this;
    }

    public l g(c.a aVar) {
        this.f33855g = aVar;
        return this;
    }

    public l h(IOException iOException) {
        this.f33854f = iOException;
        return this;
    }

    public l i(long j10) {
        this.f33851c = j10;
        return this;
    }

    public l j(String str) {
        this.f33850b = str;
        return this;
    }
}
