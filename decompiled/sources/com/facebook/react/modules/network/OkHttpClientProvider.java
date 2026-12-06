package com.facebook.react.modules.network;

import android.content.Context;
import java.io.File;
import java.util.concurrent.TimeUnit;
import nc.C2233c;
import nc.z;

/* JADX INFO: loaded from: classes.dex */
public class OkHttpClientProvider {
    private static z sClient;
    private static OkHttpClientFactory sFactory;

    public static z createClient() {
        OkHttpClientFactory okHttpClientFactory = sFactory;
        return okHttpClientFactory != null ? okHttpClientFactory.createNewNetworkModuleClient() : createClientBuilder().c();
    }

    public static z.a createClientBuilder() {
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return aVar.g(0L, timeUnit).T(0L, timeUnit).W(0L, timeUnit).j(new ReactCookieJarContainer());
    }

    public static z getOkHttpClient() {
        if (sClient == null) {
            sClient = createClient();
        }
        return sClient;
    }

    public static void setOkHttpClientFactory(OkHttpClientFactory okHttpClientFactory) {
        sFactory = okHttpClientFactory;
    }

    public static z createClient(Context context) {
        OkHttpClientFactory okHttpClientFactory = sFactory;
        if (okHttpClientFactory != null) {
            return okHttpClientFactory.createNewNetworkModuleClient();
        }
        return createClientBuilder(context).c();
    }

    public static z.a createClientBuilder(Context context) {
        return createClientBuilder(context, 10485760);
    }

    public static z.a createClientBuilder(Context context, int i10) {
        z.a aVarCreateClientBuilder = createClientBuilder();
        return i10 == 0 ? aVarCreateClientBuilder : aVarCreateClientBuilder.d(new C2233c(new File(context.getCacheDir(), "http-cache"), i10));
    }
}
