package p111hc;

import ic.U;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import p069ec.g;
import p069ec.h;
import p097gc.e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements f, d {
    @Override // p111hc.d
    public final void A(e descriptor, int i10, long j10) {
        q.g(descriptor, "descriptor");
        if (G(descriptor, i10)) {
            p(j10);
        }
    }

    @Override // p111hc.d
    public final void B(e descriptor, int i10, short s10) {
        q.g(descriptor, "descriptor");
        if (G(descriptor, i10)) {
            u(s10);
        }
    }

    @Override // p111hc.d
    public final void C(e descriptor, int i10, int i11) {
        q.g(descriptor, "descriptor");
        if (G(descriptor, i10)) {
            D(i11);
        }
    }

    @Override // p111hc.f
    public void D(int i10) {
        I(Integer.valueOf(i10));
    }

    @Override // p111hc.d
    public final void E(e descriptor, int i10, double d10) {
        q.g(descriptor, "descriptor");
        if (G(descriptor, i10)) {
            g(d10);
        }
    }

    @Override // p111hc.f
    public void F(String value) {
        q.g(value, "value");
        I(value);
    }

    public boolean G(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return true;
    }

    public void H(h hVar, Object obj) {
        f.a.c(this, hVar, obj);
    }

    public void I(Object value) {
        q.g(value, "value");
        throw new g("Non-serializable " + K.b(value.getClass()) + " is not supported by " + K.b(getClass()) + " encoder");
    }

    @Override // p111hc.f
    public d b(e descriptor) {
        q.g(descriptor, "descriptor");
        return this;
    }

    @Override // p111hc.d
    public void c(e descriptor) {
        q.g(descriptor, "descriptor");
    }

    @Override // p111hc.d
    public void e(e descriptor, int i10, h serializer, Object obj) {
        q.g(descriptor, "descriptor");
        q.g(serializer, "serializer");
        if (G(descriptor, i10)) {
            r(serializer, obj);
        }
    }

    @Override // p111hc.d
    public void f(e descriptor, int i10, h serializer, Object obj) {
        q.g(descriptor, "descriptor");
        q.g(serializer, "serializer");
        if (G(descriptor, i10)) {
            H(serializer, obj);
        }
    }

    @Override // p111hc.f
    public void g(double d10) {
        I(Double.valueOf(d10));
    }

    @Override // p111hc.f
    public void h(byte b10) {
        I(Byte.valueOf(b10));
    }

    @Override // p111hc.d
    public final void i(e descriptor, int i10, char c10) {
        q.g(descriptor, "descriptor");
        if (G(descriptor, i10)) {
            y(c10);
        }
    }

    @Override // p111hc.d
    public final void j(e descriptor, int i10, String value) {
        q.g(descriptor, "descriptor");
        q.g(value, "value");
        if (G(descriptor, i10)) {
            F(value);
        }
    }

    @Override // p111hc.d
    public final void k(e descriptor, int i10, float f10) {
        q.g(descriptor, "descriptor");
        if (G(descriptor, i10)) {
            x(f10);
        }
    }

    @Override // p111hc.d
    public final void l(e descriptor, int i10, byte b10) {
        q.g(descriptor, "descriptor");
        if (G(descriptor, i10)) {
            h(b10);
        }
    }

    @Override // p111hc.f
    public d m(e eVar, int i10) {
        return f.a.a(this, eVar, i10);
    }

    @Override // p111hc.f
    public f n(e descriptor) {
        q.g(descriptor, "descriptor");
        return this;
    }

    @Override // p111hc.d
    public final void o(e descriptor, int i10, boolean z10) {
        q.g(descriptor, "descriptor");
        if (G(descriptor, i10)) {
            v(z10);
        }
    }

    @Override // p111hc.f
    public void p(long j10) {
        I(Long.valueOf(j10));
    }

    @Override // p111hc.f
    public void q(e enumDescriptor, int i10) {
        q.g(enumDescriptor, "enumDescriptor");
        I(Integer.valueOf(i10));
    }

    @Override // p111hc.f
    public void r(h hVar, Object obj) {
        f.a.d(this, hVar, obj);
    }

    @Override // p111hc.d
    public boolean s(e eVar, int i10) {
        return d.a.a(this, eVar, i10);
    }

    @Override // p111hc.f
    public void t() {
        throw new g("'null' is not supported by default");
    }

    @Override // p111hc.f
    public void u(short s10) {
        I(Short.valueOf(s10));
    }

    @Override // p111hc.f
    public void v(boolean z10) {
        I(Boolean.valueOf(z10));
    }

    @Override // p111hc.d
    public final f w(e descriptor, int i10) {
        q.g(descriptor, "descriptor");
        return G(descriptor, i10) ? n(descriptor.h(i10)) : U.f29681a;
    }

    @Override // p111hc.f
    public void x(float f10) {
        I(Float.valueOf(f10));
    }

    @Override // p111hc.f
    public void y(char c10) {
        I(Character.valueOf(c10));
    }

    @Override // p111hc.f
    public void z() {
        f.a.b(this);
    }
}
