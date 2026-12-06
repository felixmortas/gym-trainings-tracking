package ic;

import kotlin.jvm.internal.C2182d;

/* JADX INFO: renamed from: ic.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2048j extends g0 implements p069ec.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2048j f29727c = new C2048j();

    private C2048j() {
        super(p083fc.a.s(C2182d.f31002a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public int e(byte[] bArr) {
        kotlin.jvm.internal.q.g(bArr, "<this>");
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.g0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public byte[] r() {
        return new byte[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2054p, ic.AbstractC2035a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void h(p111hc.c decoder, int i10, C2047i builder, boolean z10) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        kotlin.jvm.internal.q.g(builder, "builder");
        builder.e(decoder.D(getDescriptor(), i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public C2047i k(byte[] bArr) {
        kotlin.jvm.internal.q.g(bArr, "<this>");
        return new C2047i(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.g0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void u(p111hc.d encoder, byte[] content, int i10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.l(getDescriptor(), i11, content[i11]);
        }
    }
}
