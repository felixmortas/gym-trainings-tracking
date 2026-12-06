package p230r0;

import android.net.Uri;
import java.util.Map;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class B implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f34892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f34893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f34895d;

    public B(g gVar, f fVar) {
        this.f34892a = (g) AbstractC2240a.e(gVar);
        this.f34893b = (f) AbstractC2240a.e(fVar);
    }

    @Override // p230r0.g
    public long a(k kVar) {
        long jA = this.f34892a.a(kVar);
        this.f34895d = jA;
        if (jA == 0) {
            return 0L;
        }
        if (kVar.f34938h == -1 && jA != -1) {
            kVar = kVar.f(0L, jA);
        }
        this.f34894c = true;
        this.f34893b.a(kVar);
        return this.f34895d;
    }

    @Override // p230r0.g
    public void close() {
        try {
            this.f34892a.close();
        } finally {
            if (this.f34894c) {
                this.f34894c = false;
                this.f34893b.close();
            }
        }
    }

    @Override // p230r0.g
    public Map d() {
        return this.f34892a.d();
    }

    @Override // p230r0.g
    public Uri l() {
        return this.f34892a.l();
    }

    @Override // p230r0.g
    public void m(C c10) {
        AbstractC2240a.e(c10);
        this.f34892a.m(c10);
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) {
        if (this.f34895d == 0) {
            return -1;
        }
        int i12 = this.f34892a.read(bArr, i10, i11);
        if (i12 > 0) {
            this.f34893b.n(bArr, i10, i12);
            long j10 = this.f34895d;
            if (j10 != -1) {
                this.f34895d = j10 - ((long) i12);
            }
        }
        return i12;
    }
}
