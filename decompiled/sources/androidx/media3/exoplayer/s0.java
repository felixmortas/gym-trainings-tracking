package androidx.media3.exoplayer;

import J0.AbstractC0805w;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p152l0.C2195b;
import p282v0.AbstractC2290a;

/* JADX INFO: loaded from: classes.dex */
final class s0 extends AbstractC2290a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f15016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f15017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f15018j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f15019k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p152l0.K[] f15020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object[] f15021m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HashMap f15022n;

    class a extends AbstractC0805w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final l0.K.c f15023f;

        a(p152l0.K k10) {
            super(k10);
            this.f15023f = new l0.K.c();
        }

        @Override // J0.AbstractC0805w, p152l0.K
        public l0.K.b g(int i10, l0.K.b bVar, boolean z10) {
            l0.K.b bVarG = super.g(i10, bVar, z10);
            if (super.n(bVarG.f31083c, this.f15023f).f()) {
                bVarG.u(bVar.f31081a, bVar.f31082b, bVar.f31083c, bVar.f31084d, bVar.f31085e, C2195b.f31258g, true);
                return bVarG;
            }
            bVarG.f31086f = true;
            return bVarG;
        }
    }

    public s0(Collection collection, J0.d0 d0Var) {
        this(G(collection), H(collection), d0Var);
    }

    private static p152l0.K[] G(Collection collection) {
        p152l0.K[] kArr = new p152l0.K[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            kArr[i10] = ((b0) it.next()).b();
            i10++;
        }
        return kArr;
    }

    private static Object[] H(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            objArr[i10] = ((b0) it.next()).a();
            i10++;
        }
        return objArr;
    }

    @Override // p282v0.AbstractC2290a
    protected int A(int i10) {
        return this.f15019k[i10];
    }

    @Override // p282v0.AbstractC2290a
    protected p152l0.K D(int i10) {
        return this.f15020l[i10];
    }

    public s0 E(J0.d0 d0Var) {
        p152l0.K[] kArr = new p152l0.K[this.f15020l.length];
        int i10 = 0;
        while (true) {
            p152l0.K[] kArr2 = this.f15020l;
            if (i10 >= kArr2.length) {
                return new s0(kArr, this.f15021m, d0Var);
            }
            kArr[i10] = new a(kArr2[i10]);
            i10++;
        }
    }

    List F() {
        return Arrays.asList(this.f15020l);
    }

    @Override // p152l0.K
    public int i() {
        return this.f15017i;
    }

    @Override // p152l0.K
    public int p() {
        return this.f15016h;
    }

    @Override // p282v0.AbstractC2290a
    protected int s(Object obj) {
        Integer num = (Integer) this.f15022n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // p282v0.AbstractC2290a
    protected int t(int i10) {
        return p191o0.N.g(this.f15018j, i10 + 1, false, false);
    }

    @Override // p282v0.AbstractC2290a
    protected int u(int i10) {
        return p191o0.N.g(this.f15019k, i10 + 1, false, false);
    }

    @Override // p282v0.AbstractC2290a
    protected Object x(int i10) {
        return this.f15021m[i10];
    }

    @Override // p282v0.AbstractC2290a
    protected int z(int i10) {
        return this.f15018j[i10];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private s0(p152l0.K[] kArr, Object[] objArr, J0.d0 d0Var) {
        super(false, d0Var);
        int i10 = 0;
        int length = kArr.length;
        this.f15020l = kArr;
        this.f15018j = new int[length];
        this.f15019k = new int[length];
        this.f15021m = objArr;
        this.f15022n = new HashMap();
        int length2 = kArr.length;
        int iP = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length2) {
            p152l0.K k10 = kArr[i10];
            this.f15020l[i12] = k10;
            this.f15019k[i12] = iP;
            this.f15018j[i12] = i11;
            iP += k10.p();
            i11 += this.f15020l[i12].i();
            this.f15022n.put(objArr[i12], Integer.valueOf(i12));
            i10++;
            i12++;
        }
        this.f15016h = iP;
        this.f15017i = i11;
    }
}
