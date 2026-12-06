package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public abstract class T3 {
    public static G0 a(Q3 q10) {
        O3 o10 = new O3();
        S3 s10 = new S3(o10);
        o10.f21483b = s10;
        o10.f21482a = q10.getClass();
        try {
            o10.f21482a = q10.a(o10);
            return s10;
        } catch (Exception e10) {
            s10.c(e10);
            return s10;
        }
    }
}
