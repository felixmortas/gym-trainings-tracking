package androidx.activity;

import android.window.BackEvent;

/* JADX INFO: renamed from: androidx.activity.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1056a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1056a f10592a = new C1056a();

    private C1056a() {
    }

    public final float a(BackEvent backEvent) {
        kotlin.jvm.internal.q.g(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int b(BackEvent backEvent) {
        kotlin.jvm.internal.q.g(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float c(BackEvent backEvent) {
        kotlin.jvm.internal.q.g(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float d(BackEvent backEvent) {
        kotlin.jvm.internal.q.g(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
