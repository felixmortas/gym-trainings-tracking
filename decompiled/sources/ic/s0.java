package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 extends g0 implements p069ec.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s0 f29760c = new s0();

    private s0() {
        super(p083fc.a.A(p293vb.x.f36898b));
    }

    @Override // ic.AbstractC2035a
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((p293vb.y) obj).w());
    }

    @Override // ic.AbstractC2035a
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((p293vb.y) obj).w());
    }

    @Override // ic.g0
    public /* bridge */ /* synthetic */ Object r() {
        return p293vb.y.b(w());
    }

    @Override // ic.g0
    public /* bridge */ /* synthetic */ void u(p111hc.d dVar, Object obj, int i10) {
        z(dVar, ((p293vb.y) obj).w(), i10);
    }

    protected int v(byte[] collectionSize) {
        kotlin.jvm.internal.q.g(collectionSize, "$this$collectionSize");
        return p293vb.y.n(collectionSize);
    }

    protected byte[] w() {
        return p293vb.y.c(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2054p, ic.AbstractC2035a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void h(p111hc.c decoder, int i10, r0 builder, boolean z10) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        kotlin.jvm.internal.q.g(builder, "builder");
        builder.e(p293vb.x.b(decoder.n(getDescriptor(), i10).E()));
    }

    protected r0 y(byte[] toBuilder) {
        kotlin.jvm.internal.q.g(toBuilder, "$this$toBuilder");
        return new r0(toBuilder, null);
    }

    protected void z(p111hc.d encoder, byte[] content, int i10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.w(getDescriptor(), i11).h(p293vb.y.l(content, i11));
        }
    }
}
