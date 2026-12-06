package p115i2;

import Rb.m;
import android.os.Handler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.jvm.internal.q;
import p101h2.h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h.a f29484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f29486c;

    public b(h.a attempt, String javascriptToInject) {
        q.g(attempt, "attempt");
        q.g(javascriptToInject, "javascriptToInject");
        this.f29484a = attempt;
        this.f29485b = javascriptToInject;
        this.f29486c = new Handler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(WebView webView, b bVar) {
        if (webView != null) {
            webView.stopLoading();
        }
        if (webView != null) {
            webView.loadUrl("javascript:" + bVar.f29485b);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(final WebView webView, WebResourceRequest webResourceRequest) {
        if (q.b(webResourceRequest != null ? webResourceRequest.getMethod() : null, "POST")) {
            String string = webResourceRequest.getUrl().toString();
            q.f(string, "toString(...)");
            if (m.N(string, this.f29484a.j(), false, 2, null)) {
                try {
                    Thread.currentThread().interrupt();
                } catch (Exception unused) {
                }
                this.f29486c.post(new Runnable() { // from class: i2.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.b(webView, this);
                    }
                });
            }
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }
}
