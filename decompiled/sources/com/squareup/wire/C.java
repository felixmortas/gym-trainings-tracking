package com.squareup.wire;

import Cc.C0717h;
import Cc.InterfaceC0715f;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f26536b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0715f f26537a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(int i10) {
            return (-(i10 & 1)) ^ (i10 >>> 1);
        }

        public final long b(long j10) {
            return (-(j10 & 1)) ^ (j10 >>> 1);
        }

        public final int c(int i10) {
            return (i10 >> 31) ^ (i10 << 1);
        }

        public final long d(long j10) {
            return (j10 >> 63) ^ (j10 << 1);
        }

        public final int e(int i10) {
            if (i10 >= 0) {
                return h(i10);
            }
            return 10;
        }

        public final int f(int i10, EnumC1949e fieldEncoding) {
            kotlin.jvm.internal.q.g(fieldEncoding, "fieldEncoding");
            return (i10 << 3) | fieldEncoding.b();
        }

        public final int g(int i10) {
            return h(f(i10, EnumC1949e.VARINT));
        }

        public final int h(int i10) {
            if ((i10 & (-128)) == 0) {
                return 1;
            }
            if ((i10 & (-16384)) == 0) {
                return 2;
            }
            if (((-2097152) & i10) == 0) {
                return 3;
            }
            return (i10 & (-268435456)) == 0 ? 4 : 5;
        }

        public final int i(long j10) {
            if (((-128) & j10) == 0) {
                return 1;
            }
            if (((-16384) & j10) == 0) {
                return 2;
            }
            if (((-2097152) & j10) == 0) {
                return 3;
            }
            if (((-268435456) & j10) == 0) {
                return 4;
            }
            if (((-34359738368L) & j10) == 0) {
                return 5;
            }
            if (((-4398046511104L) & j10) == 0) {
                return 6;
            }
            if (((-562949953421312L) & j10) == 0) {
                return 7;
            }
            if (((-72057594037927936L) & j10) == 0) {
                return 8;
            }
            return (j10 & Long.MIN_VALUE) == 0 ? 9 : 10;
        }

        private a() {
        }
    }

    public C(InterfaceC0715f sink) {
        kotlin.jvm.internal.q.g(sink, "sink");
        this.f26537a = sink;
    }

    public final void a(C0717h value) {
        kotlin.jvm.internal.q.g(value, "value");
        this.f26537a.H(value);
    }

    public final void b(int i10) {
        this.f26537a.E0(i10);
    }

    public final void c(long j10) {
        this.f26537a.B(j10);
    }

    public final void d(int i10) {
        if (i10 >= 0) {
            g(i10);
        } else {
            h(i10);
        }
    }

    public final void e(String value) {
        kotlin.jvm.internal.q.g(value, "value");
        this.f26537a.N(value);
    }

    public final void f(int i10, EnumC1949e fieldEncoding) {
        kotlin.jvm.internal.q.g(fieldEncoding, "fieldEncoding");
        g(f26536b.f(i10, fieldEncoding));
    }

    public final void g(int i10) {
        while ((i10 & (-128)) != 0) {
            this.f26537a.G0((i10 & 127) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            i10 >>>= 7;
        }
        this.f26537a.G0(i10);
    }

    public final void h(long j10) {
        while (((-128) & j10) != 0) {
            this.f26537a.G0((((int) j10) & 127) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            j10 >>>= 7;
        }
        this.f26537a.G0((int) j10);
    }
}
