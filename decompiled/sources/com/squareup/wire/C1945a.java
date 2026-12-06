package com.squareup.wire;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0715f;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.squareup.wire.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1945a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f26555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f26559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f26561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private EnumC1949e f26562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f26563i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private A f26564j;

    public C1945a(byte[] source, int i10, int i11) {
        kotlin.jvm.internal.q.g(source, "source");
        this.f26555a = source;
        this.f26556b = i10;
        this.f26557c = i11;
        this.f26559e = 2;
        this.f26560f = -1;
        this.f26561g = -1;
        this.f26563i = new ArrayList();
    }

    private final void n(int i10) throws IOException {
        if (this.f26559e == i10) {
            this.f26559e = 6;
            return;
        }
        int i11 = this.f26556b;
        int i12 = this.f26557c;
        if (i11 > i12) {
            throw new IOException("Expected to end at " + this.f26557c + " but was " + this.f26556b);
        }
        if (i11 != i12) {
            this.f26559e = 7;
            return;
        }
        this.f26557c = this.f26561g;
        this.f26561g = -1;
        this.f26559e = 6;
    }

    private final int o() throws ProtocolException {
        if (this.f26559e != 2) {
            throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.f26559e);
        }
        int i10 = this.f26557c - this.f26556b;
        this.f26559e = 6;
        this.f26557c = this.f26561g;
        this.f26561g = -1;
        return i10;
    }

    private final int p() throws ProtocolException, EOFException {
        this.f26562h = EnumC1949e.LENGTH_DELIMITED;
        this.f26559e = 2;
        int iQ = q();
        if (iQ < 0) {
            throw new ProtocolException("Negative length: " + iQ);
        }
        if (this.f26561g != -1) {
            throw new IllegalStateException();
        }
        int i10 = this.f26557c;
        this.f26561g = i10;
        int i11 = this.f26556b + iQ;
        this.f26557c = i11;
        if (i11 <= i10) {
            return iQ;
        }
        throw new EOFException();
    }

    private final int q() throws ProtocolException, EOFException {
        int i10;
        byte bS = s();
        if (bS >= 0) {
            return bS;
        }
        int i11 = bS & 127;
        byte bS2 = s();
        if (bS2 >= 0) {
            i10 = bS2 << 7;
        } else {
            i11 |= (bS2 & 127) << 7;
            byte bS3 = s();
            if (bS3 >= 0) {
                i10 = bS3 << 14;
            } else {
                i11 |= (bS3 & 127) << 14;
                byte bS4 = s();
                if (bS4 < 0) {
                    int i12 = i11 | ((bS4 & 127) << 21);
                    byte bS5 = s();
                    int i13 = i12 | (bS5 << 28);
                    if (bS5 < 0) {
                        for (int i14 = 0; i14 < 5; i14++) {
                            if (s() < 0) {
                            }
                        }
                        throw new ProtocolException("Malformed VARINT");
                    }
                    return i13;
                }
                i10 = bS4 << 21;
            }
        }
        return i11 | i10;
    }

    private final byte s() throws EOFException {
        int i10 = this.f26556b;
        if (i10 == this.f26557c) {
            throw new EOFException();
        }
        byte[] bArr = this.f26555a;
        this.f26556b = i10 + 1;
        return bArr[i10];
    }

    private final C0717h t(int i10) throws EOFException {
        int i11 = this.f26556b;
        int i12 = i11 + i10;
        if (i12 > this.f26557c) {
            throw new EOFException();
        }
        C0717h c0717hF = C0717h.f1452d.f(this.f26555a, i11, i10);
        this.f26556b = i12;
        return c0717hF;
    }

    private final int u() throws EOFException {
        int i10 = this.f26556b;
        if (i10 + 4 > this.f26557c) {
            throw new EOFException();
        }
        byte[] bArr = this.f26555a;
        int i11 = i10 + 1;
        this.f26556b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f26556b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f26556b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f26556b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    private final long v() throws EOFException {
        int i10 = this.f26556b;
        if (i10 + 8 > this.f26557c) {
            throw new EOFException();
        }
        byte[] bArr = this.f26555a;
        int i11 = i10 + 1;
        this.f26556b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f26556b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f26556b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.f26556b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.f26556b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.f26556b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.f26556b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.f26556b = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    private final String w(int i10) throws EOFException {
        int i11 = this.f26556b;
        int i12 = i11 + i10;
        if (i12 > this.f26557c) {
            throw new EOFException();
        }
        String strT = Rb.m.t(this.f26555a, i11, i12, false, 4, null);
        this.f26556b = i12;
        return strT;
    }

    private final void x(int i10) throws EOFException {
        int i11 = this.f26556b + i10;
        if (i11 > this.f26557c) {
            throw new EOFException();
        }
        this.f26556b = i11;
    }

    private final void y(int i10) throws IOException {
        while (this.f26556b < this.f26557c) {
            int iQ = q();
            if (iQ == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i11 = iQ >> 3;
            int i12 = iQ & 7;
            if (i12 == 0) {
                this.f26559e = 0;
                k();
            } else if (i12 == 1) {
                this.f26559e = 1;
                a();
            } else if (i12 == 2) {
                x(q());
            } else {
                if (i12 == 3) {
                    int i13 = this.f26558d + 1;
                    this.f26558d = i13;
                    if (i13 > 100) {
                        throw new IOException("Wire recursion limit exceeded");
                    }
                    try {
                        y(i11);
                        this.f26558d--;
                    } catch (Throwable th) {
                        this.f26558d--;
                        throw th;
                    }
                    this.f26558d--;
                    throw th;
                }
                if (i12 == 4) {
                    if (i11 != i10) {
                        throw new ProtocolException("Unexpected end group");
                    }
                    return;
                } else {
                    if (i12 != 5) {
                        throw new ProtocolException("Unexpected field encoding: " + i12);
                    }
                    this.f26559e = 5;
                    d();
                }
            }
        }
        throw new EOFException();
    }

    @Override // com.squareup.wire.z
    public long a() throws IOException {
        int i10 = this.f26559e;
        if (i10 == 1 || i10 == 2) {
            long jV = v();
            n(1);
            return jV;
        }
        throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.f26559e);
    }

    @Override // com.squareup.wire.z
    public void b(int i10) {
        EnumC1949e enumC1949eR = r();
        kotlin.jvm.internal.q.d(enumC1949eR);
        m(i10, enumC1949eR, enumC1949eR.c().b(this));
    }

    @Override // com.squareup.wire.z
    public C0717h c() {
        return t(o());
    }

    @Override // com.squareup.wire.z
    public int d() throws IOException {
        int i10 = this.f26559e;
        if (i10 == 5 || i10 == 2) {
            int iU = u();
            n(5);
            return iU;
        }
        throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.f26559e);
    }

    @Override // com.squareup.wire.z
    public String e() {
        return w(o());
    }

    @Override // com.squareup.wire.z
    public int f() throws IOException {
        if (this.f26559e != 2) {
            throw new IllegalStateException("Unexpected call to beginMessage()");
        }
        int i10 = this.f26558d + 1;
        this.f26558d = i10;
        if (i10 > 100) {
            throw new IOException("Wire recursion limit exceeded");
        }
        if (i10 > this.f26563i.size()) {
            this.f26563i.add(new C0714e());
        }
        int i11 = this.f26561g;
        this.f26561g = -1;
        this.f26559e = 6;
        return i11;
    }

    @Override // com.squareup.wire.z
    public y g() {
        A a10 = this.f26564j;
        if (a10 != null) {
            return a10;
        }
        A a11 = new A(this);
        this.f26564j = a11;
        return a11;
    }

    @Override // com.squareup.wire.z
    public int h() throws IOException {
        int i10 = this.f26559e;
        if (i10 == 0 || i10 == 2) {
            int iQ = q();
            n(0);
            return iQ;
        }
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.f26559e);
    }

    @Override // com.squareup.wire.z
    public C0717h i(int i10) throws IOException {
        if (this.f26559e != 6) {
            throw new IllegalStateException("Unexpected call to endMessage()");
        }
        int i11 = this.f26558d - 1;
        this.f26558d = i11;
        if (i11 < 0 || this.f26561g != -1) {
            throw new IllegalStateException("No corresponding call to beginMessage()");
        }
        if (this.f26556b == this.f26557c || i11 == 0) {
            this.f26557c = i10;
            C0714e c0714e = (C0714e) this.f26563i.get(i11);
            return c0714e.W0() > 0 ? c0714e.U0() : C0717h.f1453e;
        }
        throw new IOException("Expected to end at " + this.f26557c + " but was " + this.f26556b);
    }

    @Override // com.squareup.wire.z
    public int j() throws IOException {
        int i10 = this.f26559e;
        if (i10 == 7) {
            this.f26559e = 2;
            return this.f26560f;
        }
        if (i10 != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.f26556b < this.f26557c) {
            int iQ = q();
            if (iQ == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i11 = iQ >> 3;
            this.f26560f = i11;
            int i12 = iQ & 7;
            if (i12 == 0) {
                this.f26562h = EnumC1949e.VARINT;
                this.f26559e = 0;
                return i11;
            }
            if (i12 == 1) {
                this.f26562h = EnumC1949e.FIXED64;
                this.f26559e = 1;
                return i11;
            }
            if (i12 == 2) {
                p();
                return this.f26560f;
            }
            if (i12 != 3) {
                if (i12 == 4) {
                    throw new ProtocolException("Unexpected end group");
                }
                if (i12 == 5) {
                    this.f26562h = EnumC1949e.FIXED32;
                    this.f26559e = 5;
                    return i11;
                }
                throw new ProtocolException("Unexpected field encoding: " + i12);
            }
            y(i11);
        }
        return -1;
    }

    @Override // com.squareup.wire.z
    public long k() throws IOException {
        int i10 = this.f26559e;
        if (i10 != 0 && i10 != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.f26559e);
        }
        long j10 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            byte bS = s();
            j10 |= ((long) (bS & 127)) << i11;
            if ((bS & 128) == 0) {
                n(0);
                return j10;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    @Override // com.squareup.wire.z
    public void l() throws IOException {
        int i10 = this.f26559e;
        if (i10 == 0) {
            k();
            return;
        }
        if (i10 == 1) {
            a();
        } else if (i10 == 2) {
            x(o());
        } else {
            if (i10 != 5) {
                throw new IllegalStateException("Unexpected call to skip()");
            }
            d();
        }
    }

    public void m(int i10, EnumC1949e fieldEncoding, Object obj) {
        kotlin.jvm.internal.q.g(fieldEncoding, "fieldEncoding");
        C c10 = new C((InterfaceC0715f) this.f26563i.get(this.f26558d - 1));
        m mVarC = fieldEncoding.c();
        kotlin.jvm.internal.q.e(mVarC, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
        mVarC.j(c10, i10, obj);
    }

    public EnumC1949e r() {
        return this.f26562h;
    }
}
