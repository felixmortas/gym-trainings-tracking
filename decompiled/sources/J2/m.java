package J2;

import A2.v;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import io.sentry.ProfileChunk;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class m implements p323y2.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p323y2.h f4148b = p323y2.h.e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4149a;

    public m(Context context) {
        this.f4149a = context.getApplicationContext();
    }

    private Context d(Uri uri, String str) {
        if (str.equals(this.f4149a.getPackageName())) {
            return this.f4149a;
        }
        try {
            return this.f4149a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            if (str.contains(this.f4149a.getPackageName())) {
                return this.f4149a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e10);
        }
    }

    private int e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e10);
        }
    }

    private int f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, ProfileChunk.PLATFORM_ANDROID);
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    private int g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(Uri uri, int i10, int i11, p323y2.i iVar) {
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context contextD = d(uri, authority);
            int iG = g(contextD, uri);
            Resources.Theme theme = ((String) S2.k.d(authority)).equals(this.f4149a.getPackageName()) ? (Resources.Theme) iVar.a(f4148b) : null;
            return l.d(theme == null ? i.b(this.f4149a, contextD, iG) : i.a(this.f4149a, iG, theme));
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, p323y2.i iVar) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }
}
