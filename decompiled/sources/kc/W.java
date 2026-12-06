package kc;

import ic.AbstractC2037b;
import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
public class W extends p111hc.a implements jc.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jc.b f30919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f30920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2154a f30921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final lc.e f30922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f30924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final jc.g f30925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C f30926h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f30927a;

        public a(String str) {
            this.f30927a = str;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30928a;

        static {
            int[] iArr = new int[d0.values().length];
            try {
                iArr[d0.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d0.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f30928a = iArr;
        }
    }

    public W(jc.b json, d0 mode, AbstractC2154a lexer, p097gc.e descriptor, a aVar) {
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(mode, "mode");
        kotlin.jvm.internal.q.g(lexer, "lexer");
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        this.f30919a = json;
        this.f30920b = mode;
        this.f30921c = lexer;
        this.f30922d = json.a();
        this.f30923e = -1;
        this.f30924f = aVar;
        jc.g gVarF = json.f();
        this.f30925g = gVarF;
        this.f30926h = gVarF.i() ? null : new C(descriptor);
    }

    private final void K() {
        if (this.f30921c.F() != 4) {
            return;
        }
        AbstractC2154a.x(this.f30921c, "Unexpected leading comma", 0, null, 6, null);
        throw new C2330h();
    }

    private final boolean L(p097gc.e eVar, int i10) {
        String strG;
        jc.b bVar = this.f30919a;
        if (!eVar.j(i10)) {
            return false;
        }
        p097gc.e eVarH = eVar.h(i10);
        if (!eVarH.b() && this.f30921c.N(true)) {
            return true;
        }
        if (!kotlin.jvm.internal.q.b(eVarH.d(), gc.i.b.f28835a) || ((eVarH.b() && this.f30921c.N(false)) || (strG = this.f30921c.G(this.f30925g.p())) == null || G.h(eVarH, bVar, strG) != -3)) {
            return false;
        }
        this.f30921c.o();
        return true;
    }

    private final int M() {
        boolean zM = this.f30921c.M();
        if (!this.f30921c.e()) {
            if (!zM || this.f30919a.f().c()) {
                return -1;
            }
            F.h(this.f30921c, "array");
            throw new C2330h();
        }
        int i10 = this.f30923e;
        if (i10 != -1 && !zM) {
            AbstractC2154a.x(this.f30921c, "Expected end of the array or comma", 0, null, 6, null);
            throw new C2330h();
        }
        int i11 = i10 + 1;
        this.f30923e = i11;
        return i11;
    }

    private final int N() {
        int i10 = this.f30923e;
        boolean zM = false;
        boolean z10 = i10 % 2 != 0;
        if (!z10) {
            this.f30921c.l(':');
        } else if (i10 != -1) {
            zM = this.f30921c.M();
        }
        if (!this.f30921c.e()) {
            if (!zM || this.f30919a.f().c()) {
                return -1;
            }
            F.i(this.f30921c, null, 1, null);
            throw new C2330h();
        }
        if (z10) {
            if (this.f30923e == -1) {
                AbstractC2154a abstractC2154a = this.f30921c;
                int i11 = abstractC2154a.f30940a;
                if (zM) {
                    AbstractC2154a.x(abstractC2154a, "Unexpected leading comma", i11, null, 4, null);
                    throw new C2330h();
                }
            } else {
                AbstractC2154a abstractC2154a2 = this.f30921c;
                boolean z11 = zM;
                int i12 = abstractC2154a2.f30940a;
                if (!z11) {
                    AbstractC2154a.x(abstractC2154a2, "Expected comma after the key-value pair", i12, null, 4, null);
                    throw new C2330h();
                }
            }
        }
        int i13 = this.f30923e + 1;
        this.f30923e = i13;
        return i13;
    }

    private final int O(p097gc.e eVar) {
        boolean zM;
        boolean zM2 = this.f30921c.M();
        while (true) {
            boolean z10 = true;
            if (!this.f30921c.e()) {
                if (zM2 && !this.f30919a.f().c()) {
                    F.i(this.f30921c, null, 1, null);
                    throw new C2330h();
                }
                C c10 = this.f30926h;
                if (c10 != null) {
                    return c10.d();
                }
                return -1;
            }
            String strP = P();
            this.f30921c.l(':');
            int iH = G.h(eVar, this.f30919a, strP);
            if (iH == -3) {
                zM = false;
            } else {
                if (!this.f30925g.f() || !L(eVar, iH)) {
                    C c11 = this.f30926h;
                    if (c11 != null) {
                        c11.c(iH);
                    }
                    return iH;
                }
                zM = this.f30921c.M();
                z10 = false;
            }
            zM2 = z10 ? Q(strP) : zM;
        }
    }

    private final String P() {
        return this.f30925g.p() ? this.f30921c.r() : this.f30921c.i();
    }

    private final boolean Q(String str) {
        if (this.f30925g.j() || S(this.f30924f, str)) {
            this.f30921c.I(this.f30925g.p());
        } else {
            this.f30921c.A(str);
        }
        return this.f30921c.M();
    }

    private final void R(p097gc.e eVar) {
        while (q(eVar) != -1) {
        }
    }

    private final boolean S(a aVar, String str) {
        if (aVar == null || !kotlin.jvm.internal.q.b(aVar.f30927a, str)) {
            return false;
        }
        aVar.f30927a = null;
        return true;
    }

    @Override // p111hc.a, p111hc.e
    public boolean B() {
        C c10 = this.f30926h;
        return ((c10 != null ? c10.b() : false) || AbstractC2154a.O(this.f30921c, false, 1, null)) ? false : true;
    }

    @Override // p111hc.a, p111hc.c
    public Object C(p097gc.e descriptor, int i10, p069ec.a deserializer, Object obj) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        boolean z10 = this.f30920b == d0.MAP && (i10 & 1) == 0;
        if (z10) {
            this.f30921c.f30941b.d();
        }
        Object objC = super.C(descriptor, i10, deserializer, obj);
        if (z10) {
            this.f30921c.f30941b.f(objC);
        }
        return objC;
    }

    @Override // p111hc.a, p111hc.e
    public byte E() {
        long jM = this.f30921c.m();
        byte b10 = (byte) jM;
        if (jM == b10) {
            return b10;
        }
        AbstractC2154a.x(this.f30921c, "Failed to parse byte for input '" + jM + '\'', 0, null, 6, null);
        throw new C2330h();
    }

    @Override // p111hc.a, p111hc.e
    public Object G(p069ec.a deserializer) {
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        try {
            if ((deserializer instanceof AbstractC2037b) && !this.f30919a.f().o()) {
                String strC = U.c(deserializer.getDescriptor(), this.f30919a);
                String strE = this.f30921c.E(strC, this.f30925g.p());
                if (strE == null) {
                    return U.d(this, deserializer);
                }
                try {
                    p069ec.a aVarA = p069ec.d.a((AbstractC2037b) deserializer, this, strE);
                    kotlin.jvm.internal.q.e(aVarA, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.StreamingJsonDecoder.decodeSerializableValue>");
                    this.f30924f = new a(strC);
                    return aVarA.deserialize(this);
                } catch (p069ec.g e10) {
                    String message = e10.getMessage();
                    kotlin.jvm.internal.q.d(message);
                    String strR0 = Rb.m.r0(Rb.m.P0(message, '\n', null, 2, null), ".");
                    String message2 = e10.getMessage();
                    kotlin.jvm.internal.q.d(message2);
                    AbstractC2154a.x(this.f30921c, strR0, 0, Rb.m.H0(message2, '\n', ""), 2, null);
                    throw new C2330h();
                }
            }
            return deserializer.deserialize(this);
        } catch (p069ec.c e11) {
            String message3 = e11.getMessage();
            kotlin.jvm.internal.q.d(message3);
            if (Rb.m.N(message3, "at path", false, 2, null)) {
                throw e11;
            }
            throw new p069ec.c(e11.a(), e11.getMessage() + " at path: " + this.f30921c.f30941b.a(), e11);
        }
    }

    @Override // p111hc.a, p111hc.e
    public int H(p097gc.e enumDescriptor) {
        kotlin.jvm.internal.q.g(enumDescriptor, "enumDescriptor");
        return G.i(enumDescriptor, this.f30919a, y(), " at path " + this.f30921c.f30941b.a());
    }

    @Override // p111hc.c
    public lc.e a() {
        return this.f30922d;
    }

    @Override // p111hc.a, p111hc.e
    public p111hc.c b(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        d0 d0VarB = e0.b(this.f30919a, descriptor);
        this.f30921c.f30941b.c(descriptor);
        this.f30921c.l(d0VarB.f30967a);
        K();
        int i10 = b.f30928a[d0VarB.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return new W(this.f30919a, d0VarB, this.f30921c, descriptor, this.f30924f);
        }
        return (this.f30920b == d0VarB && this.f30919a.f().i()) ? this : new W(this.f30919a, d0VarB, this.f30921c, descriptor, this.f30924f);
    }

    @Override // p111hc.a, p111hc.c
    public void c(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        if (this.f30919a.f().j() && descriptor.e() == 0) {
            R(descriptor);
        }
        if (this.f30921c.M() && !this.f30919a.f().c()) {
            F.h(this.f30921c, "");
            throw new C2330h();
        }
        this.f30921c.l(this.f30920b.f30968b);
        this.f30921c.f30941b.b();
    }

    @Override // jc.h
    public final jc.b d() {
        return this.f30919a;
    }

    @Override // jc.h
    public jc.i g() {
        return new T(this.f30919a.f(), this.f30921c).e();
    }

    @Override // p111hc.a, p111hc.e
    public int h() {
        long jM = this.f30921c.m();
        int i10 = (int) jM;
        if (jM == i10) {
            return i10;
        }
        AbstractC2154a.x(this.f30921c, "Failed to parse int for input '" + jM + '\'', 0, null, 6, null);
        throw new C2330h();
    }

    @Override // p111hc.a, p111hc.e
    public Void k() {
        return null;
    }

    @Override // p111hc.a, p111hc.e
    public long m() {
        return this.f30921c.m();
    }

    @Override // p111hc.c
    public int q(p097gc.e descriptor) {
        int iN;
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        int i10 = b.f30928a[this.f30920b.ordinal()];
        if (i10 != 2) {
            iN = i10 != 4 ? M() : O(descriptor);
        } else {
            iN = N();
        }
        if (this.f30920b != d0.MAP) {
            this.f30921c.f30941b.g(iN);
        }
        return iN;
    }

    @Override // p111hc.a, p111hc.e
    public p111hc.e r(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return Y.b(descriptor) ? new A(this.f30921c, this.f30919a) : super.r(descriptor);
    }

    @Override // p111hc.a, p111hc.e
    public short s() {
        long jM = this.f30921c.m();
        short s10 = (short) jM;
        if (jM == s10) {
            return s10;
        }
        AbstractC2154a.x(this.f30921c, "Failed to parse short for input '" + jM + '\'', 0, null, 6, null);
        throw new C2330h();
    }

    @Override // p111hc.a, p111hc.e
    public float t() {
        AbstractC2154a abstractC2154a = this.f30921c;
        String strQ = abstractC2154a.q();
        try {
            float f10 = Float.parseFloat(strQ);
            if (this.f30919a.f().a()) {
                return f10;
            }
            if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
                return f10;
            }
            F.l(this.f30921c, Float.valueOf(f10));
            throw new C2330h();
        } catch (IllegalArgumentException unused) {
            AbstractC2154a.x(abstractC2154a, "Failed to parse type 'float' for input '" + strQ + '\'', 0, null, 6, null);
            throw new C2330h();
        }
    }

    @Override // p111hc.a, p111hc.e
    public double u() {
        AbstractC2154a abstractC2154a = this.f30921c;
        String strQ = abstractC2154a.q();
        try {
            double d10 = Double.parseDouble(strQ);
            if (this.f30919a.f().a()) {
                return d10;
            }
            if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                return d10;
            }
            F.l(this.f30921c, Double.valueOf(d10));
            throw new C2330h();
        } catch (IllegalArgumentException unused) {
            AbstractC2154a.x(abstractC2154a, "Failed to parse type 'double' for input '" + strQ + '\'', 0, null, 6, null);
            throw new C2330h();
        }
    }

    @Override // p111hc.a, p111hc.e
    public boolean v() {
        return this.f30921c.g();
    }

    @Override // p111hc.a, p111hc.e
    public char w() {
        String strQ = this.f30921c.q();
        if (strQ.length() == 1) {
            return strQ.charAt(0);
        }
        AbstractC2154a.x(this.f30921c, "Expected single char, but got '" + strQ + '\'', 0, null, 6, null);
        throw new C2330h();
    }

    @Override // p111hc.a, p111hc.e
    public String y() {
        return this.f30925g.p() ? this.f30921c.r() : this.f30921c.o();
    }
}
