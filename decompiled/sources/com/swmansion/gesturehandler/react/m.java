package com.swmansion.gesturehandler.react;

import F9.D;
import F9.v;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.scroll.ReactHorizontalScrollView;
import com.facebook.react.views.scroll.ReactScrollView;
import com.facebook.react.views.view.ReactViewGroup;
import kotlin.jvm.internal.q;
import p293vb.o;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements D {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26728a;

        static {
            int[] iArr = new int[PointerEvents.values().length];
            try {
                iArr[PointerEvents.BOX_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PointerEvents.BOX_NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PointerEvents.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PointerEvents.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26728a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // F9.D
    public v a(View view) {
        PointerEvents pointerEvents;
        q.g(view, "view");
        if (view instanceof ReactPointerEventsView) {
            pointerEvents = ((ReactPointerEventsView) view).getPointerEvents();
            q.d(pointerEvents);
        } else {
            pointerEvents = PointerEvents.AUTO;
        }
        if (!view.isEnabled()) {
            if (pointerEvents == PointerEvents.AUTO) {
                return v.BOX_NONE;
            }
            if (pointerEvents == PointerEvents.BOX_ONLY) {
                return v.NONE;
            }
        }
        int i10 = a.f26728a[pointerEvents.ordinal()];
        if (i10 == 1) {
            return v.BOX_ONLY;
        }
        if (i10 == 2) {
            return v.BOX_NONE;
        }
        if (i10 == 3) {
            return v.NONE;
        }
        if (i10 == 4) {
            return v.AUTO;
        }
        throw new o();
    }

    @Override // F9.D
    public boolean b(ViewGroup view) {
        q.g(view, "view");
        if (view.getClipChildren()) {
            return true;
        }
        if (view instanceof ReactScrollView) {
            return !q.b(((ReactScrollView) view).getOverflow(), ViewProps.VISIBLE);
        }
        if (view instanceof ReactHorizontalScrollView) {
            return !q.b(((ReactHorizontalScrollView) view).getOverflow(), ViewProps.VISIBLE);
        }
        if (view instanceof ReactViewGroup) {
            return q.b(((ReactViewGroup) view).getOverflow(), ViewProps.HIDDEN);
        }
        return false;
    }

    @Override // F9.D
    public View c(ViewGroup parent, int i10) {
        q.g(parent, "parent");
        if (parent instanceof ReactViewGroup) {
            View childAt = parent.getChildAt(((ReactViewGroup) parent).getZIndexMappedChildIndex(i10));
            q.d(childAt);
            return childAt;
        }
        View childAt2 = parent.getChildAt(i10);
        q.f(childAt2, "getChildAt(...)");
        return childAt2;
    }
}
