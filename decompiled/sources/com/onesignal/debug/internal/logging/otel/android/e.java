package com.onesignal.debug.internal.logging.otel.android;

import android.content.Context;
import com.onesignal.common.AndroidUtils;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final c a(Context context, Function0 featureManagerProvider) {
        q.g(context, "context");
        q.g(featureManagerProvider, "featureManagerProvider");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getCacheDir().getPath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("onesignal");
        sb2.append(str);
        sb2.append("otel");
        sb2.append(str);
        sb2.append("crashes");
        String string = sb2.toString();
        String packageName = context.getPackageName();
        q.f(packageName, "getPackageName(...)");
        String strD = AndroidUtils.f23642a.d(context);
        if (strD == null) {
            strD = "unknown";
        }
        return new c(new d(string, packageName, strD, context, null, 16, null), featureManagerProvider);
    }
}
