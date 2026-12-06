package com.bumptech.glide.integration.webp;

import H2.F;
import S2.k;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f19010a = f();

    private static final class a implements InterfaceC0343c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f19011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f19013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f19014d;

        a(byte[] bArr, int i10, int i11) {
            this.f19011a = bArr;
            this.f19012b = i10;
            this.f19013c = i11;
            this.f19014d = i10;
        }

        @Override // com.bumptech.glide.integration.webp.c.InterfaceC0343c
        public int a() {
            return ((b() << 8) & 65280) | (b() & SetSpanOperation.SPAN_MAX_PRIORITY);
        }

        @Override // com.bumptech.glide.integration.webp.c.InterfaceC0343c
        public int b() {
            int i10 = this.f19014d;
            if (i10 >= this.f19012b + this.f19013c) {
                return -1;
            }
            byte[] bArr = this.f19011a;
            this.f19014d = i10 + 1;
            return bArr[i10];
        }

        @Override // com.bumptech.glide.integration.webp.c.InterfaceC0343c
        public long skip(long j10) {
            int iMin = (int) Math.min((this.f19012b + this.f19013c) - this.f19014d, j10);
            this.f19014d += iMin;
            return iMin;
        }
    }

    private static final class b implements InterfaceC0343c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f19015a;

        b(ByteBuffer byteBuffer) {
            this.f19015a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.integration.webp.c.InterfaceC0343c
        public int a() {
            return ((b() << 8) & 65280) | (b() & SetSpanOperation.SPAN_MAX_PRIORITY);
        }

        @Override // com.bumptech.glide.integration.webp.c.InterfaceC0343c
        public int b() {
            if (this.f19015a.remaining() < 1) {
                return -1;
            }
            return this.f19015a.get();
        }

        @Override // com.bumptech.glide.integration.webp.c.InterfaceC0343c
        public long skip(long j10) {
            int iMin = (int) Math.min(this.f19015a.remaining(), j10);
            ByteBuffer byteBuffer = this.f19015a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.webp.c$c, reason: collision with other inner class name */
    private interface InterfaceC0343c {
        int a();

        int b();

        long skip(long j10);
    }

    private static final class d implements InterfaceC0343c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f19016a;

        d(InputStream inputStream) {
            this.f19016a = inputStream;
        }

        @Override // com.bumptech.glide.integration.webp.c.InterfaceC0343c
        public int a() {
            return ((this.f19016a.read() << 8) & 65280) | (this.f19016a.read() & SetSpanOperation.SPAN_MAX_PRIORITY);
        }

        @Override // com.bumptech.glide.integration.webp.c.InterfaceC0343c
        public int b() {
            return this.f19016a.read();
        }

        @Override // com.bumptech.glide.integration.webp.c.InterfaceC0343c
        public long skip(long j10) throws IOException {
            if (j10 < 0) {
                return 0L;
            }
            long j11 = j10;
            while (j11 > 0) {
                long jSkip = this.f19016a.skip(j11);
                if (jSkip <= 0) {
                    if (this.f19016a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j11 -= jSkip;
            }
            return j10 - j11;
        }
    }

    public enum e {
        WEBP_SIMPLE(false, false),
        WEBP_LOSSLESS(false, false),
        WEBP_LOSSLESS_WITH_ALPHA(true, false),
        WEBP_EXTENDED(false, false),
        WEBP_EXTENDED_WITH_ALPHA(true, false),
        WEBP_EXTENDED_ANIMATED(false, true),
        NONE_WEBP(false, false);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f19025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f19026b;

        e(boolean z10, boolean z11) {
            this.f19025a = z10;
            this.f19026b = z11;
        }
    }

    private static e a(InterfaceC0343c interfaceC0343c) {
        if ((((interfaceC0343c.a() << 16) & (-65536)) | (interfaceC0343c.a() & 65535)) != 1380533830) {
            return e.NONE_WEBP;
        }
        interfaceC0343c.skip(4L);
        if ((((interfaceC0343c.a() << 16) & (-65536)) | (interfaceC0343c.a() & 65535)) != 1464156752) {
            return e.NONE_WEBP;
        }
        int iA = ((interfaceC0343c.a() << 16) & (-65536)) | (interfaceC0343c.a() & 65535);
        if (iA == 1448097824) {
            return e.WEBP_SIMPLE;
        }
        if (iA == 1448097868) {
            interfaceC0343c.skip(4L);
            return (interfaceC0343c.b() & 8) != 0 ? e.WEBP_LOSSLESS_WITH_ALPHA : e.WEBP_LOSSLESS;
        }
        if (iA != 1448097880) {
            return e.NONE_WEBP;
        }
        interfaceC0343c.skip(4L);
        int iB = interfaceC0343c.b();
        if ((iB & 2) != 0) {
            return e.WEBP_EXTENDED_ANIMATED;
        }
        return (iB & 16) != 0 ? e.WEBP_EXTENDED_WITH_ALPHA : e.WEBP_EXTENDED;
    }

    public static e b(InputStream inputStream, B2.b bVar) throws IOException {
        if (inputStream == null) {
            return e.NONE_WEBP;
        }
        if (!inputStream.markSupported()) {
            inputStream = new F(inputStream, bVar);
        }
        inputStream.mark(21);
        try {
            return a(new d((InputStream) k.d(inputStream)));
        } finally {
            inputStream.reset();
        }
    }

    public static e c(ByteBuffer byteBuffer) {
        return byteBuffer == null ? e.NONE_WEBP : a(new b((ByteBuffer) k.d(byteBuffer)));
    }

    public static e d(byte[] bArr, int i10, int i11) {
        return a(new a(bArr, i10, i11));
    }

    public static boolean e(e eVar) {
        return eVar == e.WEBP_EXTENDED_ANIMATED;
    }

    public static boolean f() {
        return true;
    }

    public static boolean g(e eVar) {
        return eVar == e.WEBP_SIMPLE || eVar == e.WEBP_LOSSLESS || eVar == e.WEBP_LOSSLESS_WITH_ALPHA || eVar == e.WEBP_EXTENDED || eVar == e.WEBP_EXTENDED_WITH_ALPHA;
    }
}
