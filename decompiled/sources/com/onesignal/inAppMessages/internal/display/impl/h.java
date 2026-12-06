package com.onesignal.inAppMessages.internal.display.impl;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f24478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f24479b;

    public h(double d10, double d11) {
        this.f24478a = d10;
        this.f24479b = d11;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        return (float) ((((double) (-1)) * Math.pow(2.718281828459045d, ((double) (-f10)) / this.f24478a) * Math.cos(this.f24479b * ((double) f10))) + ((double) 1));
    }
}
