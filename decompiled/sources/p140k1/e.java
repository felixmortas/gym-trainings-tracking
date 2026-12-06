package p140k1;

import S0.AbstractC0869a;
import S0.C0872d;
import S0.C0875g;
import S0.C0882n;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.O;
import S0.P;
import S0.u;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.common.collect.AbstractC1768x;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import p152l0.AbstractC2202i;
import p152l0.C;
import p152l0.C2203j;
import p152l0.C2208o;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;
import p191o0.q;
import p191o0.r;
import p204p0.d;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public class e implements InterfaceC0884p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final u f30658e0 = new u() { // from class: k1.d
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return e.c();
        }
    };

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final byte[] f30659f0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final byte[] f30660g0 = N.z0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final byte[] f30661h0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final byte[] f30662i0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final UUID f30663j0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Map f30664k0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f30665A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f30666B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f30667C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f30668D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private r f30669E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private r f30670F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f30671G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f30672H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f30673I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f30674J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f30675K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f30676L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f30677M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int[] f30678N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f30679O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f30680P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f30681Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f30682R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f30683S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f30684T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f30685U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f30686V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f30687W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f30688X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f30689Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f30690Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p140k1.c f30691a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f30692a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f30693b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private byte f30694b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f30695c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f30696c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f30697d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private S0.r f30698d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f30699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s.a f30700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final B f30701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final B f30702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final B f30703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final B f30704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final B f30705k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final B f30706l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final B f30707m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final B f30708n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final B f30709o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final B f30710p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ByteBuffer f30711q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f30712r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f30713s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f30714t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f30715u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f30716v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f30717w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f30718x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f30719y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f30720z;

    private final class b implements p140k1.b {
        private b() {
        }

        @Override // p140k1.b
        public void a(int i10) throws C {
            e.this.q(i10);
        }

        @Override // p140k1.b
        public void b(int i10, int i11, InterfaceC0885q interfaceC0885q) throws C {
            e.this.n(i10, i11, interfaceC0885q);
        }

        @Override // p140k1.b
        public void c(int i10, double d10) {
            e.this.t(i10, d10);
        }

        @Override // p140k1.b
        public void d(int i10, long j10) throws C {
            e.this.z(i10, j10);
        }

        @Override // p140k1.b
        public int e(int i10) {
            return e.this.w(i10);
        }

        @Override // p140k1.b
        public boolean f(int i10) {
            return e.this.B(i10);
        }

        @Override // p140k1.b
        public void g(int i10, String str) throws C {
            e.this.I(i10, str);
        }

        @Override // p140k1.b
        public void h(int i10, long j10, long j11) throws C {
            e.this.H(i10, j10, j11);
        }
    }

    protected static final class c {

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public byte[] f30736O;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public P f30742U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public boolean f30743V;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public O f30746Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f30747Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f30748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f30749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30751d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30752e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30753f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f30754g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f30755h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f30756i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public O.a f30757j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f30758k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public C2208o f30759l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f30760m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f30761n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f30762o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f30763p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f30764q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f30765r = 0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f30766s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f30767t = 0.0f;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f30768u = 0.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f30769v = 0.0f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public byte[] f30770w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f30771x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f30772y = false;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f30773z = -1;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f30722A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f30723B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f30724C = 1000;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f30725D = 200;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public float f30726E = -1.0f;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f30727F = -1.0f;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public float f30728G = -1.0f;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public float f30729H = -1.0f;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public float f30730I = -1.0f;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public float f30731J = -1.0f;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public float f30732K = -1.0f;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public float f30733L = -1.0f;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public float f30734M = -1.0f;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public float f30735N = -1.0f;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f30737P = 1;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f30738Q = -1;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f30739R = 8000;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public long f30740S = 0;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public long f30741T = 0;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public boolean f30744W = true;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        private String f30745X = "eng";

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            AbstractC2240a.e(this.f30746Y);
        }

        private byte[] g(String str) throws C {
            byte[] bArr = this.f30758k;
            if (bArr != null) {
                return bArr;
            }
            throw C.a("Missing CodecPrivate for codec " + str, null);
        }

        private byte[] h() {
            if (this.f30726E == -1.0f || this.f30727F == -1.0f || this.f30728G == -1.0f || this.f30729H == -1.0f || this.f30730I == -1.0f || this.f30731J == -1.0f || this.f30732K == -1.0f || this.f30733L == -1.0f || this.f30734M == -1.0f || this.f30735N == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f30726E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f30727F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f30728G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f30729H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f30730I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f30731J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f30732K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f30733L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f30734M + 0.5f));
            byteBufferOrder.putShort((short) (this.f30735N + 0.5f));
            byteBufferOrder.putShort((short) this.f30724C);
            byteBufferOrder.putShort((short) this.f30725D);
            return bArr;
        }

        private static Pair k(B b10) throws C {
            try {
                b10.V(16);
                long jX = b10.x();
                if (jX == 1482049860) {
                    return new Pair("video/divx", null);
                }
                if (jX == 859189832) {
                    return new Pair("video/3gpp", null);
                }
                if (jX != 826496599) {
                    q.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair("video/x-unknown", null);
                }
                byte[] bArrE = b10.e();
                for (int iF = b10.f() + 20; iF < bArrE.length - 4; iF++) {
                    if (bArrE[iF] == 0 && bArrE[iF + 1] == 0 && bArrE[iF + 2] == 1 && bArrE[iF + 3] == 15) {
                        return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrE, iF, bArrE.length)));
                    }
                }
                throw C.a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C.a("Error parsing FourCC private data", null);
            }
        }

        private static boolean l(B b10) throws C {
            try {
                int iZ = b10.z();
                if (iZ == 1) {
                    return true;
                }
                if (iZ == 65534) {
                    b10.U(24);
                    if (b10.A() == e.f30663j0.getMostSignificantBits() && b10.A() == e.f30663j0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C.a("Error parsing MS/ACM codec private", null);
            }
        }

        private static List m(byte[] bArr) throws C {
            int i10;
            int i11;
            try {
                if (bArr[0] != 2) {
                    throw C.a("Error parsing vorbis codec private", null);
                }
                int i12 = 0;
                int i13 = 1;
                while (true) {
                    i10 = bArr[i13];
                    if ((i10 & SetSpanOperation.SPAN_MAX_PRIORITY) != 255) {
                        break;
                    }
                    i12 += SetSpanOperation.SPAN_MAX_PRIORITY;
                    i13++;
                }
                int i14 = i13 + 1;
                int i15 = i12 + (i10 & SetSpanOperation.SPAN_MAX_PRIORITY);
                int i16 = 0;
                while (true) {
                    i11 = bArr[i14];
                    if ((i11 & SetSpanOperation.SPAN_MAX_PRIORITY) != 255) {
                        break;
                    }
                    i16 += SetSpanOperation.SPAN_MAX_PRIORITY;
                    i14++;
                }
                int i17 = i14 + 1;
                int i18 = i16 + (i11 & SetSpanOperation.SPAN_MAX_PRIORITY);
                if (bArr[i17] != 1) {
                    throw C.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i17, bArr2, 0, i15);
                int i19 = i17 + i15;
                if (bArr[i19] != 3) {
                    throw C.a("Error parsing vorbis codec private", null);
                }
                int i20 = i19 + i18;
                if (bArr[i20] != 5) {
                    throw C.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i20];
                System.arraycopy(bArr, i20, bArr3, 0, bArr.length - i20);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C.a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean o(boolean z10) {
            if ("A_OPUS".equals(this.f30749b)) {
                return z10;
            }
            return this.f30753f > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:211:0x0439  */
        /* JADX WARN: Code duplicated, block: B:216:0x0452  */
        /* JADX WARN: Code duplicated, block: B:217:0x0454  */
        /* JADX WARN: Code duplicated, block: B:220:0x0461  */
        /* JADX WARN: Code duplicated, block: B:221:0x0473  */
        /* JADX WARN: Code duplicated, block: B:223:0x0479  */
        /* JADX WARN: Code duplicated, block: B:225:0x047d  */
        /* JADX WARN: Code duplicated, block: B:227:0x0482  */
        /* JADX WARN: Code duplicated, block: B:230:0x048a  */
        /* JADX WARN: Code duplicated, block: B:232:0x048f  */
        /* JADX WARN: Code duplicated, block: B:235:0x0494  */
        /* JADX WARN: Code duplicated, block: B:238:0x04a2  */
        /* JADX WARN: Code duplicated, block: B:241:0x04a8  */
        /* JADX WARN: Code duplicated, block: B:244:0x04db  */
        /* JADX WARN: Code duplicated, block: B:249:0x04fb  */
        /* JADX WARN: Code duplicated, block: B:268:0x0547  */
        /* JADX WARN: Code duplicated, block: B:270:0x056d  */
        /* JADX WARN: Code duplicated, block: B:272:0x0573  */
        /* JADX WARN: Code duplicated, block: B:288:0x059e  */
        /* JADX WARN: Code duplicated, block: B:4:0x0028  */
        public void i(S0.r rVar, int i10) throws C {
            int i11;
            List listSingletonList;
            String str;
            int i12;
            int i13;
            List list;
            String str2;
            String str3;
            int i14;
            C2212t.b bVar;
            int i15;
            int iIntValue;
            int i16;
            float f10;
            int i17;
            int i18;
            int i19;
            C0882n c0882nA;
            String str4 = this.f30749b;
            str4.getClass();
            String str5 = "audio/raw";
            switch (str4) {
                case "V_MPEG4/ISO/AP":
                case "V_MPEG4/ISO/SP":
                case "V_MPEG4/ISO/ASP":
                    i11 = 0;
                    byte[] bArr = this.f30758k;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str5 = "video/mp4v-es";
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null && (c0882nA = C0882n.a(new B(this.f30736O))) != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z10 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i20 = i14 | (z10 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    } else if (p152l0.B.s(str3)) {
                        if (this.f30765r == 0) {
                            i18 = this.f30763p;
                            iIntValue = -1;
                            if (i18 == -1) {
                                i18 = this.f30760m;
                            }
                            this.f30763p = i18;
                            i19 = this.f30764q;
                            if (i19 == -1) {
                                i19 = this.f30761n;
                            }
                            this.f30764q = i19;
                        } else {
                            iIntValue = -1;
                        }
                        i16 = this.f30763p;
                        if (i16 != iIntValue || (i17 = this.f30764q) == iIntValue) {
                            f10 = -1.0f;
                        } else {
                            f10 = (this.f30761n * i16) / (this.f30760m * i17);
                        }
                        C2203j c2203jA = this.f30772y ? new C2203j.b().d(this.f30773z).c(this.f30723B).e(this.f30722A).f(h()).g(this.f30762o).b(this.f30762o).a() : null;
                        if (this.f30748a != null && e.f30664k0.containsKey(this.f30748a)) {
                            iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                        }
                        if (this.f30766s == 0 || Float.compare(this.f30767t, 0.0f) != 0 || Float.compare(this.f30768u, 0.0f) != 0) {
                            i11 = iIntValue;
                        } else if (Float.compare(this.f30769v, 0.0f) != 0) {
                            if (Float.compare(this.f30769v, 90.0f) == 0) {
                                i11 = 90;
                            } else if (Float.compare(this.f30769v, -180.0f) == 0 || Float.compare(this.f30769v, 180.0f) == 0) {
                                i11 = 180;
                            } else if (Float.compare(this.f30769v, -90.0f) == 0) {
                                i11 = 270;
                            } else {
                                i11 = iIntValue;
                            }
                        }
                        bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                        i15 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                            throw C.a("Unexpected MIME type.", null);
                        }
                        i15 = 3;
                    }
                    if (this.f30748a != null && !e.f30664k0.containsKey(this.f30748a)) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i20 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB;
                    oB.d(c2212tK);
                    return;
                case "A_MS/ACM":
                    i11 = 0;
                    if (l(new B(g(this.f30749b)))) {
                        int iL0 = N.l0(this.f30738Q);
                        if (iL0 != 0) {
                            i12 = iL0;
                            listSingletonList = null;
                            str = null;
                            i13 = -1;
                            if (this.f30736O != null) {
                                str = c0882nA.f6754c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            boolean z11 = this.f30744W;
                            if (this.f30743V) {
                                i14 = 2;
                            } else {
                                i14 = i11;
                            }
                            int i21 = i14 | (z11 ? 1 : 0);
                            bVar = new C2212t.b();
                            if (p152l0.B.o(str3)) {
                                if (p152l0.B.s(str3)) {
                                    if (this.f30765r == 0) {
                                        i18 = this.f30763p;
                                        iIntValue = -1;
                                        if (i18 == -1) {
                                            i18 = this.f30760m;
                                        }
                                        this.f30763p = i18;
                                        i19 = this.f30764q;
                                        if (i19 == -1) {
                                            i19 = this.f30761n;
                                        }
                                        this.f30764q = i19;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i16 = this.f30763p;
                                    if (i16 != iIntValue) {
                                        f10 = -1.0f;
                                    } else {
                                        f10 = -1.0f;
                                    }
                                    if (this.f30772y) {
                                    }
                                    if (this.f30748a != null) {
                                        iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                                    }
                                    if (this.f30766s == 0) {
                                        i11 = iIntValue;
                                    } else {
                                        i11 = iIntValue;
                                    }
                                    bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                                    i15 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i15 = 3;
                                }
                                break;
                            } else {
                                bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                                i15 = 1;
                            }
                            if (this.f30748a != null) {
                                bVar.c0(this.f30748a);
                            }
                            C2212t c2212tK2 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i21 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                            O oB2 = rVar.b(this.f30750c, i15);
                            this.f30746Y = oB2;
                            oB2.d(c2212tK2);
                            return;
                        }
                        q.h("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f30738Q + ". Setting mimeType to audio/x-unknown");
                    } else {
                        q.h("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    }
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z12 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i22 = i14 | (z12 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK3 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i22 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB3 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB3;
                    oB3.d(c2212tK3);
                    return;
                case "A_TRUEHD":
                    i11 = 0;
                    this.f30742U = new P();
                    str5 = "audio/true-hd";
                    listSingletonList = null;
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z13 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i23 = i14 | (z13 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK4 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i23 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB4 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB4;
                    oB4.d(c2212tK4);
                    return;
                case "A_VORBIS":
                    i11 = 0;
                    listSingletonList = m(g(this.f30749b));
                    str5 = "audio/vorbis";
                    i13 = 8192;
                    str = null;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z14 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i24 = i14 | (z14 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK5 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i24 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB5 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB5;
                    oB5.d(c2212tK5);
                    return;
                case "A_MPEG/L2":
                    i11 = 0;
                    str5 = "audio/mpeg-L2";
                    listSingletonList = null;
                    str = null;
                    i13 = 4096;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z15 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i25 = i14 | (z15 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK6 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i25 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB6 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB6;
                    oB6.d(c2212tK6);
                    return;
                case "A_MPEG/L3":
                    i11 = 0;
                    str5 = "audio/mpeg";
                    listSingletonList = null;
                    str = null;
                    i13 = 4096;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z16 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i26 = i14 | (z16 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK7 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i26 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB7 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB7;
                    oB7.d(c2212tK7);
                    return;
                case "V_MS/VFW/FOURCC":
                    i11 = 0;
                    Pair pairK = k(new B(g(this.f30749b)));
                    str5 = (String) pairK.first;
                    listSingletonList = (List) pairK.second;
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z17 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i27 = i14 | (z17 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK8 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i27 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB8 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB8;
                    oB8.d(c2212tK8);
                    return;
                case "S_DVBSUB":
                    byte[] bArr2 = new byte[4];
                    i11 = 0;
                    System.arraycopy(g(this.f30749b), 0, bArr2, 0, 4);
                    listSingletonList = AbstractC1768x.x(bArr2);
                    str5 = "application/dvbsubs";
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z18 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i28 = i14 | (z18 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK9 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i28 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB9 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB9;
                    oB9.d(c2212tK9);
                    return;
                case "V_MPEG4/ISO/AVC":
                    C0872d c0872dB = C0872d.b(new B(g(this.f30749b)));
                    list = c0872dB.f6674a;
                    this.f30747Z = c0872dB.f6675b;
                    str2 = c0872dB.f6685l;
                    str5 = "video/avc";
                    List list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z19 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i29 = i14 | (z19 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK10 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i29 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB10 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB10;
                    oB10.d(c2212tK10);
                    return;
                case "S_VOBSUB":
                    listSingletonList = AbstractC1768x.x(g(this.f30749b));
                    str5 = "application/vobsub";
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z110 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i210 = i14 | (z110 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK11 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i210 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB11 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB11;
                    oB11.d(c2212tK11);
                    return;
                case "A_DTS/LOSSLESS":
                    str5 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z111 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i211 = i14 | (z111 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK12 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i211 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB12 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB12;
                    oB12.d(c2212tK12);
                    return;
                case "A_AAC":
                    listSingletonList = Collections.singletonList(g(this.f30749b));
                    AbstractC0869a.b bVarF = AbstractC0869a.f(this.f30758k);
                    this.f30739R = bVarF.f6652a;
                    this.f30737P = bVarF.f6653b;
                    str = bVarF.f6654c;
                    str5 = "audio/mp4a-latm";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z112 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i212 = i14 | (z112 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK13 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i212 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB13 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB13;
                    oB13.d(c2212tK13);
                    return;
                case "A_AC3":
                    str5 = "audio/ac3";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z113 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i213 = i14 | (z113 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK14 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i213 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB14 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB14;
                    oB14.d(c2212tK14);
                    return;
                case "A_DTS":
                case "A_DTS/EXPRESS":
                    str5 = "audio/vnd.dts";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z114 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i214 = i14 | (z114 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK15 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i214 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB15 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB15;
                    oB15.d(c2212tK15);
                    return;
                case "V_AV1":
                    str5 = "video/av01";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z115 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i215 = i14 | (z115 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK16 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i215 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB16 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB16;
                    oB16.d(c2212tK16);
                    return;
                case "V_VP8":
                    str5 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z116 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i216 = i14 | (z116 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK17 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i216 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB17 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB17;
                    oB17.d(c2212tK17);
                    return;
                case "V_VP9":
                    str5 = "video/x-vnd.on2.vp9";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z117 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i217 = i14 | (z117 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK18 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i217 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB18 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB18;
                    oB18.d(c2212tK18);
                    return;
                case "S_HDMV/PGS":
                    str5 = "application/pgs";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z118 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i218 = i14 | (z118 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK19 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i218 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB19 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB19;
                    oB19.d(c2212tK19);
                    return;
                case "V_THEORA":
                    str5 = "video/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z119 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i219 = i14 | (z119 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK110 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i219 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB110 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB110;
                    oB110.d(c2212tK110);
                    return;
                case "A_PCM/FLOAT/IEEE":
                    if (this.f30738Q == 32) {
                        listSingletonList = null;
                        str = null;
                        i11 = 0;
                        i13 = -1;
                        i12 = 4;
                    } else {
                        q.h("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.f30738Q + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str = null;
                        str5 = "audio/x-unknown";
                        i11 = 0;
                        i13 = -1;
                        i12 = -1;
                    }
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1110 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2110 = i14 | (z1110 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK111 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i2110 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB111 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB111;
                    oB111.d(c2212tK111);
                    return;
                case "A_PCM/INT/BIG":
                    int i30 = this.f30738Q;
                    if (i30 == 8) {
                        i12 = 3;
                    } else if (i30 == 16) {
                        i12 = 268435456;
                    } else if (i30 == 24) {
                        i12 = 1342177280;
                    } else {
                        if (i30 != 32) {
                            q.h("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.f30738Q + ". Setting mimeType to audio/x-unknown");
                            listSingletonList = null;
                            str = null;
                            str5 = "audio/x-unknown";
                            i11 = 0;
                            i13 = -1;
                            i12 = -1;
                            if (this.f30736O != null) {
                                str = c0882nA.f6754c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            boolean z1111 = this.f30744W;
                            if (this.f30743V) {
                                i14 = 2;
                            } else {
                                i14 = i11;
                            }
                            int i2111 = i14 | (z1111 ? 1 : 0);
                            bVar = new C2212t.b();
                            if (p152l0.B.o(str3)) {
                                if (p152l0.B.s(str3)) {
                                    if (this.f30765r == 0) {
                                        i18 = this.f30763p;
                                        iIntValue = -1;
                                        if (i18 == -1) {
                                            i18 = this.f30760m;
                                        }
                                        this.f30763p = i18;
                                        i19 = this.f30764q;
                                        if (i19 == -1) {
                                            i19 = this.f30761n;
                                        }
                                        this.f30764q = i19;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i16 = this.f30763p;
                                    if (i16 != iIntValue) {
                                        f10 = -1.0f;
                                    } else {
                                        f10 = -1.0f;
                                    }
                                    if (this.f30772y) {
                                    }
                                    if (this.f30748a != null) {
                                        iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                                    }
                                    if (this.f30766s == 0) {
                                        i11 = iIntValue;
                                    } else {
                                        i11 = iIntValue;
                                    }
                                    bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                                    i15 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i15 = 3;
                                }
                                break;
                            } else {
                                bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                                i15 = 1;
                            }
                            if (this.f30748a != null) {
                                bVar.c0(this.f30748a);
                            }
                            C2212t c2212tK112 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i2111 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                            O oB112 = rVar.b(this.f30750c, i15);
                            this.f30746Y = oB112;
                            oB112.d(c2212tK112);
                            return;
                        }
                        i12 = 1610612736;
                    }
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1112 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2112 = i14 | (z1112 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK113 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i2112 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB113 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB113;
                    oB113.d(c2212tK113);
                    return;
                case "A_PCM/INT/LIT":
                    int iL1 = N.l0(this.f30738Q);
                    if (iL1 != 0) {
                        i12 = iL1;
                        listSingletonList = null;
                        str = null;
                        i11 = 0;
                        i13 = -1;
                        if (this.f30736O != null) {
                            str = c0882nA.f6754c;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        boolean z1113 = this.f30744W;
                        if (this.f30743V) {
                            i14 = 2;
                        } else {
                            i14 = i11;
                        }
                        int i2113 = i14 | (z1113 ? 1 : 0);
                        bVar = new C2212t.b();
                        if (p152l0.B.o(str3)) {
                            if (p152l0.B.s(str3)) {
                                if (this.f30765r == 0) {
                                    i18 = this.f30763p;
                                    iIntValue = -1;
                                    if (i18 == -1) {
                                        i18 = this.f30760m;
                                    }
                                    this.f30763p = i18;
                                    i19 = this.f30764q;
                                    if (i19 == -1) {
                                        i19 = this.f30761n;
                                    }
                                    this.f30764q = i19;
                                } else {
                                    iIntValue = -1;
                                }
                                i16 = this.f30763p;
                                if (i16 != iIntValue) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (this.f30772y) {
                                }
                                if (this.f30748a != null) {
                                    iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                                }
                                if (this.f30766s == 0) {
                                    i11 = iIntValue;
                                } else {
                                    i11 = iIntValue;
                                }
                                bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                                i15 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i15 = 3;
                            }
                            break;
                        } else {
                            bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                            i15 = 1;
                        }
                        if (this.f30748a != null) {
                            bVar.c0(this.f30748a);
                        }
                        C2212t c2212tK114 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i2113 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                        O oB114 = rVar.b(this.f30750c, i15);
                        this.f30746Y = oB114;
                        oB114.d(c2212tK114);
                        return;
                    }
                    q.h("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.f30738Q + ". Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1114 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2114 = i14 | (z1114 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK115 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i2114 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB115 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB115;
                    oB115.d(c2212tK115);
                    return;
                case "S_TEXT/ASS":
                    listSingletonList = AbstractC1768x.y(e.f30660g0, g(this.f30749b));
                    str = null;
                    str5 = "text/x-ssa";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1115 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2115 = i14 | (z1115 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK116 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i2115 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB116 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB116;
                    oB116.d(c2212tK116);
                    return;
                case "V_MPEGH/ISO/HEVC":
                    S0.C cA = S0.C.a(new B(g(this.f30749b)));
                    list = cA.f6570a;
                    this.f30747Z = cA.f6571b;
                    str2 = cA.f6581l;
                    str5 = "video/hevc";
                    List list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1116 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2116 = i14 | (z1116 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK117 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i2116 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB117 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB117;
                    oB117.d(c2212tK117);
                    return;
                case "S_TEXT/WEBVTT":
                    listSingletonList = null;
                    str = null;
                    str5 = "text/vtt";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1117 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2117 = i14 | (z1117 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK118 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i2117 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB118 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB118;
                    oB118.d(c2212tK118);
                    return;
                case "S_TEXT/UTF8":
                    listSingletonList = null;
                    str = null;
                    str5 = "application/x-subrip";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1118 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2118 = i14 | (z1118 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK119 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i2118 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB119 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB119;
                    oB119.d(c2212tK119);
                    return;
                case "V_MPEG2":
                    str5 = "video/mpeg2";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1119 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2119 = i14 | (z1119 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK1110 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i2119 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB1110 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB1110;
                    oB1110.d(c2212tK1110);
                    return;
                case "A_EAC3":
                    str5 = "audio/eac3";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11110 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i21110 = i14 | (z11110 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK1111 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i21110 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB1111 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB1111;
                    oB1111.d(c2212tK1111);
                    return;
                case "A_FLAC":
                    listSingletonList = Collections.singletonList(g(this.f30749b));
                    str5 = "audio/flac";
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11111 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i21111 = i14 | (z11111 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK1112 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i21111 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB1112 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB1112;
                    oB1112.d(c2212tK1112);
                    return;
                case "A_OPUS":
                    listSingletonList = new ArrayList(3);
                    listSingletonList.add(g(this.f30749b));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f30740S).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f30741T).array());
                    str5 = "audio/opus";
                    i13 = 5760;
                    str = null;
                    i11 = 0;
                    i12 = -1;
                    if (this.f30736O != null) {
                        str = c0882nA.f6754c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11112 = this.f30744W;
                    if (this.f30743V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i21112 = i14 | (z11112 ? 1 : 0);
                    bVar = new C2212t.b();
                    if (p152l0.B.o(str3)) {
                        if (p152l0.B.s(str3)) {
                            if (this.f30765r == 0) {
                                i18 = this.f30763p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f30760m;
                                }
                                this.f30763p = i18;
                                i19 = this.f30764q;
                                if (i19 == -1) {
                                    i19 = this.f30761n;
                                }
                                this.f30764q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f30763p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f30772y) {
                            }
                            if (this.f30748a != null) {
                                iIntValue = ((Integer) e.f30664k0.get(this.f30748a)).intValue();
                            }
                            if (this.f30766s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.v0(this.f30760m).Y(this.f30761n).k0(f10).n0(i11).l0(this.f30770w).r0(this.f30771x).P(c2203jA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f30737P).p0(this.f30739R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f30748a != null) {
                        bVar.c0(this.f30748a);
                    }
                    C2212t c2212tK1113 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f30745X).q0(i21112 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f30759l).K();
                    O oB1113 = rVar.b(this.f30750c, i15);
                    this.f30746Y = oB1113;
                    oB1113.d(c2212tK1113);
                    return;
                default:
                    throw C.a("Unrecognized codec identifier.", null);
            }
        }

        public void j() {
            P p10 = this.f30742U;
            if (p10 != null) {
                p10.a(this.f30746Y, this.f30757j);
            }
        }

        public void n() {
            P p10 = this.f30742U;
            if (p10 != null) {
                p10.b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f30664k0 = Collections.unmodifiableMap(map);
    }

    public e(s.a aVar, int i10) {
        this(new p140k1.a(), i10, aVar);
    }

    private static boolean A(String str) {
        str.getClass();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/WEBVTT":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    private boolean C(I i10, long j10) {
        if (this.f30665A) {
            this.f30667C = j10;
            i10.f6601a = this.f30666B;
            this.f30665A = false;
            return true;
        }
        if (this.f30718x) {
            long j11 = this.f30667C;
            if (j11 != -1) {
                i10.f6601a = j11;
                this.f30667C = -1L;
                return true;
            }
        }
        return false;
    }

    private void D(InterfaceC0885q interfaceC0885q, int i10) {
        if (this.f30703i.g() >= i10) {
            return;
        }
        if (this.f30703i.b() < i10) {
            B b10 = this.f30703i;
            b10.c(Math.max(b10.b() * 2, i10));
        }
        interfaceC0885q.readFully(this.f30703i.e(), this.f30703i.g(), i10 - this.f30703i.g());
        this.f30703i.T(i10);
    }

    private void E() {
        this.f30685U = 0;
        this.f30686V = 0;
        this.f30687W = 0;
        this.f30688X = false;
        this.f30689Y = false;
        this.f30690Z = false;
        this.f30692a0 = 0;
        this.f30694b0 = (byte) 0;
        this.f30696c0 = false;
        this.f30706l.Q(0);
    }

    private long F(long j10) throws C {
        long j11 = this.f30714t;
        if (j11 != -9223372036854775807L) {
            return N.h1(j10, j11, 1000L);
        }
        throw C.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void G(String str, long j10, byte[] bArr) {
        byte[] bArrU;
        int i10;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
                bArrU = u(j10, "%01d:%02d:%02d:%02d", 10000L);
                i10 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrU = u(j10, "%02d:%02d:%02d.%03d", 1000L);
                i10 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrU = u(j10, "%02d:%02d:%02d,%03d", 1000L);
                i10 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrU, 0, bArr, i10, bArrU.length);
    }

    private int J(InterfaceC0885q interfaceC0885q, c cVar, int i10, boolean z10) throws C {
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f30749b)) {
            K(interfaceC0885q, f30659f0, i10);
            return s();
        }
        if ("S_TEXT/ASS".equals(cVar.f30749b)) {
            K(interfaceC0885q, f30661h0, i10);
            return s();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f30749b)) {
            K(interfaceC0885q, f30662i0, i10);
            return s();
        }
        O o10 = cVar.f30746Y;
        if (!this.f30688X) {
            if (cVar.f30755h) {
                this.f30681Q &= -1073741825;
                boolean z11 = this.f30689Y;
                int i12 = CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                if (!z11) {
                    interfaceC0885q.readFully(this.f30703i.e(), 0, 1);
                    this.f30685U++;
                    if ((this.f30703i.e()[0] & 128) == 128) {
                        throw C.a("Extension bit is set in signal byte", null);
                    }
                    this.f30694b0 = this.f30703i.e()[0];
                    this.f30689Y = true;
                }
                byte b10 = this.f30694b0;
                if ((b10 & 1) == 1) {
                    boolean z12 = (b10 & 2) == 2;
                    this.f30681Q |= 1073741824;
                    if (!this.f30696c0) {
                        interfaceC0885q.readFully(this.f30708n.e(), 0, 8);
                        this.f30685U += 8;
                        this.f30696c0 = true;
                        byte[] bArrE = this.f30703i.e();
                        if (!z12) {
                            i12 = 0;
                        }
                        bArrE[0] = (byte) (i12 | 8);
                        this.f30703i.U(0);
                        o10.e(this.f30703i, 1, 1);
                        this.f30686V++;
                        this.f30708n.U(0);
                        o10.e(this.f30708n, 8, 1);
                        this.f30686V += 8;
                    }
                    if (z12) {
                        if (!this.f30690Z) {
                            interfaceC0885q.readFully(this.f30703i.e(), 0, 1);
                            this.f30685U++;
                            this.f30703i.U(0);
                            this.f30692a0 = this.f30703i.H();
                            this.f30690Z = true;
                        }
                        int i13 = this.f30692a0 * 4;
                        this.f30703i.Q(i13);
                        interfaceC0885q.readFully(this.f30703i.e(), 0, i13);
                        this.f30685U += i13;
                        short s10 = (short) ((this.f30692a0 / 2) + 1);
                        int i14 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f30711q;
                        if (byteBuffer == null || byteBuffer.capacity() < i14) {
                            this.f30711q = ByteBuffer.allocate(i14);
                        }
                        this.f30711q.position(0);
                        this.f30711q.putShort(s10);
                        int i15 = 0;
                        int i16 = 0;
                        while (true) {
                            i11 = this.f30692a0;
                            if (i15 >= i11) {
                                break;
                            }
                            int iL = this.f30703i.L();
                            if (i15 % 2 == 0) {
                                this.f30711q.putShort((short) (iL - i16));
                            } else {
                                this.f30711q.putInt(iL - i16);
                            }
                            i15++;
                            i16 = iL;
                        }
                        int i17 = (i10 - this.f30685U) - i16;
                        if (i11 % 2 == 1) {
                            this.f30711q.putInt(i17);
                        } else {
                            this.f30711q.putShort((short) i17);
                            this.f30711q.putInt(0);
                        }
                        this.f30709o.S(this.f30711q.array(), i14);
                        o10.e(this.f30709o, i14, 1);
                        this.f30686V += i14;
                    }
                }
            } else {
                byte[] bArr = cVar.f30756i;
                if (bArr != null) {
                    this.f30706l.S(bArr, bArr.length);
                }
            }
            if (cVar.o(z10)) {
                this.f30681Q |= 268435456;
                this.f30710p.Q(0);
                int iG = (this.f30706l.g() + i10) - this.f30685U;
                this.f30703i.Q(4);
                this.f30703i.e()[0] = (byte) ((iG >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f30703i.e()[1] = (byte) ((iG >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f30703i.e()[2] = (byte) ((iG >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f30703i.e()[3] = (byte) (iG & SetSpanOperation.SPAN_MAX_PRIORITY);
                o10.e(this.f30703i, 4, 2);
                this.f30686V += 4;
            }
            this.f30688X = true;
        }
        int iG2 = i10 + this.f30706l.g();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f30749b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f30749b)) {
            if (cVar.f30742U != null) {
                AbstractC2240a.g(this.f30706l.g() == 0);
                cVar.f30742U.d(interfaceC0885q);
            }
            while (true) {
                int i18 = this.f30685U;
                if (i18 >= iG2) {
                    break;
                }
                int iL2 = L(interfaceC0885q, o10, iG2 - i18);
                this.f30685U += iL2;
                this.f30686V += iL2;
            }
        } else {
            byte[] bArrE2 = this.f30702h.e();
            bArrE2[0] = 0;
            bArrE2[1] = 0;
            bArrE2[2] = 0;
            int i19 = cVar.f30747Z;
            int i20 = 4 - i19;
            while (this.f30685U < iG2) {
                int i21 = this.f30687W;
                if (i21 == 0) {
                    M(interfaceC0885q, bArrE2, i20, i19);
                    this.f30685U += i19;
                    this.f30702h.U(0);
                    this.f30687W = this.f30702h.L();
                    this.f30701g.U(0);
                    o10.c(this.f30701g, 4);
                    this.f30686V += 4;
                } else {
                    int iL3 = L(interfaceC0885q, o10, i21);
                    this.f30685U += iL3;
                    this.f30686V += iL3;
                    this.f30687W -= iL3;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f30749b)) {
            this.f30704j.U(0);
            o10.c(this.f30704j, 4);
            this.f30686V += 4;
        }
        return s();
    }

    private void K(InterfaceC0885q interfaceC0885q, byte[] bArr, int i10) {
        int length = bArr.length + i10;
        if (this.f30707m.b() < length) {
            this.f30707m.R(Arrays.copyOf(bArr, length + i10));
        } else {
            System.arraycopy(bArr, 0, this.f30707m.e(), 0, bArr.length);
        }
        interfaceC0885q.readFully(this.f30707m.e(), bArr.length, i10);
        this.f30707m.U(0);
        this.f30707m.T(length);
    }

    private int L(InterfaceC0885q interfaceC0885q, O o10, int i10) {
        int iA = this.f30706l.a();
        if (iA <= 0) {
            return o10.f(interfaceC0885q, i10, false);
        }
        int iMin = Math.min(i10, iA);
        o10.c(this.f30706l, iMin);
        return iMin;
    }

    private void M(InterfaceC0885q interfaceC0885q, byte[] bArr, int i10, int i11) {
        int iMin = Math.min(i11, this.f30706l.a());
        interfaceC0885q.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.f30706l.l(bArr, i10, iMin);
        }
    }

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new e(s.a.f33609a, 2)};
    }

    private void k(int i10) throws C {
        if (this.f30669E == null || this.f30670F == null) {
            throw C.a("Element " + i10 + " must be in a Cues", null);
        }
    }

    private void l(int i10) throws C {
        if (this.f30717w != null) {
            return;
        }
        throw C.a("Element " + i10 + " must be in a TrackEntry", null);
    }

    private void m() {
        AbstractC2240a.i(this.f30698d0);
    }

    private J o(r rVar, r rVar2) {
        int i10;
        if (this.f30713s == -1 || this.f30716v == -9223372036854775807L || rVar == null || rVar.c() == 0 || rVar2 == null || rVar2.c() != rVar.c()) {
            return new J.b(this.f30716v);
        }
        int iC = rVar.c();
        int[] iArrCopyOf = new int[iC];
        long[] jArrCopyOf = new long[iC];
        long[] jArrCopyOf2 = new long[iC];
        long[] jArrCopyOf3 = new long[iC];
        int i11 = 0;
        for (int i12 = 0; i12 < iC; i12++) {
            jArrCopyOf3[i12] = rVar.b(i12);
            jArrCopyOf[i12] = this.f30713s + rVar2.b(i12);
        }
        while (true) {
            i10 = iC - 1;
            if (i11 >= i10) {
                break;
            }
            int i13 = i11 + 1;
            iArrCopyOf[i11] = (int) (jArrCopyOf[i13] - jArrCopyOf[i11]);
            jArrCopyOf2[i11] = jArrCopyOf3[i13] - jArrCopyOf3[i11];
            i11 = i13;
        }
        iArrCopyOf[i10] = (int) ((this.f30713s + this.f30712r) - jArrCopyOf[i10]);
        long j10 = this.f30716v - jArrCopyOf3[i10];
        jArrCopyOf2[i10] = j10;
        if (j10 <= 0) {
            q.h("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j10);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i10);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i10);
        }
        return new C0875g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private void p(c cVar, long j10, int i10, int i11, int i12) {
        int iG;
        P p10 = cVar.f30742U;
        if (p10 != null) {
            p10.c(cVar.f30746Y, j10, i10, i11, i12, cVar.f30757j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f30749b) || "S_TEXT/ASS".equals(cVar.f30749b) || "S_TEXT/WEBVTT".equals(cVar.f30749b)) {
                if (this.f30677M > 1) {
                    q.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.f30675K;
                    if (j11 == -9223372036854775807L) {
                        q.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        G(cVar.f30749b, j11, this.f30707m.e());
                        for (int iF = this.f30707m.f(); iF < this.f30707m.g(); iF++) {
                            if (this.f30707m.e()[iF] == 0) {
                                this.f30707m.T(iF);
                                break;
                            }
                        }
                        O o10 = cVar.f30746Y;
                        B b10 = this.f30707m;
                        o10.c(b10, b10.g());
                        iG = i11 + this.f30707m.g();
                    }
                }
                iG = i11;
            } else {
                iG = i11;
            }
            if ((i10 & 268435456) != 0) {
                if (this.f30677M > 1) {
                    this.f30710p.Q(0);
                } else {
                    int iG2 = this.f30710p.g();
                    cVar.f30746Y.e(this.f30710p, iG2, 2);
                    iG += iG2;
                }
            }
            cVar.f30746Y.a(j10, i10, iG, i12, cVar.f30757j);
        }
        this.f30672H = true;
    }

    private static int[] r(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }

    private int s() {
        int i10 = this.f30686V;
        E();
        return i10;
    }

    private static byte[] u(long j10, String str, long j11) {
        AbstractC2240a.a(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        return N.z0(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    protected boolean B(int i10) {
        return i10 == 357149030 || i10 == 524531317 || i10 == 475249515 || i10 == 374648427;
    }

    protected void H(int i10, long j10, long j11) throws C {
        m();
        if (i10 == 160) {
            this.f30683S = false;
            this.f30684T = 0L;
            return;
        }
        if (i10 == 174) {
            this.f30717w = new c();
            return;
        }
        if (i10 == 187) {
            this.f30671G = false;
            return;
        }
        if (i10 == 19899) {
            this.f30719y = -1;
            this.f30720z = -1L;
            return;
        }
        if (i10 == 20533) {
            v(i10).f30755h = true;
            return;
        }
        if (i10 == 21968) {
            v(i10).f30772y = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.f30713s;
            if (j12 != -1 && j12 != j10) {
                throw C.a("Multiple Segment elements not supported", null);
            }
            this.f30713s = j10;
            this.f30712r = j11;
            return;
        }
        if (i10 == 475249515) {
            this.f30669E = new r();
            this.f30670F = new r();
        } else if (i10 == 524531317 && !this.f30718x) {
            if (this.f30697d && this.f30666B != -1) {
                this.f30665A = true;
            } else {
                this.f30698d0.j(new J.b(this.f30716v));
                this.f30718x = true;
            }
        }
    }

    protected void I(int i10, String str) throws C {
        if (i10 == 134) {
            v(i10).f30749b = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == 21358) {
                v(i10).f30748a = str;
                return;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                v(i10).f30745X = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw C.a("DocType " + str + " not supported", null);
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f30668D = -9223372036854775807L;
        this.f30673I = 0;
        this.f30691a.reset();
        this.f30693b.e();
        E();
        for (int i10 = 0; i10 < this.f30695c.size(); i10++) {
            ((c) this.f30695c.valueAt(i10)).n();
        }
    }

    @Override // S0.InterfaceC0884p
    public final void b(S0.r rVar) {
        this.f30698d0 = rVar;
        if (this.f30699e) {
            rVar = new p205p1.u(rVar, this.f30700f);
        }
        this.f30698d0 = rVar;
    }

    @Override // S0.InterfaceC0884p
    public final int d(InterfaceC0885q interfaceC0885q, I i10) {
        this.f30672H = false;
        boolean zA = true;
        while (zA && !this.f30672H) {
            zA = this.f30691a.a(interfaceC0885q);
            if (zA && C(i10, interfaceC0885q.getPosition())) {
                return 1;
            }
        }
        if (zA) {
            return 0;
        }
        for (int i11 = 0; i11 < this.f30695c.size(); i11++) {
            c cVar = (c) this.f30695c.valueAt(i11);
            cVar.f();
            cVar.j();
        }
        return -1;
    }

    @Override // S0.InterfaceC0884p
    public final boolean i(InterfaceC0885q interfaceC0885q) {
        return new f().b(interfaceC0885q);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0291  */
    /* JADX WARN: Multi-variable type inference failed */
    protected void n(int i10, int i11, InterfaceC0885q interfaceC0885q) throws C {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        long j10;
        int i17;
        int i18;
        int i19;
        int i20;
        InterfaceC0885q interfaceC0885q2 = interfaceC0885q;
        int i21 = 0;
        int i22 = 1;
        if (i10 != 161 && i10 != 163) {
            if (i10 == 165) {
                if (this.f30673I != 2) {
                    return;
                }
                y((c) this.f30695c.get(this.f30679O), this.f30682R, interfaceC0885q2, i11);
                return;
            }
            if (i10 == 16877) {
                x(v(i10), interfaceC0885q2, i11);
                return;
            }
            if (i10 == 16981) {
                l(i10);
                byte[] bArr = new byte[i11];
                this.f30717w.f30756i = bArr;
                interfaceC0885q2.readFully(bArr, 0, i11);
                return;
            }
            if (i10 == 18402) {
                byte[] bArr2 = new byte[i11];
                interfaceC0885q2.readFully(bArr2, 0, i11);
                v(i10).f30757j = new O.a(1, bArr2, 0, 0);
                return;
            }
            if (i10 == 21419) {
                Arrays.fill(this.f30705k.e(), (byte) 0);
                interfaceC0885q2.readFully(this.f30705k.e(), 4 - i11, i11);
                this.f30705k.U(0);
                this.f30719y = (int) this.f30705k.J();
                return;
            }
            if (i10 == 25506) {
                l(i10);
                byte[] bArr3 = new byte[i11];
                this.f30717w.f30758k = bArr3;
                interfaceC0885q2.readFully(bArr3, 0, i11);
                return;
            }
            if (i10 != 30322) {
                throw C.a("Unexpected id: " + i10, null);
            }
            l(i10);
            byte[] bArr4 = new byte[i11];
            this.f30717w.f30770w = bArr4;
            interfaceC0885q2.readFully(bArr4, 0, i11);
            return;
        }
        int i23 = 8;
        if (this.f30673I == 0) {
            this.f30679O = (int) this.f30693b.d(interfaceC0885q2, false, true, 8);
            this.f30680P = this.f30693b.b();
            this.f30675K = -9223372036854775807L;
            this.f30673I = 1;
            this.f30703i.Q(0);
        }
        c cVar = (c) this.f30695c.get(this.f30679O);
        if (cVar == null) {
            interfaceC0885q2.j(i11 - this.f30680P);
            this.f30673I = 0;
            return;
        }
        cVar.f();
        if (this.f30673I == 1) {
            D(interfaceC0885q2, 3);
            int i24 = (this.f30703i.e()[2] & 6) >> 1;
            if (i24 == 0) {
                this.f30677M = 1;
                int[] iArrR = r(this.f30678N, 1);
                this.f30678N = iArrR;
                iArrR[0] = (i11 - this.f30680P) - 3;
            } else {
                D(interfaceC0885q2, 4);
                int i25 = (this.f30703i.e()[3] & 255) + 1;
                this.f30677M = i25;
                int[] iArrR2 = r(this.f30678N, i25);
                this.f30678N = iArrR2;
                if (i24 == 2) {
                    int i26 = (i11 - this.f30680P) - 4;
                    int i27 = this.f30677M;
                    Arrays.fill(iArrR2, 0, i27, i26 / i27);
                } else {
                    if (i24 == 1) {
                        int i28 = 0;
                        int i29 = 0;
                        int i30 = 4;
                        while (true) {
                            i17 = this.f30677M;
                            if (i28 >= i17 - 1) {
                                break;
                            }
                            this.f30678N[i28] = 0;
                            while (true) {
                                i18 = i30 + 1;
                                D(interfaceC0885q2, i18);
                                int i31 = this.f30703i.e()[i30] & SetSpanOperation.SPAN_MAX_PRIORITY;
                                int[] iArr = this.f30678N;
                                i19 = iArr[i28] + i31;
                                iArr[i28] = i19;
                                if (i31 != 255) {
                                    break;
                                } else {
                                    i30 = i18;
                                }
                            }
                            i29 += i19;
                            i28++;
                            i30 = i18;
                        }
                        this.f30678N[i17 - 1] = ((i11 - this.f30680P) - i30) - i29;
                    } else {
                        if (i24 != 3) {
                            throw C.a("Unexpected lacing value: " + i24, null);
                        }
                        int i32 = 0;
                        int i33 = 0;
                        int i34 = 4;
                        while (true) {
                            int i35 = this.f30677M;
                            i12 = i22;
                            if (i32 >= i35 - 1) {
                                i13 = i21;
                                this.f30678N[i35 - 1] = ((i11 - this.f30680P) - i34) - i33;
                                break;
                            }
                            this.f30678N[i32] = i21;
                            int i36 = i34 + 1;
                            D(interfaceC0885q2, i36);
                            if (this.f30703i.e()[i34] == 0) {
                                throw C.a("No valid varint length mask found", null);
                            }
                            int i37 = i21;
                            while (true) {
                                if (i37 >= i23) {
                                    i14 = i21;
                                    i15 = i23;
                                    i16 = i32;
                                    j10 = 0;
                                    break;
                                }
                                i15 = i23;
                                int i38 = i12 << (7 - i37);
                                i14 = i21;
                                if ((this.f30703i.e()[i34] & i38) != 0) {
                                    i36 += i37;
                                    D(interfaceC0885q2, i36);
                                    int i39 = i34 + 1;
                                    j10 = this.f30703i.e()[i34] & SetSpanOperation.SPAN_MAX_PRIORITY & (~i38);
                                    while (true) {
                                        int i40 = i39;
                                        if (i40 >= i36) {
                                            break;
                                        }
                                        i39 = i40 + 1;
                                        j10 = (j10 << i15) | ((long) (this.f30703i.e()[i40] & 255));
                                        i32 = i32;
                                    }
                                    i16 = i32;
                                    if (i16 <= 0) {
                                        break;
                                    }
                                    j10 -= (1 << ((i37 * 7) + 6)) - 1;
                                    break;
                                }
                                i37++;
                                interfaceC0885q2 = interfaceC0885q;
                                i21 = i14;
                                i23 = i15;
                            }
                            i34 = i36;
                            if (j10 < -2147483648L || j10 > 2147483647L) {
                                throw C.a("EBML lacing sample size out of range.", null);
                            }
                            int i41 = (int) j10;
                            int[] iArr2 = this.f30678N;
                            if (i16 != 0) {
                                i41 += iArr2[i16 - 1];
                            }
                            iArr2[i16] = i41;
                            i33 += i41;
                            i32 = i16 + 1;
                            interfaceC0885q2 = interfaceC0885q;
                            i22 = i12;
                            i21 = i14;
                            i23 = i15;
                        }
                    }
                    this.f30674J = this.f30668D + F((this.f30703i.e()[i13] << 8) | (this.f30703i.e()[i12] & 255));
                    if (cVar.f30751d != 2 || (i10 == 163 && (this.f30703i.e()[2] & 128) == 128)) {
                        i20 = i12;
                    } else {
                        i20 = i13;
                    }
                    this.f30681Q = i20;
                    this.f30673I = 2;
                    this.f30676L = i13;
                }
            }
            i13 = 0;
            i12 = 1;
            this.f30674J = this.f30668D + F((this.f30703i.e()[i13] << 8) | (this.f30703i.e()[i12] & 255));
            if (cVar.f30751d != 2) {
                i20 = i12;
            } else {
                i20 = i12;
            }
            this.f30681Q = i20;
            this.f30673I = 2;
            this.f30676L = i13;
        } else {
            i12 = 1;
        }
        if (i10 == 163) {
            while (true) {
                int i42 = this.f30676L;
                if (i42 >= this.f30677M) {
                    this.f30673I = 0;
                    return;
                }
                int iJ = J(interfaceC0885q, cVar, this.f30678N[i42], false);
                c cVar2 = cVar;
                p(cVar2, this.f30674J + ((long) ((this.f30676L * cVar.f30752e) / 1000)), this.f30681Q, iJ, 0);
                this.f30676L++;
                cVar = cVar2;
            }
        } else {
            while (true) {
                int i43 = this.f30676L;
                if (i43 >= this.f30677M) {
                    return;
                }
                int[] iArr3 = this.f30678N;
                boolean z10 = i12;
                iArr3[i43] = J(interfaceC0885q, cVar, iArr3[i43], z10);
                this.f30676L += z10 ? 1 : 0;
            }
        }
    }

    protected void q(int i10) throws C {
        m();
        if (i10 == 160) {
            if (this.f30673I != 2) {
                return;
            }
            c cVar = (c) this.f30695c.get(this.f30679O);
            cVar.f();
            if (this.f30684T > 0 && "A_OPUS".equals(cVar.f30749b)) {
                this.f30710p.R(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f30684T).array());
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.f30677M; i12++) {
                i11 += this.f30678N[i12];
            }
            int i13 = 0;
            while (i13 < this.f30677M) {
                long j10 = this.f30674J + ((long) ((cVar.f30752e * i13) / 1000));
                int i14 = this.f30681Q;
                if (i13 == 0 && !this.f30683S) {
                    i14 |= 1;
                }
                int i15 = this.f30678N[i13];
                int i16 = i11 - i15;
                p(cVar, j10, i14, i15, i16);
                i13++;
                i11 = i16;
            }
            this.f30673I = 0;
            return;
        }
        if (i10 == 174) {
            c cVar2 = (c) AbstractC2240a.i(this.f30717w);
            String str = cVar2.f30749b;
            if (str == null) {
                throw C.a("CodecId is missing in TrackEntry element", null);
            }
            if (A(str)) {
                cVar2.i(this.f30698d0, cVar2.f30750c);
                this.f30695c.put(cVar2.f30750c, cVar2);
            }
            this.f30717w = null;
            return;
        }
        if (i10 == 19899) {
            int i17 = this.f30719y;
            if (i17 != -1) {
                long j11 = this.f30720z;
                if (j11 != -1) {
                    if (i17 == 475249515) {
                        this.f30666B = j11;
                        return;
                    }
                    return;
                }
            }
            throw C.a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i10 == 25152) {
            l(i10);
            c cVar3 = this.f30717w;
            if (cVar3.f30755h) {
                if (cVar3.f30757j == null) {
                    throw C.a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f30759l = new C2208o(new C2208o.b(AbstractC2202i.f31309a, "video/webm", this.f30717w.f30757j.f6619b));
                return;
            }
            return;
        }
        if (i10 == 28032) {
            l(i10);
            c cVar4 = this.f30717w;
            if (cVar4.f30755h && cVar4.f30756i != null) {
                throw C.a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.f30714t == -9223372036854775807L) {
                this.f30714t = 1000000L;
            }
            long j12 = this.f30715u;
            if (j12 != -9223372036854775807L) {
                this.f30716v = F(j12);
                return;
            }
            return;
        }
        if (i10 == 374648427) {
            if (this.f30695c.size() == 0) {
                throw C.a("No valid tracks were found", null);
            }
            this.f30698d0.r();
        } else {
            if (i10 != 475249515) {
                return;
            }
            if (!this.f30718x) {
                this.f30698d0.j(o(this.f30669E, this.f30670F));
                this.f30718x = true;
            }
            this.f30669E = null;
            this.f30670F = null;
        }
    }

    protected void t(int i10, double d10) {
        if (i10 == 181) {
            v(i10).f30739R = (int) d10;
            return;
        }
        if (i10 == 17545) {
            this.f30715u = (long) d10;
            return;
        }
        switch (i10) {
            case 21969:
                v(i10).f30726E = (float) d10;
                break;
            case 21970:
                v(i10).f30727F = (float) d10;
                break;
            case 21971:
                v(i10).f30728G = (float) d10;
                break;
            case 21972:
                v(i10).f30729H = (float) d10;
                break;
            case 21973:
                v(i10).f30730I = (float) d10;
                break;
            case 21974:
                v(i10).f30731J = (float) d10;
                break;
            case 21975:
                v(i10).f30732K = (float) d10;
                break;
            case 21976:
                v(i10).f30733L = (float) d10;
                break;
            case 21977:
                v(i10).f30734M = (float) d10;
                break;
            case 21978:
                v(i10).f30735N = (float) d10;
                break;
            default:
                switch (i10) {
                    case 30323:
                        v(i10).f30767t = (float) d10;
                        break;
                    case 30324:
                        v(i10).f30768u = (float) d10;
                        break;
                    case 30325:
                        v(i10).f30769v = (float) d10;
                        break;
                }
                break;
        }
    }

    protected c v(int i10) throws C {
        l(i10);
        return this.f30717w;
    }

    protected int w(int i10) {
        switch (i10) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21938:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected void x(c cVar, InterfaceC0885q interfaceC0885q, int i10) {
        if (cVar.f30754g != 1685485123 && cVar.f30754g != 1685480259) {
            interfaceC0885q.j(i10);
            return;
        }
        byte[] bArr = new byte[i10];
        cVar.f30736O = bArr;
        interfaceC0885q.readFully(bArr, 0, i10);
    }

    protected void y(c cVar, int i10, InterfaceC0885q interfaceC0885q, int i11) {
        if (i10 != 4 || !"V_VP9".equals(cVar.f30749b)) {
            interfaceC0885q.j(i11);
        } else {
            this.f30710p.Q(i11);
            interfaceC0885q.readFully(this.f30710p.e(), 0, i11);
        }
    }

    protected void z(int i10, long j10) throws C {
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            throw C.a("ContentEncodingOrder " + j10 + " not supported", null);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            throw C.a("ContentEncodingScope " + j10 + " not supported", null);
        }
        switch (i10) {
            case 131:
                v(i10).f30751d = (int) j10;
                return;
            case 136:
                v(i10).f30744W = j10 == 1;
                return;
            case 155:
                this.f30675K = F(j10);
                return;
            case 159:
                v(i10).f30737P = (int) j10;
                return;
            case 176:
                v(i10).f30760m = (int) j10;
                return;
            case 179:
                k(i10);
                this.f30669E.a(F(j10));
                return;
            case 186:
                v(i10).f30761n = (int) j10;
                return;
            case 215:
                v(i10).f30750c = (int) j10;
                return;
            case 231:
                this.f30668D = F(j10);
                return;
            case 238:
                this.f30682R = (int) j10;
                return;
            case 241:
                if (this.f30671G) {
                    return;
                }
                k(i10);
                this.f30670F.a(j10);
                this.f30671G = true;
                return;
            case 251:
                this.f30683S = true;
                return;
            case 16871:
                v(i10).f30754g = (int) j10;
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                throw C.a("ContentCompAlgo " + j10 + " not supported", null);
            case 17029:
                if (j10 < 1 || j10 > 2) {
                    throw C.a("DocTypeReadVersion " + j10 + " not supported", null);
                }
                return;
            case 17143:
                if (j10 == 1) {
                    return;
                }
                throw C.a("EBMLReadVersion " + j10 + " not supported", null);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                throw C.a("ContentEncAlgo " + j10 + " not supported", null);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                throw C.a("AESSettingsCipherMode " + j10 + " not supported", null);
            case 21420:
                this.f30720z = j10 + this.f30713s;
                return;
            case 21432:
                int i11 = (int) j10;
                l(i10);
                if (i11 == 0) {
                    this.f30717w.f30771x = 0;
                    return;
                }
                if (i11 == 1) {
                    this.f30717w.f30771x = 2;
                    return;
                } else if (i11 == 3) {
                    this.f30717w.f30771x = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.f30717w.f30771x = 3;
                    return;
                }
            case 21680:
                v(i10).f30763p = (int) j10;
                return;
            case 21682:
                v(i10).f30765r = (int) j10;
                return;
            case 21690:
                v(i10).f30764q = (int) j10;
                return;
            case 21930:
                v(i10).f30743V = j10 == 1;
                return;
            case 21938:
                l(i10);
                c cVar = this.f30717w;
                cVar.f30772y = true;
                cVar.f30762o = (int) j10;
                return;
            case 21998:
                v(i10).f30753f = (int) j10;
                return;
            case 22186:
                v(i10).f30740S = j10;
                return;
            case 22203:
                v(i10).f30741T = j10;
                return;
            case 25188:
                v(i10).f30738Q = (int) j10;
                return;
            case 30114:
                this.f30684T = j10;
                return;
            case 30321:
                l(i10);
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.f30717w.f30766s = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f30717w.f30766s = 1;
                    return;
                } else if (i12 == 2) {
                    this.f30717w.f30766s = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f30717w.f30766s = 3;
                    return;
                }
            case 2352003:
                v(i10).f30752e = (int) j10;
                return;
            case 2807729:
                this.f30714t = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        l(i10);
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.f30717w.f30723B = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.f30717w.f30723B = 1;
                            return;
                        }
                    case 21946:
                        l(i10);
                        int iK = C2203j.k((int) j10);
                        if (iK != -1) {
                            this.f30717w.f30722A = iK;
                            return;
                        }
                        return;
                    case 21947:
                        l(i10);
                        this.f30717w.f30772y = true;
                        int iJ = C2203j.j((int) j10);
                        if (iJ != -1) {
                            this.f30717w.f30773z = iJ;
                            return;
                        }
                        return;
                    case 21948:
                        v(i10).f30724C = (int) j10;
                        return;
                    case 21949:
                        v(i10).f30725D = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    e(p140k1.c cVar, int i10, s.a aVar) {
        this.f30713s = -1L;
        this.f30714t = -9223372036854775807L;
        this.f30715u = -9223372036854775807L;
        this.f30716v = -9223372036854775807L;
        this.f30666B = -1L;
        this.f30667C = -1L;
        this.f30668D = -9223372036854775807L;
        this.f30691a = cVar;
        cVar.b(new b());
        this.f30700f = aVar;
        this.f30697d = (i10 & 1) == 0;
        this.f30699e = (i10 & 2) == 0;
        this.f30693b = new g();
        this.f30695c = new SparseArray();
        this.f30703i = new B(4);
        this.f30704j = new B(ByteBuffer.allocate(4).putInt(-1).array());
        this.f30705k = new B(4);
        this.f30701g = new B(d.f33534a);
        this.f30702h = new B(4);
        this.f30706l = new B();
        this.f30707m = new B();
        this.f30708n = new B(8);
        this.f30709o = new B();
        this.f30710p = new B();
        this.f30678N = new int[1];
    }

    @Override // S0.InterfaceC0884p
    public final void release() {
    }
}
