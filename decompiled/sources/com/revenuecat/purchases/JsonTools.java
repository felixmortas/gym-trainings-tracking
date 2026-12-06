package com.revenuecat.purchases;

import jc.o;

/* JADX INFO: loaded from: classes2.dex */
public final class JsonTools {
    public static final JsonTools INSTANCE = new JsonTools();
    private static final jc.b json = o.b(null, JsonTools$json$1.INSTANCE, 1, null);

    private JsonTools() {
    }

    public static /* synthetic */ void getJson$annotations() {
    }

    public final jc.b getJson() {
        return json;
    }
}
