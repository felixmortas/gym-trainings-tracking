package com.amazon.a.a.l;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f17653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Intent f17656d;

    public a(Activity activity, int i10, int i11, Intent intent) {
        this.f17653a = activity;
        this.f17654b = i10;
        this.f17655c = i11;
        this.f17656d = intent;
    }

    public Activity a() {
        return this.f17653a;
    }

    public int b() {
        return this.f17654b;
    }

    public Intent c() {
        return this.f17656d;
    }

    public int d() {
        return this.f17655c;
    }

    public String toString() {
        return "ActivtyResult: [ requestCode: " + this.f17654b + ", resultCode: " + this.f17655c + ", activity: " + this.f17653a + ", intent: " + this.f17656d + "]";
    }
}
