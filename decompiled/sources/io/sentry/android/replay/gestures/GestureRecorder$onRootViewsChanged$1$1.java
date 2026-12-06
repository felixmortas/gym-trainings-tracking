package io.sentry.android.replay.gestures;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class GestureRecorder$onRootViewsChanged$1$1 extends r implements Function1 {
    final /* synthetic */ View $root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GestureRecorder$onRootViewsChanged$1$1(View view) {
        super(1);
        this.$root = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(WeakReference<View> it) {
        q.g(it, "it");
        return Boolean.valueOf(q.b(it.get(), this.$root));
    }
}
