package E2;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f1960b;

    t(Context context, n nVar) {
        this.f1959a = context.getApplicationContext();
        this.f1960b = nVar;
    }

    public static o e(Context context) {
        return new a(context);
    }

    public static o f(Context context) {
        return new b(context);
    }

    private n.a g(Uri uri, int i10, int i11, p323y2.i iVar) {
        try {
            int i12 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i12 != 0) {
                return this.f1960b.b(Integer.valueOf(i12), i10, i11, iVar);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e10) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e10);
            }
            return null;
        }
    }

    private n.a h(Uri uri, int i10, int i11, p323y2.i iVar) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.f1959a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.f1959a.getPackageName());
        if (identifier != 0) {
            return this.f1960b.b(Integer.valueOf(identifier), i10, i11, iVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, p323y2.i iVar) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return g(uri, i10, i11, iVar);
        }
        if (pathSegments.size() == 2) {
            return h(uri, i10, i11, iVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.f1959a.getPackageName().equals(uri.getAuthority());
    }

    private static final class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1961a;

        a(Context context) {
            this.f1961a = context;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new t(this.f1961a, rVar.d(Integer.class, AssetFileDescriptor.class));
        }

        @Override // E2.o
        public void d() {
        }
    }

    private static final class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1962a;

        b(Context context) {
            this.f1962a = context;
        }

        @Override // E2.o
        public n e(r rVar) {
            return new t(this.f1962a, rVar.d(Integer.class, InputStream.class));
        }

        @Override // E2.o
        public void d() {
        }
    }
}
