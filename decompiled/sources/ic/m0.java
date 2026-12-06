package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 extends g0 implements p069ec.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m0 f29737c = new m0();

    private m0() {
        super(p083fc.a.y(kotlin.jvm.internal.M.f30997a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public int e(short[] sArr) {
        kotlin.jvm.internal.q.g(sArr, "<this>");
        return sArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.g0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public short[] r() {
        return new short[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2054p, ic.AbstractC2035a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void h(p111hc.c decoder, int i10, l0 builder, boolean z10) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        kotlin.jvm.internal.q.g(builder, "builder");
        builder.e(decoder.z(getDescriptor(), i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public l0 k(short[] sArr) {
        kotlin.jvm.internal.q.g(sArr, "<this>");
        return new l0(sArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.g0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void u(p111hc.d encoder, short[] content, int i10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.B(getDescriptor(), i11, content[i11]);
        }
    }
}
