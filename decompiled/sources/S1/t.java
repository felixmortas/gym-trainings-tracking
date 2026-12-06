package S1;

import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WebViewProviderBoundaryInterface f6881a;

    public t(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f6881a = webViewProviderBoundaryInterface;
    }

    public void a(String str, String[] strArr, R1.e.a aVar) {
        this.f6881a.addWebMessageListener(str, strArr, Ec.a.c(new n(aVar)));
    }
}
