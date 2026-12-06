package S1;

import android.content.pm.PackageInfo;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static PackageInfo a() {
        return WebView.getCurrentWebViewPackage();
    }
}
