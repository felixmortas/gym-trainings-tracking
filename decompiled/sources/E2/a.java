package E2;

import android.content.res.AssetManager;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class a implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f1869c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f1870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0036a f1871b;

    /* JADX INFO: renamed from: E2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0036a {
        com.bumptech.glide.load.data.d a(AssetManager assetManager, String str);
    }

    public a(AssetManager assetManager, InterfaceC0036a interfaceC0036a) {
        this.f1870a = assetManager;
        this.f1871b = interfaceC0036a;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, p323y2.i iVar) {
        return new n.a(new R2.d(uri), this.f1871b.a(this.f1870a, uri.toString().substring(f1869c)));
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    public static class b implements o, InterfaceC0036a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f1872a;

        public b(AssetManager assetManager) {
            this.f1872a = assetManager;
        }

        @Override // E2.a.InterfaceC0036a
        public com.bumptech.glide.load.data.d a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // E2.o
        public n e(r rVar) {
            return new a(this.f1872a, this);
        }

        @Override // E2.o
        public void d() {
        }
    }

    public static class c implements o, InterfaceC0036a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f1873a;

        public c(AssetManager assetManager) {
            this.f1873a = assetManager;
        }

        @Override // E2.a.InterfaceC0036a
        public com.bumptech.glide.load.data.d a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // E2.o
        public n e(r rVar) {
            return new a(this.f1873a, this);
        }

        @Override // E2.o
        public void d() {
        }
    }
}
