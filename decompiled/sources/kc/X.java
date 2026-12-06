package kc;

import ic.AbstractC2037b;
import jc.EnumC2153a;

/* JADX INFO: loaded from: classes3.dex */
public final class X extends p111hc.b implements jc.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2166m f30929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jc.b f30930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f30931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final jc.m[] f30932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final lc.e f30933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final jc.g f30934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f30935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f30936h;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30937a;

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
            f30937a = iArr;
        }
    }

    public X(C2166m composer, jc.b json, d0 mode, jc.m[] mVarArr) {
        kotlin.jvm.internal.q.g(composer, "composer");
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(mode, "mode");
        this.f30929a = composer;
        this.f30930b = json;
        this.f30931c = mode;
        this.f30932d = mVarArr;
        this.f30933e = d().a();
        this.f30934f = d().f();
        int iOrdinal = mode.ordinal();
        if (mVarArr != null) {
            jc.m mVar = mVarArr[iOrdinal];
            if (mVar == null && mVar == this) {
                return;
            }
            mVarArr[iOrdinal] = this;
        }
    }

    private final void J(p097gc.e eVar) {
        this.f30929a.c();
        String str = this.f30936h;
        kotlin.jvm.internal.q.d(str);
        F(str);
        this.f30929a.f(':');
        this.f30929a.p();
        F(eVar.i());
    }

    @Override // p111hc.b, p111hc.f
    public void D(int i10) {
        if (this.f30935g) {
            F(String.valueOf(i10));
        } else {
            this.f30929a.i(i10);
        }
    }

    @Override // p111hc.b, p111hc.f
    public void F(String value) {
        kotlin.jvm.internal.q.g(value, "value");
        this.f30929a.n(value);
    }

    @Override // p111hc.b
    public boolean G(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        int i11 = a.f30937a[this.f30931c.ordinal()];
        if (i11 != 1) {
            boolean z10 = false;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (!this.f30929a.a()) {
                        this.f30929a.f(',');
                    }
                    this.f30929a.c();
                    F(G.g(descriptor, d(), i10));
                    this.f30929a.f(':');
                    this.f30929a.p();
                } else {
                    if (i10 == 0) {
                        this.f30935g = true;
                    }
                    if (i10 == 1) {
                        this.f30929a.f(',');
                        this.f30929a.p();
                        this.f30935g = false;
                    }
                }
            } else if (this.f30929a.a()) {
                this.f30935g = true;
                this.f30929a.c();
            } else {
                if (i10 % 2 == 0) {
                    this.f30929a.f(',');
                    this.f30929a.c();
                    z10 = true;
                } else {
                    this.f30929a.f(':');
                    this.f30929a.p();
                }
                this.f30935g = z10;
            }
        } else {
            if (!this.f30929a.a()) {
                this.f30929a.f(',');
            }
            this.f30929a.c();
        }
        return true;
    }

    @Override // p111hc.f
    public lc.e a() {
        return this.f30933e;
    }

    @Override // p111hc.b, p111hc.f
    public p111hc.d b(p097gc.e descriptor) {
        jc.m mVar;
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        d0 d0VarB = e0.b(d(), descriptor);
        char c10 = d0VarB.f30967a;
        if (c10 != 0) {
            this.f30929a.f(c10);
            this.f30929a.b();
        }
        if (this.f30936h != null) {
            J(descriptor);
            this.f30936h = null;
        }
        if (this.f30931c == d0VarB) {
            return this;
        }
        jc.m[] mVarArr = this.f30932d;
        return (mVarArr == null || (mVar = mVarArr[d0VarB.ordinal()]) == null) ? new X(this.f30929a, d(), d0VarB, this.f30932d) : mVar;
    }

    @Override // p111hc.b, p111hc.d
    public void c(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        if (this.f30931c.f30968b != 0) {
            this.f30929a.q();
            this.f30929a.d();
            this.f30929a.f(this.f30931c.f30968b);
        }
    }

    @Override // jc.m
    public jc.b d() {
        return this.f30930b;
    }

    @Override // p111hc.b, p111hc.d
    public void f(p097gc.e descriptor, int i10, p069ec.h serializer, Object obj) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(serializer, "serializer");
        if (obj != null || this.f30934f.i()) {
            super.f(descriptor, i10, serializer, obj);
        }
    }

    @Override // p111hc.b, p111hc.f
    public void g(double d10) {
        if (this.f30935g) {
            F(String.valueOf(d10));
        } else {
            this.f30929a.g(d10);
        }
        if (this.f30934f.a()) {
            return;
        }
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            throw F.b(Double.valueOf(d10), this.f30929a.f30976a.toString());
        }
    }

    @Override // p111hc.b, p111hc.f
    public void h(byte b10) {
        if (this.f30935g) {
            F(String.valueOf((int) b10));
        } else {
            this.f30929a.e(b10);
        }
    }

    @Override // p111hc.b, p111hc.f
    public p111hc.f n(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        if (Y.b(descriptor)) {
            C2166m c2173u = this.f30929a;
            if (!(c2173u instanceof C2173u)) {
                c2173u = new C2173u(c2173u.f30976a, this.f30935g);
            }
            return new X(c2173u, d(), this.f30931c, (jc.m[]) null);
        }
        if (!Y.a(descriptor)) {
            return super.n(descriptor);
        }
        C2166m c2167n = this.f30929a;
        if (!(c2167n instanceof C2167n)) {
            c2167n = new C2167n(c2167n.f30976a, this.f30935g);
        }
        return new X(c2167n, d(), this.f30931c, (jc.m[]) null);
    }

    @Override // p111hc.b, p111hc.f
    public void p(long j10) {
        if (this.f30935g) {
            F(String.valueOf(j10));
        } else {
            this.f30929a.j(j10);
        }
    }

    @Override // p111hc.b, p111hc.f
    public void q(p097gc.e enumDescriptor, int i10) {
        kotlin.jvm.internal.q.g(enumDescriptor, "enumDescriptor");
        F(enumDescriptor.f(i10));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    @Override // p111hc.b, p111hc.f
    public void r(p069ec.h serializer, Object obj) {
        String strC;
        kotlin.jvm.internal.q.g(serializer, "serializer");
        if (d().f().o()) {
            serializer.serialize(this, obj);
            return;
        }
        boolean z10 = serializer instanceof AbstractC2037b;
        if (!z10) {
            int i10 = U.a.f30916a[d().f().e().ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    throw new p293vb.o();
                }
                p097gc.i iVarD = serializer.getDescriptor().d();
                strC = (kotlin.jvm.internal.q.b(iVarD, gc.j.a.f28836a) || kotlin.jvm.internal.q.b(iVarD, gc.j.d.f28839a)) ? U.c(serializer.getDescriptor(), d()) : null;
            }
        } else if (d().f().e() != EnumC2153a.NONE) {
        }
        if (z10) {
            AbstractC2037b abstractC2037b = (AbstractC2037b) serializer;
            if (obj == null) {
                throw new IllegalArgumentException(("Value for serializer " + serializer.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            p069ec.h hVarB = p069ec.d.b(abstractC2037b, this, obj);
            if (strC != null) {
                U.e(serializer, hVarB, strC);
            }
            U.b(hVarB.getDescriptor().d());
            kotlin.jvm.internal.q.e(hVarB, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>");
            serializer = hVarB;
        }
        if (strC != null) {
            this.f30936h = strC;
        }
        serializer.serialize(this, obj);
    }

    @Override // p111hc.b, p111hc.d
    public boolean s(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return this.f30934f.h();
    }

    @Override // p111hc.b, p111hc.f
    public void t() {
        this.f30929a.k("null");
    }

    @Override // p111hc.b, p111hc.f
    public void u(short s10) {
        if (this.f30935g) {
            F(String.valueOf((int) s10));
        } else {
            this.f30929a.l(s10);
        }
    }

    @Override // p111hc.b, p111hc.f
    public void v(boolean z10) {
        if (this.f30935g) {
            F(String.valueOf(z10));
        } else {
            this.f30929a.m(z10);
        }
    }

    @Override // p111hc.b, p111hc.f
    public void x(float f10) {
        if (this.f30935g) {
            F(String.valueOf(f10));
        } else {
            this.f30929a.h(f10);
        }
        if (this.f30934f.a()) {
            return;
        }
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            throw F.b(Float.valueOf(f10), this.f30929a.f30976a.toString());
        }
    }

    @Override // p111hc.b, p111hc.f
    public void y(char c10) {
        F(String.valueOf(c10));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public X(InterfaceC2178z output, jc.b json, d0 mode, jc.m[] modeReuseCache) {
        this(AbstractC2175w.a(output, json), json, mode, modeReuseCache);
        kotlin.jvm.internal.q.g(output, "output");
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(mode, "mode");
        kotlin.jvm.internal.q.g(modeReuseCache, "modeReuseCache");
    }
}
