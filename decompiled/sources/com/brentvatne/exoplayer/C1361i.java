package com.brentvatne.exoplayer;

import android.net.Uri;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.network.CookieJarContainer;
import com.facebook.react.modules.network.ForwardingCookieHandler;
import com.facebook.react.modules.network.OkHttpClientProvider;
import java.util.Map;
import p230r0.C2286a;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1361i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1361i f18906a = new C1361i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static r0.g.a f18907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static p230r0.r f18908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f18909d;

    private C1361i() {
    }

    public static final r0.g.a b(ReactContext reactContext, Uri uri) throws C2286a.C0617a {
        kotlin.jvm.internal.q.d(uri);
        p230r0.k kVar = new p230r0.k(uri);
        kotlin.jvm.internal.q.d(reactContext);
        final C2286a c2286a = new C2286a(reactContext);
        c2286a.a(kVar);
        return new r0.g.a() { // from class: com.brentvatne.exoplayer.h
            @Override // r0.g.a
            public final p230r0.g a() {
                return C1361i.c(c2286a);
            }
        };
    }

    private final r0.g.a d(ReactContext reactContext, O0.i iVar, Map map) {
        return new r0.l.a(reactContext, e(reactContext, iVar, map));
    }

    private final p230r0.r e(ReactContext reactContext, O0.i iVar, Map map) {
        nc.z okHttpClient = OkHttpClientProvider.getOkHttpClient();
        nc.n nVarO = okHttpClient.o();
        kotlin.jvm.internal.q.e(nVarO, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
        ((CookieJarContainer) nVarO).setCookieJar(new nc.w(new ForwardingCookieHandler(reactContext)));
        kotlin.jvm.internal.q.e(okHttpClient, "null cannot be cast to non-null type okhttp3.Call.Factory");
        t0.a.b bVarD = new t0.a.b(okHttpClient).d(iVar);
        kotlin.jvm.internal.q.f(bVarD, "setTransferListener(...)");
        if (map == null) {
            kotlin.jvm.internal.q.d(bVarD.e(h(reactContext)));
            return bVarD;
        }
        bVarD.c(map);
        if (!map.containsKey("User-Agent")) {
            bVarD.e(h(reactContext));
        }
        return bVarD;
    }

    public static final r0.g.a f(ReactContext context, O0.i iVar, Map map) {
        kotlin.jvm.internal.q.g(context, "context");
        if (f18907b == null || (map != null && !map.isEmpty())) {
            f18907b = f18906a.d(context, iVar, map);
        }
        r0.g.a aVar = f18907b;
        kotlin.jvm.internal.q.e(aVar, "null cannot be cast to non-null type androidx.media3.datasource.DataSource.Factory");
        return aVar;
    }

    public static final p230r0.r g(ReactContext context, O0.i iVar, Map map) {
        kotlin.jvm.internal.q.g(context, "context");
        if (f18908c == null || (map != null && !map.isEmpty())) {
            f18908c = f18906a.e(context, iVar, map);
        }
        p230r0.r rVar = f18908c;
        kotlin.jvm.internal.q.e(rVar, "null cannot be cast to non-null type androidx.media3.datasource.HttpDataSource.Factory");
        return rVar;
    }

    private final String h(ReactContext reactContext) {
        if (f18909d == null) {
            f18909d = p191o0.N.y0(reactContext, reactContext.getPackageName());
        }
        String str = f18909d;
        kotlin.jvm.internal.q.e(str, "null cannot be cast to non-null type kotlin.String");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p230r0.g c(C2286a c2286a) {
        return c2286a;
    }
}
