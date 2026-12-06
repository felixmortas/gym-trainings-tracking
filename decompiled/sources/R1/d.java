package R1;

import S1.g;
import S1.p;
import S1.q;
import S1.r;
import S1.s;
import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    private static p a(WebSettings webSettings) {
        try {
            return s.c().a(webSettings);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e10;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e10);
            return new q();
        }
    }

    public static void b(WebSettings webSettings, int i10) {
        S1.a.h hVar = r.f6824T;
        if (hVar.c()) {
            g.a(webSettings, i10);
        } else {
            if (!hVar.d()) {
                throw r.a();
            }
            a(webSettings).a(i10);
        }
    }

    public static void c(WebSettings webSettings, int i10) {
        if (!r.f6825U.d()) {
            throw r.a();
        }
        a(webSettings).b(i10);
    }

    public static void d(WebSettings webSettings, boolean z10) {
        if (!r.f6870t0.d()) {
            throw r.a();
        }
        a(webSettings).c(z10);
    }
}
