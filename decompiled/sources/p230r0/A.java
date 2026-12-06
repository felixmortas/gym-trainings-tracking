package p230r0;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class A implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f34888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f34889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f34890c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f34891d = Collections.EMPTY_MAP;

    public A(g gVar) {
        this.f34888a = (g) AbstractC2240a.e(gVar);
    }

    @Override // p230r0.g
    public long a(k kVar) {
        this.f34890c = kVar.f34931a;
        this.f34891d = Collections.EMPTY_MAP;
        long jA = this.f34888a.a(kVar);
        this.f34890c = (Uri) AbstractC2240a.e(l());
        this.f34891d = d();
        return jA;
    }

    @Override // p230r0.g
    public void close() {
        this.f34888a.close();
    }

    @Override // p230r0.g
    public Map d() {
        return this.f34888a.d();
    }

    @Override // p230r0.g
    public Uri l() {
        return this.f34888a.l();
    }

    @Override // p230r0.g
    public void m(C c10) {
        AbstractC2240a.e(c10);
        this.f34888a.m(c10);
    }

    public long o() {
        return this.f34889b;
    }

    public Uri p() {
        return this.f34890c;
    }

    public Map q() {
        return this.f34891d;
    }

    public void r() {
        this.f34889b = 0L;
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) {
        int i12 = this.f34888a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f34889b += (long) i12;
        }
        return i12;
    }
}
