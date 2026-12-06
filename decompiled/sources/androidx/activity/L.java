package androidx.activity;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {
    public static final void a(View view, H onBackPressedDispatcherOwner) {
        kotlin.jvm.internal.q.g(view, "<this>");
        kotlin.jvm.internal.q.g(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(I.f10551b, onBackPressedDispatcherOwner);
    }
}
