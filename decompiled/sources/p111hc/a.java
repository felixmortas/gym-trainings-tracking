package p111hc;

import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import p069ec.g;
import p097gc.e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements e, c {
    @Override // p111hc.c
    public final double A(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return u();
    }

    @Override // p111hc.e
    public boolean B() {
        return true;
    }

    @Override // p111hc.c
    public Object C(e descriptor, int i10, p069ec.a deserializer, Object obj) {
        q.g(descriptor, "descriptor");
        q.g(deserializer, "deserializer");
        return I(deserializer, obj);
    }

    @Override // p111hc.c
    public final byte D(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return E();
    }

    @Override // p111hc.e
    public abstract byte E();

    @Override // p111hc.c
    public final int F(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return h();
    }

    @Override // p111hc.e
    public Object G(p069ec.a aVar) {
        return e.a.a(this, aVar);
    }

    @Override // p111hc.e
    public int H(e enumDescriptor) {
        q.g(enumDescriptor, "enumDescriptor");
        Object objJ = J();
        q.e(objJ, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objJ).intValue();
    }

    public Object I(p069ec.a deserializer, Object obj) {
        q.g(deserializer, "deserializer");
        return G(deserializer);
    }

    public Object J() {
        throw new g(K.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // p111hc.e
    public c b(e descriptor) {
        q.g(descriptor, "descriptor");
        return this;
    }

    @Override // p111hc.c
    public void c(e descriptor) {
        q.g(descriptor, "descriptor");
    }

    @Override // p111hc.c
    public int e(e eVar) {
        return c.a.a(this, eVar);
    }

    @Override // p111hc.c
    public final float f(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return t();
    }

    @Override // p111hc.e
    public abstract int h();

    @Override // p111hc.c
    public final boolean i(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return v();
    }

    @Override // p111hc.c
    public final Object j(e descriptor, int i10, p069ec.a deserializer, Object obj) {
        q.g(descriptor, "descriptor");
        q.g(deserializer, "deserializer");
        return (deserializer.getDescriptor().b() || B()) ? I(deserializer, obj) : k();
    }

    @Override // p111hc.e
    public Void k() {
        return null;
    }

    @Override // p111hc.c
    public final char l(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return w();
    }

    @Override // p111hc.e
    public abstract long m();

    @Override // p111hc.c
    public e n(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return r(descriptor.h(i10));
    }

    @Override // p111hc.c
    public boolean o() {
        return c.a.b(this);
    }

    @Override // p111hc.c
    public final String p(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return y();
    }

    @Override // p111hc.e
    public e r(e descriptor) {
        q.g(descriptor, "descriptor");
        return this;
    }

    @Override // p111hc.e
    public abstract short s();

    @Override // p111hc.e
    public float t() {
        Object objJ = J();
        q.e(objJ, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objJ).floatValue();
    }

    @Override // p111hc.e
    public double u() {
        Object objJ = J();
        q.e(objJ, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objJ).doubleValue();
    }

    @Override // p111hc.e
    public boolean v() {
        Object objJ = J();
        q.e(objJ, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objJ).booleanValue();
    }

    @Override // p111hc.e
    public char w() {
        Object objJ = J();
        q.e(objJ, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objJ).charValue();
    }

    @Override // p111hc.c
    public final long x(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return m();
    }

    @Override // p111hc.e
    public String y() {
        Object objJ = J();
        q.e(objJ, "null cannot be cast to non-null type kotlin.String");
        return (String) objJ;
    }

    @Override // p111hc.c
    public final short z(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return s();
    }
}
