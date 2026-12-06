package R1;

import S1.r;
import S1.s;
import S1.t;
import S1.u;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f6360a = Uri.parse("*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Uri f6361b = Uri.parse("");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f6362c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final WeakHashMap f6363d = new WeakHashMap();

    public interface a {
        void onPostMessage(WebView webView, b bVar, Uri uri, boolean z10, R1.a aVar);
    }

    public static void a(WebView webView, String str, Set set, a aVar) {
        if (!r.f6826V.d()) {
            throw r.a();
        }
        f(webView).a(str, (String[]) set.toArray(new String[0]), aVar);
    }

    private static WebViewProviderBoundaryInterface b(WebView webView) {
        return d().createWebView(webView);
    }

    public static PackageInfo c() {
        if (Build.VERSION.SDK_INT >= 26) {
            return S1.c.a();
        }
        try {
            return e();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static u d() {
        return s.d();
    }

    private static PackageInfo e() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", new Class[0]).invoke(null, new Object[0]);
    }

    private static t f(WebView webView) {
        if (!r.f6868s0.d() || !f6362c) {
            return new t(b(webView));
        }
        WeakHashMap weakHashMap = f6363d;
        t tVar = (t) weakHashMap.get(webView);
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(b(webView));
        weakHashMap.put(webView, tVar2);
        return tVar2;
    }

    public static boolean g() {
        if (r.f6823S.d()) {
            return d().getStatics().isMultiProcessEnabled();
        }
        throw r.a();
    }
}
