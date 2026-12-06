package Cc;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: Cc.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0716g extends X, ReadableByteChannel {
    byte[] D0();

    boolean F0();

    String G(long j10);

    long I0();

    String Q0(Charset charset);

    boolean T(long j10);

    long U(C0717h c0717h);

    C0717h U0();

    long W(V v10);

    String Z();

    int a1();

    byte[] c0(long j10);

    String c1();

    long d1(C0717h c0717h);

    C0714e g();

    short g0();

    long h0();

    void l0(long j10);

    long l1();

    InputStream m1();

    int o0(K k10);

    InterfaceC0716g peek();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    String s0(long j10);

    void skip(long j10);

    C0714e t();

    void t0(C0714e c0714e, long j10);

    C0717h v0(long j10);
}
