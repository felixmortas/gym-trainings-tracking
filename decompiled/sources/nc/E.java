package nc;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0716g;
import Rb.C0867d;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public abstract class E implements Closeable {
    public static final b Companion = new b(null);
    private Reader reader;

    public static final class a extends Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0716g f32682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Charset f32683b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f32684c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Reader f32685d;

        public a(InterfaceC0716g source, Charset charset) {
            kotlin.jvm.internal.q.g(source, "source");
            kotlin.jvm.internal.q.g(charset, "charset");
            this.f32682a = source;
            this.f32683b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            p293vb.H h10;
            this.f32684c = true;
            Reader reader = this.f32685d;
            if (reader != null) {
                reader.close();
                h10 = p293vb.H.f36859a;
            } else {
                h10 = null;
            }
            if (h10 == null) {
                this.f32682a.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int i10, int i11) throws IOException {
            kotlin.jvm.internal.q.g(cbuf, "cbuf");
            if (this.f32684c) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.f32685d;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.f32682a.m1(), oc.e.J(this.f32682a, this.f32683b));
                this.f32685d = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, i10, i11);
        }
    }

    public static final class b {

        public static final class a extends E {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f32686a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f32687b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC0716g f32688c;

            a(x xVar, long j10, InterfaceC0716g interfaceC0716g) {
                this.f32686a = xVar;
                this.f32687b = j10;
                this.f32688c = interfaceC0716g;
            }

            @Override // nc.E
            public long contentLength() {
                return this.f32687b;
            }

            @Override // nc.E
            public x contentType() {
                return this.f32686a;
            }

            @Override // nc.E
            public InterfaceC0716g source() {
                return this.f32688c;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ E i(b bVar, byte[] bArr, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return bVar.h(bArr, xVar);
        }

        public final E a(InterfaceC0716g interfaceC0716g, x xVar, long j10) {
            kotlin.jvm.internal.q.g(interfaceC0716g, "<this>");
            return new a(xVar, j10, interfaceC0716g);
        }

        public final E b(C0717h c0717h, x xVar) {
            kotlin.jvm.internal.q.g(c0717h, "<this>");
            return a(new C0714e().H(c0717h), xVar, c0717h.H());
        }

        public final E c(String str, x xVar) {
            kotlin.jvm.internal.q.g(str, "<this>");
            Charset charset = C0867d.f6524b;
            if (xVar != null) {
                Charset charsetD = x.d(xVar, null, 1, null);
                if (charsetD == null) {
                    xVar = x.f32992e.b(xVar + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            C0714e c0714eB1 = new C0714e().B1(str, charset);
            return a(c0714eB1, xVar, c0714eB1.W0());
        }

        public final E d(x xVar, long j10, InterfaceC0716g content) {
            kotlin.jvm.internal.q.g(content, "content");
            return a(content, xVar, j10);
        }

        public final E e(x xVar, C0717h content) {
            kotlin.jvm.internal.q.g(content, "content");
            return b(content, xVar);
        }

        public final E f(x xVar, String content) {
            kotlin.jvm.internal.q.g(content, "content");
            return c(content, xVar);
        }

        public final E g(x xVar, byte[] content) {
            kotlin.jvm.internal.q.g(content, "content");
            return h(content, xVar);
        }

        public final E h(byte[] bArr, x xVar) {
            kotlin.jvm.internal.q.g(bArr, "<this>");
            return a(new C0714e().e0(bArr), xVar, bArr.length);
        }

        private b() {
        }
    }

    private final Charset a() {
        Charset charsetC;
        x xVarContentType = contentType();
        return (xVarContentType == null || (charsetC = xVarContentType.c(C0867d.f6524b)) == null) ? C0867d.f6524b : charsetC;
    }

    public static final E create(InterfaceC0716g interfaceC0716g, x xVar, long j10) {
        return Companion.a(interfaceC0716g, xVar, j10);
    }

    public final InputStream byteStream() {
        return source().m1();
    }

    public final C0717h byteString() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        InterfaceC0716g interfaceC0716gSource = source();
        try {
            C0717h c0717hU0 = interfaceC0716gSource.U0();
            Gb.c.a(interfaceC0716gSource, null);
            int iH = c0717hU0.H();
            if (jContentLength == -1 || jContentLength == iH) {
                return c0717hU0;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + iH + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(interfaceC0716gSource, th);
                throw th2;
            }
        }
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        InterfaceC0716g interfaceC0716gSource = source();
        try {
            byte[] bArrD0 = interfaceC0716gSource.D0();
            Gb.c.a(interfaceC0716gSource, null);
            int length = bArrD0.length;
            if (jContentLength == -1 || jContentLength == length) {
                return bArrD0;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(interfaceC0716gSource, th);
                throw th2;
            }
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(source(), a());
        this.reader = aVar;
        return aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        oc.e.m(source());
    }

    public abstract long contentLength();

    public abstract x contentType();

    public abstract InterfaceC0716g source();

    public final String string() throws IOException {
        InterfaceC0716g interfaceC0716gSource = source();
        try {
            String strQ0 = interfaceC0716gSource.Q0(oc.e.J(interfaceC0716gSource, a()));
            Gb.c.a(interfaceC0716gSource, null);
            return strQ0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(interfaceC0716gSource, th);
                throw th2;
            }
        }
    }

    public static final E create(C0717h c0717h, x xVar) {
        return Companion.b(c0717h, xVar);
    }

    public static final E create(String str, x xVar) {
        return Companion.c(str, xVar);
    }

    public static final E create(x xVar, long j10, InterfaceC0716g interfaceC0716g) {
        return Companion.d(xVar, j10, interfaceC0716g);
    }

    public static final E create(x xVar, C0717h c0717h) {
        return Companion.e(xVar, c0717h);
    }

    public static final E create(x xVar, String str) {
        return Companion.f(xVar, str);
    }

    public static final E create(x xVar, byte[] bArr) {
        return Companion.g(xVar, bArr);
    }

    public static final E create(byte[] bArr, x xVar) {
        return Companion.h(bArr, xVar);
    }
}
