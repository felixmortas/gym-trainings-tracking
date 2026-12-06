package nc;

import Cc.C0717h;
import Cc.InterfaceC0715f;
import Cc.X;
import Rb.C0867d;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public abstract class C {
    public static final a Companion = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: nc.C$a$a, reason: collision with other inner class name */
        public static final class C0592a extends C {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f32647a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ File f32648b;

            C0592a(x xVar, File file) {
                this.f32647a = xVar;
                this.f32648b = file;
            }

            @Override // nc.C
            public long contentLength() {
                return this.f32648b.length();
            }

            @Override // nc.C
            public x contentType() {
                return this.f32647a;
            }

            @Override // nc.C
            public void writeTo(InterfaceC0715f sink) throws IOException {
                kotlin.jvm.internal.q.g(sink, "sink");
                X xK = Cc.H.k(this.f32648b);
                try {
                    sink.z0(xK);
                    Gb.c.a(xK, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Gb.c.a(xK, th);
                        throw th2;
                    }
                }
            }
        }

        public static final class b extends C {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f32649a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C0717h f32650b;

            b(x xVar, C0717h c0717h) {
                this.f32649a = xVar;
                this.f32650b = c0717h;
            }

            @Override // nc.C
            public long contentLength() {
                return this.f32650b.H();
            }

            @Override // nc.C
            public x contentType() {
                return this.f32649a;
            }

            @Override // nc.C
            public void writeTo(InterfaceC0715f sink) {
                kotlin.jvm.internal.q.g(sink, "sink");
                sink.H(this.f32650b);
            }
        }

        public static final class c extends C {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f32651a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f32652b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ byte[] f32653c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f32654d;

            c(x xVar, int i10, byte[] bArr, int i11) {
                this.f32651a = xVar;
                this.f32652b = i10;
                this.f32653c = bArr;
                this.f32654d = i11;
            }

            @Override // nc.C
            public long contentLength() {
                return this.f32652b;
            }

            @Override // nc.C
            public x contentType() {
                return this.f32651a;
            }

            @Override // nc.C
            public void writeTo(InterfaceC0715f sink) {
                kotlin.jvm.internal.q.g(sink, "sink");
                sink.n(this.f32653c, this.f32654d, this.f32652b);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ C n(a aVar, x xVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                i10 = 0;
            }
            if ((i12 & 8) != 0) {
                i11 = bArr.length;
            }
            return aVar.i(xVar, bArr, i10, i11);
        }

        public static /* synthetic */ C o(a aVar, byte[] bArr, x xVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                xVar = null;
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = bArr.length;
            }
            return aVar.m(bArr, xVar, i10, i11);
        }

        public final C a(C0717h c0717h, x xVar) {
            kotlin.jvm.internal.q.g(c0717h, "<this>");
            return new b(xVar, c0717h);
        }

        public final C b(File file, x xVar) {
            kotlin.jvm.internal.q.g(file, "<this>");
            return new C0592a(xVar, file);
        }

        public final C c(String str, x xVar) {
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
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.q.f(bytes, "this as java.lang.String).getBytes(charset)");
            return m(bytes, xVar, 0, bytes.length);
        }

        public final C d(x xVar, C0717h content) {
            kotlin.jvm.internal.q.g(content, "content");
            return a(content, xVar);
        }

        public final C e(x xVar, File file) {
            kotlin.jvm.internal.q.g(file, "file");
            return b(file, xVar);
        }

        public final C f(x xVar, String content) {
            kotlin.jvm.internal.q.g(content, "content");
            return c(content, xVar);
        }

        public final C g(x xVar, byte[] content) {
            kotlin.jvm.internal.q.g(content, "content");
            return n(this, xVar, content, 0, 0, 12, null);
        }

        public final C h(x xVar, byte[] content, int i10) {
            kotlin.jvm.internal.q.g(content, "content");
            return n(this, xVar, content, i10, 0, 8, null);
        }

        public final C i(x xVar, byte[] content, int i10, int i11) {
            kotlin.jvm.internal.q.g(content, "content");
            return m(content, xVar, i10, i11);
        }

        public final C j(byte[] bArr) {
            kotlin.jvm.internal.q.g(bArr, "<this>");
            return o(this, bArr, null, 0, 0, 7, null);
        }

        public final C k(byte[] bArr, x xVar) {
            kotlin.jvm.internal.q.g(bArr, "<this>");
            return o(this, bArr, xVar, 0, 0, 6, null);
        }

        public final C l(byte[] bArr, x xVar, int i10) {
            kotlin.jvm.internal.q.g(bArr, "<this>");
            return o(this, bArr, xVar, i10, 0, 4, null);
        }

        public final C m(byte[] bArr, x xVar, int i10, int i11) {
            kotlin.jvm.internal.q.g(bArr, "<this>");
            oc.e.l(bArr.length, i10, i11);
            return new c(xVar, i11, bArr, i10);
        }

        private a() {
        }
    }

    public static final C create(C0717h c0717h, x xVar) {
        return Companion.a(c0717h, xVar);
    }

    public abstract long contentLength();

    public abstract x contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(InterfaceC0715f interfaceC0715f);

    public static final C create(File file, x xVar) {
        return Companion.b(file, xVar);
    }

    public static final C create(String str, x xVar) {
        return Companion.c(str, xVar);
    }

    public static final C create(x xVar, C0717h c0717h) {
        return Companion.d(xVar, c0717h);
    }

    public static final C create(x xVar, File file) {
        return Companion.e(xVar, file);
    }

    public static final C create(x xVar, String str) {
        return Companion.f(xVar, str);
    }

    public static final C create(x xVar, byte[] bArr) {
        return Companion.g(xVar, bArr);
    }

    public static final C create(x xVar, byte[] bArr, int i10) {
        return Companion.h(xVar, bArr, i10);
    }

    public static final C create(x xVar, byte[] bArr, int i10, int i11) {
        return Companion.i(xVar, bArr, i10, i11);
    }

    public static final C create(byte[] bArr) {
        return Companion.j(bArr);
    }

    public static final C create(byte[] bArr, x xVar) {
        return Companion.k(bArr, xVar);
    }

    public static final C create(byte[] bArr, x xVar, int i10) {
        return Companion.l(bArr, xVar, i10);
    }

    public static final C create(byte[] bArr, x xVar, int i10, int i11) {
        return Companion.m(bArr, xVar, i10, i11);
    }
}
