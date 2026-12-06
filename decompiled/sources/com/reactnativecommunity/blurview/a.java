package com.reactnativecommunity.blurview;

import U9.c;
import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.ThemedReactContext;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
abstract class a {
    public static c a(ThemedReactContext themedReactContext) {
        c cVar = new c(themedReactContext);
        Activity currentActivity = themedReactContext.getCurrentActivity();
        Objects.requireNonNull(currentActivity);
        View decorView = currentActivity.getWindow().getDecorView();
        cVar.f((ViewGroup) decorView.findViewById(R.id.content)).d(decorView.getBackground()).g(10.0f);
        return cVar;
    }

    public static void b(c cVar, boolean z10) {
        cVar.b(z10);
        cVar.invalidate();
    }

    public static void c(c cVar, boolean z10) {
        cVar.c(z10);
    }

    public static void d(c cVar, int i10) {
        cVar.e(i10);
        cVar.invalidate();
    }

    public static void e(c cVar, int i10) {
        cVar.d(i10);
        cVar.invalidate();
    }
}
