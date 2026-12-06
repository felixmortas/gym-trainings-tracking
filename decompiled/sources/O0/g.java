package O0;

import java.util.Arrays;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f5293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a[] f5297g;

    public g(boolean z10, int i10) {
        this(z10, i10, 0);
    }

    @Override // O0.b
    public synchronized a a() {
        a aVar;
        try {
            this.f5295e++;
            int i10 = this.f5296f;
            if (i10 > 0) {
                a[] aVarArr = this.f5297g;
                int i11 = i10 - 1;
                this.f5296f = i11;
                aVar = (a) AbstractC2240a.e(aVarArr[i11]);
                this.f5297g[this.f5296f] = null;
            } else {
                aVar = new a(new byte[this.f5292b], 0);
                int i12 = this.f5295e;
                a[] aVarArr2 = this.f5297g;
                if (i12 > aVarArr2.length) {
                    this.f5297g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    @Override // O0.b
    public synchronized void b() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, N.k(this.f5294d, this.f5292b) - this.f5295e);
            int i11 = this.f5296f;
            if (iMax >= i11) {
                return;
            }
            if (this.f5293c != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    a aVar = (a) AbstractC2240a.e(this.f5297g[i10]);
                    if (aVar.f5216a == this.f5293c) {
                        i10++;
                    } else {
                        a aVar2 = (a) AbstractC2240a.e(this.f5297g[i12]);
                        if (aVar2.f5216a != this.f5293c) {
                            i12--;
                        } else {
                            a[] aVarArr = this.f5297g;
                            aVarArr[i10] = aVar2;
                            aVarArr[i12] = aVar;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.f5296f) {
                    return;
                }
            }
            Arrays.fill(this.f5297g, iMax, this.f5296f, (Object) null);
            this.f5296f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // O0.b
    public synchronized void c(a aVar) {
        a[] aVarArr = this.f5297g;
        int i10 = this.f5296f;
        this.f5296f = i10 + 1;
        aVarArr[i10] = aVar;
        this.f5295e--;
        notifyAll();
    }

    @Override // O0.b
    public synchronized void d(b.a aVar) {
        while (aVar != null) {
            try {
                a[] aVarArr = this.f5297g;
                int i10 = this.f5296f;
                this.f5296f = i10 + 1;
                aVarArr[i10] = aVar.a();
                this.f5295e--;
                aVar = aVar.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    @Override // O0.b
    public int e() {
        return this.f5292b;
    }

    public synchronized int f() {
        return this.f5295e * this.f5292b;
    }

    public synchronized void g() {
        if (this.f5291a) {
            h(0);
        }
    }

    public synchronized void h(int i10) {
        boolean z10 = i10 < this.f5294d;
        this.f5294d = i10;
        if (z10) {
            b();
        }
    }

    public g(boolean z10, int i10, int i11) {
        AbstractC2240a.a(i10 > 0);
        AbstractC2240a.a(i11 >= 0);
        this.f5291a = z10;
        this.f5292b = i10;
        this.f5296f = i11;
        this.f5297g = new a[i11 + 100];
        if (i11 <= 0) {
            this.f5293c = null;
            return;
        }
        this.f5293c = new byte[i11 * i10];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f5297g[i12] = new a(this.f5293c, i12 * i10);
        }
    }
}
