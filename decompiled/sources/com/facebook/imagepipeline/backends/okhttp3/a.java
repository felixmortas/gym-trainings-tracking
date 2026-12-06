package com.facebook.imagepipeline.backends.okhttp3;

import android.content.Context;
import kotlin.jvm.internal.q;
import nc.z;
import p089g4.C2016u;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f19584a = new a();

    private a() {
    }

    public static final C2016u.a a(Context context, z okHttpClient) {
        q.g(context, "context");
        q.g(okHttpClient, "okHttpClient");
        return C2016u.f28492L.h(context).S(new b(okHttpClient));
    }
}
