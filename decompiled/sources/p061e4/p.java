package p061e4;

import android.net.Uri;
import com.facebook.imagepipeline.request.b;
import p194o3.d;
import p194o3.i;

/* JADX INFO: loaded from: classes.dex */
public class p implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static p f27635a;

    protected p() {
    }

    public static synchronized p f() {
        try {
            if (f27635a == null) {
                f27635a = new p();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f27635a;
    }

    @Override // p061e4.k
    public d a(b bVar, Object obj) {
        C1983b c1983b = new C1983b(e(bVar.getSourceUri()).toString(), bVar.getResizeOptions(), bVar.getRotationOptions(), bVar.getImageDecodeOptions(), null, null);
        c1983b.d(obj);
        return c1983b;
    }

    @Override // p061e4.k
    public d b(b bVar, Uri uri, Object obj) {
        return new i(e(uri).toString());
    }

    @Override // p061e4.k
    public d c(b bVar, Object obj) {
        d dVar;
        String name;
        com.facebook.imagepipeline.request.d postprocessor = bVar.getPostprocessor();
        if (postprocessor != null) {
            d postprocessorCacheKey = postprocessor.getPostprocessorCacheKey();
            name = postprocessor.getClass().getName();
            dVar = postprocessorCacheKey;
        } else {
            dVar = null;
            name = null;
        }
        C1983b c1983b = new C1983b(e(bVar.getSourceUri()).toString(), bVar.getResizeOptions(), bVar.getRotationOptions(), bVar.getImageDecodeOptions(), dVar, name);
        c1983b.d(obj);
        return c1983b;
    }

    @Override // p061e4.k
    public d d(b bVar, Object obj) {
        return b(bVar, bVar.getSourceUri(), obj);
    }

    protected Uri e(Uri uri) {
        return uri;
    }
}
