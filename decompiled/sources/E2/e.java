package E2;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class e implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f1880a;

    public interface a {
        Class a();

        void b(Object obj);

        Object c(String str);
    }

    public e(a aVar) {
        this.f1880a = aVar;
    }

    @Override // E2.n
    public boolean a(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    @Override // E2.n
    public n.a b(Object obj, int i10, int i11, p323y2.i iVar) {
        return new n.a(new R2.d(obj), new b(obj.toString(), this.f1880a));
    }

    private static final class b implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f1881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f1882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f1883c;

        b(String str, a aVar) {
            this.f1881a = str;
            this.f1882b = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f1882b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            try {
                this.f1882b.b(this.f1883c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public p323y2.a d() {
            return p323y2.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            try {
                Object objC = this.f1882b.c(this.f1881a);
                this.f1883c = objC;
                aVar.f(objC);
            } catch (IllegalArgumentException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    public static final class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f1884a = new a();

        class a implements a {
            a() {
            }

            @Override // E2.e.a
            public Class a() {
                return InputStream.class;
            }

            @Override // E2.e.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // E2.e.a
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // E2.o
        public n e(r rVar) {
            return new e(this.f1884a);
        }

        @Override // E2.o
        public void d() {
        }
    }
}
