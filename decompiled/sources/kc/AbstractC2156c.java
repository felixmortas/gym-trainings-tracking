package kc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p293vb.C2330h;

/* JADX INFO: renamed from: kc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC2156c extends ic.S implements jc.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final jc.b f30946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final jc.i f30947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final jc.g f30948e;

    public /* synthetic */ AbstractC2156c(jc.b bVar, jc.i iVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, iVar);
    }

    private final jc.p d0(jc.y yVar, String str) {
        jc.p pVar = yVar instanceof jc.p ? (jc.p) yVar : null;
        if (pVar != null) {
            return pVar;
        }
        throw F.e(-1, "Unexpected 'null' literal when non-nullable " + str + " was expected");
    }

    private final Void t0(String str) {
        throw F.f(-1, "Failed to parse literal as '" + str + "' value", f0().toString());
    }

    @Override // p111hc.e
    public boolean B() {
        return !(f0() instanceof jc.t);
    }

    @Override // ic.p0, p111hc.e
    public Object G(p069ec.a deserializer) {
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        return U.d(this, deserializer);
    }

    @Override // ic.S
    protected String Z(String parentName, String childName) {
        kotlin.jvm.internal.q.g(parentName, "parentName");
        kotlin.jvm.internal.q.g(childName, "childName");
        return childName;
    }

    @Override // p111hc.c
    public lc.e a() {
        return d().a();
    }

    @Override // p111hc.e
    public p111hc.c b(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        jc.i iVarF0 = f0();
        p097gc.i iVarD = descriptor.d();
        if (kotlin.jvm.internal.q.b(iVarD, gc.j.b.f28837a) ? true : iVarD instanceof p097gc.c) {
            jc.b bVarD = d();
            if (iVarF0 instanceof jc.c) {
                return new O(bVarD, (jc.c) iVarF0);
            }
            throw F.e(-1, "Expected " + kotlin.jvm.internal.K.b(jc.c.class) + " as the serialized body of " + descriptor.i() + ", but had " + kotlin.jvm.internal.K.b(iVarF0.getClass()));
        }
        if (!kotlin.jvm.internal.q.b(iVarD, gc.j.c.f28838a)) {
            jc.b bVarD2 = d();
            if (iVarF0 instanceof jc.v) {
                return new M(bVarD2, (jc.v) iVarF0, null, null, 12, null);
            }
            throw F.e(-1, "Expected " + kotlin.jvm.internal.K.b(jc.v.class) + " as the serialized body of " + descriptor.i() + ", but had " + kotlin.jvm.internal.K.b(iVarF0.getClass()));
        }
        jc.b bVarD3 = d();
        p097gc.e eVarA = e0.a(descriptor.h(0), bVarD3.a());
        p097gc.i iVarD2 = eVarA.d();
        if ((iVarD2 instanceof p097gc.d) || kotlin.jvm.internal.q.b(iVarD2, gc.i.b.f28835a)) {
            jc.b bVarD4 = d();
            if (iVarF0 instanceof jc.v) {
                return new Q(bVarD4, (jc.v) iVarF0);
            }
            throw F.e(-1, "Expected " + kotlin.jvm.internal.K.b(jc.v.class) + " as the serialized body of " + descriptor.i() + ", but had " + kotlin.jvm.internal.K.b(iVarF0.getClass()));
        }
        if (!bVarD3.f().b()) {
            throw F.d(eVarA);
        }
        jc.b bVarD5 = d();
        if (iVarF0 instanceof jc.c) {
            return new O(bVarD5, (jc.c) iVarF0);
        }
        throw F.e(-1, "Expected " + kotlin.jvm.internal.K.b(jc.c.class) + " as the serialized body of " + descriptor.i() + ", but had " + kotlin.jvm.internal.K.b(iVarF0.getClass()));
    }

    public void c(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
    }

    @Override // jc.h
    public jc.b d() {
        return this.f30946c;
    }

    protected abstract jc.i e0(String str);

    protected final jc.i f0() {
        jc.i iVarE0;
        String str = (String) U();
        return (str == null || (iVarE0 = e0(str)) == null) ? s0() : iVarE0;
    }

    @Override // jc.h
    public jc.i g() {
        return f0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public boolean J(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        try {
            Boolean boolE = jc.j.e(r0(tag));
            if (boolE != null) {
                return boolE.booleanValue();
            }
            t0("boolean");
            throw new C2330h();
        } catch (IllegalArgumentException unused) {
            t0("boolean");
            throw new C2330h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public byte K(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        try {
            int iK = jc.j.k(r0(tag));
            Byte bValueOf = (-128 > iK || iK > 127) ? null : Byte.valueOf((byte) iK);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            t0("byte");
            throw new C2330h();
        } catch (IllegalArgumentException unused) {
            t0("byte");
            throw new C2330h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public char L(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        try {
            return Rb.m.Z0(r0(tag).b());
        } catch (IllegalArgumentException unused) {
            t0("char");
            throw new C2330h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public double M(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        try {
            double dG = jc.j.g(r0(tag));
            if (d().f().a()) {
                return dG;
            }
            if (Double.isInfinite(dG) || Double.isNaN(dG)) {
                throw F.a(Double.valueOf(dG), tag, f0().toString());
            }
            return dG;
        } catch (IllegalArgumentException unused) {
            t0("double");
            throw new C2330h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public int N(String tag, p097gc.e enumDescriptor) {
        kotlin.jvm.internal.q.g(tag, "tag");
        kotlin.jvm.internal.q.g(enumDescriptor, "enumDescriptor");
        return G.j(enumDescriptor, d(), r0(tag).b(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public float O(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        try {
            float fI = jc.j.i(r0(tag));
            if (d().f().a()) {
                return fI;
            }
            if (Float.isInfinite(fI) || Float.isNaN(fI)) {
                throw F.a(Float.valueOf(fI), tag, f0().toString());
            }
            return fI;
        } catch (IllegalArgumentException unused) {
            t0("float");
            throw new C2330h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public p111hc.e P(String tag, p097gc.e inlineDescriptor) {
        kotlin.jvm.internal.q.g(tag, "tag");
        kotlin.jvm.internal.q.g(inlineDescriptor, "inlineDescriptor");
        return Y.b(inlineDescriptor) ? new A(new Z(r0(tag).b()), d()) : super.P(tag, inlineDescriptor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public int Q(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        try {
            return jc.j.k(r0(tag));
        } catch (IllegalArgumentException unused) {
            t0("int");
            throw new C2330h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public long R(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        try {
            return jc.j.q(r0(tag));
        } catch (IllegalArgumentException unused) {
            t0("long");
            throw new C2330h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public short S(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        try {
            int iK = jc.j.k(r0(tag));
            Short shValueOf = (-32768 > iK || iK > 32767) ? null : Short.valueOf((short) iK);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            t0("short");
            throw new C2330h();
        } catch (IllegalArgumentException unused) {
            t0("short");
            throw new C2330h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public String T(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        jc.y yVarR0 = r0(tag);
        if (d().f().p() || d0(yVarR0, "string").c()) {
            if (yVarR0 instanceof jc.t) {
                throw F.f(-1, "Unexpected 'null' value instead of string literal", f0().toString());
            }
            return yVarR0.b();
        }
        throw F.f(-1, "String literal for key '" + tag + "' should be quoted.\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", f0().toString());
    }

    @Override // ic.p0, p111hc.e
    public p111hc.e r(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return U() != null ? super.r(descriptor) : new I(d(), s0()).r(descriptor);
    }

    protected final jc.y r0(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        jc.i iVarE0 = e0(tag);
        jc.y yVar = iVarE0 instanceof jc.y ? (jc.y) iVarE0 : null;
        if (yVar != null) {
            return yVar;
        }
        throw F.f(-1, "Expected JsonPrimitive at " + tag + ", found " + iVarE0, f0().toString());
    }

    public abstract jc.i s0();

    private AbstractC2156c(jc.b bVar, jc.i iVar) {
        this.f30946c = bVar;
        this.f30947d = iVar;
        this.f30948e = d().f();
    }
}
