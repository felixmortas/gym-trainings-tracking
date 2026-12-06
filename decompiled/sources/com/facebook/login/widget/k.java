package com.facebook.login.widget;

import F4.M;
import F4.N;
import F4.O;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f20109i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f20111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f20112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f20113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PopupWindow f20114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f20115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f20116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ViewTreeObserver.OnScrollChangedListener f20117h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final class b extends FrameLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f20118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImageView f20119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f20120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ImageView f20121d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k f20122e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(k kVar, Context context) {
            super(context);
            q.g(context, "context");
            this.f20122e = kVar;
            LayoutInflater.from(context).inflate(O.f2364a, this);
            View viewFindViewById = findViewById(N.f2363e);
            q.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.f20118a = (ImageView) viewFindViewById;
            View viewFindViewById2 = findViewById(N.f2361c);
            q.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            this.f20119b = (ImageView) viewFindViewById2;
            View viewFindViewById3 = findViewById(N.f2359a);
            q.f(viewFindViewById3, "findViewById(R.id.com_facebook_body_frame)");
            this.f20120c = viewFindViewById3;
            View viewFindViewById4 = findViewById(N.f2360b);
            q.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            this.f20121d = (ImageView) viewFindViewById4;
        }

        public final View a() {
            return this.f20120c;
        }

        public final ImageView b() {
            return this.f20119b;
        }

        public final ImageView c() {
            return this.f20118a;
        }

        public final ImageView d() {
            return this.f20121d;
        }

        public final void e() {
            this.f20118a.setVisibility(4);
            this.f20119b.setVisibility(0);
        }

        public final void f() {
            this.f20118a.setVisibility(0);
            this.f20119b.setVisibility(4);
        }
    }

    public enum c {
        BLUE,
        BLACK
    }

    public k(String text, View anchor) {
        q.g(text, "text");
        q.g(anchor, "anchor");
        this.f20110a = text;
        this.f20111b = new WeakReference(anchor);
        Context context = anchor.getContext();
        q.f(context, "anchor.context");
        this.f20112c = context;
        this.f20115f = c.BLUE;
        this.f20116g = 6000L;
        this.f20117h = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.facebook.login.widget.h
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                k.f(this.f20106a);
            }
        };
    }

    private final void e() {
        ViewTreeObserver viewTreeObserver;
        if (A4.a.c(this)) {
            return;
        }
        try {
            l();
            View view = (View) this.f20111b.get();
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnScrollChangedListener(this.f20117h);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(k this$0) {
        PopupWindow popupWindow;
        if (A4.a.c(k.class)) {
            return;
        }
        try {
            q.g(this$0, "this$0");
            if (this$0.f20111b.get() == null || (popupWindow = this$0.f20114e) == null || !popupWindow.isShowing()) {
                return;
            }
            if (popupWindow.isAboveAnchor()) {
                b bVar = this$0.f20113d;
                if (bVar != null) {
                    bVar.e();
                    return;
                }
                return;
            }
            b bVar2 = this$0.f20113d;
            if (bVar2 != null) {
                bVar2.f();
            }
        } catch (Throwable th) {
            A4.a.b(th, k.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(k this$0) {
        if (A4.a.c(k.class)) {
            return;
        }
        try {
            q.g(this$0, "this$0");
            this$0.d();
        } catch (Throwable th) {
            A4.a.b(th, k.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(k this$0, View view) {
        if (A4.a.c(k.class)) {
            return;
        }
        try {
            q.g(this$0, "this$0");
            this$0.d();
        } catch (Throwable th) {
            A4.a.b(th, k.class);
        }
    }

    private final void l() {
        ViewTreeObserver viewTreeObserver;
        if (A4.a.c(this)) {
            return;
        }
        try {
            View view = (View) this.f20111b.get();
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.removeOnScrollChangedListener(this.f20117h);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void m() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            PopupWindow popupWindow = this.f20114e;
            if (popupWindow == null || !popupWindow.isShowing()) {
                return;
            }
            if (popupWindow.isAboveAnchor()) {
                b bVar = this.f20113d;
                if (bVar != null) {
                    bVar.e();
                    return;
                }
                return;
            }
            b bVar2 = this.f20113d;
            if (bVar2 != null) {
                bVar2.f();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void d() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            l();
            PopupWindow popupWindow = this.f20114e;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void g(long j10) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            this.f20116g = j10;
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void h(c style) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(style, "style");
            this.f20115f = style;
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void i() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (this.f20111b.get() != null) {
                b bVar = new b(this, this.f20112c);
                this.f20113d = bVar;
                View viewFindViewById = bVar.findViewById(N.f2362d);
                q.e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewFindViewById).setText(this.f20110a);
                if (this.f20115f == c.BLUE) {
                    bVar.a().setBackgroundResource(M.f2355e);
                    bVar.b().setImageResource(M.f2356f);
                    bVar.c().setImageResource(M.f2357g);
                    bVar.d().setImageResource(M.f2358h);
                } else {
                    bVar.a().setBackgroundResource(M.f2351a);
                    bVar.b().setImageResource(M.f2352b);
                    bVar.c().setImageResource(M.f2353c);
                    bVar.d().setImageResource(M.f2354d);
                }
                Context context = this.f20112c;
                q.e(context, "null cannot be cast to non-null type android.app.Activity");
                View decorView = ((Activity) context).getWindow().getDecorView();
                q.f(decorView, "window.decorView");
                int width = decorView.getWidth();
                int height = decorView.getHeight();
                e();
                bVar.measure(View.MeasureSpec.makeMeasureSpec(width, androidx.customview.widget.a.INVALID_ID), View.MeasureSpec.makeMeasureSpec(height, androidx.customview.widget.a.INVALID_ID));
                PopupWindow popupWindow = new PopupWindow(bVar, bVar.getMeasuredWidth(), bVar.getMeasuredHeight());
                this.f20114e = popupWindow;
                popupWindow.showAsDropDown((View) this.f20111b.get());
                m();
                if (this.f20116g > 0) {
                    bVar.postDelayed(new Runnable() { // from class: com.facebook.login.widget.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            k.j(this.f20107a);
                        }
                    }, this.f20116g);
                }
                popupWindow.setTouchable(true);
                bVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.login.widget.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        k.k(this.f20108a, view);
                    }
                });
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
