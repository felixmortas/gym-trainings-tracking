package p294w;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f37106l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f37108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f37109c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f37107a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f37110d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f37111e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f37112f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f37113g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f37114h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f37115i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f37116j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f37117k = false;

    a(b bVar, c cVar) {
        this.f37108b = bVar;
        this.f37109c = cVar;
    }

    @Override // w.b.a
    public boolean a(i iVar) {
        int i10 = this.f37115i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f37107a; i11++) {
            if (this.f37112f[i10] == iVar.f37164c) {
                return true;
            }
            i10 = this.f37113g[i10];
        }
        return false;
    }

    @Override // w.b.a
    public i b(int i10) {
        int i11 = this.f37115i;
        for (int i12 = 0; i11 != -1 && i12 < this.f37107a; i12++) {
            if (i12 == i10) {
                return this.f37109c.f37127d[this.f37112f[i11]];
            }
            i11 = this.f37113g[i11];
        }
        return null;
    }

    @Override // w.b.a
    public void c() {
        int i10 = this.f37115i;
        for (int i11 = 0; i10 != -1 && i11 < this.f37107a; i11++) {
            float[] fArr = this.f37114h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f37113g[i10];
        }
    }

    @Override // w.b.a
    public final void clear() {
        int i10 = this.f37115i;
        for (int i11 = 0; i10 != -1 && i11 < this.f37107a; i11++) {
            i iVar = this.f37109c.f37127d[this.f37112f[i10]];
            if (iVar != null) {
                iVar.c(this.f37108b);
            }
            i10 = this.f37113g[i10];
        }
        this.f37115i = -1;
        this.f37116j = -1;
        this.f37117k = false;
        this.f37107a = 0;
    }

    @Override // w.b.a
    public final void d(i iVar, float f10) {
        if (f10 == 0.0f) {
            g(iVar, true);
            return;
        }
        int i10 = this.f37115i;
        if (i10 == -1) {
            this.f37115i = 0;
            this.f37114h[0] = f10;
            this.f37112f[0] = iVar.f37164c;
            this.f37113g[0] = -1;
            iVar.f37174m++;
            iVar.a(this.f37108b);
            this.f37107a++;
            if (this.f37117k) {
                return;
            }
            int i11 = this.f37116j + 1;
            this.f37116j = i11;
            int[] iArr = this.f37112f;
            if (i11 >= iArr.length) {
                this.f37117k = true;
                this.f37116j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f37107a; i13++) {
            int i14 = this.f37112f[i10];
            int i15 = iVar.f37164c;
            if (i14 == i15) {
                this.f37114h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f37113g[i10];
        }
        int length = this.f37116j;
        int i16 = length + 1;
        if (this.f37117k) {
            int[] iArr2 = this.f37112f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f37112f;
        if (length >= iArr3.length && this.f37107a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f37112f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f37112f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f37110d * 2;
            this.f37110d = i18;
            this.f37117k = false;
            this.f37116j = length - 1;
            this.f37114h = Arrays.copyOf(this.f37114h, i18);
            this.f37112f = Arrays.copyOf(this.f37112f, this.f37110d);
            this.f37113g = Arrays.copyOf(this.f37113g, this.f37110d);
        }
        this.f37112f[length] = iVar.f37164c;
        this.f37114h[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f37113g;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f37113g[length] = this.f37115i;
            this.f37115i = length;
        }
        iVar.f37174m++;
        iVar.a(this.f37108b);
        int i19 = this.f37107a + 1;
        this.f37107a = i19;
        if (!this.f37117k) {
            this.f37116j++;
        }
        int[] iArr7 = this.f37112f;
        if (i19 >= iArr7.length) {
            this.f37117k = true;
        }
        if (this.f37116j >= iArr7.length) {
            this.f37117k = true;
            this.f37116j = iArr7.length - 1;
        }
    }

    @Override // w.b.a
    public float e(b bVar, boolean z10) {
        float f10 = f(bVar.f37118a);
        g(bVar.f37118a, z10);
        b.a aVar = bVar.f37122e;
        int i10 = aVar.i();
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarB = aVar.b(i11);
            h(iVarB, aVar.f(iVarB) * f10, z10);
        }
        return f10;
    }

    @Override // w.b.a
    public final float f(i iVar) {
        int i10 = this.f37115i;
        for (int i11 = 0; i10 != -1 && i11 < this.f37107a; i11++) {
            if (this.f37112f[i10] == iVar.f37164c) {
                return this.f37114h[i10];
            }
            i10 = this.f37113g[i10];
        }
        return 0.0f;
    }

    @Override // w.b.a
    public final float g(i iVar, boolean z10) {
        if (this.f37111e == iVar) {
            this.f37111e = null;
        }
        int i10 = this.f37115i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f37107a) {
            if (this.f37112f[i10] == iVar.f37164c) {
                if (i10 == this.f37115i) {
                    this.f37115i = this.f37113g[i10];
                } else {
                    int[] iArr = this.f37113g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    iVar.c(this.f37108b);
                }
                iVar.f37174m--;
                this.f37107a--;
                this.f37112f[i10] = -1;
                if (this.f37117k) {
                    this.f37116j = i10;
                }
                return this.f37114h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f37113g[i10];
        }
        return 0.0f;
    }

    @Override // w.b.a
    public void h(i iVar, float f10, boolean z10) {
        float f11 = f37106l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f37115i;
            if (i10 == -1) {
                this.f37115i = 0;
                this.f37114h[0] = f10;
                this.f37112f[0] = iVar.f37164c;
                this.f37113g[0] = -1;
                iVar.f37174m++;
                iVar.a(this.f37108b);
                this.f37107a++;
                if (this.f37117k) {
                    return;
                }
                int i11 = this.f37116j + 1;
                this.f37116j = i11;
                int[] iArr = this.f37112f;
                if (i11 >= iArr.length) {
                    this.f37117k = true;
                    this.f37116j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f37107a; i13++) {
                int i14 = this.f37112f[i10];
                int i15 = iVar.f37164c;
                if (i14 == i15) {
                    float[] fArr = this.f37114h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f37106l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f37115i) {
                            this.f37115i = this.f37113g[i10];
                        } else {
                            int[] iArr2 = this.f37113g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            iVar.c(this.f37108b);
                        }
                        if (this.f37117k) {
                            this.f37116j = i10;
                        }
                        iVar.f37174m--;
                        this.f37107a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f37113g[i10];
            }
            int length = this.f37116j;
            int i16 = length + 1;
            if (this.f37117k) {
                int[] iArr3 = this.f37112f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f37112f;
            if (length >= iArr4.length && this.f37107a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f37112f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f37112f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f37110d * 2;
                this.f37110d = i18;
                this.f37117k = false;
                this.f37116j = length - 1;
                this.f37114h = Arrays.copyOf(this.f37114h, i18);
                this.f37112f = Arrays.copyOf(this.f37112f, this.f37110d);
                this.f37113g = Arrays.copyOf(this.f37113g, this.f37110d);
            }
            this.f37112f[length] = iVar.f37164c;
            this.f37114h[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f37113g;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f37113g[length] = this.f37115i;
                this.f37115i = length;
            }
            iVar.f37174m++;
            iVar.a(this.f37108b);
            this.f37107a++;
            if (!this.f37117k) {
                this.f37116j++;
            }
            int i19 = this.f37116j;
            int[] iArr8 = this.f37112f;
            if (i19 >= iArr8.length) {
                this.f37117k = true;
                this.f37116j = iArr8.length - 1;
            }
        }
    }

    @Override // w.b.a
    public int i() {
        return this.f37107a;
    }

    @Override // w.b.a
    public float j(int i10) {
        int i11 = this.f37115i;
        for (int i12 = 0; i11 != -1 && i12 < this.f37107a; i12++) {
            if (i12 == i10) {
                return this.f37114h[i11];
            }
            i11 = this.f37113g[i11];
        }
        return 0.0f;
    }

    @Override // w.b.a
    public void k(float f10) {
        int i10 = this.f37115i;
        for (int i11 = 0; i10 != -1 && i11 < this.f37107a; i11++) {
            float[] fArr = this.f37114h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f37113g[i10];
        }
    }

    public String toString() {
        int i10 = this.f37115i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f37107a; i11++) {
            str = ((str + " -> ") + this.f37114h[i10] + " : ") + this.f37109c.f37127d[this.f37112f[i10]];
            i10 = this.f37113g[i10];
        }
        return str;
    }
}
