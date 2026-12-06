package p016b1;

import java.nio.ByteBuffer;
import p152l0.A;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements a {
    @Override // p016b1.a
    public final A a(b bVar) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC2240a.e(bVar.f36089d);
        AbstractC2240a.a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(bVar, byteBuffer);
    }

    protected abstract A b(b bVar, ByteBuffer byteBuffer);
}
