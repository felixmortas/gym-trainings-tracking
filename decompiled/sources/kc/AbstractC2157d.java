package kc;

import ic.AbstractC2037b;
import jc.EnumC2153a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: kc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC2157d extends ic.T implements jc.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jc.b f30950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f30951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final jc.g f30952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f30953e;

    /* JADX INFO: renamed from: kc.d$a */
    static final class a extends kotlin.jvm.internal.r implements Function1 {
        a() {
            super(1);
        }

        public final void a(jc.i node) {
            kotlin.jvm.internal.q.g(node, "node");
            AbstractC2157d abstractC2157d = AbstractC2157d.this;
            abstractC2157d.u0(AbstractC2157d.d0(abstractC2157d), node);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((jc.i) obj);
            return p293vb.H.f36859a;
        }
    }

    /* JADX INFO: renamed from: kc.d$b */
    public static final class b extends p111hc.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p097gc.e f30957c;

        b(String str, p097gc.e eVar) {
            this.f30956b = str;
            this.f30957c = eVar;
        }

        @Override // p111hc.b, p111hc.f
        public void F(String value) {
            kotlin.jvm.internal.q.g(value, "value");
            AbstractC2157d.this.u0(this.f30956b, new jc.p(value, false, this.f30957c));
        }

        @Override // p111hc.f
        public lc.e a() {
            return AbstractC2157d.this.d().a();
        }
    }

    /* JADX INFO: renamed from: kc.d$c */
    public static final class c extends p111hc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final lc.e f30958a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f30960c;

        c(String str) {
            this.f30960c = str;
            this.f30958a = AbstractC2157d.this.d().a();
        }

        @Override // p111hc.b, p111hc.f
        public void D(int i10) {
            J(Long.toString(((long) p293vb.z.b(i10)) & 4294967295L, 10));
        }

        public final void J(String s10) {
            kotlin.jvm.internal.q.g(s10, "s");
            AbstractC2157d.this.u0(this.f30960c, new jc.p(s10, false, null, 4, null));
        }

        @Override // p111hc.f
        public lc.e a() {
            return this.f30958a;
        }

        @Override // p111hc.b, p111hc.f
        public void h(byte b10) {
            J(p293vb.x.f(p293vb.x.b(b10)));
        }

        @Override // p111hc.b, p111hc.f
        public void p(long j10) {
            J(AbstractC2161h.a(p293vb.B.b(j10), 10));
        }

        @Override // p111hc.b, p111hc.f
        public void u(short s10) {
            J(p293vb.E.f(p293vb.E.b(s10)));
        }
    }

    public /* synthetic */ AbstractC2157d(jc.b bVar, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, function1);
    }

    public static final /* synthetic */ String d0(AbstractC2157d abstractC2157d) {
        return (String) abstractC2157d.U();
    }

    private final b s0(String str, p097gc.e eVar) {
        return new b(str, eVar);
    }

    private final c t0(String str) {
        return new c(str);
    }

    @Override // ic.q0
    protected void T(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        this.f30951c.invoke(q0());
    }

    @Override // ic.T
    protected String Z(String parentName, String childName) {
        kotlin.jvm.internal.q.g(parentName, "parentName");
        kotlin.jvm.internal.q.g(childName, "childName");
        return childName;
    }

    @Override // p111hc.f
    public final lc.e a() {
        return this.f30950b.a();
    }

    @Override // ic.T
    protected String a0(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return G.g(descriptor, this.f30950b, i10);
    }

    @Override // p111hc.f
    public p111hc.d b(p097gc.e descriptor) {
        AbstractC2157d n10;
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        Function1 aVar = V() == null ? this.f30951c : new a();
        p097gc.i iVarD = descriptor.d();
        if (kotlin.jvm.internal.q.b(iVarD, gc.j.b.f28837a) ? true : iVarD instanceof p097gc.c) {
            n10 = new P(this.f30950b, aVar);
        } else if (kotlin.jvm.internal.q.b(iVarD, gc.j.c.f28838a)) {
            jc.b bVar = this.f30950b;
            p097gc.e eVarA = e0.a(descriptor.h(0), bVar.a());
            p097gc.i iVarD2 = eVarA.d();
            if ((iVarD2 instanceof p097gc.d) || kotlin.jvm.internal.q.b(iVarD2, gc.i.b.f28835a)) {
                n10 = new S(this.f30950b, aVar);
            } else {
                if (!bVar.f().b()) {
                    throw F.d(eVarA);
                }
                n10 = new P(this.f30950b, aVar);
            }
        } else {
            n10 = new N(this.f30950b, aVar);
        }
        String str = this.f30953e;
        if (str != null) {
            kotlin.jvm.internal.q.d(str);
            n10.u0(str, jc.j.c(descriptor.i()));
            this.f30953e = null;
        }
        return n10;
    }

    @Override // jc.m
    public final jc.b d() {
        return this.f30950b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void I(String tag, boolean z10) {
        kotlin.jvm.internal.q.g(tag, "tag");
        u0(tag, jc.j.a(Boolean.valueOf(z10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void J(String tag, byte b10) {
        kotlin.jvm.internal.q.g(tag, "tag");
        u0(tag, jc.j.b(Byte.valueOf(b10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public void K(String tag, char c10) {
        kotlin.jvm.internal.q.g(tag, "tag");
        u0(tag, jc.j.c(String.valueOf(c10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void L(String tag, double d10) {
        kotlin.jvm.internal.q.g(tag, "tag");
        u0(tag, jc.j.b(Double.valueOf(d10)));
        if (this.f30952d.a()) {
            return;
        }
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            throw F.c(Double.valueOf(d10), tag, q0().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public void M(String tag, p097gc.e enumDescriptor, int i10) {
        kotlin.jvm.internal.q.g(tag, "tag");
        kotlin.jvm.internal.q.g(enumDescriptor, "enumDescriptor");
        u0(tag, jc.j.c(enumDescriptor.f(i10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void N(String tag, float f10) {
        kotlin.jvm.internal.q.g(tag, "tag");
        u0(tag, jc.j.b(Float.valueOf(f10)));
        if (this.f30952d.a()) {
            return;
        }
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            throw F.c(Float.valueOf(f10), tag, q0().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public p111hc.f O(String tag, p097gc.e inlineDescriptor) {
        kotlin.jvm.internal.q.g(tag, "tag");
        kotlin.jvm.internal.q.g(inlineDescriptor, "inlineDescriptor");
        if (Y.b(inlineDescriptor)) {
            return t0(tag);
        }
        return Y.a(inlineDescriptor) ? s0(tag, inlineDescriptor) : super.O(tag, inlineDescriptor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public void P(String tag, int i10) {
        kotlin.jvm.internal.q.g(tag, "tag");
        u0(tag, jc.j.b(Integer.valueOf(i10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public void Q(String tag, long j10) {
        kotlin.jvm.internal.q.g(tag, "tag");
        u0(tag, jc.j.b(Long.valueOf(j10)));
    }

    @Override // ic.q0, p111hc.f
    public p111hc.f n(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return V() != null ? super.n(descriptor) : new J(this.f30950b, this.f30951c).n(descriptor);
    }

    protected void n0(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        u0(tag, jc.t.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public void R(String tag, short s10) {
        kotlin.jvm.internal.q.g(tag, "tag");
        u0(tag, jc.j.b(Short.valueOf(s10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public void S(String tag, String value) {
        kotlin.jvm.internal.q.g(tag, "tag");
        kotlin.jvm.internal.q.g(value, "value");
        u0(tag, jc.j.c(value));
    }

    public abstract jc.i q0();

    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    @Override // ic.q0, p111hc.f
    public void r(p069ec.h serializer, Object obj) {
        String strC;
        kotlin.jvm.internal.q.g(serializer, "serializer");
        if (V() == null && c0.b(e0.a(serializer.getDescriptor(), a()))) {
            new J(this.f30950b, this.f30951c).r(serializer, obj);
            return;
        }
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
            this.f30953e = strC;
        }
        serializer.serialize(this, obj);
    }

    protected final Function1 r0() {
        return this.f30951c;
    }

    @Override // p111hc.d
    public boolean s(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return this.f30952d.h();
    }

    @Override // p111hc.f
    public void t() {
        String str = (String) V();
        if (str == null) {
            this.f30951c.invoke(jc.t.INSTANCE);
        } else {
            n0(str);
        }
    }

    public abstract void u0(String str, jc.i iVar);

    private AbstractC2157d(jc.b bVar, Function1 function1) {
        this.f30950b = bVar;
        this.f30951c = function1;
        this.f30952d = bVar.f();
    }

    @Override // p111hc.f
    public void z() {
    }
}
