package p322y1;

import S0.O;
import S0.r;
import android.util.Pair;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.Arrays;
import java.util.Collections;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;
import p204p0.d;

/* JADX INFO: loaded from: classes.dex */
public final class n implements InterfaceC2444m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final double[] f38620q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f38622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M f38623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B f38624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f38625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f38626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f38627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f38628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f38629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f38630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f38631k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f38632l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f38633m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f38634n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f38635o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f38636p;

    private static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f38637e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f38638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f38639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f38640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f38641d;

        public a(int i10) {
            this.f38641d = new byte[i10];
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f38638a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f38641d;
                int length = bArr2.length;
                int i13 = this.f38639b;
                if (length < i13 + i12) {
                    this.f38641d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f38641d, this.f38639b, i12);
                this.f38639b += i12;
            }
        }

        public boolean b(int i10, int i11) {
            if (this.f38638a) {
                int i12 = this.f38639b - i11;
                this.f38639b = i12;
                if (this.f38640c != 0 || i10 != 181) {
                    this.f38638a = false;
                    return true;
                }
                this.f38640c = i12;
            } else if (i10 == 179) {
                this.f38638a = true;
            }
            byte[] bArr = f38637e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f38638a = false;
            this.f38639b = 0;
            this.f38640c = 0;
        }
    }

    public n() {
        this(null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    private static Pair a(a aVar, String str) {
        float f10;
        int i10;
        float f11;
        int i11;
        long j10;
        double[] dArr;
        double d10;
        int i12;
        int i13;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f38641d, aVar.f38639b);
        int i14 = bArrCopyOf[4] & 255;
        byte b10 = bArrCopyOf[5];
        int i15 = (i14 << 4) | ((b10 & 255) >> 4);
        int i16 = ((b10 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i17 = (bArrCopyOf[7] & 240) >> 4;
        if (i17 == 2) {
            f10 = i16 * 4;
            i10 = i15 * 3;
        } else {
            if (i17 != 3) {
                if (i17 != 4) {
                    f11 = 1.0f;
                } else {
                    f10 = i16 * 121;
                    i10 = i15 * 100;
                }
                C2212t c2212tK = new C2212t.b().a0(str).o0("video/mpeg2").v0(i15).Y(i16).k0(f11).b0(Collections.singletonList(bArrCopyOf)).K();
                i11 = (bArrCopyOf[7] & 15) - 1;
                if (i11 >= 0) {
                    dArr = f38620q;
                    if (i11 < dArr.length) {
                        d10 = dArr[i11];
                        byte b11 = bArrCopyOf[aVar.f38640c + 9];
                        i12 = (b11 & 96) >> 5;
                        i13 = b11 & 31;
                        if (i12 != i13) {
                            d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                        }
                        j10 = (long) (1000000.0d / d10);
                    } else {
                        j10 = 0;
                    }
                } else {
                    j10 = 0;
                }
                return Pair.create(c2212tK, Long.valueOf(j10));
            }
            f10 = i16 * 16;
            i10 = i15 * 9;
        }
        f11 = f10 / i10;
        C2212t c2212tK2 = new C2212t.b().a0(str).o0("video/mpeg2").v0(i15).Y(i16).k0(f11).b0(Collections.singletonList(bArrCopyOf)).K();
        i11 = (bArrCopyOf[7] & 15) - 1;
        if (i11 >= 0) {
            dArr = f38620q;
            if (i11 < dArr.length) {
                d10 = dArr[i11];
                byte b12 = bArrCopyOf[aVar.f38640c + 9];
                i12 = (b12 & 96) >> 5;
                i13 = b12 & 31;
                if (i12 != i13) {
                    d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                }
                j10 = (long) (1000000.0d / d10);
            } else {
                j10 = 0;
            }
        } else {
            j10 = 0;
        }
        return Pair.create(c2212tK2, Long.valueOf(j10));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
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
    @Override // p322y1.InterfaceC2444m
    public void b(B b10) {
        boolean z10;
        int i10;
        AbstractC2240a.i(this.f38622b);
        int iF = b10.f();
        int iG = b10.g();
        byte[] bArrE = b10.e();
        this.f38628h += (long) b10.a();
        this.f38622b.c(b10, b10.a());
        while (true) {
            int iC = d.c(bArrE, iF, iG, this.f38626f);
            if (iC == iG) {
                break;
            }
            int i11 = iC + 3;
            int i12 = b10.e()[i11] & 255;
            int i13 = iC - iF;
            if (!this.f38630j) {
                if (i13 > 0) {
                    this.f38627g.a(bArrE, iF, iC);
                }
                if (this.f38627g.b(i12, i13 < 0 ? -i13 : 0)) {
                    Pair pairA = a(this.f38627g, (String) AbstractC2240a.e(this.f38621a));
                    this.f38622b.d((C2212t) pairA.first);
                    this.f38631k = ((Long) pairA.second).longValue();
                    this.f38630j = true;
                }
            }
            w wVar = this.f38625e;
            if (wVar != null) {
                if (i13 > 0) {
                    wVar.a(bArrE, iF, iC);
                    i10 = 0;
                } else {
                    i10 = -i13;
                }
                if (this.f38625e.b(i10)) {
                    w wVar2 = this.f38625e;
                    ((B) N.i(this.f38624d)).S(this.f38625e.f38817d, d.r(wVar2.f38817d, wVar2.f38818e));
                    ((M) N.i(this.f38623c)).a(this.f38634n, this.f38624d);
                }
                if (i12 == 178 && b10.e()[iC + 2] == 1) {
                    this.f38625e.e(i12);
                }
            }
            if (i12 == 0 || i12 == 179) {
                int i14 = iG - iC;
                if (this.f38636p && this.f38630j) {
                    long j10 = this.f38634n;
                    if (j10 != -9223372036854775807L) {
                        this.f38622b.a(j10, this.f38635o ? 1 : 0, ((int) (this.f38628h - this.f38633m)) - i14, i14, null);
                    }
                }
                if (!this.f38629i || this.f38636p) {
                    this.f38633m = this.f38628h - ((long) i14);
                    long j11 = this.f38632l;
                    if (j11 == -9223372036854775807L) {
                        long j12 = this.f38634n;
                        j11 = j12 != -9223372036854775807L ? j12 + this.f38631k : -9223372036854775807L;
                    }
                    this.f38634n = j11;
                    this.f38635o = false;
                    this.f38632l = -9223372036854775807L;
                    z10 = true;
                    this.f38629i = true;
                } else {
                    z10 = true;
                }
                this.f38636p = i12 == 0 ? z10 : false;
            } else {
                if (i12 == 184) {
                    this.f38635o = true;
                }
                iG = iG;
            }
            iG = iG;
            iF = i11;
        }
        if (!this.f38630j) {
            this.f38627g.a(bArrE, iF, iG);
        }
        w wVar3 = this.f38625e;
        if (wVar3 != null) {
            wVar3.a(bArrE, iF, iG);
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        d.a(this.f38626f);
        this.f38627g.c();
        w wVar = this.f38625e;
        if (wVar != null) {
            wVar.d();
        }
        this.f38628h = 0L;
        this.f38629i = false;
        this.f38632l = -9223372036854775807L;
        this.f38634n = -9223372036854775807L;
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
    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
        AbstractC2240a.i(this.f38622b);
        if (z10) {
            boolean z11 = this.f38635o;
            this.f38622b.a(this.f38634n, z11 ? 1 : 0, (int) (this.f38628h - this.f38633m), 0, null);
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38621a = dVar.b();
        this.f38622b = rVar.b(dVar.c(), 2);
        M m10 = this.f38623c;
        if (m10 != null) {
            m10.b(rVar, dVar);
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38632l = j10;
    }

    n(M m10) {
        this.f38623c = m10;
        this.f38626f = new boolean[4];
        this.f38627g = new a(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        if (m10 != null) {
            this.f38625e = new w(178, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            this.f38624d = new B();
        } else {
            this.f38625e = null;
            this.f38624d = null;
        }
        this.f38632l = -9223372036854775807L;
        this.f38634n = -9223372036854775807L;
    }
}
