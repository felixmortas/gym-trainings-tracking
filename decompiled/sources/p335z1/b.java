package p335z1;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.O;
import S0.T;
import S0.r;
import S0.u;
import android.util.Pair;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import p152l0.C;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0884p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f39060h = new u() { // from class: z1.a
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return b.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f39061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f39062b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC0665b f39065e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39063c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f39064d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f39066f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f39067g = -1;

    private static final class a implements InterfaceC0665b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int[] f39068m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int[] f39069n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f39070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f39071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p335z1.c f39072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f39073d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f39074e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final B f39075f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f39076g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final C2212t f39077h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f39078i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f39079j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f39080k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f39081l;

        public a(r rVar, O o10, p335z1.c cVar) throws C {
            this.f39070a = rVar;
            this.f39071b = o10;
            this.f39072c = cVar;
            int iMax = Math.max(1, cVar.f39092c / 10);
            this.f39076g = iMax;
            B b10 = new B(cVar.f39096g);
            b10.z();
            int iZ = b10.z();
            this.f39073d = iZ;
            int i10 = cVar.f39091b;
            int i11 = (((cVar.f39094e - (i10 * 4)) * 8) / (cVar.f39095f * i10)) + 1;
            if (iZ == i11) {
                int iK = N.k(iMax, iZ);
                this.f39074e = new byte[cVar.f39094e * iK];
                this.f39075f = new B(iK * h(iZ, i10));
                int i12 = ((cVar.f39092c * cVar.f39094e) * 8) / iZ;
                this.f39077h = new C2212t.b().o0("audio/raw").M(i12).j0(i12).f0(h(iMax, i10)).N(cVar.f39091b).p0(cVar.f39092c).i0(2).K();
                return;
            }
            throw C.a("Expected frames per block: " + i11 + "; got: " + iZ, null);
        }

        private void d(byte[] bArr, int i10, B b10) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.f39072c.f39091b; i12++) {
                    e(bArr, i11, i12, b10.e());
                }
            }
            int iG = g(this.f39073d * i10);
            b10.U(0);
            b10.T(iG);
        }

        private void e(byte[] bArr, int i10, int i11, byte[] bArr2) {
            p335z1.c cVar = this.f39072c;
            int i12 = cVar.f39094e;
            int i13 = cVar.f39091b;
            int i14 = (i10 * i12) + (i11 * 4);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iP = (short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255));
            int iMin = Math.min(bArr[i14 + 2] & 255, 88);
            int i17 = f39069n[iMin];
            int i18 = ((i10 * this.f39073d * i13) + i11) * 2;
            bArr2[i18] = (byte) (iP & SetSpanOperation.SPAN_MAX_PRIORITY);
            bArr2[i18 + 1] = (byte) (iP >> 8);
            for (int i19 = 0; i19 < i16 * 2; i19++) {
                byte b10 = bArr[((i19 / 8) * i13 * 4) + i15 + ((i19 / 2) % 4)];
                int i20 = i19 % 2 == 0 ? b10 & 15 : (b10 & 255) >> 4;
                int i21 = ((((i20 & 7) * 2) + 1) * i17) >> 3;
                if ((i20 & 8) != 0) {
                    i21 = -i21;
                }
                iP = N.p(iP + i21, -32768, 32767);
                i18 += i13 * 2;
                bArr2[i18] = (byte) (iP & SetSpanOperation.SPAN_MAX_PRIORITY);
                bArr2[i18 + 1] = (byte) (iP >> 8);
                int i22 = iMin + f39068m[i20];
                int[] iArr = f39069n;
                iMin = N.p(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        private int f(int i10) {
            return i10 / (this.f39072c.f39091b * 2);
        }

        private int g(int i10) {
            return h(i10, this.f39072c.f39091b);
        }

        private static int h(int i10, int i11) {
            return i10 * 2 * i11;
        }

        private void i(int i10) {
            long jH1 = this.f39079j + N.h1(this.f39081l, 1000000L, this.f39072c.f39092c);
            int iG = g(i10);
            this.f39071b.a(jH1, 1, iG, this.f39080k - iG, null);
            this.f39081l += (long) i10;
            this.f39080k -= iG;
        }

        @Override // p335z1.b.InterfaceC0665b
        public void a(int i10, long j10) {
            this.f39070a.j(new e(this.f39072c, this.f39073d, i10, j10));
            this.f39071b.d(this.f39077h);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:6:0x001e->B:12:0x0038, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x001b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p335z1.b.InterfaceC0665b
        public boolean b(S0.InterfaceC0885q r7, long r8) {
            /*
                r6 = this;
                int r0 = r6.f39076g
                int r1 = r6.f39080k
                int r1 = r6.f(r1)
                int r0 = r0 - r1
                int r1 = r6.f39073d
                int r0 = p191o0.N.k(r0, r1)
                z1.c r1 = r6.f39072c
                int r1 = r1.f39094e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f39078i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f39074e
                int r5 = r6.f39078i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f39078i
                int r4 = r4 + r3
                r6.f39078i = r4
                goto L1e
            L3e:
                int r7 = r6.f39078i
                z1.c r8 = r6.f39072c
                int r8 = r8.f39094e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f39074e
                o0.B r9 = r6.f39075f
                r6.d(r8, r7, r9)
                int r8 = r6.f39078i
                z1.c r9 = r6.f39072c
                int r9 = r9.f39094e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f39078i = r8
                o0.B r7 = r6.f39075f
                int r7 = r7.g()
                S0.O r8 = r6.f39071b
                o0.B r9 = r6.f39075f
                r8.c(r9, r7)
                int r8 = r6.f39080k
                int r8 = r8 + r7
                r6.f39080k = r8
                int r7 = r6.f(r8)
                int r8 = r6.f39076g
                if (r7 < r8) goto L75
                r6.i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f39080k
                int r7 = r6.f(r7)
                if (r7 <= 0) goto L82
                r6.i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: z1.b.a.b(S0.q, long):boolean");
        }

        @Override // p335z1.b.InterfaceC0665b
        public void c(long j10) {
            this.f39078i = 0;
            this.f39079j = j10;
            this.f39080k = 0;
            this.f39081l = 0L;
        }
    }

    /* JADX INFO: renamed from: z1.b$b, reason: collision with other inner class name */
    private interface InterfaceC0665b {
        void a(int i10, long j10);

        boolean b(InterfaceC0885q interfaceC0885q, long j10);

        void c(long j10);
    }

    private static final class c implements InterfaceC0665b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f39082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f39083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p335z1.c f39084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C2212t f39085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f39086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f39087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f39088g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f39089h;

        public c(r rVar, O o10, p335z1.c cVar, String str, int i10) throws C {
            this.f39082a = rVar;
            this.f39083b = o10;
            this.f39084c = cVar;
            int i11 = (cVar.f39091b * cVar.f39095f) / 8;
            if (cVar.f39094e == i11) {
                int i12 = cVar.f39092c;
                int i13 = i12 * i11 * 8;
                int iMax = Math.max(i11, (i12 * i11) / 10);
                this.f39086e = iMax;
                this.f39085d = new C2212t.b().o0(str).M(i13).j0(i13).f0(iMax).N(cVar.f39091b).p0(cVar.f39092c).i0(i10).K();
                return;
            }
            throw C.a("Expected block size: " + i11 + "; got: " + cVar.f39094e, null);
        }

        @Override // p335z1.b.InterfaceC0665b
        public void a(int i10, long j10) {
            this.f39082a.j(new e(this.f39084c, 1, i10, j10));
            this.f39083b.d(this.f39085d);
        }

        @Override // p335z1.b.InterfaceC0665b
        public boolean b(InterfaceC0885q interfaceC0885q, long j10) {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f39088g) < (i11 = this.f39086e)) {
                int iF = this.f39083b.f(interfaceC0885q, (int) Math.min(i11 - i10, j11), true);
                if (iF == -1) {
                    j11 = 0;
                } else {
                    this.f39088g += iF;
                    j11 -= (long) iF;
                }
            }
            p335z1.c cVar = this.f39084c;
            int i12 = cVar.f39094e;
            int i13 = this.f39088g / i12;
            if (i13 > 0) {
                long jH1 = this.f39087f + N.h1(this.f39089h, 1000000L, cVar.f39092c);
                int i14 = i13 * i12;
                int i15 = this.f39088g - i14;
                this.f39083b.a(jH1, 1, i14, i15, null);
                this.f39089h += (long) i13;
                this.f39088g = i15;
            }
            return j11 <= 0;
        }

        @Override // p335z1.b.InterfaceC0665b
        public void c(long j10) {
            this.f39087f = j10;
            this.f39088g = 0;
            this.f39089h = 0L;
        }
    }

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new b()};
    }

    private void e() {
        AbstractC2240a.i(this.f39062b);
        N.i(this.f39061a);
    }

    private void g(InterfaceC0885q interfaceC0885q) throws C {
        AbstractC2240a.g(interfaceC0885q.getPosition() == 0);
        int i10 = this.f39066f;
        if (i10 != -1) {
            interfaceC0885q.j(i10);
            this.f39063c = 4;
        } else {
            if (!d.a(interfaceC0885q)) {
                throw C.a("Unsupported or unrecognized wav file type.", null);
            }
            interfaceC0885q.j((int) (interfaceC0885q.g() - interfaceC0885q.getPosition()));
            this.f39063c = 1;
        }
    }

    private void h(InterfaceC0885q interfaceC0885q) throws C {
        p335z1.c cVarB = d.b(interfaceC0885q);
        int i10 = cVarB.f39090a;
        if (i10 == 17) {
            this.f39065e = new a(this.f39061a, this.f39062b, cVarB);
        } else if (i10 == 6) {
            this.f39065e = new c(this.f39061a, this.f39062b, cVarB, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.f39065e = new c(this.f39061a, this.f39062b, cVarB, "audio/g711-mlaw", -1);
        } else {
            int iA = T.a(i10, cVarB.f39095f);
            if (iA == 0) {
                throw C.d("Unsupported WAV format type: " + cVarB.f39090a);
            }
            this.f39065e = new c(this.f39061a, this.f39062b, cVarB, "audio/raw", iA);
        }
        this.f39063c = 3;
    }

    private void k(InterfaceC0885q interfaceC0885q) {
        this.f39064d = d.c(interfaceC0885q);
        this.f39063c = 2;
    }

    private int l(InterfaceC0885q interfaceC0885q) {
        AbstractC2240a.g(this.f39067g != -1);
        return ((InterfaceC0665b) AbstractC2240a.e(this.f39065e)).b(interfaceC0885q, this.f39067g - interfaceC0885q.getPosition()) ? -1 : 0;
    }

    private void m(InterfaceC0885q interfaceC0885q) throws C {
        Pair pairE = d.e(interfaceC0885q);
        this.f39066f = ((Long) pairE.first).intValue();
        long jLongValue = ((Long) pairE.second).longValue();
        long j10 = this.f39064d;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.f39067g = ((long) this.f39066f) + jLongValue;
        long length = interfaceC0885q.getLength();
        if (length != -1 && this.f39067g > length) {
            q.h("WavExtractor", "Data exceeds input length: " + this.f39067g + ", " + length);
            this.f39067g = length;
        }
        ((InterfaceC0665b) AbstractC2240a.e(this.f39065e)).a(this.f39066f, this.f39067g);
        this.f39063c = 4;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f39063c = j10 == 0 ? 0 : 4;
        InterfaceC0665b interfaceC0665b = this.f39065e;
        if (interfaceC0665b != null) {
            interfaceC0665b.c(j11);
        }
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f39061a = rVar;
        this.f39062b = rVar.b(0, 1);
        rVar.r();
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws C {
        e();
        int i11 = this.f39063c;
        if (i11 == 0) {
            g(interfaceC0885q);
            return 0;
        }
        if (i11 == 1) {
            k(interfaceC0885q);
            return 0;
        }
        if (i11 == 2) {
            h(interfaceC0885q);
            return 0;
        }
        if (i11 == 3) {
            m(interfaceC0885q);
            return 0;
        }
        if (i11 == 4) {
            return l(interfaceC0885q);
        }
        throw new IllegalStateException();
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        return d.a(interfaceC0885q);
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
