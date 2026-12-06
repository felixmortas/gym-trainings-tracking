package com.swmansion.rnscreens;

import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public final class O extends AbstractC1959f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f26834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f26835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f26836i;

    public enum a {
        LEFT,
        CENTER,
        RIGHT,
        BACK,
        SEARCH_BAR;


        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f26843g = Cb.a.a(a());
    }

    public O(ReactContext reactContext) {
        super(reactContext);
        this.f26836i = a.RIGHT;
    }

    public final M getConfig() {
        ViewParent parent = getParent();
        C1957d c1957d = parent instanceof C1957d ? (C1957d) parent : null;
        if (c1957d != null) {
            return c1957d.getConfig();
        }
        return null;
    }

    public final a getType() {
        return this.f26836i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            b(i12 - i10, i13 - i11, i10, i11);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) == 1073741824 && View.MeasureSpec.getMode(i11) == 1073741824) {
            this.f26834g = View.MeasureSpec.getSize(i10);
            this.f26835h = View.MeasureSpec.getSize(i11);
            Object parent = getParent();
            if (parent != null) {
                forceLayout();
                ((View) parent).requestLayout();
            }
        }
        setMeasuredDimension(this.f26834g, this.f26835h);
    }

    public final void setType(a aVar) {
        kotlin.jvm.internal.q.g(aVar, "<set-?>");
        this.f26836i = aVar;
    }
}
