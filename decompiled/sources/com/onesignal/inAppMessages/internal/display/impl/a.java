package com.onesignal.inAppMessages.internal.display.impl;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.AbstractC1099b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends RelativeLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0422a f24363e = new C0422a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f24364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f24365g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f24366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.customview.widget.c f24367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f24369d;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.display.impl.a$a, reason: collision with other inner class name */
    public static final class C0422a {
        public /* synthetic */ C0422a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0422a() {
        }
    }

    public interface b {
        void a();

        void b();

        void onDismiss();
    }

    public static final class c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final C0423a f24370l = new C0423a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f24371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f24372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f24374d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f24375e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f24376f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f24377g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f24378h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f24379i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f24380j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f24381k;

        /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.display.impl.a$c$a, reason: collision with other inner class name */
        public static final class C0423a {
            public /* synthetic */ C0423a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0423a() {
            }
        }

        public final int a() {
            return this.f24381k;
        }

        public final int b() {
            return this.f24379i;
        }

        public final int c() {
            return this.f24377g;
        }

        public final int d() {
            return this.f24373c;
        }

        public final boolean e() {
            return this.f24378h;
        }

        public final int f() {
            return this.f24374d;
        }

        public final int g() {
            return this.f24372b;
        }

        public final int h() {
            return this.f24376f;
        }

        public final int i() {
            return this.f24380j;
        }

        public final int j() {
            return this.f24371a;
        }

        public final void k(int i10) {
            this.f24381k = i10;
        }

        public final void l(int i10) {
            this.f24379i = i10;
        }

        public final void m(int i10) {
            this.f24377g = i10;
        }

        public final void n(int i10) {
            this.f24373c = i10;
        }

        public final void o(boolean z10) {
            this.f24378h = z10;
        }

        public final void p(int i10) {
            this.f24375e = i10;
        }

        public final void q(int i10) {
            this.f24374d = i10;
        }

        public final void r(int i10) {
            this.f24372b = i10;
        }

        public final void s(int i10) {
            this.f24376f = i10;
        }

        public final void t(int i10) {
            this.f24380j = i10;
        }

        public final void u(int i10) {
            this.f24371a = i10;
        }
    }

    public static final class d extends androidx.customview.widget.c.AbstractC0245c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f24382a;

        d() {
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int a(View child, int i10, int i11) {
            q.g(child, "child");
            c cVar = a.this.f24369d;
            q.d(cVar);
            return cVar.f();
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int b(View child, int i10, int i11) {
            q.g(child, "child");
            c cVar = a.this.f24369d;
            q.d(cVar);
            if (cVar.e()) {
                c cVar2 = a.this.f24369d;
                q.d(cVar2);
                return cVar2.g();
            }
            this.f24382a = i10;
            c cVar3 = a.this.f24369d;
            q.d(cVar3);
            if (cVar3.c() == 1) {
                c cVar4 = a.this.f24369d;
                q.d(cVar4);
                if (i10 >= cVar4.d() && a.this.f24366a != null) {
                    b bVar = a.this.f24366a;
                    q.d(bVar);
                    bVar.b();
                }
                c cVar5 = a.this.f24369d;
                q.d(cVar5);
                if (i10 < cVar5.g()) {
                    c cVar6 = a.this.f24369d;
                    q.d(cVar6);
                    return cVar6.g();
                }
            } else {
                c cVar7 = a.this.f24369d;
                q.d(cVar7);
                if (i10 <= cVar7.d() && a.this.f24366a != null) {
                    b bVar2 = a.this.f24366a;
                    q.d(bVar2);
                    bVar2.b();
                }
                c cVar8 = a.this.f24369d;
                q.d(cVar8);
                if (i10 > cVar8.g()) {
                    c cVar9 = a.this.f24369d;
                    q.d(cVar9);
                    return cVar9.g();
                }
            }
            return i10;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x004d  */
        /* JADX WARN: Code duplicated, block: B:12:0x0067  */
        /* JADX WARN: Code duplicated, block: B:17:0x0097  */
        /* JADX WARN: Code duplicated, block: B:19:0x00b1  */
        @Override // androidx.customview.widget.c.AbstractC0245c
        public void l(View releasedChild, float f10, float f11) {
            q.g(releasedChild, "releasedChild");
            c cVar = a.this.f24369d;
            q.d(cVar);
            int iG = cVar.g();
            if (!a.this.f24368c) {
                c cVar2 = a.this.f24369d;
                q.d(cVar2);
                if (cVar2.c() == 1) {
                    int i10 = this.f24382a;
                    c cVar3 = a.this.f24369d;
                    q.d(cVar3);
                    if (i10 <= cVar3.a()) {
                        c cVar4 = a.this.f24369d;
                        q.d(cVar4);
                        if (f11 > cVar4.b()) {
                            c cVar5 = a.this.f24369d;
                            q.d(cVar5);
                            iG = cVar5.i();
                            a.this.f24368c = true;
                            if (a.this.f24366a != null) {
                                b bVar = a.this.f24366a;
                                q.d(bVar);
                                bVar.onDismiss();
                            }
                        }
                    } else {
                        c cVar6 = a.this.f24369d;
                        q.d(cVar6);
                        iG = cVar6.i();
                        a.this.f24368c = true;
                        if (a.this.f24366a != null) {
                            b bVar2 = a.this.f24366a;
                            q.d(bVar2);
                            bVar2.onDismiss();
                        }
                    }
                } else {
                    int i11 = this.f24382a;
                    c cVar7 = a.this.f24369d;
                    q.d(cVar7);
                    if (i11 >= cVar7.a()) {
                        c cVar8 = a.this.f24369d;
                        q.d(cVar8);
                        if (f11 < cVar8.b()) {
                            c cVar9 = a.this.f24369d;
                            q.d(cVar9);
                            iG = cVar9.i();
                            a.this.f24368c = true;
                            if (a.this.f24366a != null) {
                                b bVar3 = a.this.f24366a;
                                q.d(bVar3);
                                bVar3.onDismiss();
                            }
                        }
                    } else {
                        c cVar10 = a.this.f24369d;
                        q.d(cVar10);
                        iG = cVar10.i();
                        a.this.f24368c = true;
                        if (a.this.f24366a != null) {
                            b bVar4 = a.this.f24366a;
                            q.d(bVar4);
                            bVar4.onDismiss();
                        }
                    }
                }
            }
            androidx.customview.widget.c cVar11 = a.this.f24367b;
            q.d(cVar11);
            c cVar12 = a.this.f24369d;
            q.d(cVar12);
            if (cVar11.O(cVar12.f(), iG)) {
                AbstractC1099b0.e0(a.this);
            }
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public boolean m(View child, int i10) {
            q.g(child, "child");
            return true;
        }
    }

    static {
        com.onesignal.common.q qVar = com.onesignal.common.q.f23723a;
        f24364f = qVar.a(28);
        f24365g = qVar.a(64);
    }

    public a(Context context) {
        super(context);
        setClipChildren(false);
        f();
    }

    private final void f() {
        this.f24367b = androidx.customview.widget.c.n(this, 1.0f, new d());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        androidx.customview.widget.c cVar = this.f24367b;
        q.d(cVar);
        if (cVar.m(true)) {
            AbstractC1099b0.e0(this);
        }
    }

    public final void g() {
        this.f24368c = true;
        androidx.customview.widget.c cVar = this.f24367b;
        q.d(cVar);
        int left = getLeft();
        c cVar2 = this.f24369d;
        q.d(cVar2);
        cVar.Q(this, left, cVar2.i());
        AbstractC1099b0.e0(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        b bVar;
        q.g(event, "event");
        if (this.f24368c) {
            return true;
        }
        int action = event.getAction();
        if ((action == 0 || action == 5) && (bVar = this.f24366a) != null) {
            q.d(bVar);
            bVar.a();
        }
        androidx.customview.widget.c cVar = this.f24367b;
        q.d(cVar);
        cVar.F(event);
        return false;
    }

    public final void setListener(b bVar) {
        this.f24366a = bVar;
    }

    public final void setParams(c params) {
        q.g(params, "params");
        this.f24369d = params;
        params.t(params.h() + params.j() + ((Resources.getSystem().getDisplayMetrics().heightPixels - params.h()) - params.j()) + f24365g);
        params.l(com.onesignal.common.q.f23723a.a(3000));
        if (params.c() != 0) {
            params.k((params.h() / 3) + (params.g() * 2));
            return;
        }
        params.t((-params.h()) - f24364f);
        params.l(-params.b());
        params.k(params.i() / 3);
    }
}
