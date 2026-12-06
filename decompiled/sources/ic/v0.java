package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 extends g0 implements p069ec.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v0 f29775c = new v0();

    private v0() {
        super(p083fc.a.B(p293vb.z.f36903b));
    }

    @Override // ic.AbstractC2035a
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((p293vb.A) obj).w());
    }

    @Override // ic.AbstractC2035a
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((p293vb.A) obj).w());
    }

    @Override // ic.g0
    public /* bridge */ /* synthetic */ Object r() {
        return p293vb.A.b(w());
    }

    @Override // ic.g0
    public /* bridge */ /* synthetic */ void u(p111hc.d dVar, Object obj, int i10) {
        z(dVar, ((p293vb.A) obj).w(), i10);
    }

    protected int v(int[] collectionSize) {
        kotlin.jvm.internal.q.g(collectionSize, "$this$collectionSize");
        return p293vb.A.n(collectionSize);
    }

    protected int[] w() {
        return p293vb.A.c(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2054p, ic.AbstractC2035a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void h(p111hc.c decoder, int i10, u0 builder, boolean z10) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        kotlin.jvm.internal.q.g(builder, "builder");
        builder.e(p293vb.z.b(decoder.n(getDescriptor(), i10).h()));
    }

    protected u0 y(int[] toBuilder) {
        kotlin.jvm.internal.q.g(toBuilder, "$this$toBuilder");
        return new u0(toBuilder, null);
    }

    protected void z(p111hc.d encoder, int[] content, int i10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.w(getDescriptor(), i11).D(p293vb.A.l(content, i11));
        }
    }
}
