package L0;

import J0.a0;
import S0.C0881m;
import S0.O;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f4343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0[] f4344b;

    public c(int[] iArr, a0[] a0VarArr) {
        this.f4343a = iArr;
        this.f4344b = a0VarArr;
    }

    public int[] a() {
        int[] iArr = new int[this.f4344b.length];
        int i10 = 0;
        while (true) {
            a0[] a0VarArr = this.f4344b;
            if (i10 >= a0VarArr.length) {
                return iArr;
            }
            iArr[i10] = a0VarArr[i10].H();
            i10++;
        }
    }

    @Override // L0.f.b
    public O b(int i10, int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = this.f4343a;
            if (i12 >= iArr.length) {
                q.c("BaseMediaChunkOutput", "Unmatched track of type: " + i11);
                return new C0881m();
            }
            if (i11 == iArr[i12]) {
                return this.f4344b[i12];
            }
            i12++;
        }
    }

    public void c(long j10) {
        for (a0 a0Var : this.f4344b) {
            a0Var.a0(j10);
        }
    }
}
