package com.onesignal.inAppMessages.internal.display.impl;

import Tb.AbstractC0928g;
import Tb.J;
import Tb.U;
import Tb.Y;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.q;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p293vb.H;
import p293vb.o;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f24419x = new a(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f24420y = Color.parseColor("#BB000000");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f24421z = q.f23723a.a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f24422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.inAppMessages.internal.d f24423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f24424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f24425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.onesignal.inAppMessages.internal.display.impl.d f24426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Activity f24427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f24428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f24430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f24431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f24432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f24433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.onesignal.inAppMessages.internal.display.impl.j.c f24434m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final double f24435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f24436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f24437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f24438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RelativeLayout f24439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.onesignal.inAppMessages.internal.display.impl.a f24440s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b f24441t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f24442u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f24443v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final h f24444w;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public interface b {
        void a();

        void b();

        void c();
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.display.impl.c$c, reason: collision with other inner class name */
    public /* synthetic */ class C0425c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24445a;

        static {
            int[] iArr = new int[com.onesignal.inAppMessages.internal.display.impl.j.c.values().length];
            try {
                iArr[com.onesignal.inAppMessages.internal.display.impl.j.c.TOP_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.onesignal.inAppMessages.internal.display.impl.j.c.BOTTOM_BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.onesignal.inAppMessages.internal.display.impl.j.c.CENTER_MODAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.onesignal.inAppMessages.internal.display.impl.j.c.FULL_SCREEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f24445a = iArr;
        }
    }

    public static final class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.onesignal.common.threading.d f24447b;

        d(com.onesignal.common.threading.d dVar) {
            this.f24447b = dVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) throws Exception {
            kotlin.jvm.internal.q.g(animation, "animation");
            c.this.z();
            this.f24447b.b();
        }
    }

    public static final class e implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CardView f24448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f24449b;

        e(CardView cardView, c cVar) {
            this.f24448a = cardView;
            this.f24449b = cVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            kotlin.jvm.internal.q.g(animation, "animation");
            if (this.f24449b.f24441t != null) {
                b bVar = this.f24449b.f24441t;
                kotlin.jvm.internal.q.d(bVar);
                bVar.a();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            kotlin.jvm.internal.q.g(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            kotlin.jvm.internal.q.g(animation, "animation");
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24452c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24454e;

        f(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24452c = obj;
            this.f24454e |= androidx.customview.widget.a.INVALID_ID;
            return c.this.F(null, this);
        }
    }

    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24455a;

        g(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return c.this.new g(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((g) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
        
            if (r6.s(r1, r5) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r5.f24455a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p293vb.s.b(r6)
                goto L53
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                p293vb.s.b(r6)
                goto L2c
            L1e:
                p293vb.s.b(r6)
                r5.f24455a = r3
                r3 = 600(0x258, double:2.964E-321)
                java.lang.Object r6 = Tb.U.a(r3, r5)
                if (r6 != r0) goto L2c
                goto L4d
            L2c:
                com.onesignal.inAppMessages.internal.display.impl.c r6 = com.onesignal.inAppMessages.internal.display.impl.c.this
                boolean r6 = com.onesignal.inAppMessages.internal.display.impl.c.k(r6)
                if (r6 == 0) goto L4e
                com.onesignal.inAppMessages.internal.display.impl.c r6 = com.onesignal.inAppMessages.internal.display.impl.c.this
                android.widget.RelativeLayout r6 = com.onesignal.inAppMessages.internal.display.impl.c.m(r6)
                if (r6 == 0) goto L4e
                com.onesignal.inAppMessages.internal.display.impl.c r6 = com.onesignal.inAppMessages.internal.display.impl.c.this
                android.widget.RelativeLayout r1 = com.onesignal.inAppMessages.internal.display.impl.c.m(r6)
                kotlin.jvm.internal.q.d(r1)
                r5.f24455a = r2
                java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.c.a(r6, r1, r5)
                if (r6 != r0) goto L53
            L4d:
                return r0
            L4e:
                com.onesignal.inAppMessages.internal.display.impl.c r6 = com.onesignal.inAppMessages.internal.display.impl.c.this
                com.onesignal.inAppMessages.internal.display.impl.c.c(r6)
            L53:
                vb.H r6 = p293vb.H.f36859a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.c.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class h implements com.onesignal.inAppMessages.internal.display.impl.d.a {
        h() {
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.d.a
        public void a(Boolean bool) {
            if (kotlin.jvm.internal.q.b(bool, Boolean.TRUE)) {
                return;
            }
            com.onesignal.debug.internal.logging.a.d("PopupWindowListener.onDismiss called by the system.", null, 2, null);
            b bVar = c.this.f24441t;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    public static final class i implements com.onesignal.inAppMessages.internal.display.impl.a.b {

        static final class a extends kotlin.coroutines.jvm.internal.l implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f24459a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f24460b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, Ab.d dVar) {
                super(1, dVar);
                this.f24460b = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Ab.d dVar) {
                return new a(this.f24460b, dVar);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Ab.d dVar) {
                return ((a) create(dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Bb.b.e();
                int i10 = this.f24459a;
                if (i10 == 0) {
                    s.b(obj);
                    c cVar = this.f24460b;
                    this.f24459a = 1;
                    if (cVar.I(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                return H.f36859a;
            }
        }

        i() {
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.a.b
        public void a() {
            c.this.f24438q = false;
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.a.b
        public void b() {
            c.this.f24438q = true;
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.a.b
        public void onDismiss() {
            if (c.this.f24441t != null) {
                b bVar = c.this.f24441t;
                kotlin.jvm.internal.q.d(bVar);
                bVar.c();
            }
            com.onesignal.common.threading.c.d(new a(c.this, null));
        }
    }

    static final class j extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24461a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ RelativeLayout.LayoutParams f24463c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ RelativeLayout.LayoutParams f24464d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.onesignal.inAppMessages.internal.display.impl.a.c f24465e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.onesignal.inAppMessages.internal.display.impl.j.c f24466f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2, com.onesignal.inAppMessages.internal.display.impl.a.c cVar, com.onesignal.inAppMessages.internal.display.impl.j.c cVar2, Ab.d dVar) {
            super(2, dVar);
            this.f24463c = layoutParams;
            this.f24464d = layoutParams2;
            this.f24465e = cVar;
            this.f24466f = cVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return c.this.new j(this.f24463c, this.f24464d, this.f24465e, this.f24466f, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((j) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24461a;
            if (i10 == 0) {
                s.b(obj);
                if (c.this.f24422a == null) {
                    return H.f36859a;
                }
                WebView webView = c.this.f24422a;
                kotlin.jvm.internal.q.d(webView);
                webView.setLayoutParams(this.f24463c);
                c cVar = c.this;
                Activity activity = cVar.f24427f;
                kotlin.jvm.internal.q.d(activity);
                cVar.R(activity, this.f24464d, this.f24465e);
                c cVar2 = c.this;
                Activity activity2 = cVar2.f24427f;
                kotlin.jvm.internal.q.d(activity2);
                cVar2.S(activity2);
                c cVar3 = c.this;
                RelativeLayout relativeLayout = cVar3.f24439r;
                kotlin.jvm.internal.q.d(relativeLayout);
                cVar3.E(relativeLayout);
                if (c.this.f24441t != null) {
                    c cVar4 = c.this;
                    com.onesignal.inAppMessages.internal.display.impl.j.c cVar5 = this.f24466f;
                    com.onesignal.inAppMessages.internal.display.impl.a aVar = cVar4.f24440s;
                    kotlin.jvm.internal.q.d(aVar);
                    RelativeLayout relativeLayout2 = c.this.f24439r;
                    kotlin.jvm.internal.q.d(relativeLayout2);
                    cVar4.w(cVar5, aVar, relativeLayout2);
                }
                c cVar6 = c.this;
                this.f24461a = 1;
                if (cVar6.X(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24468b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24470d;

        k(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24468b = obj;
            this.f24470d |= androidx.customview.widget.a.INVALID_ID;
            return c.this.X(this);
        }
    }

    static final class l extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24471a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f24473c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(int i10, Ab.d dVar) {
            super(2, dVar);
            this.f24473c = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return c.this.new l(this.f24473c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((l) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24471a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (c.this.f24422a == null) {
                com.onesignal.debug.internal.logging.a.x("WebView height update skipped, new height will be used once it is displayed.", null, 2, null);
                return H.f36859a;
            }
            WebView webView = c.this.f24422a;
            kotlin.jvm.internal.q.d(webView);
            ViewGroup.LayoutParams layoutParams = webView.getLayoutParams();
            if (layoutParams == null) {
                com.onesignal.debug.internal.logging.a.x("WebView height update skipped because of null layoutParams, new height will be used once it is displayed.", null, 2, null);
                return H.f36859a;
            }
            layoutParams.height = this.f24473c;
            WebView webView2 = c.this.f24422a;
            kotlin.jvm.internal.q.d(webView2);
            webView2.setLayoutParams(layoutParams);
            if (c.this.f24440s != null) {
                com.onesignal.inAppMessages.internal.display.impl.a aVar = c.this.f24440s;
                kotlin.jvm.internal.q.d(aVar);
                c cVar = c.this;
                aVar.setParams(cVar.C(this.f24473c, cVar.J(), c.this.f24424c));
            }
            return H.f36859a;
        }
    }

    public c(WebView webView, com.onesignal.inAppMessages.internal.d messageContent, boolean z10, boolean z11) {
        double dDoubleValue;
        kotlin.jvm.internal.q.g(messageContent, "messageContent");
        this.f24422a = webView;
        this.f24423b = messageContent;
        this.f24424c = z10;
        this.f24425d = z11;
        this.f24428g = -1;
        this.f24429h = messageContent.d();
        q qVar = q.f23723a;
        this.f24430i = qVar.a(24);
        this.f24431j = qVar.a(24);
        this.f24432k = qVar.a(24);
        this.f24433l = qVar.a(24);
        com.onesignal.inAppMessages.internal.display.impl.j.c cVarC = messageContent.c();
        kotlin.jvm.internal.q.d(cVarC);
        this.f24434m = cVarC;
        if (messageContent.b() == null) {
            dDoubleValue = 0.0d;
        } else {
            Double dB = messageContent.b();
            kotlin.jvm.internal.q.d(dB);
            dDoubleValue = dB.doubleValue();
        }
        this.f24435n = dDoubleValue;
        this.f24436o = !cVarC.b();
        this.f24444w = new h();
        P(messageContent);
    }

    private final Animation.AnimationListener A(CardView cardView) {
        return new e(cardView, this);
    }

    private final CardView B(Context context) {
        CardView cardView = new CardView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f24434m == com.onesignal.inAppMessages.internal.display.impl.j.c.FULL_SCREEN ? -1 : -2);
        layoutParams.addRule(13);
        cardView.setLayoutParams(layoutParams);
        if (L(context)) {
            cardView.setCardElevation(0.0f);
        } else {
            cardView.setCardElevation(q.f23723a.a(5));
        }
        cardView.setRadius(q.f23723a.a(8));
        cardView.setClipChildren(false);
        cardView.setClipToPadding(false);
        cardView.setPreventCornerOverlap(false);
        cardView.setCardBackgroundColor(0);
        return cardView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.inAppMessages.internal.display.impl.a.c C(int i10, com.onesignal.inAppMessages.internal.display.impl.j.c cVar, boolean z10) {
        com.onesignal.inAppMessages.internal.display.impl.a.c cVar2 = new com.onesignal.inAppMessages.internal.display.impl.a.c();
        cVar2.q(this.f24431j);
        cVar2.r(this.f24432k);
        cVar2.o(z10);
        cVar2.s(i10);
        cVar2.p(K());
        int i11 = C0425c.f24445a[cVar.ordinal()];
        if (i11 == 1) {
            cVar2.n(this.f24432k - f24421z);
        } else if (i11 == 2) {
            cVar2.u(K() - i10);
            cVar2.n(this.f24433l + f24421z);
        } else if (i11 == 3) {
            int iK = (K() / 2) - (i10 / 2);
            cVar2.n(f24421z + iK);
            cVar2.r(iK);
            cVar2.u(iK);
        } else if (i11 == 4) {
            int iK2 = K() - (this.f24433l + this.f24432k);
            cVar2.s(iK2);
            int iK3 = (K() / 2) - (iK2 / 2);
            cVar2.n(f24421z + iK3);
            cVar2.r(iK3);
            cVar2.u(iK3);
        }
        cVar2.m(cVar == com.onesignal.inAppMessages.internal.display.impl.j.c.TOP_BANNER ? 0 : 1);
        return cVar2;
    }

    private final RelativeLayout.LayoutParams D() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f24428g, -1);
        int i10 = C0425c.f24445a[this.f24434m.ordinal()];
        if (i10 == 1) {
            layoutParams.addRule(10);
            layoutParams.addRule(14);
            return layoutParams;
        }
        if (i10 == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(14);
            return layoutParams;
        }
        if (i10 != 3 && i10 != 4) {
            return layoutParams;
        }
        layoutParams.addRule(13);
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(RelativeLayout relativeLayout) {
        boolean z10 = this.f24436o;
        com.onesignal.inAppMessages.internal.display.impl.d dVar = new com.onesignal.inAppMessages.internal.display.impl.d(relativeLayout, z10 ? -1 : this.f24428g, z10 ? -1 : -2, false, this.f24444w);
        this.f24426e = dVar;
        dVar.setBackgroundDrawable(new ColorDrawable(0));
        com.onesignal.inAppMessages.internal.display.impl.d dVar2 = this.f24426e;
        int i10 = 1;
        if (dVar2 != null) {
            dVar2.setTouchable(true);
        }
        com.onesignal.inAppMessages.internal.display.impl.d dVar3 = this.f24426e;
        if (dVar3 != null) {
            dVar3.setFocusable(!this.f24434m.b());
        }
        com.onesignal.inAppMessages.internal.display.impl.d dVar4 = this.f24426e;
        if (dVar4 != null) {
            dVar4.setClippingEnabled(false);
        }
        if (this.f24436o) {
            i10 = 0;
        } else {
            int i11 = C0425c.f24445a[this.f24434m.ordinal()];
            if (i11 == 1) {
                i10 = 49;
            } else if (i11 == 2) {
                i10 = 81;
            } else if (i11 != 3 && i11 != 4) {
                throw new o();
            }
        }
        int i12 = this.f24423b.g() ? 1000 : 1003;
        com.onesignal.inAppMessages.internal.display.impl.d dVar5 = this.f24426e;
        kotlin.jvm.internal.q.d(dVar5);
        androidx.core.widget.h.b(dVar5, i12);
        com.onesignal.inAppMessages.internal.display.impl.d dVar6 = this.f24426e;
        if (dVar6 != null) {
            Activity activity = this.f24427f;
            kotlin.jvm.internal.q.d(activity);
            dVar6.showAtLocation(activity.getWindow().getDecorView().getRootView(), i10, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (V(r7, r0) == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007d, code lost:
    
        if (r2.F(r7, r0) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(android.app.Activity r7, Ab.d r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.onesignal.inAppMessages.internal.display.impl.c.f
            if (r0 == 0) goto L13
            r0 = r8
            com.onesignal.inAppMessages.internal.display.impl.c$f r0 = (com.onesignal.inAppMessages.internal.display.impl.c.f) r0
            int r1 = r0.f24454e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24454e = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.display.impl.c$f r0 = new com.onesignal.inAppMessages.internal.display.impl.c$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f24452c
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f24454e
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L43
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            p293vb.s.b(r8)
            goto L80
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            java.lang.Object r7 = r0.f24451b
            android.app.Activity r7 = (android.app.Activity) r7
            java.lang.Object r2 = r0.f24450a
            com.onesignal.inAppMessages.internal.display.impl.c r2 = (com.onesignal.inAppMessages.internal.display.impl.c) r2
            p293vb.s.b(r8)
            goto L72
        L43:
            p293vb.s.b(r8)
            goto L5f
        L47:
            p293vb.s.b(r8)
            com.onesignal.common.AndroidUtils r8 = com.onesignal.common.AndroidUtils.f23642a
            boolean r8 = r8.p(r7)
            if (r8 == 0) goto L62
            android.widget.RelativeLayout r8 = r6.f24439r
            if (r8 != 0) goto L62
            r0.f24454e = r5
            java.lang.Object r7 = r6.V(r7, r0)
            if (r7 != r1) goto L5f
            goto L7f
        L5f:
            vb.H r7 = p293vb.H.f36859a
            return r7
        L62:
            r0.f24450a = r6
            r0.f24451b = r7
            r0.f24454e = r4
            r4 = 200(0xc8, double:9.9E-322)
            java.lang.Object r8 = Tb.U.a(r4, r0)
            if (r8 != r1) goto L71
            goto L7f
        L71:
            r2 = r6
        L72:
            r8 = 0
            r0.f24450a = r8
            r0.f24451b = r8
            r0.f24454e = r3
            java.lang.Object r7 = r2.F(r7, r0)
            if (r7 != r1) goto L80
        L7f:
            return r1
        L80:
            vb.H r7 = p293vb.H.f36859a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.c.F(android.app.Activity, Ab.d):java.lang.Object");
    }

    private final void G() {
        this.f24439r = null;
        this.f24440s = null;
        this.f24422a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object I(Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.c(), new g(null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    private final int K() {
        q qVar = q.f23723a;
        Activity activity = this.f24427f;
        kotlin.jvm.internal.q.d(activity);
        return qVar.d(activity);
    }

    private final boolean L(Context context) {
        return AndroidUtils.f23642a.f(context, "com.onesignal.inAppMessageHideDropShadow");
    }

    private final int M() {
        if (this.f24425d) {
            return 0;
        }
        return f24420y;
    }

    private final void P(com.onesignal.inAppMessages.internal.d dVar) {
        this.f24432k = dVar.e() ? q.f23723a.a(24) : 0;
        this.f24433l = dVar.e() ? q.f23723a.a(24) : 0;
        this.f24430i = dVar.f() ? q.f23723a.a(24) : 0;
        this.f24431j = dVar.f() ? q.f23723a.a(24) : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(Context context, RelativeLayout.LayoutParams layoutParams, com.onesignal.inAppMessages.internal.display.impl.a.c cVar) {
        com.onesignal.inAppMessages.internal.display.impl.a aVar = new com.onesignal.inAppMessages.internal.display.impl.a(context);
        this.f24440s = aVar;
        if (layoutParams != null) {
            kotlin.jvm.internal.q.d(aVar);
            aVar.setLayoutParams(layoutParams);
        }
        com.onesignal.inAppMessages.internal.display.impl.a aVar2 = this.f24440s;
        kotlin.jvm.internal.q.d(aVar2);
        aVar2.setParams(cVar);
        com.onesignal.inAppMessages.internal.display.impl.a aVar3 = this.f24440s;
        kotlin.jvm.internal.q.d(aVar3);
        aVar3.setListener(new i());
        WebView webView = this.f24422a;
        kotlin.jvm.internal.q.d(webView);
        if (webView.getParent() != null) {
            WebView webView2 = this.f24422a;
            kotlin.jvm.internal.q.d(webView2);
            ViewParent parent = webView2.getParent();
            kotlin.jvm.internal.q.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeAllViews();
        }
        CardView cardViewB = B(context);
        cardViewB.setTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
        cardViewB.addView(this.f24422a);
        com.onesignal.inAppMessages.internal.display.impl.a aVar4 = this.f24440s;
        kotlin.jvm.internal.q.d(aVar4);
        aVar4.setPadding(this.f24430i, this.f24432k, this.f24431j, this.f24433l);
        com.onesignal.inAppMessages.internal.display.impl.a aVar5 = this.f24440s;
        kotlin.jvm.internal.q.d(aVar5);
        aVar5.setClipChildren(false);
        com.onesignal.inAppMessages.internal.display.impl.a aVar6 = this.f24440s;
        kotlin.jvm.internal.q.d(aVar6);
        aVar6.setClipToPadding(false);
        com.onesignal.inAppMessages.internal.display.impl.a aVar7 = this.f24440s;
        kotlin.jvm.internal.q.d(aVar7);
        aVar7.addView(cardViewB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.f24439r = relativeLayout;
        kotlin.jvm.internal.q.d(relativeLayout);
        relativeLayout.setBackgroundDrawable(new ColorDrawable(0));
        RelativeLayout relativeLayout2 = this.f24439r;
        kotlin.jvm.internal.q.d(relativeLayout2);
        relativeLayout2.setClipChildren(false);
        RelativeLayout relativeLayout3 = this.f24439r;
        kotlin.jvm.internal.q.d(relativeLayout3);
        relativeLayout3.setClipToPadding(false);
        RelativeLayout relativeLayout4 = this.f24439r;
        kotlin.jvm.internal.q.d(relativeLayout4);
        relativeLayout4.addView(this.f24440s);
    }

    private final Object U(com.onesignal.inAppMessages.internal.display.impl.j.c cVar, RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2, com.onesignal.inAppMessages.internal.display.impl.a.c cVar2, Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.c(), new j(layoutParams, layoutParams2, cVar2, cVar, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object X(Ab.d dVar) {
        k kVar;
        c cVar;
        c cVar2;
        if (dVar instanceof k) {
            kVar = (k) dVar;
            int i10 = kVar.f24470d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                kVar.f24470d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                kVar = new k(dVar);
            }
        } else {
            kVar = new k(dVar);
        }
        Object obj = kVar.f24468b;
        Object objE = Bb.b.e();
        int i11 = kVar.f24470d;
        if (i11 != 0) {
            if (i11 == 1) {
                cVar = (c) kVar.f24467a;
                s.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar2 = (c) kVar.f24467a;
                s.b(obj);
            }
            cVar2.f24442u = false;
            return H.f36859a;
        }
        s.b(obj);
        double d10 = this.f24435n;
        if (d10 <= 0.0d || this.f24442u) {
            return H.f36859a;
        }
        this.f24442u = true;
        kVar.f24467a = this;
        kVar.f24470d = 1;
        if (U.a(((long) d10) * ((long) 1000), kVar) != objE) {
            cVar = this;
        }
        return objE;
        if (cVar.f24443v) {
            cVar.f24443v = false;
            return H.f36859a;
        }
        b bVar = cVar.f24441t;
        if (bVar != null) {
            kotlin.jvm.internal.q.d(bVar);
            bVar.c();
        }
        if (cVar.f24427f != null) {
            kVar.f24467a = cVar;
            kVar.f24470d = 2;
            if (cVar.H(kVar) != objE) {
                cVar2 = cVar;
                cVar2.f24442u = false;
            }
            return objE;
        }
        cVar.f24437p = true;
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object s(View view, Ab.d dVar) {
        com.onesignal.common.threading.d dVar2 = new com.onesignal.common.threading.d();
        t(view, 400, M(), 0, new d(dVar2)).start();
        Object objA = dVar2.a(dVar);
        return objA == Bb.b.e() ? objA : H.f36859a;
    }

    private final ValueAnimator t(View view, int i10, int i11, int i12, Animator.AnimatorListener animatorListener) {
        return com.onesignal.inAppMessages.internal.display.impl.g.f24477a.c(view, i10, i11, i12, animatorListener);
    }

    private final void u(View view, int i10, Animation.AnimationListener animationListener) {
        com.onesignal.inAppMessages.internal.display.impl.g.f24477a.b(view, i10 + this.f24433l, 0.0f, 1000, new com.onesignal.inAppMessages.internal.display.impl.h(0.1d, 8.0d), animationListener).start();
    }

    private final void v(View view, View view2, Animation.AnimationListener animationListener, Animator.AnimatorListener animatorListener) {
        Animation animationE = com.onesignal.inAppMessages.internal.display.impl.g.f24477a.e(view, 1000, new com.onesignal.inAppMessages.internal.display.impl.h(0.1d, 8.0d), animationListener);
        ValueAnimator valueAnimatorT = t(view2, 400, 0, M(), animatorListener);
        animationE.start();
        valueAnimatorT.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(com.onesignal.inAppMessages.internal.display.impl.j.c cVar, View view, View view2) {
        kotlin.jvm.internal.q.d(view);
        CardView cardView = (CardView) view.findViewWithTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
        kotlin.jvm.internal.q.d(cardView);
        Animation.AnimationListener animationListenerA = A(cardView);
        int i10 = C0425c.f24445a[cVar.ordinal()];
        if (i10 == 1) {
            WebView webView = this.f24422a;
            kotlin.jvm.internal.q.d(webView);
            x(cardView, webView.getHeight(), animationListenerA);
        } else if (i10 == 2) {
            WebView webView2 = this.f24422a;
            kotlin.jvm.internal.q.d(webView2);
            u(cardView, webView2.getHeight(), animationListenerA);
        } else if (i10 == 3 || i10 == 4) {
            v(view, view2, animationListenerA, null);
        }
    }

    private final void x(View view, int i10, Animation.AnimationListener animationListener) {
        com.onesignal.inAppMessages.internal.display.impl.g.f24477a.b(view, (-i10) - this.f24432k, 0.0f, 1000, new com.onesignal.inAppMessages.internal.display.impl.h(0.1d, 8.0d), animationListener).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        O();
        b bVar = this.f24441t;
        if (bVar != null) {
            bVar.b();
        }
    }

    public final Object H(Ab.d dVar) {
        com.onesignal.inAppMessages.internal.display.impl.a aVar = this.f24440s;
        if (aVar == null) {
            com.onesignal.debug.internal.logging.a.k("No host presenter to trigger dismiss animation, counting as dismissed already", null, 2, null);
            G();
            return H.f36859a;
        }
        kotlin.jvm.internal.q.d(aVar);
        aVar.g();
        Object objI = I(dVar);
        return objI == Bb.b.e() ? objI : H.f36859a;
    }

    public final com.onesignal.inAppMessages.internal.display.impl.j.c J() {
        return this.f24434m;
    }

    public final boolean N() {
        return this.f24438q;
    }

    public final void O() {
        com.onesignal.debug.internal.logging.a.d("InAppMessageView.removeAllViews()", null, 2, null);
        com.onesignal.inAppMessages.internal.display.impl.d dVar = this.f24426e;
        if (dVar != null) {
            dVar.a(Boolean.TRUE);
        }
        if (this.f24442u) {
            this.f24443v = true;
        }
        com.onesignal.inAppMessages.internal.display.impl.a aVar = this.f24440s;
        if (aVar != null) {
            aVar.removeAllViews();
        }
        com.onesignal.inAppMessages.internal.display.impl.d dVar2 = this.f24426e;
        if (dVar2 != null) {
            dVar2.dismiss();
        }
        G();
    }

    public final void Q(b bVar) {
        this.f24441t = bVar;
    }

    public final void T(WebView webView) {
        kotlin.jvm.internal.q.g(webView, "webView");
        this.f24422a = webView;
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
    }

    public final Object V(Activity activity, Ab.d dVar) {
        this.f24427f = activity;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f24429h);
        layoutParams.addRule(13);
        RelativeLayout.LayoutParams layoutParamsD = this.f24436o ? D() : null;
        com.onesignal.inAppMessages.internal.display.impl.j.c cVar = this.f24434m;
        Object objU = U(cVar, layoutParams, layoutParamsD, C(this.f24429h, cVar, this.f24424c), dVar);
        return objU == Bb.b.e() ? objU : H.f36859a;
    }

    public final Object W(Activity activity, Ab.d dVar) {
        Object objF = F(activity, dVar);
        return objF == Bb.b.e() ? objF : H.f36859a;
    }

    public final Object Y(int i10, Ab.d dVar) {
        this.f24429h = i10;
        Object objG = AbstractC0928g.g(Y.c(), new l(i10, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    public String toString() {
        return "InAppMessageView{currentActivity=" + this.f24427f + ", pageWidth=" + this.f24428g + ", pageHeight=" + this.f24429h + ", displayDuration=" + this.f24435n + ", hasBackground=" + this.f24436o + ", shouldDismissWhenActive=" + this.f24437p + ", isDragging=" + this.f24438q + ", disableDragDismiss=" + this.f24424c + ", displayLocation=" + this.f24434m + ", webView=" + this.f24422a + '}';
    }

    public final Object y(Ab.d dVar) {
        if (!this.f24437p) {
            return H.f36859a;
        }
        this.f24437p = false;
        Object objI = I(dVar);
        return objI == Bb.b.e() ? objI : H.f36859a;
    }
}
