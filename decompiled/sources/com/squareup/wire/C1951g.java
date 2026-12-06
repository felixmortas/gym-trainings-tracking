package com.squareup.wire;

import java.io.EOFException;
import kotlin.jvm.internal.C2189k;
import kotlin.jvm.internal.K;

/* JADX INFO: renamed from: com.squareup.wire.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1951g extends m {
    public C1951g() {
        super(EnumC1949e.FIXED32, K.b(Float.TYPE), null, H.PROTO_2, Float.valueOf(0.0f), null, 32, null);
    }

    @Override // com.squareup.wire.m
    public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
        t(c10, ((Number) obj).floatValue());
    }

    @Override // com.squareup.wire.m
    public /* bridge */ /* synthetic */ void g(G g10, Object obj) throws EOFException {
        u(g10, ((Number) obj).floatValue());
    }

    @Override // com.squareup.wire.m
    public /* bridge */ /* synthetic */ int l(Object obj) {
        return v(((Number) obj).floatValue());
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float b(z reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        C2189k c2189k = C2189k.f31014a;
        return Float.valueOf(Float.intBitsToFloat(reader.d()));
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Float c(y reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        C2189k c2189k = C2189k.f31014a;
        return Float.valueOf(Float.intBitsToFloat(reader.e()));
    }

    public void t(C writer, float f10) {
        kotlin.jvm.internal.q.g(writer, "writer");
        writer.b(Float.floatToIntBits(f10));
    }

    public void u(G writer, float f10) throws EOFException {
        kotlin.jvm.internal.q.g(writer, "writer");
        writer.j(Float.floatToIntBits(f10));
    }

    public int v(float f10) {
        return 4;
    }
}
