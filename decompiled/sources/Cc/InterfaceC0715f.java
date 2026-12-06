package Cc;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: Cc.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0715f extends V, WritableByteChannel {
    InterfaceC0715f B(long j10);

    InterfaceC0715f E0(int i10);

    InterfaceC0715f F();

    InterfaceC0715f G0(int i10);

    InterfaceC0715f H(C0717h c0717h);

    InterfaceC0715f N(String str);

    InterfaceC0715f S(String str, int i10, int i11);

    InterfaceC0715f T0(long j10);

    InterfaceC0715f e0(byte[] bArr);

    InterfaceC0715f f();

    @Override // Cc.V, java.io.Flushable
    void flush();

    C0714e g();

    OutputStream k1();

    InterfaceC0715f m0(long j10);

    InterfaceC0715f n(byte[] bArr, int i10, int i11);

    InterfaceC0715f x0(int i10);

    InterfaceC0715f z(int i10);

    long z0(X x10);
}
