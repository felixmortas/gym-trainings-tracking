package E2;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class v implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f1964a;

    public v(n nVar) {
        this.f1964a = nVar;
    }

    private static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? f(str) : uri;
    }

    private static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(String str, int i10, int i11, p323y2.i iVar) {
        Uri uriE = e(str);
        if (uriE == null || !this.f1964a.a(uriE)) {
            return null;
        }
        return this.f1964a.b(uriE, i10, i11, iVar);
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(String str) {
        return true;
    }

    public static final class a implements o {
        @Override // E2.o
        public n e(r rVar) {
            return new v(rVar.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // E2.o
        public void d() {
        }
    }

    public static class b implements o {
        @Override // E2.o
        public n e(r rVar) {
            return new v(rVar.d(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // E2.o
        public void d() {
        }
    }

    public static class c implements o {
        @Override // E2.o
        public n e(r rVar) {
            return new v(rVar.d(Uri.class, InputStream.class));
        }

        @Override // E2.o
        public void d() {
        }
    }
}
