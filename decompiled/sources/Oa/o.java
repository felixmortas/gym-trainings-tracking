package Oa;

import Ma.AbstractC0816d;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class o implements Ma.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final o f5552a = new o();

    private o() {
    }

    @Override // Ma.y
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(ByteBuffer byteBuffer, Ma.k kVar) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        kVar.b(bArr);
        return Ua.a.f8519g.e() + AbstractC0816d.c(bArr);
    }

    @Override // Ma.y
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(Ma.w wVar, ByteBuffer byteBuffer, Ma.k kVar) {
        wVar.R0(Ua.a.f8519g, (byte[]) kVar.e(byte[].class));
    }
}
