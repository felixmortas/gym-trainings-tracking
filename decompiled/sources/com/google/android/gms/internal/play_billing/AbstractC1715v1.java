package com.google.android.gms.internal.play_billing;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1715v1 extends AbstractC1636f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f21814b = Logger.getLogger(AbstractC1715v1.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f21815c = C2.C();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f21816d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    C1719w1 f21817a;

    /* synthetic */ AbstractC1715v1(AbstractC1710u1 abstractC1710u1) {
    }

    static int a(InterfaceC1637f2 interfaceC1637f2, InterfaceC1687p2 interfaceC1687p2) {
        int iG = ((AbstractC1611a1) interfaceC1637f2).g(interfaceC1687p2);
        return c(iG) + iG;
    }

    public static int b(String str) {
        int length;
        try {
            length = F2.c(str);
        } catch (E2 unused) {
            length = str.getBytes(P1.f21489a).length;
        }
        return c(length) + length;
    }

    public static int c(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int d(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    static int z(int i10, InterfaceC1637f2 interfaceC1637f2, InterfaceC1687p2 interfaceC1687p2) {
        int iC = c(i10 << 3);
        return iC + iC + ((AbstractC1611a1) interfaceC1637f2).g(interfaceC1687p2);
    }

    public final void e() {
        if (h() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void f(String str, E2 e10) throws C1705t1 {
        f21814b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e10);
        byte[] bytes = str.getBytes(P1.f21489a);
        try {
            int length = bytes.length;
            w(length);
            r(bytes, 0, length);
        } catch (IndexOutOfBoundsException e11) {
            throw new C1705t1(e11);
        }
    }

    public abstract int h();

    public abstract void i(byte b10);

    public abstract void j(int i10, boolean z10);

    public abstract void k(int i10, AbstractC1681o1 abstractC1681o1);

    public abstract void l(int i10, int i11);

    public abstract void m(int i10);

    public abstract void n(int i10, long j10);

    public abstract void o(long j10);

    public abstract void p(int i10, int i11);

    public abstract void q(int i10);

    public abstract void r(byte[] bArr, int i10, int i11);

    abstract void s(int i10, InterfaceC1637f2 interfaceC1637f2, InterfaceC1687p2 interfaceC1687p2);

    public abstract void t(int i10, String str);

    public abstract void u(int i10, int i11);

    public abstract void v(int i10, int i11);

    public abstract void w(int i10);

    public abstract void x(int i10, long j10);

    public abstract void y(long j10);
}
