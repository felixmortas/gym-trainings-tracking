package io.sentry.android.replay;

import android.view.View;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewExtensionsKt {
    public static final void sentryReplayMask(View view) {
        q.g(view, "<this>");
        view.setTag(R.id.sentry_privacy, "mask");
    }

    public static final void sentryReplayUnmask(View view) {
        q.g(view, "<this>");
        view.setTag(R.id.sentry_privacy, "unmask");
    }
}
