package ic;

import kotlin.jvm.internal.C2184f;

/* JADX INFO: renamed from: ic.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2052n extends g0 implements p069ec.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2052n f29738c = new C2052n();

    private C2052n() {
        super(p083fc.a.t(C2184f.f31004a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public int e(char[] cArr) {
        kotlin.jvm.internal.q.g(cArr, "<this>");
        return cArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.g0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public char[] r() {
        return new char[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2054p, ic.AbstractC2035a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void h(p111hc.c decoder, int i10, C2051m builder, boolean z10) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        kotlin.jvm.internal.q.g(builder, "builder");
        builder.e(decoder.l(getDescriptor(), i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.AbstractC2035a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public C2051m k(char[] cArr) {
        kotlin.jvm.internal.q.g(cArr, "<this>");
        return new C2051m(cArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.g0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void u(p111hc.d encoder, char[] content, int i10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.i(getDescriptor(), i11, content[i11]);
        }
    }
}
