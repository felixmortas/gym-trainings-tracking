package com.facebook.imagepipeline.nativecode;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f19662a;

    public static synchronized void a() {
        if (!f19662a) {
            T4.a.d("native-imagetranscoder");
            f19662a = true;
        }
    }
}
