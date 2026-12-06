package com.swmansion.rnscreens;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: renamed from: com.swmansion.rnscreens.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1956c extends SearchView {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final C1961h f26876A0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private SearchView.l f26877x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private View.OnClickListener f26878y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private androidx.activity.F f26879z0;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.c$a */
    public static final class a extends androidx.activity.F {
        a() {
            super(true);
        }

        @Override // androidx.activity.F
        public void d() {
            C1956c.this.setIconified(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1956c(Context context, Fragment fragment) {
        super(context);
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(fragment, "fragment");
        a aVar = new a();
        this.f26879z0 = aVar;
        this.f26876A0 = new C1961h(fragment, aVar);
        super.setOnSearchClickListener(new View.OnClickListener() { // from class: com.swmansion.rnscreens.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1956c.o0(this.f26867a, view);
            }
        });
        super.setOnCloseListener(new SearchView.l() { // from class: com.swmansion.rnscreens.b
            @Override // androidx.appcompat.widget.SearchView.l
            public final boolean a() {
                return C1956c.p0(this.f26869a);
            }
        });
        setMaxWidth(ViewDefaults.NUMBER_OF_LINES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(C1956c c1956c, View view) {
        View.OnClickListener onClickListener = c1956c.f26878y0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        c1956c.f26876A0.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p0(C1956c c1956c) {
        SearchView.l lVar = c1956c.f26877x0;
        boolean zA = lVar != null ? lVar.a() : false;
        c1956c.f26876A0.c();
        return zA;
    }

    public final boolean getOverrideBackAction() {
        return this.f26876A0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (L()) {
            return;
        }
        this.f26876A0.b();
    }

    @Override // androidx.appcompat.widget.SearchView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f26876A0.c();
    }

    public final void q0() {
        d0("", false);
    }

    public final void r0() {
        setIconified(false);
        requestFocusFromTouch();
    }

    @Override // androidx.appcompat.widget.SearchView
    public void setOnCloseListener(SearchView.l lVar) {
        this.f26877x0 = lVar;
    }

    @Override // androidx.appcompat.widget.SearchView
    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f26878y0 = onClickListener;
    }

    public final void setOverrideBackAction(boolean z10) {
        this.f26876A0.d(z10);
    }

    public final void setText(String text) {
        kotlin.jvm.internal.q.g(text, "text");
        d0(text, false);
    }
}
