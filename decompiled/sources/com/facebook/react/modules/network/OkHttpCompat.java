package com.facebook.react.modules.network;

import java.util.Collections;
import java.util.Map;
import nc.t;
import nc.z;

/* JADX INFO: loaded from: classes.dex */
public class OkHttpCompat {
    public static CookieJarContainer getCookieJarContainer(z zVar) {
        return (CookieJarContainer) zVar.o();
    }

    public static t getHeadersFromMap(Map<String, String> map) {
        return map == null ? t.g(Collections.EMPTY_MAP) : t.g(map);
    }
}
