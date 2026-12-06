package com.swmansion.gesturehandler.react;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.RootView;
import com.facebook.react.views.view.ReactViewGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends ReactViewGroup {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f26716c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f26717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f26718b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(ViewGroup viewGroup) {
            UiThreadUtil.assertOnUiThread();
            for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof j) {
                    return true;
                }
                if (parent instanceof RootView) {
                    return false;
                }
            }
            return false;
        }

        private a() {
        }
    }

    public j(Context context) {
        super(context);
    }

    public final void b(View view) {
        q.g(view, "view");
        i iVar = this.f26718b;
        if (iVar != null) {
            iVar.d(view);
        }
    }

    public final void c() {
        i iVar = this.f26718b;
        if (iVar != null) {
            iVar.j();
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent event) {
        q.g(event, "event");
        if (this.f26717a) {
            i iVar = this.f26718b;
            q.d(iVar);
            if (iVar.e(event)) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        q.g(ev, "ev");
        if (this.f26717a) {
            i iVar = this.f26718b;
            q.d(iVar);
            if (iVar.e(ev)) {
                return true;
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean zB = f26716c.b(this);
        this.f26717a = !zB;
        if (zB) {
            Log.i(ReactConstants.TAG, "[GESTURE HANDLER] Gesture handler is already enabled for a parent view");
        }
        if (this.f26717a && this.f26718b == null) {
            Context context = getContext();
            q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            this.f26718b = new i((ReactContext) context, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (this.f26717a) {
            i iVar = this.f26718b;
            q.d(iVar);
            iVar.i();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }
}
