package com.squareup.wire;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0715f;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.EOFException;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f26540h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f26541i = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0714e f26542a = new C0714e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0714e f26543b = new C0714e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0714e.a f26544c = new C0714e.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f26545d = f26541i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f26546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lazy f26547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Lazy f26548g;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public G() {
        p293vb.n nVar = p293vb.n.NONE;
        this.f26547f = p293vb.k.b(nVar, new Function0() { // from class: com.squareup.wire.E
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return G.d();
            }
        });
        this.f26548g = p293vb.k.b(nVar, new Function0() { // from class: com.squareup.wire.F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return G.e(this.f26539a);
            }
        });
    }

    private final void c() throws EOFException {
        byte[] bArr = this.f26545d;
        byte[] bArr2 = f26541i;
        if (bArr == bArr2) {
            return;
        }
        this.f26544c.close();
        this.f26543b.skip(this.f26546e);
        this.f26543b.z0(this.f26542a);
        C0714e c0714e = this.f26542a;
        this.f26542a = this.f26543b;
        this.f26543b = c0714e;
        this.f26545d = bArr2;
        this.f26546e = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0714e d() {
        return new C0714e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C e(G g10) {
        return new C(g10.g());
    }

    private final C0714e g() {
        return (C0714e) this.f26547f.getValue();
    }

    private final void h(int i10) throws EOFException {
        if (this.f26546e >= i10) {
            return;
        }
        c();
        this.f26543b.B0(this.f26544c);
        this.f26544c.a(i10);
        C0714e.a aVar = this.f26544c;
        if (aVar.f1446d == 0) {
            int i11 = aVar.f1449g;
            byte[] bArr = aVar.f1447e;
            kotlin.jvm.internal.q.d(bArr);
            if (i11 == bArr.length) {
                byte[] bArr2 = this.f26544c.f1447e;
                kotlin.jvm.internal.q.d(bArr2);
                this.f26545d = bArr2;
                this.f26546e = this.f26544c.f1449g;
                return;
            }
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int f() {
        return ((int) this.f26542a.W0()) + (this.f26545d.length - this.f26546e);
    }

    public final void i(C0717h value) {
        kotlin.jvm.internal.q.g(value, "value");
        int iH = value.H();
        while (iH != 0) {
            h(1);
            int iMin = Math.min(this.f26546e, iH);
            int i10 = this.f26546e - iMin;
            this.f26546e = i10;
            iH -= iMin;
            value.c(iH, this.f26545d, i10, iMin);
        }
    }

    public final void j(int i10) throws EOFException {
        h(4);
        int i11 = this.f26546e;
        int i12 = i11 - 4;
        this.f26546e = i12;
        byte[] bArr = this.f26545d;
        bArr[i12] = (byte) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY);
        bArr[i11 - 3] = (byte) ((i10 >>> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
        bArr[i11 - 2] = (byte) ((i10 >>> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
        bArr[i11 - 1] = (byte) ((i10 >>> 24) & SetSpanOperation.SPAN_MAX_PRIORITY);
    }

    public final void k(long j10) throws EOFException {
        h(8);
        int i10 = this.f26546e;
        int i11 = i10 - 8;
        this.f26546e = i11;
        byte[] bArr = this.f26545d;
        bArr[i11] = (byte) (j10 & 255);
        bArr[i10 - 7] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 - 6] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 - 5] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 - 4] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 - 3] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 - 2] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 - 1] = (byte) ((j10 >>> 56) & 255);
    }

    public final void l(int i10) throws EOFException {
        if (i10 >= 0) {
            p(i10);
        } else {
            q(i10);
        }
    }

    public final void m(String value) throws EOFException {
        kotlin.jvm.internal.q.g(value, "value");
        int length = value.length() - 1;
        while (length >= 0) {
            int i10 = length - 1;
            char cCharAt = value.charAt(length);
            if (cCharAt < 128) {
                h(1);
                int i11 = this.f26546e;
                byte[] bArr = this.f26545d;
                int i12 = i11 - 1;
                bArr[i12] = (byte) cCharAt;
                int iMax = Math.max(-1, i10 - i12);
                int i13 = i12;
                length = i10;
                while (length > iMax) {
                    char cCharAt2 = value.charAt(length);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    length--;
                    i13--;
                    bArr[i13] = (byte) cCharAt2;
                }
                this.f26546e = i13;
            } else {
                if (cCharAt < 2048) {
                    h(2);
                    byte[] bArr2 = this.f26545d;
                    int i14 = this.f26546e;
                    int i15 = i14 - 1;
                    this.f26546e = i15;
                    bArr2[i15] = (byte) (128 | (cCharAt & '?'));
                    int i16 = i14 - 2;
                    this.f26546e = i16;
                    bArr2[i16] = (byte) ((cCharAt >> 6) | 192);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    h(3);
                    byte[] bArr3 = this.f26545d;
                    int i17 = this.f26546e;
                    int i18 = i17 - 1;
                    this.f26546e = i18;
                    bArr3[i18] = (byte) ((cCharAt & '?') | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                    int i19 = i17 - 2;
                    this.f26546e = i19;
                    bArr3[i19] = (byte) (128 | (63 & (cCharAt >> 6)));
                    int i20 = i17 - 3;
                    this.f26546e = i20;
                    bArr3[i20] = (byte) ((cCharAt >> '\f') | 224);
                } else {
                    char cCharAt3 = i10 >= 0 ? value.charAt(i10) : (char) 65535;
                    if (cCharAt3 > 56319 || 56320 > cCharAt || cCharAt >= 57344) {
                        h(1);
                        byte[] bArr4 = this.f26545d;
                        int i21 = this.f26546e - 1;
                        this.f26546e = i21;
                        bArr4[i21] = 63;
                    } else {
                        length -= 2;
                        int i22 = (((cCharAt3 & 1023) << 10) | (cCharAt & 1023)) + 65536;
                        h(4);
                        byte[] bArr5 = this.f26545d;
                        int i23 = this.f26546e;
                        int i24 = i23 - 1;
                        this.f26546e = i24;
                        bArr5[i24] = (byte) ((i22 & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                        int i25 = i23 - 2;
                        this.f26546e = i25;
                        bArr5[i25] = (byte) (((i22 >> 6) & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                        int i26 = i23 - 3;
                        this.f26546e = i26;
                        bArr5[i26] = (byte) (128 | (63 & (i22 >> 12)));
                        int i27 = i23 - 4;
                        this.f26546e = i27;
                        bArr5[i27] = (byte) ((i22 >> 18) | 240);
                    }
                }
                length = i10;
            }
        }
    }

    public final void n(int i10, EnumC1949e fieldEncoding) {
        kotlin.jvm.internal.q.g(fieldEncoding, "fieldEncoding");
        p(C.f26536b.f(i10, fieldEncoding));
    }

    public final void o(InterfaceC0715f sink) {
        kotlin.jvm.internal.q.g(sink, "sink");
        c();
        sink.z0(this.f26542a);
    }

    public final void p(int i10) {
        int iH = C.f26536b.h(i10);
        h(iH);
        int i11 = this.f26546e - iH;
        this.f26546e = i11;
        while ((i10 & (-128)) != 0) {
            this.f26545d[i11] = (byte) ((i10 & 127) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            i10 >>>= 7;
            i11++;
        }
        this.f26545d[i11] = (byte) i10;
    }

    public final void q(long j10) throws EOFException {
        int i10 = C.f26536b.i(j10);
        h(i10);
        int i11 = this.f26546e - i10;
        this.f26546e = i11;
        while (((-128) & j10) != 0) {
            this.f26545d[i11] = (byte) ((127 & j10) | 128);
            j10 >>>= 7;
            i11++;
        }
        this.f26545d[i11] = (byte) j10;
    }
}
