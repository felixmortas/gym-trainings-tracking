package E2;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0038b f1874a;

    /* JADX INFO: renamed from: E2.b$b, reason: collision with other inner class name */
    public interface InterfaceC0038b {
        Class a();

        Object b(byte[] bArr);
    }

    public b(InterfaceC0038b interfaceC0038b) {
        this.f1874a = interfaceC0038b;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(byte[] bArr, int i10, int i11, p323y2.i iVar) {
        return new n.a(new R2.d(bArr), new c(bArr, this.f1874a));
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(byte[] bArr) {
        return true;
    }

    public static class a implements o {

        /* JADX INFO: renamed from: E2.b$a$a, reason: collision with other inner class name */
        class C0037a implements InterfaceC0038b {
            C0037a() {
            }

            @Override // E2.b.InterfaceC0038b
            public Class a() {
                return ByteBuffer.class;
            }

            @Override // E2.b.InterfaceC0038b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // E2.o
        public n e(r rVar) {
            return new b(new C0037a());
        }

        @Override // E2.o
        public void d() {
        }
    }

    private static class c implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f1876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0038b f1877b;

        c(byte[] bArr, InterfaceC0038b interfaceC0038b) {
            this.f1876a = bArr;
            this.f1877b = interfaceC0038b;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f1877b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public p323y2.a d() {
            return p323y2.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            aVar.f(this.f1877b.b(this.f1876a));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    public static class d implements o {

        class a implements InterfaceC0038b {
            a() {
            }

            @Override // E2.b.InterfaceC0038b
            public Class a() {
                return InputStream.class;
            }

            @Override // E2.b.InterfaceC0038b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // E2.o
        public n e(r rVar) {
            return new b(new a());
        }

        @Override // E2.o
        public void d() {
        }
    }
}
