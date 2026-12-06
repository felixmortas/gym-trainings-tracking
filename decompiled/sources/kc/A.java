package kc;

import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
public final class A extends p111hc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC2154a f30870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lc.e f30871b;

    public A(AbstractC2154a lexer, jc.b json) {
        kotlin.jvm.internal.q.g(lexer, "lexer");
        kotlin.jvm.internal.q.g(json, "json");
        this.f30870a = lexer;
        this.f30871b = json.a();
    }

    @Override // p111hc.a, p111hc.e
    public byte E() {
        AbstractC2154a abstractC2154a = this.f30870a;
        String strQ = abstractC2154a.q();
        try {
            return Rb.D.a(strQ);
        } catch (IllegalArgumentException unused) {
            AbstractC2154a.x(abstractC2154a, "Failed to parse type 'UByte' for input '" + strQ + '\'', 0, null, 6, null);
            throw new C2330h();
        }
    }

    @Override // p111hc.c
    public lc.e a() {
        return this.f30871b;
    }

    @Override // p111hc.a, p111hc.e
    public int h() {
        AbstractC2154a abstractC2154a = this.f30870a;
        String strQ = abstractC2154a.q();
        try {
            return Rb.D.d(strQ);
        } catch (IllegalArgumentException unused) {
            AbstractC2154a.x(abstractC2154a, "Failed to parse type 'UInt' for input '" + strQ + '\'', 0, null, 6, null);
            throw new C2330h();
        }
    }

    @Override // p111hc.a, p111hc.e
    public long m() {
        AbstractC2154a abstractC2154a = this.f30870a;
        String strQ = abstractC2154a.q();
        try {
            return Rb.D.g(strQ);
        } catch (IllegalArgumentException unused) {
            AbstractC2154a.x(abstractC2154a, "Failed to parse type 'ULong' for input '" + strQ + '\'', 0, null, 6, null);
            throw new C2330h();
        }
    }

    @Override // p111hc.c
    public int q(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // p111hc.a, p111hc.e
    public short s() {
        AbstractC2154a abstractC2154a = this.f30870a;
        String strQ = abstractC2154a.q();
        try {
            return Rb.D.j(strQ);
        } catch (IllegalArgumentException unused) {
            AbstractC2154a.x(abstractC2154a, "Failed to parse type 'UShort' for input '" + strQ + '\'', 0, null, 6, null);
            throw new C2330h();
        }
    }
}
