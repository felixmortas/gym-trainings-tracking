package com.onesignal.inAppMessages.internal.display.impl;

import android.view.View;
import android.widget.PopupWindow;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f24474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f24475b;

    public interface a {
        void a(Boolean bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View view, int i10, int i11, boolean z10, a listener) {
        super(view, i10, i11, z10);
        q.g(listener, "listener");
        this.f24474a = listener;
    }

    public final void a(Boolean bool) {
        this.f24475b = bool;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        this.f24474a.a(this.f24475b);
    }
}
