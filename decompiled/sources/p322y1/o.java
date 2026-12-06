package p322y1;

import S0.O;
import S0.r;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.Arrays;
import java.util.Collections;
import p152l0.C2212t;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;
import p191o0.q;
import p204p0.d;

/* JADX INFO: loaded from: classes.dex */
public final class o implements InterfaceC2444m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f38642l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M f38643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f38644b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f38647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f38648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f38650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O f38651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f38652j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f38645c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f38646d = new a(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f38653k = -9223372036854775807L;

    private static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f38654f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f38655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f38656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f38657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f38658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f38659e;

        public a(int i10) {
            this.f38659e = new byte[i10];
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f38655a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f38659e;
                int length = bArr2.length;
                int i13 = this.f38657c;
                if (length < i13 + i12) {
                    this.f38659e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f38659e, this.f38657c, i12);
                this.f38657c += i12;
            }
        }

        public boolean b(int i10, int i11) {
            int i12 = this.f38656b;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.f38657c -= i11;
                                this.f38655a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            q.h("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.f38658d = this.f38657c;
                            this.f38656b = 4;
                        }
                    } else if (i10 > 31) {
                        q.h("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.f38656b = 3;
                    }
                } else if (i10 != 181) {
                    q.h("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.f38656b = 2;
                }
            } else if (i10 == 176) {
                this.f38656b = 1;
                this.f38655a = true;
            }
            byte[] bArr = f38654f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f38655a = false;
            this.f38657c = 0;
            this.f38656b = 0;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f38660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f38661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f38662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f38663d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f38664e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f38665f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f38666g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f38667h;

        public b(O o10) {
            this.f38660a = o10;
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f38662c) {
                int i12 = this.f38665f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f38665f = i12 + (i11 - i10);
                } else {
                    this.f38663d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f38662c = false;
                }
            }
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
        public void b(long j10, int i10, boolean z10) {
            AbstractC2240a.g(this.f38667h != -9223372036854775807L);
            if (this.f38664e == 182 && z10 && this.f38661b) {
                this.f38660a.a(this.f38667h, this.f38663d ? 1 : 0, (int) (j10 - this.f38666g), i10, null);
            }
            if (this.f38664e != 179) {
                this.f38666g = j10;
            }
        }

        public void c(int i10, long j10) {
            this.f38664e = i10;
            this.f38663d = false;
            this.f38661b = i10 == 182 || i10 == 179;
            this.f38662c = i10 == 182;
            this.f38665f = 0;
            this.f38667h = j10;
        }

        public void d() {
            this.f38661b = false;
            this.f38662c = false;
            this.f38663d = false;
            this.f38664e = -1;
        }
    }

    o(M m10) {
        this.f38643a = m10;
        if (m10 != null) {
            this.f38647e = new w(178, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            this.f38644b = new B();
        } else {
            this.f38647e = null;
            this.f38644b = null;
        }
    }

    private static C2212t a(a aVar, int i10, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f38659e, aVar.f38657c);
        A a10 = new A(bArrCopyOf);
        a10.s(i10);
        a10.s(4);
        a10.q();
        a10.r(8);
        if (a10.g()) {
            a10.r(4);
            a10.r(3);
        }
        int iH = a10.h(4);
        float f10 = 1.0f;
        if (iH == 15) {
            int iH2 = a10.h(8);
            int iH3 = a10.h(8);
            if (iH3 == 0) {
                q.h("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = iH2 / iH3;
            }
        } else {
            float[] fArr = f38642l;
            if (iH < fArr.length) {
                f10 = fArr[iH];
            } else {
                q.h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (a10.g()) {
            a10.r(2);
            a10.r(1);
            if (a10.g()) {
                a10.r(15);
                a10.q();
                a10.r(15);
                a10.q();
                a10.r(15);
                a10.q();
                a10.r(3);
                a10.r(11);
                a10.q();
                a10.r(15);
                a10.q();
            }
        }
        if (a10.h(2) != 0) {
            q.h("H263Reader", "Unhandled video object layer shape");
        }
        a10.q();
        int iH4 = a10.h(16);
        a10.q();
        if (a10.g()) {
            if (iH4 == 0) {
                q.h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = iH4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                a10.r(i11);
            }
        }
        a10.q();
        int iH5 = a10.h(13);
        a10.q();
        int iH6 = a10.h(13);
        a10.q();
        a10.q();
        return new C2212t.b().a0(str).o0("video/mp4v-es").v0(iH5).Y(iH6).k0(f10).b0(Collections.singletonList(bArrCopyOf)).K();
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) {
        AbstractC2240a.i(this.f38648f);
        AbstractC2240a.i(this.f38651i);
        int iF = b10.f();
        int iG = b10.g();
        byte[] bArrE = b10.e();
        this.f38649g += (long) b10.a();
        this.f38651i.c(b10, b10.a());
        while (true) {
            int iC = d.c(bArrE, iF, iG, this.f38645c);
            if (iC == iG) {
                break;
            }
            int i10 = iC + 3;
            int i11 = b10.e()[i10] & 255;
            int i12 = iC - iF;
            int i13 = 0;
            if (!this.f38652j) {
                if (i12 > 0) {
                    this.f38646d.a(bArrE, iF, iC);
                }
                if (this.f38646d.b(i11, i12 < 0 ? -i12 : 0)) {
                    O o10 = this.f38651i;
                    a aVar = this.f38646d;
                    o10.d(a(aVar, aVar.f38658d, (String) AbstractC2240a.e(this.f38650h)));
                    this.f38652j = true;
                }
            }
            this.f38648f.a(bArrE, iF, iC);
            w wVar = this.f38647e;
            if (wVar != null) {
                if (i12 > 0) {
                    wVar.a(bArrE, iF, iC);
                } else {
                    i13 = -i12;
                }
                if (this.f38647e.b(i13)) {
                    w wVar2 = this.f38647e;
                    ((B) N.i(this.f38644b)).S(this.f38647e.f38817d, d.r(wVar2.f38817d, wVar2.f38818e));
                    ((M) N.i(this.f38643a)).a(this.f38653k, this.f38644b);
                }
                if (i11 == 178 && b10.e()[iC + 2] == 1) {
                    this.f38647e.e(i11);
                }
            }
            int i14 = iG - iC;
            this.f38648f.b(this.f38649g - ((long) i14), i14, this.f38652j);
            this.f38648f.c(i11, this.f38653k);
            iF = i10;
        }
        if (!this.f38652j) {
            this.f38646d.a(bArrE, iF, iG);
        }
        this.f38648f.a(bArrE, iF, iG);
        w wVar3 = this.f38647e;
        if (wVar3 != null) {
            wVar3.a(bArrE, iF, iG);
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        d.a(this.f38645c);
        this.f38646d.c();
        b bVar = this.f38648f;
        if (bVar != null) {
            bVar.d();
        }
        w wVar = this.f38647e;
        if (wVar != null) {
            wVar.d();
        }
        this.f38649g = 0L;
        this.f38653k = -9223372036854775807L;
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
        AbstractC2240a.i(this.f38648f);
        if (z10) {
            this.f38648f.b(this.f38649g, 0, this.f38652j);
            this.f38648f.d();
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38650h = dVar.b();
        O oB = rVar.b(dVar.c(), 2);
        this.f38651i = oB;
        this.f38648f = new b(oB);
        M m10 = this.f38643a;
        if (m10 != null) {
            m10.b(rVar, dVar);
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38653k = j10;
    }
}
