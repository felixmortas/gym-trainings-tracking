package com.squareup.wire;

import java.io.EOFException;
import kotlin.jvm.internal.C2188j;
import kotlin.jvm.internal.K;

/* JADX INFO: renamed from: com.squareup.wire.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1947c extends m {
    public C1947c() {
        super(EnumC1949e.FIXED64, K.b(Double.TYPE), null, H.PROTO_2, Double.valueOf(0.0d), null, 32, null);
    }

    @Override // com.squareup.wire.m
    public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
        t(c10, ((Number) obj).doubleValue());
    }

    @Override // com.squareup.wire.m
    public /* bridge */ /* synthetic */ void g(G g10, Object obj) throws EOFException {
        u(g10, ((Number) obj).doubleValue());
    }

    @Override // com.squareup.wire.m
    public /* bridge */ /* synthetic */ int l(Object obj) {
        return v(((Number) obj).doubleValue());
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Double b(z reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        C2188j c2188j = C2188j.f31013a;
        return Double.valueOf(Double.longBitsToDouble(reader.a()));
    }

    @Override // com.squareup.wire.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Double c(y reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        C2188j c2188j = C2188j.f31013a;
        return Double.valueOf(Double.longBitsToDouble(reader.f()));
    }

    public void t(C writer, double d10) {
        kotlin.jvm.internal.q.g(writer, "writer");
        writer.c(Double.doubleToLongBits(d10));
    }

    public void u(G writer, double d10) throws EOFException {
        kotlin.jvm.internal.q.g(writer, "writer");
        writer.k(Double.doubleToLongBits(d10));
    }

    public int v(double d10) {
        return 8;
    }
}
