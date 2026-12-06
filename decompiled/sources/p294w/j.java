package p294w;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f37182n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37183a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37184b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f37185c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f37186d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f37187e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f37188f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f37189g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f37190h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f37191i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f37192j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f37193k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f37194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f37195m;

    j(b bVar, c cVar) {
        this.f37194l = bVar;
        this.f37195m = cVar;
        clear();
    }

    private void l(i iVar, int i10) {
        int[] iArr;
        int i11 = iVar.f37164c % this.f37185c;
        int[] iArr2 = this.f37186d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f37187e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f37187e[i10] = -1;
    }

    private void m(int i10, i iVar, float f10) {
        this.f37188f[i10] = iVar.f37164c;
        this.f37189g[i10] = f10;
        this.f37190h[i10] = -1;
        this.f37191i[i10] = -1;
        iVar.a(this.f37194l);
        iVar.f37174m++;
        this.f37192j++;
    }

    private int n() {
        for (int i10 = 0; i10 < this.f37184b; i10++) {
            if (this.f37188f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void o() {
        int i10 = this.f37184b * 2;
        this.f37188f = Arrays.copyOf(this.f37188f, i10);
        this.f37189g = Arrays.copyOf(this.f37189g, i10);
        this.f37190h = Arrays.copyOf(this.f37190h, i10);
        this.f37191i = Arrays.copyOf(this.f37191i, i10);
        this.f37187e = Arrays.copyOf(this.f37187e, i10);
        for (int i11 = this.f37184b; i11 < i10; i11++) {
            this.f37188f[i11] = -1;
            this.f37187e[i11] = -1;
        }
        this.f37184b = i10;
    }

    private void q(int i10, i iVar, float f10) {
        int iN = n();
        m(iN, iVar, f10);
        if (i10 != -1) {
            this.f37190h[iN] = i10;
            int[] iArr = this.f37191i;
            iArr[iN] = iArr[i10];
            iArr[i10] = iN;
        } else {
            this.f37190h[iN] = -1;
            if (this.f37192j > 0) {
                this.f37191i[iN] = this.f37193k;
                this.f37193k = iN;
            } else {
                this.f37191i[iN] = -1;
            }
        }
        int i11 = this.f37191i[iN];
        if (i11 != -1) {
            this.f37190h[i11] = iN;
        }
        l(iVar, iN);
    }

    private void r(i iVar) {
        int[] iArr;
        int i10;
        int i11 = iVar.f37164c;
        int i12 = i11 % this.f37185c;
        int[] iArr2 = this.f37186d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f37188f[i13] == i11) {
            int[] iArr3 = this.f37187e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f37187e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f37188f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f37188f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // w.b.a
    public boolean a(i iVar) {
        return p(iVar) != -1;
    }

    @Override // w.b.a
    public i b(int i10) {
        int i11 = this.f37192j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f37193k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f37195m.f37127d[this.f37188f[i12]];
            }
            i12 = this.f37191i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // w.b.a
    public void c() {
        int i10 = this.f37192j;
        int i11 = this.f37193k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f37189g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f37191i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // w.b.a
    public void clear() {
        int i10 = this.f37192j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarB = b(i11);
            if (iVarB != null) {
                iVarB.c(this.f37194l);
            }
        }
        for (int i12 = 0; i12 < this.f37184b; i12++) {
            this.f37188f[i12] = -1;
            this.f37187e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f37185c; i13++) {
            this.f37186d[i13] = -1;
        }
        this.f37192j = 0;
        this.f37193k = -1;
    }

    @Override // w.b.a
    public void d(i iVar, float f10) {
        float f11 = f37182n;
        if (f10 > (-f11) && f10 < f11) {
            g(iVar, true);
            return;
        }
        if (this.f37192j == 0) {
            m(0, iVar, f10);
            l(iVar, 0);
            this.f37193k = 0;
            return;
        }
        int iP = p(iVar);
        if (iP != -1) {
            this.f37189g[iP] = f10;
            return;
        }
        if (this.f37192j + 1 >= this.f37184b) {
            o();
        }
        int i10 = this.f37192j;
        int i11 = this.f37193k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f37188f[i11];
            int i15 = iVar.f37164c;
            if (i14 == i15) {
                this.f37189g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f37191i[i11];
            if (i11 == -1) {
                break;
            }
        }
        q(i12, iVar, f10);
    }

    @Override // w.b.a
    public float e(b bVar, boolean z10) {
        float f10 = f(bVar.f37118a);
        g(bVar.f37118a, z10);
        j jVar = (j) bVar.f37122e;
        int i10 = jVar.i();
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = jVar.f37188f[i12];
            if (i13 != -1) {
                h(this.f37195m.f37127d[i13], jVar.f37189g[i12] * f10, z10);
                i11++;
            }
            i12++;
        }
        return f10;
    }

    @Override // w.b.a
    public float f(i iVar) {
        int iP = p(iVar);
        if (iP != -1) {
            return this.f37189g[iP];
        }
        return 0.0f;
    }

    @Override // w.b.a
    public float g(i iVar, boolean z10) {
        int iP = p(iVar);
        if (iP == -1) {
            return 0.0f;
        }
        r(iVar);
        float f10 = this.f37189g[iP];
        if (this.f37193k == iP) {
            this.f37193k = this.f37191i[iP];
        }
        this.f37188f[iP] = -1;
        int[] iArr = this.f37190h;
        int i10 = iArr[iP];
        if (i10 != -1) {
            int[] iArr2 = this.f37191i;
            iArr2[i10] = iArr2[iP];
        }
        int i11 = this.f37191i[iP];
        if (i11 != -1) {
            iArr[i11] = iArr[iP];
        }
        this.f37192j--;
        iVar.f37174m--;
        if (z10) {
            iVar.c(this.f37194l);
        }
        return f10;
    }

    @Override // w.b.a
    public void h(i iVar, float f10, boolean z10) {
        float f11 = f37182n;
        if (f10 <= (-f11) || f10 >= f11) {
            int iP = p(iVar);
            if (iP == -1) {
                d(iVar, f10);
                return;
            }
            float[] fArr = this.f37189g;
            float f12 = fArr[iP] + f10;
            fArr[iP] = f12;
            float f13 = f37182n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iP] = 0.0f;
            g(iVar, z10);
        }
    }

    @Override // w.b.a
    public int i() {
        return this.f37192j;
    }

    @Override // w.b.a
    public float j(int i10) {
        int i11 = this.f37192j;
        int i12 = this.f37193k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f37189g[i12];
            }
            i12 = this.f37191i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // w.b.a
    public void k(float f10) {
        int i10 = this.f37192j;
        int i11 = this.f37193k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f37189g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f37191i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        if (this.f37192j == 0) {
            return -1;
        }
        int i10 = iVar.f37164c;
        int i11 = this.f37186d[i10 % this.f37185c];
        if (i11 == -1) {
            return -1;
        }
        if (this.f37188f[i11] == i10) {
            return i11;
        }
        do {
            i11 = this.f37187e[i11];
            if (i11 == -1) {
                break;
            }
        } while (this.f37188f[i11] != i10);
        if (i11 != -1 && this.f37188f[i11] == i10) {
            return i11;
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.f37192j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarB = b(i11);
            if (iVarB != null) {
                String str2 = str + iVarB + " = " + j(i11) + " ";
                int iP = p(iVarB);
                String str3 = str2 + "[p: ";
                String str4 = (this.f37190h[iP] != -1 ? str3 + this.f37195m.f37127d[this.f37188f[this.f37190h[iP]]] : str3 + "none") + ", n: ";
                str = (this.f37191i[iP] != -1 ? str4 + this.f37195m.f37127d[this.f37188f[this.f37191i[iP]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
