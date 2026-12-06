package p044d1;

import java.nio.ByteBuffer;
import java.util.Arrays;
import p016b1.c;
import p152l0.A;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    @Override // p016b1.c
    protected A b(p016b1.b bVar, ByteBuffer byteBuffer) {
        return new A(c(new B(byteBuffer.array(), byteBuffer.limit())));
    }

    public a c(B b10) {
        return new a((String) AbstractC2240a.e(b10.B()), (String) AbstractC2240a.e(b10.B()), b10.A(), b10.A(), Arrays.copyOfRange(b10.e(), b10.f(), b10.g()));
    }
}
