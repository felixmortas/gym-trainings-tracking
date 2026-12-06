package com.swmansion.rnscreens;

import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: com.swmansion.rnscreens.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1961h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f26931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.activity.F f26932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26934d;

    public C1961h(Fragment fragment, androidx.activity.F onBackPressedCallback) {
        kotlin.jvm.internal.q.g(fragment, "fragment");
        kotlin.jvm.internal.q.g(onBackPressedCallback, "onBackPressedCallback");
        this.f26931a = fragment;
        this.f26932b = onBackPressedCallback;
        this.f26934d = true;
    }

    public final boolean a() {
        return this.f26934d;
    }

    public final void b() {
        OnBackPressedDispatcher onBackPressedDispatcher;
        if (this.f26933c || !this.f26934d) {
            return;
        }
        AbstractActivityC1191u activity = this.f26931a.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.h(this.f26931a, this.f26932b);
        }
        this.f26933c = true;
    }

    public final void c() {
        if (this.f26933c) {
            this.f26932b.h();
            this.f26933c = false;
        }
    }

    public final void d(boolean z10) {
        this.f26934d = z10;
    }
}
