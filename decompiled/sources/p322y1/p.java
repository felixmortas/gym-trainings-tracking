package p322y1;

import S0.O;
import S0.r;
import android.util.SparseArray;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.Arrays;
import p152l0.C2203j;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2244e;
import p191o0.B;
import p191o0.N;
import p204p0.d;
import p204p0.e;

/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC2444m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f38668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f38669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f38670c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38674g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f38676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O f38677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f38678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f38679l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f38681n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f38675h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w f38671d = new w(7, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f38672e = new w(8, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f38673f = new w(6, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f38680m = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final B f38682o = new B();

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f38683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f38684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f38685c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SparseArray f38686d = new SparseArray();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final SparseArray f38687e = new SparseArray();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final e f38688f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f38689g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f38690h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f38691i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f38692j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f38693k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f38694l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a f38695m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private a f38696n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f38697o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f38698p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f38699q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f38700r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f38701s;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f38702a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f38703b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private d.c f38704c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f38705d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f38706e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f38707f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f38708g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f38709h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f38710i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f38711j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f38712k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f38713l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f38714m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private int f38715n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f38716o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f38717p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i10;
                int i11;
                int i12;
                boolean z10;
                if (!this.f38702a) {
                    return false;
                }
                if (!aVar.f38702a) {
                    return true;
                }
                d.c cVar = (d.c) AbstractC2240a.i(this.f38704c);
                d.c cVar2 = (d.c) AbstractC2240a.i(aVar.f38704c);
                return (this.f38707f == aVar.f38707f && this.f38708g == aVar.f38708g && this.f38709h == aVar.f38709h && (!this.f38710i || !aVar.f38710i || this.f38711j == aVar.f38711j) && (((i10 = this.f38705d) == (i11 = aVar.f38705d) || (i10 != 0 && i11 != 0)) && (((i12 = cVar.f33571n) != 0 || cVar2.f33571n != 0 || (this.f38714m == aVar.f38714m && this.f38715n == aVar.f38715n)) && ((i12 != 1 || cVar2.f33571n != 1 || (this.f38716o == aVar.f38716o && this.f38717p == aVar.f38717p)) && (z10 = this.f38712k) == aVar.f38712k && (!z10 || this.f38713l == aVar.f38713l))))) ? false : true;
            }

            public void b() {
                this.f38703b = false;
                this.f38702a = false;
            }

            public boolean d() {
                if (!this.f38703b) {
                    return false;
                }
                int i10 = this.f38706e;
                return i10 == 7 || i10 == 2;
            }

            public void e(d.c cVar, int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, int i14, int i15, int i16, int i17, int i18) {
                this.f38704c = cVar;
                this.f38705d = i10;
                this.f38706e = i11;
                this.f38707f = i12;
                this.f38708g = i13;
                this.f38709h = z10;
                this.f38710i = z11;
                this.f38711j = z12;
                this.f38712k = z13;
                this.f38713l = i14;
                this.f38714m = i15;
                this.f38715n = i16;
                this.f38716o = i17;
                this.f38717p = i18;
                this.f38702a = true;
                this.f38703b = true;
            }

            public void f(int i10) {
                this.f38706e = i10;
                this.f38703b = true;
            }
        }

        public b(O o10, boolean z10, boolean z11) {
            this.f38683a = o10;
            this.f38684b = z10;
            this.f38685c = z11;
            this.f38695m = new a();
            this.f38696n = new a();
            byte[] bArr = new byte[CipherStorageKeystoreAesGcm.IV.TAG_LENGTH];
            this.f38689g = bArr;
            this.f38688f = new e(bArr, 0, 0);
            h();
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
            long j10 = this.f38699q;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f38700r;
            this.f38683a.a(j10, z10 ? 1 : 0, (int) (this.f38692j - this.f38698p), i10, null);
        }

        private void i() {
            boolean zD = this.f38684b ? this.f38696n.d() : this.f38701s;
            boolean z10 = this.f38700r;
            int i10 = this.f38691i;
            boolean z11 = true;
            if (i10 != 5 && (!zD || i10 != 1)) {
                z11 = false;
            }
            this.f38700r = z10 | z11;
        }

        /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:0x0109  */
        /* JADX WARN: Code duplicated, block: B:54:0x010c  */
        /* JADX WARN: Code duplicated, block: B:56:0x0110  */
        /* JADX WARN: Code duplicated, block: B:59:0x011a  */
        /* JADX WARN: Code duplicated, block: B:60:0x0123  */
        /* JADX WARN: Code duplicated, block: B:63:0x0129  */
        /* JADX WARN: Code duplicated, block: B:66:0x0134  */
        /* JADX WARN: Code duplicated, block: B:76:0x0161  */
        public void a(byte[] bArr, int i10, int i11) {
            boolean z10;
            boolean z11;
            boolean zD;
            boolean z12;
            int iH;
            int i12;
            int i13;
            int iG;
            int i14;
            int iG2;
            int iE;
            if (this.f38693k) {
                int i15 = i11 - i10;
                byte[] bArr2 = this.f38689g;
                int length = bArr2.length;
                int i16 = this.f38690h;
                if (length < i16 + i15) {
                    this.f38689g = Arrays.copyOf(bArr2, (i16 + i15) * 2);
                }
                System.arraycopy(bArr, i10, this.f38689g, this.f38690h, i15);
                int i17 = this.f38690h + i15;
                this.f38690h = i17;
                this.f38688f.i(this.f38689g, 0, i17);
                if (this.f38688f.b(8)) {
                    this.f38688f.k();
                    int iE2 = this.f38688f.e(2);
                    this.f38688f.l(5);
                    if (this.f38688f.c()) {
                        this.f38688f.h();
                        if (this.f38688f.c()) {
                            int iH2 = this.f38688f.h();
                            if (!this.f38685c) {
                                this.f38693k = false;
                                this.f38696n.f(iH2);
                                return;
                            }
                            if (this.f38688f.c()) {
                                int iH3 = this.f38688f.h();
                                if (this.f38687e.indexOfKey(iH3) < 0) {
                                    this.f38693k = false;
                                    return;
                                }
                                d.b bVar = (d.b) this.f38687e.get(iH3);
                                d.c cVar = (d.c) this.f38686d.get(bVar.f33556b);
                                if (cVar.f33568k) {
                                    if (!this.f38688f.b(2)) {
                                        return;
                                    } else {
                                        this.f38688f.l(2);
                                    }
                                }
                                if (this.f38688f.b(cVar.f33570m)) {
                                    int iE3 = this.f38688f.e(cVar.f33570m);
                                    if (!cVar.f33569l) {
                                        if (this.f38688f.b(1)) {
                                            boolean zD2 = this.f38688f.d();
                                            if (!zD2) {
                                                z10 = zD2;
                                                z11 = false;
                                            } else {
                                                if (!this.f38688f.b(1)) {
                                                    return;
                                                }
                                                z10 = zD2;
                                                z11 = true;
                                                zD = this.f38688f.d();
                                            }
                                            if (this.f38691i == 5) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                iH = 0;
                                            } else if (!this.f38688f.c()) {
                                                return;
                                            } else {
                                                iH = this.f38688f.h();
                                            }
                                            i12 = cVar.f33571n;
                                            if (i12 != 0) {
                                                if (this.f38688f.b(cVar.f33572o)) {
                                                    iE = this.f38688f.e(cVar.f33572o);
                                                    if (bVar.f33557c || z10) {
                                                        i13 = iE;
                                                        iG = 0;
                                                    } else {
                                                        if (!this.f38688f.c()) {
                                                            return;
                                                        }
                                                        iG = this.f38688f.g();
                                                        i13 = iE;
                                                        i14 = 0;
                                                    }
                                                    iG2 = i14;
                                                    this.f38696n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                                    this.f38693k = false;
                                                }
                                                return;
                                            }
                                            if (i12 == 1 || cVar.f33573p) {
                                                i13 = 0;
                                                iG = 0;
                                            } else {
                                                if (!this.f38688f.c()) {
                                                    return;
                                                }
                                                int iG3 = this.f38688f.g();
                                                if (!bVar.f33557c || z10) {
                                                    i14 = iG3;
                                                    i13 = 0;
                                                    iG = 0;
                                                    iG2 = 0;
                                                } else {
                                                    if (!this.f38688f.c()) {
                                                        return;
                                                    }
                                                    iG2 = this.f38688f.g();
                                                    i14 = iG3;
                                                    i13 = 0;
                                                    iG = 0;
                                                }
                                            }
                                            this.f38696n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                            this.f38693k = false;
                                            i14 = iG;
                                            iG2 = i14;
                                            this.f38696n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                            this.f38693k = false;
                                        }
                                        return;
                                    }
                                    z10 = false;
                                    z11 = false;
                                    zD = z11;
                                    if (this.f38691i == 5) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        iH = 0;
                                    } else if (!this.f38688f.c()) {
                                        return;
                                    } else {
                                        iH = this.f38688f.h();
                                    }
                                    i12 = cVar.f33571n;
                                    if (i12 != 0) {
                                        if (i12 == 1) {
                                        }
                                        i13 = 0;
                                        iG = 0;
                                    } else {
                                        if (this.f38688f.b(cVar.f33572o)) {
                                            return;
                                        }
                                        iE = this.f38688f.e(cVar.f33572o);
                                        if (bVar.f33557c) {
                                        }
                                        i13 = iE;
                                        iG = 0;
                                    }
                                    i14 = iG;
                                    iG2 = i14;
                                    this.f38696n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                    this.f38693k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public void b(long j10) {
            i();
            this.f38692j = j10;
            e(0);
            this.f38697o = false;
        }

        public boolean c(long j10, int i10, boolean z10) {
            if (this.f38691i == 9 || (this.f38685c && this.f38696n.c(this.f38695m))) {
                if (z10 && this.f38697o) {
                    e(i10 + ((int) (j10 - this.f38692j)));
                }
                this.f38698p = this.f38692j;
                this.f38699q = this.f38694l;
                this.f38700r = false;
                this.f38697o = true;
            }
            i();
            return this.f38700r;
        }

        public boolean d() {
            return this.f38685c;
        }

        public void f(d.b bVar) {
            this.f38687e.append(bVar.f33555a, bVar);
        }

        public void g(d.c cVar) {
            this.f38686d.append(cVar.f33561d, cVar);
        }

        public void h() {
            this.f38693k = false;
            this.f38697o = false;
            this.f38696n.b();
        }

        public void j(long j10, int i10, long j11, boolean z10) {
            this.f38691i = i10;
            this.f38694l = j11;
            this.f38692j = j10;
            this.f38701s = z10;
            if (!this.f38684b || i10 != 1) {
                if (!this.f38685c) {
                    return;
                }
                if (i10 != 5 && i10 != 1 && i10 != 2) {
                    return;
                }
            }
            a aVar = this.f38695m;
            this.f38695m = this.f38696n;
            this.f38696n = aVar;
            aVar.b();
            this.f38690h = 0;
            this.f38693k = true;
        }
    }

    public p(F f10, boolean z10, boolean z11) {
        this.f38668a = f10;
        this.f38669b = z10;
        this.f38670c = z11;
    }

    private void a() {
        AbstractC2240a.i(this.f38677j);
        N.i(this.f38678k);
    }

    private void g(long j10, int i10, int i11, long j11) {
        if (!this.f38679l || this.f38678k.d()) {
            this.f38671d.b(i11);
            this.f38672e.b(i11);
            if (this.f38679l) {
                if (this.f38671d.c()) {
                    w wVar = this.f38671d;
                    this.f38678k.g(d.l(wVar.f38817d, 3, wVar.f38818e));
                    this.f38671d.d();
                } else if (this.f38672e.c()) {
                    w wVar2 = this.f38672e;
                    this.f38678k.f(d.j(wVar2.f38817d, 3, wVar2.f38818e));
                    this.f38672e.d();
                }
            } else if (this.f38671d.c() && this.f38672e.c()) {
                ArrayList arrayList = new ArrayList();
                w wVar3 = this.f38671d;
                arrayList.add(Arrays.copyOf(wVar3.f38817d, wVar3.f38818e));
                w wVar4 = this.f38672e;
                arrayList.add(Arrays.copyOf(wVar4.f38817d, wVar4.f38818e));
                w wVar5 = this.f38671d;
                d.c cVarL = d.l(wVar5.f38817d, 3, wVar5.f38818e);
                w wVar6 = this.f38672e;
                d.b bVarJ = d.j(wVar6.f38817d, 3, wVar6.f38818e);
                this.f38677j.d(new C2212t.b().a0(this.f38676i).o0("video/avc").O(AbstractC2244e.a(cVarL.f33558a, cVarL.f33559b, cVarL.f33560c)).v0(cVarL.f33563f).Y(cVarL.f33564g).P(new C2203j.b().d(cVarL.f33574q).c(cVarL.f33575r).e(cVarL.f33576s).g(cVarL.f33566i + 8).b(cVarL.f33567j + 8).a()).k0(cVarL.f33565h).b0(arrayList).g0(cVarL.f33577t).K());
                this.f38679l = true;
                this.f38678k.g(cVarL);
                this.f38678k.f(bVarJ);
                this.f38671d.d();
                this.f38672e.d();
            }
        }
        if (this.f38673f.b(i11)) {
            w wVar7 = this.f38673f;
            this.f38682o.S(this.f38673f.f38817d, d.r(wVar7.f38817d, wVar7.f38818e));
            this.f38682o.U(4);
            this.f38668a.a(j11, this.f38682o);
        }
        if (this.f38678k.c(j10, i10, this.f38679l)) {
            this.f38681n = false;
        }
    }

    private void h(byte[] bArr, int i10, int i11) {
        if (!this.f38679l || this.f38678k.d()) {
            this.f38671d.a(bArr, i10, i11);
            this.f38672e.a(bArr, i10, i11);
        }
        this.f38673f.a(bArr, i10, i11);
        this.f38678k.a(bArr, i10, i11);
    }

    private void i(long j10, int i10, long j11) {
        if (!this.f38679l || this.f38678k.d()) {
            this.f38671d.e(i10);
            this.f38672e.e(i10);
        }
        this.f38673f.e(i10);
        this.f38678k.j(j10, i10, j11, this.f38681n);
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) {
        a();
        int iF = b10.f();
        int iG = b10.g();
        byte[] bArrE = b10.e();
        this.f38674g += (long) b10.a();
        this.f38677j.c(b10, b10.a());
        while (true) {
            int iC = d.c(bArrE, iF, iG, this.f38675h);
            if (iC == iG) {
                h(bArrE, iF, iG);
                return;
            }
            int iF2 = d.f(bArrE, iC);
            int i10 = iC - iF;
            if (i10 > 0) {
                h(bArrE, iF, iC);
            }
            int i11 = iG - iC;
            long j10 = this.f38674g - ((long) i11);
            g(j10, i11, i10 < 0 ? -i10 : 0, this.f38680m);
            i(j10, iF2, this.f38680m);
            iF = iC + 3;
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38674g = 0L;
        this.f38681n = false;
        this.f38680m = -9223372036854775807L;
        d.a(this.f38675h);
        this.f38671d.d();
        this.f38672e.d();
        this.f38673f.d();
        b bVar = this.f38678k;
        if (bVar != null) {
            bVar.h();
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
        a();
        if (z10) {
            this.f38678k.b(this.f38674g);
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38676i = dVar.b();
        O oB = rVar.b(dVar.c(), 2);
        this.f38677j = oB;
        this.f38678k = new b(oB, this.f38669b, this.f38670c);
        this.f38668a.b(rVar, dVar);
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38680m = j10;
        this.f38681n |= (i10 & 2) != 0;
    }
}
