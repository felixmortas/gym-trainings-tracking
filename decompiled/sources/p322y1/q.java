package p322y1;

import S0.O;
import S0.r;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.Collections;
import p152l0.C2203j;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2244e;
import p191o0.B;
import p191o0.N;
import p204p0.d;

/* JADX INFO: loaded from: classes.dex */
public final class q implements InterfaceC2444m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f38718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O f38720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f38721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f38722e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f38729l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f38723f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f38724g = new w(32, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f38725h = new w(33, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final w f38726i = new w(34, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f38727j = new w(39, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w f38728k = new w(40, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f38730m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final B f38731n = new B();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f38732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f38733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f38734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f38735d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f38736e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f38737f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f38738g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f38739h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f38740i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f38741j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f38742k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f38743l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f38744m;

        public a(O o10) {
            this.f38732a = o10;
        }

        private static boolean c(int i10) {
            return (32 <= i10 && i10 <= 35) || i10 == 39;
        }

        private static boolean d(int i10) {
            return i10 < 32 || i10 == 40;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void e(int i10) {
            long j10 = this.f38743l;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f38744m;
            this.f38732a.a(j10, z10 ? 1 : 0, (int) (this.f38733b - this.f38742k), i10, null);
        }

        public void a(long j10) {
            this.f38744m = this.f38734c;
            e((int) (j10 - this.f38733b));
            this.f38742k = this.f38733b;
            this.f38733b = j10;
            e(0);
            this.f38740i = false;
        }

        public void b(long j10, int i10, boolean z10) {
            if (this.f38741j && this.f38738g) {
                this.f38744m = this.f38734c;
                this.f38741j = false;
            } else if (this.f38739h || this.f38738g) {
                if (z10 && this.f38740i) {
                    e(i10 + ((int) (j10 - this.f38733b)));
                }
                this.f38742k = this.f38733b;
                this.f38743l = this.f38736e;
                this.f38744m = this.f38734c;
                this.f38740i = true;
            }
        }

        public void f(byte[] bArr, int i10, int i11) {
            if (this.f38737f) {
                int i12 = this.f38735d;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.f38735d = i12 + (i11 - i10);
                } else {
                    this.f38738g = (bArr[i13] & 128) != 0;
                    this.f38737f = false;
                }
            }
        }

        public void g() {
            this.f38737f = false;
            this.f38738g = false;
            this.f38739h = false;
            this.f38740i = false;
            this.f38741j = false;
        }

        public void h(long j10, int i10, int i11, long j11, boolean z10) {
            this.f38738g = false;
            this.f38739h = false;
            this.f38736e = j11;
            this.f38735d = 0;
            this.f38733b = j10;
            if (!d(i11)) {
                if (this.f38740i && !this.f38741j) {
                    if (z10) {
                        e(i10);
                    }
                    this.f38740i = false;
                }
                if (c(i11)) {
                    this.f38739h = !this.f38741j;
                    this.f38741j = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.f38734c = z11;
            this.f38737f = z11 || i11 <= 9;
        }
    }

    public q(F f10) {
        this.f38718a = f10;
    }

    private void a() {
        AbstractC2240a.i(this.f38720c);
        N.i(this.f38721d);
    }

    private void g(long j10, int i10, int i11, long j11) {
        this.f38721d.b(j10, i10, this.f38722e);
        if (!this.f38722e) {
            this.f38724g.b(i11);
            this.f38725h.b(i11);
            this.f38726i.b(i11);
            if (this.f38724g.c() && this.f38725h.c() && this.f38726i.c()) {
                this.f38720c.d(i(this.f38719b, this.f38724g, this.f38725h, this.f38726i));
                this.f38722e = true;
            }
        }
        if (this.f38727j.b(i11)) {
            w wVar = this.f38727j;
            this.f38731n.S(this.f38727j.f38817d, d.r(wVar.f38817d, wVar.f38818e));
            this.f38731n.V(5);
            this.f38718a.a(j11, this.f38731n);
        }
        if (this.f38728k.b(i11)) {
            w wVar2 = this.f38728k;
            this.f38731n.S(this.f38728k.f38817d, d.r(wVar2.f38817d, wVar2.f38818e));
            this.f38731n.V(5);
            this.f38718a.a(j11, this.f38731n);
        }
    }

    private void h(byte[] bArr, int i10, int i11) {
        this.f38721d.f(bArr, i10, i11);
        if (!this.f38722e) {
            this.f38724g.a(bArr, i10, i11);
            this.f38725h.a(bArr, i10, i11);
            this.f38726i.a(bArr, i10, i11);
        }
        this.f38727j.a(bArr, i10, i11);
        this.f38728k.a(bArr, i10, i11);
    }

    private static C2212t i(String str, w wVar, w wVar2, w wVar3) {
        int i10 = wVar.f38818e;
        byte[] bArr = new byte[wVar2.f38818e + i10 + wVar3.f38818e];
        System.arraycopy(wVar.f38817d, 0, bArr, 0, i10);
        System.arraycopy(wVar2.f38817d, 0, bArr, wVar.f38818e, wVar2.f38818e);
        System.arraycopy(wVar3.f38817d, 0, bArr, wVar.f38818e + wVar2.f38818e, wVar3.f38818e);
        d.a aVarH = d.h(wVar2.f38817d, 3, wVar2.f38818e);
        return new C2212t.b().a0(str).o0("video/hevc").O(AbstractC2244e.c(aVarH.f33538a, aVarH.f33539b, aVarH.f33540c, aVarH.f33541d, aVarH.f33545h, aVarH.f33546i)).v0(aVarH.f33548k).Y(aVarH.f33549l).P(new C2203j.b().d(aVarH.f33552o).c(aVarH.f33553p).e(aVarH.f33554q).g(aVarH.f33543f + 8).b(aVarH.f33544g + 8).a()).k0(aVarH.f33550m).g0(aVarH.f33551n).b0(Collections.singletonList(bArr)).K();
    }

    private void j(long j10, int i10, int i11, long j11) {
        this.f38721d.h(j10, i10, i11, j11, this.f38722e);
        if (!this.f38722e) {
            this.f38724g.e(i11);
            this.f38725h.e(i11);
            this.f38726i.e(i11);
        }
        this.f38727j.e(i11);
        this.f38728k.e(i11);
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) {
        a();
        while (b10.a() > 0) {
            int iF = b10.f();
            int iG = b10.g();
            byte[] bArrE = b10.e();
            this.f38729l += (long) b10.a();
            this.f38720c.c(b10, b10.a());
            while (iF < iG) {
                int iC = d.c(bArrE, iF, iG, this.f38723f);
                if (iC == iG) {
                    h(bArrE, iF, iG);
                    return;
                }
                int iE = d.e(bArrE, iC);
                int i10 = iC - iF;
                if (i10 > 0) {
                    h(bArrE, iF, iC);
                }
                int i11 = iG - iC;
                long j10 = this.f38729l - ((long) i11);
                g(j10, i11, i10 < 0 ? -i10 : 0, this.f38730m);
                j(j10, i11, iE, this.f38730m);
                iF = iC + 3;
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38729l = 0L;
        this.f38730m = -9223372036854775807L;
        d.a(this.f38723f);
        this.f38724g.d();
        this.f38725h.d();
        this.f38726i.d();
        this.f38727j.d();
        this.f38728k.d();
        a aVar = this.f38721d;
        if (aVar != null) {
            aVar.g();
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
        a();
        if (z10) {
            this.f38721d.a(this.f38729l);
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38719b = dVar.b();
        O oB = rVar.b(dVar.c(), 2);
        this.f38720c = oB;
        this.f38721d = new a(oB);
        this.f38718a.b(rVar, dVar);
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38730m = j10;
    }
}
