package androidx.activity;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f10619a = Color.argb(230, SetSpanOperation.SPAN_MAX_PRIORITY, SetSpanOperation.SPAN_MAX_PRIORITY, SetSpanOperation.SPAN_MAX_PRIORITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f10620b = Color.argb(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, 27, 27, 27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static B f10621c;

    public static final void a(ComponentActivity componentActivity, J statusBarStyle, J navigationBarStyle) {
        kotlin.jvm.internal.q.g(componentActivity, "<this>");
        kotlin.jvm.internal.q.g(statusBarStyle, "statusBarStyle");
        kotlin.jvm.internal.q.g(navigationBarStyle, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        kotlin.jvm.internal.q.f(decorView, "window.decorView");
        Function1 function1C = statusBarStyle.c();
        Resources resources = decorView.getResources();
        kotlin.jvm.internal.q.f(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) function1C.invoke(resources)).booleanValue();
        Function1 function1C2 = navigationBarStyle.c();
        Resources resources2 = decorView.getResources();
        kotlin.jvm.internal.q.f(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) function1C2.invoke(resources2)).booleanValue();
        B tVar = f10621c;
        if (tVar == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                tVar = new z();
            } else if (i10 >= 29) {
                tVar = new y();
            } else if (i10 >= 28) {
                tVar = new v();
            } else {
                tVar = i10 >= 26 ? new t() : new s();
            }
        }
        B b10 = tVar;
        Window window = componentActivity.getWindow();
        kotlin.jvm.internal.q.f(window, "window");
        b10.b(statusBarStyle, navigationBarStyle, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = componentActivity.getWindow();
        kotlin.jvm.internal.q.f(window2, "window");
        b10.a(window2);
    }
}
