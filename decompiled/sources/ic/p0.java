package ic;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p0 implements p111hc.e, p111hc.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f29746a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29747b;

    static final class a extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p069ec.a f29749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f29750c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p069ec.a aVar, Object obj) {
            super(0);
            this.f29749b = aVar;
            this.f29750c = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            p0 p0Var = p0.this;
            p069ec.a aVar = this.f29749b;
            return (aVar.getDescriptor().b() || p0Var.B()) ? p0Var.I(aVar, this.f29750c) : p0Var.k();
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p069ec.a f29752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f29753c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p069ec.a aVar, Object obj) {
            super(0);
            this.f29752b = aVar;
            this.f29753c = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return p0.this.I(this.f29752b, this.f29753c);
        }
    }

    private final Object Y(Object obj, Function0 function0) {
        X(obj);
        Object objInvoke = function0.invoke();
        if (!this.f29747b) {
            W();
        }
        this.f29747b = false;
        return objInvoke;
    }

    @Override // p111hc.c
    public final double A(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return M(V(descriptor, i10));
    }

    @Override // p111hc.c
    public final Object C(p097gc.e descriptor, int i10, p069ec.a deserializer, Object obj) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        return Y(V(descriptor, i10), new b(deserializer, obj));
    }

    @Override // p111hc.c
    public final byte D(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return K(V(descriptor, i10));
    }

    @Override // p111hc.e
    public final byte E() {
        return K(W());
    }

    @Override // p111hc.c
    public final int F(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return Q(V(descriptor, i10));
    }

    @Override // p111hc.e
    public abstract Object G(p069ec.a aVar);

    @Override // p111hc.e
    public final int H(p097gc.e enumDescriptor) {
        kotlin.jvm.internal.q.g(enumDescriptor, "enumDescriptor");
        return N(W(), enumDescriptor);
    }

    protected Object I(p069ec.a deserializer, Object obj) {
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        return G(deserializer);
    }

    protected abstract boolean J(Object obj);

    protected abstract byte K(Object obj);

    protected abstract char L(Object obj);

    protected abstract double M(Object obj);

    protected abstract int N(Object obj, p097gc.e eVar);

    protected abstract float O(Object obj);

    protected p111hc.e P(Object obj, p097gc.e inlineDescriptor) {
        kotlin.jvm.internal.q.g(inlineDescriptor, "inlineDescriptor");
        X(obj);
        return this;
    }

    protected abstract int Q(Object obj);

    protected abstract long R(Object obj);

    protected abstract short S(Object obj);

    protected abstract String T(Object obj);

    protected final Object U() {
        return AbstractC2399p.n0(this.f29746a);
    }

    protected abstract Object V(p097gc.e eVar, int i10);

    protected final Object W() {
        ArrayList arrayList = this.f29746a;
        Object objRemove = arrayList.remove(AbstractC2399p.m(arrayList));
        this.f29747b = true;
        return objRemove;
    }

    protected final void X(Object obj) {
        this.f29746a.add(obj);
    }

    @Override // p111hc.c
    public int e(p097gc.e eVar) {
        return hc.c.a.a(this, eVar);
    }

    @Override // p111hc.c
    public final float f(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return O(V(descriptor, i10));
    }

    @Override // p111hc.e
    public final int h() {
        return Q(W());
    }

    @Override // p111hc.c
    public final boolean i(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return J(V(descriptor, i10));
    }

    @Override // p111hc.c
    public final Object j(p097gc.e descriptor, int i10, p069ec.a deserializer, Object obj) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        return Y(V(descriptor, i10), new a(deserializer, obj));
    }

    @Override // p111hc.e
    public final Void k() {
        return null;
    }

    @Override // p111hc.c
    public final char l(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return L(V(descriptor, i10));
    }

    @Override // p111hc.e
    public final long m() {
        return R(W());
    }

    @Override // p111hc.c
    public final p111hc.e n(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return P(V(descriptor, i10), descriptor.h(i10));
    }

    @Override // p111hc.c
    public boolean o() {
        return hc.c.a.b(this);
    }

    @Override // p111hc.c
    public final String p(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return T(V(descriptor, i10));
    }

    @Override // p111hc.e
    public p111hc.e r(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return P(W(), descriptor);
    }

    @Override // p111hc.e
    public final short s() {
        return S(W());
    }

    @Override // p111hc.e
    public final float t() {
        return O(W());
    }

    @Override // p111hc.e
    public final double u() {
        return M(W());
    }

    @Override // p111hc.e
    public final boolean v() {
        return J(W());
    }

    @Override // p111hc.e
    public final char w() {
        return L(W());
    }

    @Override // p111hc.c
    public final long x(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return R(V(descriptor, i10));
    }

    @Override // p111hc.e
    public final String y() {
        return T(W());
    }

    @Override // p111hc.c
    public final short z(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return S(V(descriptor, i10));
    }
}
