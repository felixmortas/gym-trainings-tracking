package androidx.activity;

import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
class v extends t {
    @Override // androidx.activity.A, androidx.activity.B
    public void a(Window window) {
        kotlin.jvm.internal.q.g(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 1;
    }
}
