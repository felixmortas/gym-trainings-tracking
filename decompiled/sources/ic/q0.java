package ic;

import java.util.ArrayList;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q0 implements p111hc.f, p111hc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f29754a = new ArrayList();

    private final boolean G(p097gc.e eVar, int i10) {
        Y(W(eVar, i10));
        return true;
    }

    @Override // p111hc.d
    public final void A(p097gc.e descriptor, int i10, long j10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        Q(W(descriptor, i10), j10);
    }

    @Override // p111hc.d
    public final void B(p097gc.e descriptor, int i10, short s10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        R(W(descriptor, i10), s10);
    }

    @Override // p111hc.d
    public final void C(p097gc.e descriptor, int i10, int i11) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        P(W(descriptor, i10), i11);
    }

    @Override // p111hc.f
    public final void D(int i10) {
        P(X(), i10);
    }

    @Override // p111hc.d
    public final void E(p097gc.e descriptor, int i10, double d10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        L(W(descriptor, i10), d10);
    }

    @Override // p111hc.f
    public final void F(String value) {
        kotlin.jvm.internal.q.g(value, "value");
        S(X(), value);
    }

    public void H(p069ec.h hVar, Object obj) {
        hc.f.a.c(this, hVar, obj);
    }

    protected abstract void I(Object obj, boolean z10);

    protected abstract void J(Object obj, byte b10);

    protected abstract void K(Object obj, char c10);

    protected abstract void L(Object obj, double d10);

    protected abstract void M(Object obj, p097gc.e eVar, int i10);

    protected abstract void N(Object obj, float f10);

    protected p111hc.f O(Object obj, p097gc.e inlineDescriptor) {
        kotlin.jvm.internal.q.g(inlineDescriptor, "inlineDescriptor");
        Y(obj);
        return this;
    }

    protected abstract void P(Object obj, int i10);

    protected abstract void Q(Object obj, long j10);

    protected abstract void R(Object obj, short s10);

    protected abstract void S(Object obj, String str);

    protected abstract void T(p097gc.e eVar);

    protected final Object U() {
        return AbstractC2399p.m0(this.f29754a);
    }

    protected final Object V() {
        return AbstractC2399p.n0(this.f29754a);
    }

    protected abstract Object W(p097gc.e eVar, int i10);

    protected final Object X() {
        if (this.f29754a.isEmpty()) {
            throw new p069ec.g("No tag in stack for requested element");
        }
        ArrayList arrayList = this.f29754a;
        return arrayList.remove(AbstractC2399p.m(arrayList));
    }

    protected final void Y(Object obj) {
        this.f29754a.add(obj);
    }

    @Override // p111hc.d
    public final void c(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        if (!this.f29754a.isEmpty()) {
            X();
        }
        T(descriptor);
    }

    @Override // p111hc.d
    public void e(p097gc.e descriptor, int i10, p069ec.h serializer, Object obj) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(serializer, "serializer");
        if (G(descriptor, i10)) {
            r(serializer, obj);
        }
    }

    @Override // p111hc.d
    public void f(p097gc.e descriptor, int i10, p069ec.h serializer, Object obj) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(serializer, "serializer");
        if (G(descriptor, i10)) {
            H(serializer, obj);
        }
    }

    @Override // p111hc.f
    public final void g(double d10) {
        L(X(), d10);
    }

    @Override // p111hc.f
    public final void h(byte b10) {
        J(X(), b10);
    }

    @Override // p111hc.d
    public final void i(p097gc.e descriptor, int i10, char c10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        K(W(descriptor, i10), c10);
    }

    @Override // p111hc.d
    public final void j(p097gc.e descriptor, int i10, String value) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(value, "value");
        S(W(descriptor, i10), value);
    }

    @Override // p111hc.d
    public final void k(p097gc.e descriptor, int i10, float f10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        N(W(descriptor, i10), f10);
    }

    @Override // p111hc.d
    public final void l(p097gc.e descriptor, int i10, byte b10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        J(W(descriptor, i10), b10);
    }

    @Override // p111hc.f
    public p111hc.d m(p097gc.e eVar, int i10) {
        return hc.f.a.a(this, eVar, i10);
    }

    @Override // p111hc.f
    public p111hc.f n(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return O(X(), descriptor);
    }

    @Override // p111hc.d
    public final void o(p097gc.e descriptor, int i10, boolean z10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        I(W(descriptor, i10), z10);
    }

    @Override // p111hc.f
    public final void p(long j10) {
        Q(X(), j10);
    }

    @Override // p111hc.f
    public final void q(p097gc.e enumDescriptor, int i10) {
        kotlin.jvm.internal.q.g(enumDescriptor, "enumDescriptor");
        M(X(), enumDescriptor, i10);
    }

    @Override // p111hc.f
    public abstract void r(p069ec.h hVar, Object obj);

    @Override // p111hc.f
    public final void u(short s10) {
        R(X(), s10);
    }

    @Override // p111hc.f
    public final void v(boolean z10) {
        I(X(), z10);
    }

    @Override // p111hc.d
    public final p111hc.f w(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return O(W(descriptor, i10), descriptor.h(i10));
    }

    @Override // p111hc.f
    public final void x(float f10) {
        N(X(), f10);
    }

    @Override // p111hc.f
    public final void y(char c10) {
        K(X(), c10);
    }
}
