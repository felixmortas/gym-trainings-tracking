package com.dylanvann.fastimage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class GlideApp {
    private GlideApp() {
    }

    @SuppressLint({"VisibleForTests"})
    public static void enableHardwareBitmaps() {
        c.d();
    }

    public static c get(Context context) {
        return c.e(context);
    }

    public static File getPhotoCacheDir(Context context) {
        return c.l(context);
    }

    @SuppressLint({"VisibleForTests"})
    @Deprecated
    public static void init(c cVar) {
        c.r(cVar);
    }

    @SuppressLint({"VisibleForTests"})
    public static void isInitialized() {
        c.u();
    }

    @SuppressLint({"VisibleForTests"})
    public static void tearDown() {
        c.x();
    }

    public static GlideRequests with(Context context) {
        return (GlideRequests) c.D(context);
    }

    public static File getPhotoCacheDir(Context context, String str) {
        return c.m(context, str);
    }

    @SuppressLint({"VisibleForTests"})
    public static void init(Context context, d dVar) {
        c.q(context, dVar);
    }

    @Deprecated
    public static GlideRequests with(Activity activity) {
        return (GlideRequests) c.B(activity);
    }

    public static GlideRequests with(AbstractActivityC1191u abstractActivityC1191u) {
        return (GlideRequests) c.G(abstractActivityC1191u);
    }

    public static GlideRequests with(Fragment fragment) {
        return (GlideRequests) c.F(fragment);
    }

    @Deprecated
    public static GlideRequests with(android.app.Fragment fragment) {
        return (GlideRequests) c.C(fragment);
    }

    public static GlideRequests with(View view) {
        return (GlideRequests) c.E(view);
    }
}
