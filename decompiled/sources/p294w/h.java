package p294w;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class h extends p294w.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f37151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i[] f37152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f37153i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f37154j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f37155k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f37156l;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f37164c - iVar2.f37164c;
        }
    }

    class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f37158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f37159b;

        public b(h hVar) {
            this.f37159b = hVar;
        }

        public boolean a(i iVar, float f10) {
            boolean z10 = true;
            if (!this.f37158a.f37162a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = iVar.f37170i[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f37158a.f37170i[i10] = f12;
                    } else {
                        this.f37158a.f37170i[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f37158a.f37170i;
                float f13 = fArr[i11] + (iVar.f37170i[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f37158a.f37170i[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                h.this.G(this.f37158a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f37158a = iVar;
        }

        public final boolean c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f37158a.f37170i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f37158a.f37164c - ((i) obj).f37164c;
        }

        public final boolean e(i iVar) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = iVar.f37170i[i10];
                float f11 = this.f37158a.f37170i[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void f() {
            Arrays.fill(this.f37158a.f37170i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f37158a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f37158a.f37170i[i10] + " ";
                }
            }
            return str + "] " + this.f37158a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f37151g = CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        this.f37152h = new i[CipherStorageKeystoreAesGcm.IV.TAG_LENGTH];
        this.f37153i = new i[CipherStorageKeystoreAesGcm.IV.TAG_LENGTH];
        this.f37154j = 0;
        this.f37155k = new b(this);
        this.f37156l = cVar;
    }

    private final void F(i iVar) {
        int i10;
        int i11 = this.f37154j + 1;
        i[] iVarArr = this.f37152h;
        if (i11 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f37152h = iVarArr2;
            this.f37153i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f37152h;
        int i12 = this.f37154j;
        iVarArr3[i12] = iVar;
        int i13 = i12 + 1;
        this.f37154j = i13;
        if (i13 > 1 && iVarArr3[i12].f37164c > iVar.f37164c) {
            int i14 = 0;
            while (true) {
                i10 = this.f37154j;
                if (i14 >= i10) {
                    break;
                }
                this.f37153i[i14] = this.f37152h[i14];
                i14++;
            }
            Arrays.sort(this.f37153i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f37154j; i15++) {
                this.f37152h[i15] = this.f37153i[i15];
            }
        }
        iVar.f37162a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i10 = 0;
        while (i10 < this.f37154j) {
            if (this.f37152h[i10] == iVar) {
                while (true) {
                    int i11 = this.f37154j;
                    if (i10 >= i11 - 1) {
                        this.f37154j = i11 - 1;
                        iVar.f37162a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f37152h;
                        int i12 = i10 + 1;
                        iVarArr[i10] = iVarArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // p294w.b
    public void C(p294w.b bVar, boolean z10) {
        i iVar = bVar.f37118a;
        if (iVar == null) {
            return;
        }
        w.b.a aVar = bVar.f37122e;
        int i10 = aVar.i();
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarB = aVar.b(i11);
            float fJ = aVar.j(i11);
            this.f37155k.b(iVarB);
            if (this.f37155k.a(iVar, fJ)) {
                F(iVarB);
            }
            this.f37119b += bVar.f37119b * fJ;
        }
        G(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // p294w.b, w.d.a
    public i a(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f37154j; i11++) {
            i iVar = this.f37152h[i11];
            if (!zArr[iVar.f37164c]) {
                this.f37155k.b(iVar);
                if (i10 == -1) {
                    if (this.f37155k.c()) {
                        i10 = i11;
                    }
                } else if (this.f37155k.e(this.f37152h[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f37152h[i10];
    }

    @Override // p294w.b, w.d.a
    public void c(i iVar) {
        this.f37155k.b(iVar);
        this.f37155k.f();
        iVar.f37170i[iVar.f37166e] = 1.0f;
        F(iVar);
    }

    @Override // p294w.b, w.d.a
    public void clear() {
        this.f37154j = 0;
        this.f37119b = 0.0f;
    }

    @Override // p294w.b
    public String toString() {
        String str = " goal -> (" + this.f37119b + ") : ";
        for (int i10 = 0; i10 < this.f37154j; i10++) {
            this.f37155k.b(this.f37152h[i10]);
            str = str + this.f37155k + " ";
        }
        return str;
    }
}
