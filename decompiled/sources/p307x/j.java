package p307x;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends e implements i {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public e[] f37716w0 = new e[4];

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f37717x0 = 0;

    @Override // p307x.i
    public void b(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i10 = this.f37717x0 + 1;
        e[] eVarArr = this.f37716w0;
        if (i10 > eVarArr.length) {
            this.f37716w0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.f37716w0;
        int i11 = this.f37717x0;
        eVarArr2[i11] = eVar;
        this.f37717x0 = i11 + 1;
    }

    @Override // p307x.i
    public void c() {
        this.f37717x0 = 0;
        Arrays.fill(this.f37716w0, (Object) null);
    }

    @Override // p307x.i
    public void a(f fVar) {
    }
}
