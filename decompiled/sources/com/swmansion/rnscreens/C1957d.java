package com.swmansion.rnscreens;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.Toolbar;
import com.facebook.react.modules.core.ChoreographerCompat;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.uimanager.ThemedReactContext;

/* JADX INFO: renamed from: com.swmansion.rnscreens.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1957d extends Toolbar {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final M f26882e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f26883f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ChoreographerCompat.FrameCallback f26884g0;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.d$a */
    public static final class a extends ChoreographerCompat.FrameCallback {
        a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            C1957d.this.f26883f0 = false;
            C1957d c1957d = C1957d.this;
            c1957d.measure(View.MeasureSpec.makeMeasureSpec(c1957d.getWidth(), androidx.customview.widget.a.INVALID_ID), View.MeasureSpec.makeMeasureSpec(C1957d.this.getHeight(), androidx.customview.widget.a.INVALID_ID));
            C1957d c1957d2 = C1957d.this;
            c1957d2.layout(c1957d2.getLeft(), C1957d.this.getTop(), C1957d.this.getRight(), C1957d.this.getBottom());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1957d(Context context, M config) {
        super(context);
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(config, "config");
        this.f26882e0 = config;
        this.f26884g0 = new a();
    }

    public final M getConfig() {
        return this.f26882e0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            this.f26882e0.a(i12 - i10, i13 - i11, getNavigationIcon() != null ? getContentInsetStartWithNavigation() : getContentInsetStart(), getContentInsetEnd());
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        Window window;
        WindowManager.LayoutParams attributes;
        super.requestLayout();
        Context context = getContext();
        kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        Activity currentActivity = ((ThemedReactContext) context).getCurrentActivity();
        Integer numValueOf = (currentActivity == null || (window = currentActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : Integer.valueOf(attributes.softInputMode);
        if (Build.VERSION.SDK_INT > 29 || numValueOf == null || numValueOf.intValue() != 32 || this.f26883f0 || this.f26884g0 == null) {
            return;
        }
        this.f26883f0 = true;
        ReactChoreographer.Companion.getInstance().postFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.f26884g0);
    }
}
