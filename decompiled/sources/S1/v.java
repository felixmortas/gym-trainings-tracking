package S1;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class v implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WebViewProviderFactoryBoundaryInterface f6882a;

    public v(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f6882a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // S1.u
    public String[] a() {
        return this.f6882a.getSupportedFeatures();
    }

    @Override // S1.u
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) Ec.a.a(WebViewProviderBoundaryInterface.class, this.f6882a.createWebView(webView));
    }

    @Override // S1.u
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) Ec.a.a(StaticsBoundaryInterface.class, this.f6882a.getStatics());
    }

    @Override // S1.u
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) Ec.a.a(WebkitToCompatConverterBoundaryInterface.class, this.f6882a.getWebkitToCompatConverter());
    }
}
