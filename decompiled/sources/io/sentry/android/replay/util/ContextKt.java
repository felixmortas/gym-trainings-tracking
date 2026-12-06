package io.sentry.android.replay.util;

import android.content.Context;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class ContextKt {
    public static final Context appContext(Context context) {
        q.g(context, "<this>");
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }
}
