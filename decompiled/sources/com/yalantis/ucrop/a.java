package com.yalantis.ucrop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Intent f27188a = new Intent();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f27189b;

    /* JADX INFO: renamed from: com.yalantis.ucrop.a$a, reason: collision with other inner class name */
    public static class C0514a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f27190a = new Bundle();

        public Bundle a() {
            return this.f27190a;
        }

        public void b(int i10) {
            this.f27190a.putInt("com.yalantis.ucrop.UcropColorControlsWidgetActive", i10);
        }

        public void c(int i10, int i11, int i12) {
            this.f27190a.putIntArray("com.yalantis.ucrop.AllowedGestures", new int[]{i10, i11, i12});
        }

        public void d(boolean z10) {
            this.f27190a.putBoolean("com.yalantis.ucrop.CircleDimmedLayer", z10);
        }

        public void e(Bitmap.CompressFormat compressFormat) {
            this.f27190a.putString("com.yalantis.ucrop.CompressionFormatName", compressFormat.name());
        }

        public void f(int i10) {
            this.f27190a.putInt("com.yalantis.ucrop.CompressionQuality", i10);
        }

        public void g(boolean z10) {
            this.f27190a.putBoolean("com.yalantis.ucrop.FreeStyleCrop", z10);
        }

        public void h(boolean z10) {
            this.f27190a.putBoolean("com.yalantis.ucrop.HideBottomControls", z10);
        }

        public void i(boolean z10) {
            this.f27190a.putBoolean("com.yalantis.ucrop.NavigationBarLight", z10);
        }

        public void j(boolean z10) {
            this.f27190a.putBoolean("com.yalantis.ucrop.ShowCropFrame", z10);
        }

        public void k(boolean z10) {
            this.f27190a.putBoolean("com.yalantis.ucrop.ShowCropGrid", z10);
        }

        public void l(boolean z10) {
            this.f27190a.putBoolean("com.yalantis.ucrop.StatusBarLight", z10);
        }

        public void m(int i10) {
            this.f27190a.putInt("com.yalantis.ucrop.ToolbarColor", i10);
        }

        public void n(String str) {
            this.f27190a.putString("com.yalantis.ucrop.UcropToolbarTitleText", str);
        }

        public void o(int i10) {
            this.f27190a.putInt("com.yalantis.ucrop.UcropToolbarWidgetColor", i10);
        }
    }

    private a(Uri uri, Uri uri2) {
        Bundle bundle = new Bundle();
        this.f27189b = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.f27189b.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
    }

    public static Uri b(Intent intent) {
        return (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
    }

    public static a c(Uri uri, Uri uri2) {
        return new a(uri, uri2);
    }

    public Intent a(Context context) {
        this.f27188a.setClass(context, UCropActivity.class);
        this.f27188a.putExtras(this.f27189b);
        return this.f27188a;
    }

    public void d(Activity activity) {
        e(activity, 69);
    }

    public void e(Activity activity, int i10) {
        activity.startActivityForResult(a(activity), i10);
    }

    public a f(float f10, float f11) {
        this.f27189b.putFloat("com.yalantis.ucrop.AspectRatioX", f10);
        this.f27189b.putFloat("com.yalantis.ucrop.AspectRatioY", f11);
        return this;
    }

    public a g(C0514a c0514a) {
        this.f27189b.putAll(c0514a.a());
        return this;
    }
}
