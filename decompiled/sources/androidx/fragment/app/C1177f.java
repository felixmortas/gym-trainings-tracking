package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.C1057b;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1109g0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1177f extends Z {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.fragment.app.f$a */
    static final class a extends Z.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f13918d;

        /* JADX INFO: renamed from: androidx.fragment.app.f$a$a, reason: collision with other inner class name */
        public static final class AnimationAnimationListenerC0256a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Z.d f13919a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f13920b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ View f13921c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f13922d;

            AnimationAnimationListenerC0256a(Z.d dVar, ViewGroup viewGroup, View view, a aVar) {
                this.f13919a = dVar;
                this.f13920b = viewGroup;
                this.f13921c = view;
                this.f13922d = aVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void b(ViewGroup container, View view, a this$0) {
                kotlin.jvm.internal.q.g(container, "$container");
                kotlin.jvm.internal.q.g(this$0, "this$0");
                container.endViewTransition(view);
                this$0.h().a().e(this$0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                kotlin.jvm.internal.q.g(animation, "animation");
                final ViewGroup viewGroup = this.f13920b;
                final View view = this.f13921c;
                final a aVar = this.f13922d;
                viewGroup.post(new Runnable() { // from class: androidx.fragment.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1177f.a.AnimationAnimationListenerC0256a.b(viewGroup, view, aVar);
                    }
                });
                if (I.N0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f13919a + " has ended.");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                kotlin.jvm.internal.q.g(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                kotlin.jvm.internal.q.g(animation, "animation");
                if (I.N0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f13919a + " has reached onAnimationStart.");
                }
            }
        }

        public a(b animationInfo) {
            kotlin.jvm.internal.q.g(animationInfo, "animationInfo");
            this.f13918d = animationInfo;
        }

        @Override // androidx.fragment.app.Z.b
        public void c(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
            Z.d dVarA = this.f13918d.a();
            View view = dVarA.h().mView;
            view.clearAnimation();
            container.endViewTransition(view);
            this.f13918d.a().e(this);
            if (I.N0(2)) {
                Log.v("FragmentManager", "Animation from operation " + dVarA + " has been cancelled.");
            }
        }

        @Override // androidx.fragment.app.Z.b
        public void d(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
            if (this.f13918d.b()) {
                this.f13918d.a().e(this);
                return;
            }
            Context context = container.getContext();
            Z.d dVarA = this.f13918d.a();
            View view = dVarA.h().mView;
            b bVar = this.f13918d;
            kotlin.jvm.internal.q.f(context, "context");
            AbstractC1192v.a aVarC = bVar.c(context);
            if (aVarC == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = aVarC.f13992a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (dVarA.g() != Z.d.b.REMOVED) {
                view.startAnimation(animation);
                this.f13918d.a().e(this);
                return;
            }
            container.startViewTransition(view);
            AbstractC1192v.b bVar2 = new AbstractC1192v.b(animation, container, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC0256a(dVarA, container, view, this));
            view.startAnimation(bVar2);
            if (I.N0(2)) {
                Log.v("FragmentManager", "Animation from operation " + dVarA + " has started.");
            }
        }

        public final b h() {
            return this.f13918d;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$b */
    private static final class b extends C0257f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f13923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f13924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private AbstractC1192v.a f13925d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Z.d operation, boolean z10) {
            super(operation);
            kotlin.jvm.internal.q.g(operation, "operation");
            this.f13923b = z10;
        }

        public final AbstractC1192v.a c(Context context) {
            kotlin.jvm.internal.q.g(context, "context");
            if (this.f13924c) {
                return this.f13925d;
            }
            AbstractC1192v.a aVarB = AbstractC1192v.b(context, a().h(), a().g() == Z.d.b.VISIBLE, this.f13923b);
            this.f13925d = aVarB;
            this.f13924c = true;
            return aVarB;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$c */
    private static final class c extends Z.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f13926d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private AnimatorSet f13927e;

        /* JADX INFO: renamed from: androidx.fragment.app.f$c$a */
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewGroup f13928a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f13929b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f13930c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Z.d f13931d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f13932e;

            a(ViewGroup viewGroup, View view, boolean z10, Z.d dVar, c cVar) {
                this.f13928a = viewGroup;
                this.f13929b = view;
                this.f13930c = z10;
                this.f13931d = dVar;
                this.f13932e = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator anim) {
                kotlin.jvm.internal.q.g(anim, "anim");
                this.f13928a.endViewTransition(this.f13929b);
                if (this.f13930c) {
                    Z.d.b bVarG = this.f13931d.g();
                    View viewToAnimate = this.f13929b;
                    kotlin.jvm.internal.q.f(viewToAnimate, "viewToAnimate");
                    bVarG.b(viewToAnimate, this.f13928a);
                }
                this.f13932e.h().a().e(this.f13932e);
                if (I.N0(2)) {
                    Log.v("FragmentManager", "Animator from operation " + this.f13931d + " has ended.");
                }
            }
        }

        public c(b animatorInfo) {
            kotlin.jvm.internal.q.g(animatorInfo, "animatorInfo");
            this.f13926d = animatorInfo;
        }

        @Override // androidx.fragment.app.Z.b
        public boolean b() {
            return true;
        }

        @Override // androidx.fragment.app.Z.b
        public void c(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
            AnimatorSet animatorSet = this.f13927e;
            if (animatorSet == null) {
                this.f13926d.a().e(this);
                return;
            }
            Z.d dVarA = this.f13926d.a();
            if (!dVarA.m()) {
                animatorSet.end();
            } else if (Build.VERSION.SDK_INT >= 26) {
                e.f13934a.a(animatorSet);
            }
            if (I.N0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Animator from operation ");
                sb2.append(dVarA);
                sb2.append(" has been canceled");
                sb2.append(dVarA.m() ? " with seeking." : ".");
                sb2.append(' ');
                Log.v("FragmentManager", sb2.toString());
            }
        }

        @Override // androidx.fragment.app.Z.b
        public void d(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
            Z.d dVarA = this.f13926d.a();
            AnimatorSet animatorSet = this.f13927e;
            if (animatorSet == null) {
                this.f13926d.a().e(this);
                return;
            }
            animatorSet.start();
            if (I.N0(2)) {
                Log.v("FragmentManager", "Animator from operation " + dVarA + " has started.");
            }
        }

        @Override // androidx.fragment.app.Z.b
        public void e(C1057b backEvent, ViewGroup container) {
            kotlin.jvm.internal.q.g(backEvent, "backEvent");
            kotlin.jvm.internal.q.g(container, "container");
            Z.d dVarA = this.f13926d.a();
            AnimatorSet animatorSet = this.f13927e;
            if (animatorSet == null) {
                this.f13926d.a().e(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !dVarA.h().mTransitioning) {
                return;
            }
            if (I.N0(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + dVarA);
            }
            long jA = d.f13933a.a(animatorSet);
            long jA2 = (long) (backEvent.a() * jA);
            if (jA2 == 0) {
                jA2 = 1;
            }
            if (jA2 == jA) {
                jA2 = jA - 1;
            }
            if (I.N0(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + jA2 + " for Animator " + animatorSet + " on operation " + dVarA);
            }
            e.f13934a.b(animatorSet, jA2);
        }

        @Override // androidx.fragment.app.Z.b
        public void f(ViewGroup container) {
            c cVar;
            kotlin.jvm.internal.q.g(container, "container");
            if (this.f13926d.b()) {
                return;
            }
            Context context = container.getContext();
            b bVar = this.f13926d;
            kotlin.jvm.internal.q.f(context, "context");
            AbstractC1192v.a aVarC = bVar.c(context);
            this.f13927e = aVarC != null ? aVarC.f13993b : null;
            Z.d dVarA = this.f13926d.a();
            Fragment fragmentH = dVarA.h();
            boolean z10 = dVarA.g() == Z.d.b.GONE;
            View view = fragmentH.mView;
            container.startViewTransition(view);
            AnimatorSet animatorSet = this.f13927e;
            if (animatorSet != null) {
                cVar = this;
                animatorSet.addListener(new a(container, view, z10, dVarA, cVar));
            } else {
                cVar = this;
            }
            AnimatorSet animatorSet2 = cVar.f13927e;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        public final b h() {
            return this.f13926d;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$d */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f13933a = new d();

        private d() {
        }

        public final long a(AnimatorSet animatorSet) {
            kotlin.jvm.internal.q.g(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$e */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f13934a = new e();

        private e() {
        }

        public final void a(AnimatorSet animatorSet) {
            kotlin.jvm.internal.q.g(animatorSet, "animatorSet");
            animatorSet.reverse();
        }

        public final void b(AnimatorSet animatorSet, long j10) {
            kotlin.jvm.internal.q.g(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(j10);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$f, reason: collision with other inner class name */
    public static class C0257f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Z.d f13935a;

        public C0257f(Z.d operation) {
            kotlin.jvm.internal.q.g(operation, "operation");
            this.f13935a = operation;
        }

        public final Z.d a() {
            return this.f13935a;
        }

        public final boolean b() {
            View view = this.f13935a.h().mView;
            Z.d.b bVarA = view != null ? Z.d.b.f13884a.a(view) : null;
            Z.d.b bVarG = this.f13935a.g();
            if (bVarA == bVarG) {
                return true;
            }
            Z.d.b bVar = Z.d.b.VISIBLE;
            return (bVarA == bVar || bVarG == bVar) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.fragment.app.f$g */
    static final class g extends Z.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f13936d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Z.d f13937e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Z.d f13938f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final U f13939g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Object f13940h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ArrayList f13941i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final ArrayList f13942j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final p242s.a f13943k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final ArrayList f13944l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final ArrayList f13945m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final p242s.a f13946n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final p242s.a f13947o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final boolean f13948p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final I.e f13949q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Object f13950r;

        /* JADX INFO: renamed from: androidx.fragment.app.f$g$a */
        static final class a extends kotlin.jvm.internal.r implements Function0 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f13952b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object f13953c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ViewGroup viewGroup, Object obj) {
                super(0);
                this.f13952b = viewGroup;
                this.f13953c = obj;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m6invoke();
                return p293vb.H.f36859a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m6invoke() {
                g.this.v().e(this.f13952b, this.f13953c);
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.f$g$b */
        static final class b extends kotlin.jvm.internal.r implements Function0 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f13955b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object f13956c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.J f13957d;

            /* JADX INFO: renamed from: androidx.fragment.app.f$g$b$a */
            static final class a extends kotlin.jvm.internal.r implements Function0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ g f13958a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Object f13959b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ ViewGroup f13960c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(g gVar, Object obj, ViewGroup viewGroup) {
                    super(0);
                    this.f13958a = gVar;
                    this.f13959b = obj;
                    this.f13960c = viewGroup;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void c(g this$0, ViewGroup container) {
                    kotlin.jvm.internal.q.g(this$0, "this$0");
                    kotlin.jvm.internal.q.g(container, "$container");
                    Iterator it = this$0.w().iterator();
                    while (it.hasNext()) {
                        Z.d dVarA = ((h) it.next()).a();
                        View view = dVarA.h().getView();
                        if (view != null) {
                            dVarA.g().b(view, container);
                        }
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void d(g this$0) {
                    kotlin.jvm.internal.q.g(this$0, "this$0");
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "Transition for all operations has completed");
                    }
                    Iterator it = this$0.w().iterator();
                    while (it.hasNext()) {
                        ((h) it.next()).a().e(this$0);
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m8invoke();
                    return p293vb.H.f36859a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m8invoke() {
                    List listW = this.f13958a.w();
                    if (listW == null || !listW.isEmpty()) {
                        Iterator it = listW.iterator();
                        while (it.hasNext()) {
                            if (!((h) it.next()).a().m()) {
                                if (I.N0(2)) {
                                    Log.v("FragmentManager", "Completing animating immediately");
                                }
                                I.e eVar = new I.e();
                                U uV = this.f13958a.v();
                                Fragment fragmentH = ((h) this.f13958a.w().get(0)).a().h();
                                Object obj = this.f13959b;
                                final g gVar = this.f13958a;
                                uV.w(fragmentH, obj, eVar, new Runnable() { // from class: androidx.fragment.app.n
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1177f.g.b.a.d(gVar);
                                    }
                                });
                                eVar.a();
                                return;
                            }
                        }
                    }
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    U uV2 = this.f13958a.v();
                    Object objS = this.f13958a.s();
                    kotlin.jvm.internal.q.d(objS);
                    final g gVar2 = this.f13958a;
                    final ViewGroup viewGroup = this.f13960c;
                    uV2.d(objS, new Runnable() { // from class: androidx.fragment.app.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1177f.g.b.a.c(gVar2, viewGroup);
                        }
                    });
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(ViewGroup viewGroup, Object obj, kotlin.jvm.internal.J j10) {
                super(0);
                this.f13955b = viewGroup;
                this.f13956c = obj;
                this.f13957d = j10;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m7invoke();
                return p293vb.H.f36859a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m7invoke() {
                g gVar = g.this;
                gVar.C(gVar.v().j(this.f13955b, this.f13956c));
                boolean z10 = g.this.s() != null;
                Object obj = this.f13956c;
                ViewGroup viewGroup = this.f13955b;
                if (!z10) {
                    throw new IllegalStateException(("Unable to start transition " + obj + " for container " + viewGroup + com.amazon.a.a.o.c.a.b.f17916a).toString());
                }
                this.f13957d.f30994a = new a(g.this, obj, viewGroup);
                if (I.N0(2)) {
                    Log.v("FragmentManager", "Started executing operations from " + g.this.t() + " to " + g.this.u());
                }
            }
        }

        public g(List transitionInfos, Z.d dVar, Z.d dVar2, U transitionImpl, Object obj, ArrayList sharedElementFirstOutViews, ArrayList sharedElementLastInViews, p242s.a sharedElementNameMapping, ArrayList enteringNames, ArrayList exitingNames, p242s.a firstOutViews, p242s.a lastInViews, boolean z10) {
            kotlin.jvm.internal.q.g(transitionInfos, "transitionInfos");
            kotlin.jvm.internal.q.g(transitionImpl, "transitionImpl");
            kotlin.jvm.internal.q.g(sharedElementFirstOutViews, "sharedElementFirstOutViews");
            kotlin.jvm.internal.q.g(sharedElementLastInViews, "sharedElementLastInViews");
            kotlin.jvm.internal.q.g(sharedElementNameMapping, "sharedElementNameMapping");
            kotlin.jvm.internal.q.g(enteringNames, "enteringNames");
            kotlin.jvm.internal.q.g(exitingNames, "exitingNames");
            kotlin.jvm.internal.q.g(firstOutViews, "firstOutViews");
            kotlin.jvm.internal.q.g(lastInViews, "lastInViews");
            this.f13936d = transitionInfos;
            this.f13937e = dVar;
            this.f13938f = dVar2;
            this.f13939g = transitionImpl;
            this.f13940h = obj;
            this.f13941i = sharedElementFirstOutViews;
            this.f13942j = sharedElementLastInViews;
            this.f13943k = sharedElementNameMapping;
            this.f13944l = enteringNames;
            this.f13945m = exitingNames;
            this.f13946n = firstOutViews;
            this.f13947o = lastInViews;
            this.f13948p = z10;
            this.f13949q = new I.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void A(Z.d operation, g this$0) {
            kotlin.jvm.internal.q.g(operation, "$operation");
            kotlin.jvm.internal.q.g(this$0, "this$0");
            if (I.N0(2)) {
                Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
            }
            operation.e(this$0);
        }

        private final void B(ArrayList arrayList, ViewGroup viewGroup, Function0 function0) {
            S.d(arrayList, 4);
            ArrayList arrayListQ = this.f13939g.q(this.f13942j);
            if (I.N0(2)) {
                Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
                Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
                for (Object sharedElementFirstOutViews : this.f13941i) {
                    kotlin.jvm.internal.q.f(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                    View view = (View) sharedElementFirstOutViews;
                    Log.v("FragmentManager", "View: " + view + " Name: " + AbstractC1099b0.I(view));
                }
                Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
                for (Object sharedElementLastInViews : this.f13942j) {
                    kotlin.jvm.internal.q.f(sharedElementLastInViews, "sharedElementLastInViews");
                    View view2 = (View) sharedElementLastInViews;
                    Log.v("FragmentManager", "View: " + view2 + " Name: " + AbstractC1099b0.I(view2));
                }
            }
            function0.invoke();
            this.f13939g.y(viewGroup, this.f13941i, this.f13942j, arrayListQ, this.f13943k);
            S.d(arrayList, 0);
            this.f13939g.A(this.f13940h, this.f13941i, this.f13942j);
        }

        private final void n(ArrayList arrayList, View view) {
            if (!(view instanceof ViewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (AbstractC1109g0.c(viewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    kotlin.jvm.internal.q.f(child, "child");
                    n(arrayList, child);
                }
            }
        }

        private final p293vb.q o(ViewGroup viewGroup, final Z.d dVar, final Z.d dVar2) {
            dVar = dVar;
            View view = new View(viewGroup.getContext());
            final Rect rect = new Rect();
            Iterator it = this.f13936d.iterator();
            boolean z10 = false;
            View view2 = null;
            while (it.hasNext()) {
                if (((h) it.next()).g() && dVar2 != null && dVar != null && !this.f13943k.isEmpty() && this.f13940h != null) {
                    S.a(dVar.h(), dVar2.h(), this.f13948p, this.f13946n, true);
                    androidx.core.view.L.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1177f.g.p(dVar, dVar2, this);
                        }
                    });
                    this.f13941i.addAll(this.f13946n.values());
                    if (!this.f13945m.isEmpty()) {
                        Object obj = this.f13945m.get(0);
                        kotlin.jvm.internal.q.f(obj, "exitingNames[0]");
                        view2 = (View) this.f13946n.get((String) obj);
                        this.f13939g.v(this.f13940h, view2);
                    }
                    this.f13942j.addAll(this.f13947o.values());
                    if (!this.f13944l.isEmpty()) {
                        Object obj2 = this.f13944l.get(0);
                        kotlin.jvm.internal.q.f(obj2, "enteringNames[0]");
                        final View view3 = (View) this.f13947o.get((String) obj2);
                        if (view3 != null) {
                            final U u10 = this.f13939g;
                            androidx.core.view.L.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.k
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1177f.g.q(u10, view3, rect);
                                }
                            });
                            z10 = true;
                        }
                    }
                    this.f13939g.z(this.f13940h, view, this.f13941i);
                    U u11 = this.f13939g;
                    Object obj3 = this.f13940h;
                    u11.s(obj3, null, null, null, null, obj3, this.f13942j);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.f13936d.iterator();
            Object objP = null;
            Object objP2 = null;
            while (it2.hasNext()) {
                h hVar = (h) it2.next();
                Z.d dVarA = hVar.a();
                z10 = z10;
                Object objH = this.f13939g.h(hVar.f());
                if (objH != null) {
                    final ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = it2;
                    View view4 = dVarA.h().mView;
                    kotlin.jvm.internal.q.f(view4, "operation.fragment.mView");
                    n(arrayList2, view4);
                    if (this.f13940h != null && (dVarA == dVar2 || dVarA == dVar)) {
                        if (dVarA == dVar2) {
                            arrayList2.removeAll(AbstractC2399p.J0(this.f13941i));
                        } else {
                            arrayList2.removeAll(AbstractC2399p.J0(this.f13942j));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.f13939g.a(objH, view);
                    } else {
                        this.f13939g.b(objH, arrayList2);
                        this.f13939g.s(objH, objH, arrayList2, null, null, null, null);
                        if (dVarA.g() == Z.d.b.GONE) {
                            dVarA.q(false);
                            ArrayList arrayList3 = new ArrayList(arrayList2);
                            arrayList3.remove(dVarA.h().mView);
                            this.f13939g.r(objH, dVarA.h().mView, arrayList3);
                            androidx.core.view.L.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1177f.g.r(arrayList2);
                                }
                            });
                        }
                    }
                    if (dVarA.g() == Z.d.b.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z10) {
                            this.f13939g.u(objH, rect);
                        }
                        if (I.N0(2)) {
                            Log.v("FragmentManager", "Entering Transition: " + objH);
                            Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                            for (Object transitioningViews : arrayList2) {
                                kotlin.jvm.internal.q.f(transitioningViews, "transitioningViews");
                                Log.v("FragmentManager", "View: " + ((View) transitioningViews));
                            }
                        }
                    } else {
                        this.f13939g.v(objH, view2);
                        if (I.N0(2)) {
                            Log.v("FragmentManager", "Exiting Transition: " + objH);
                            Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                            for (Object transitioningViews2 : arrayList2) {
                                kotlin.jvm.internal.q.f(transitioningViews2, "transitioningViews");
                                Log.v("FragmentManager", "View: " + ((View) transitioningViews2));
                            }
                        }
                    }
                    if (hVar.h()) {
                        objP = this.f13939g.p(objP, objH, null);
                    } else {
                        objP2 = this.f13939g.p(objP2, objH, null);
                    }
                    it2 = it3;
                }
            }
            Object objO = this.f13939g.o(objP, objP2, this.f13940h);
            if (I.N0(2)) {
                Log.v("FragmentManager", "Final merged transition: " + objO);
            }
            return new p293vb.q(arrayList, objO);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(Z.d dVar, Z.d dVar2, g this$0) {
            kotlin.jvm.internal.q.g(this$0, "this$0");
            S.a(dVar.h(), dVar2.h(), this$0.f13948p, this$0.f13947o, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(U impl, View view, Rect lastInEpicenterRect) {
            kotlin.jvm.internal.q.g(impl, "$impl");
            kotlin.jvm.internal.q.g(lastInEpicenterRect, "$lastInEpicenterRect");
            impl.k(view, lastInEpicenterRect);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(ArrayList transitioningViews) {
            kotlin.jvm.internal.q.g(transitioningViews, "$transitioningViews");
            S.d(transitioningViews, 4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void y(Z.d operation, g this$0) {
            kotlin.jvm.internal.q.g(operation, "$operation");
            kotlin.jvm.internal.q.g(this$0, "this$0");
            if (I.N0(2)) {
                Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
            }
            operation.e(this$0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(kotlin.jvm.internal.J seekCancelLambda) {
            kotlin.jvm.internal.q.g(seekCancelLambda, "$seekCancelLambda");
            Function0 function0 = (Function0) seekCancelLambda.f30994a;
            if (function0 != null) {
                function0.invoke();
            }
        }

        public final void C(Object obj) {
            this.f13950r = obj;
        }

        @Override // androidx.fragment.app.Z.b
        public boolean b() {
            if (!this.f13939g.m()) {
                return false;
            }
            List<h> list = this.f13936d;
            if (list == null || !list.isEmpty()) {
                for (h hVar : list) {
                    if (Build.VERSION.SDK_INT < 34 || hVar.f() == null || !this.f13939g.n(hVar.f())) {
                        return false;
                    }
                }
            }
            Object obj = this.f13940h;
            return obj == null || this.f13939g.n(obj);
        }

        @Override // androidx.fragment.app.Z.b
        public void c(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
            this.f13949q.a();
        }

        @Override // androidx.fragment.app.Z.b
        public void d(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
            if (!container.isLaidOut()) {
                for (h hVar : this.f13936d) {
                    Z.d dVarA = hVar.a();
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Completing operation " + dVarA);
                    }
                    hVar.a().e(this);
                }
                return;
            }
            Object obj = this.f13950r;
            if (obj != null) {
                U u10 = this.f13939g;
                kotlin.jvm.internal.q.d(obj);
                u10.c(obj);
                if (I.N0(2)) {
                    Log.v("FragmentManager", "Ending execution of operations from " + this.f13937e + " to " + this.f13938f);
                    return;
                }
                return;
            }
            p293vb.q qVarO = o(container, this.f13938f, this.f13937e);
            ArrayList arrayList = (ArrayList) qVarO.a();
            Object objB = qVarO.b();
            List list = this.f13936d;
            ArrayList<Z.d> arrayList2 = new ArrayList(AbstractC2399p.u(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((h) it.next()).a());
            }
            for (final Z.d dVar : arrayList2) {
                this.f13939g.w(dVar.h(), objB, this.f13949q, new Runnable() { // from class: androidx.fragment.app.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1177f.g.y(dVar, this);
                    }
                });
            }
            B(arrayList, container, new a(container, objB));
            if (I.N0(2)) {
                Log.v("FragmentManager", "Completed executing operations from " + this.f13937e + " to " + this.f13938f);
            }
        }

        @Override // androidx.fragment.app.Z.b
        public void e(C1057b backEvent, ViewGroup container) {
            kotlin.jvm.internal.q.g(backEvent, "backEvent");
            kotlin.jvm.internal.q.g(container, "container");
            Object obj = this.f13950r;
            if (obj != null) {
                this.f13939g.t(obj, backEvent.a());
            }
        }

        @Override // androidx.fragment.app.Z.b
        public void f(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
            if (!container.isLaidOut()) {
                Iterator it = this.f13936d.iterator();
                while (it.hasNext()) {
                    Z.d dVarA = ((h) it.next()).a();
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Skipping onStart for operation " + dVarA);
                    }
                }
                return;
            }
            if (x() && this.f13940h != null && !b()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + this.f13940h + " between " + this.f13937e + " and " + this.f13938f + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            if (b() && x()) {
                final kotlin.jvm.internal.J j10 = new kotlin.jvm.internal.J();
                p293vb.q qVarO = o(container, this.f13938f, this.f13937e);
                ArrayList arrayList = (ArrayList) qVarO.a();
                Object objB = qVarO.b();
                List list = this.f13936d;
                ArrayList<Z.d> arrayList2 = new ArrayList(AbstractC2399p.u(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((h) it2.next()).a());
                }
                for (final Z.d dVar : arrayList2) {
                    this.f13939g.x(dVar.h(), objB, this.f13949q, new Runnable() { // from class: androidx.fragment.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1177f.g.z(j10);
                        }
                    }, new Runnable() { // from class: androidx.fragment.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1177f.g.A(dVar, this);
                        }
                    });
                }
                B(arrayList, container, new b(container, objB, j10));
            }
        }

        public final Object s() {
            return this.f13950r;
        }

        public final Z.d t() {
            return this.f13937e;
        }

        public final Z.d u() {
            return this.f13938f;
        }

        public final U v() {
            return this.f13939g;
        }

        public final List w() {
            return this.f13936d;
        }

        public final boolean x() {
            List list = this.f13936d;
            if (list != null && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((h) it.next()).a().h().mTransitioning) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$h */
    private static final class h extends C0257f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f13961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f13962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f13963d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Z.d operation, boolean z10, boolean z11) {
            Object returnTransition;
            super(operation);
            kotlin.jvm.internal.q.g(operation, "operation");
            Z.d.b bVarG = operation.g();
            Z.d.b bVar = Z.d.b.VISIBLE;
            if (bVarG == bVar) {
                Fragment fragmentH = operation.h();
                returnTransition = z10 ? fragmentH.getReenterTransition() : fragmentH.getEnterTransition();
            } else {
                Fragment fragmentH2 = operation.h();
                returnTransition = z10 ? fragmentH2.getReturnTransition() : fragmentH2.getExitTransition();
            }
            this.f13961b = returnTransition;
            this.f13962c = operation.g() == bVar ? z10 ? operation.h().getAllowReturnTransitionOverlap() : operation.h().getAllowEnterTransitionOverlap() : true;
            this.f13963d = z11 ? z10 ? operation.h().getSharedElementReturnTransition() : operation.h().getSharedElementEnterTransition() : null;
        }

        private final U d(Object obj) {
            if (obj == null) {
                return null;
            }
            U u10 = S.f13822b;
            if (u10 != null && u10.g(obj)) {
                return u10;
            }
            U u11 = S.f13823c;
            if (u11 != null && u11.g(obj)) {
                return u11;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + a().h() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final U c() {
            U uD = d(this.f13961b);
            U uD2 = d(this.f13963d);
            if (uD == null || uD2 == null || uD == uD2) {
                return uD == null ? uD2 : uD;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + a().h() + " returned Transition " + this.f13961b + " which uses a different Transition  type than its shared element transition " + this.f13963d).toString());
        }

        public final Object e() {
            return this.f13963d;
        }

        public final Object f() {
            return this.f13961b;
        }

        public final boolean g() {
            return this.f13963d != null;
        }

        public final boolean h() {
            return this.f13962c;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$i */
    static final class i extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Collection f13964a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Collection collection) {
            super(1);
            this.f13964a = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Map.Entry entry) {
            kotlin.jvm.internal.q.g(entry, "entry");
            return Boolean.valueOf(AbstractC2399p.V(this.f13964a, AbstractC1099b0.I((View) entry.getValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1177f(ViewGroup container) {
        super(container);
        kotlin.jvm.internal.q.g(container, "container");
    }

    private final void F(List list) {
        ArrayList<b> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC2399p.y(arrayList2, ((b) it.next()).a().f());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        Iterator it2 = list.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            Context context = t().getContext();
            Z.d dVarA = bVar.a();
            kotlin.jvm.internal.q.f(context, "context");
            AbstractC1192v.a aVarC = bVar.c(context);
            if (aVarC != null) {
                if (aVarC.f13993b == null) {
                    arrayList.add(bVar);
                } else {
                    Fragment fragmentH = dVarA.h();
                    if (dVarA.f().isEmpty()) {
                        if (dVarA.g() == Z.d.b.GONE) {
                            dVarA.q(false);
                        }
                        dVarA.b(new c(bVar));
                        z10 = true;
                    } else if (I.N0(2)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragmentH + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        for (b bVar2 : arrayList) {
            Z.d dVarA2 = bVar2.a();
            Fragment fragmentH2 = dVarA2.h();
            if (zIsEmpty) {
                if (!z10) {
                    dVarA2.b(new a(bVar2));
                } else if (I.N0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentH2 + " as Animations cannot run alongside Animators.");
                }
            } else if (I.N0(2)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + fragmentH2 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(C1177f this$0, Z.d operation) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(operation, "$operation");
        this$0.c(operation);
    }

    private final void H(List list, boolean z10, Z.d dVar, Z.d dVar2) {
        Object objB;
        Iterator it;
        ArrayList arrayList;
        p293vb.q qVarA;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!((h) obj).b()) {
                arrayList2.add(obj);
            }
        }
        ArrayList<h> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((h) obj2).c() != null) {
                arrayList3.add(obj2);
            }
        }
        U u10 = null;
        for (h hVar : arrayList3) {
            U uC = hVar.c();
            if (u10 != null && uC != u10) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + hVar.a().h() + " returned Transition " + hVar.f() + " which uses a different Transition type than other Fragments.").toString());
            }
            u10 = uC;
        }
        if (u10 == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        p242s.a aVar = new p242s.a();
        ArrayList<String> arrayList6 = new ArrayList<>();
        ArrayList<String> arrayList7 = new ArrayList<>();
        p242s.a aVar2 = new p242s.a();
        p242s.a aVar3 = new p242s.a();
        ArrayList<String> sharedElementTargetNames = arrayList6;
        Iterator it2 = arrayList3.iterator();
        ArrayList<String> sharedElementSourceNames = arrayList7;
        loop3: while (true) {
            objB = null;
            while (true) {
                if (!it2.hasNext()) {
                    break loop3;
                }
                h hVar2 = (h) it2.next();
                if (hVar2.g() && dVar != null && dVar2 != null) {
                    objB = u10.B(u10.h(hVar2.e()));
                    sharedElementSourceNames = dVar2.h().getSharedElementSourceNames();
                    kotlin.jvm.internal.q.f(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementSourceNames2 = dVar.h().getSharedElementSourceNames();
                    kotlin.jvm.internal.q.f(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames2 = dVar.h().getSharedElementTargetNames();
                    kotlin.jvm.internal.q.f(sharedElementTargetNames2, "firstOut.fragment.sharedElementTargetNames");
                    int size = sharedElementTargetNames2.size();
                    it = it2;
                    int i10 = 0;
                    while (i10 < size) {
                        ArrayList arrayList8 = arrayList3;
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames2.get(i10));
                        int i11 = size;
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i10));
                        }
                        i10++;
                        arrayList3 = arrayList8;
                        size = i11;
                    }
                    arrayList = arrayList3;
                    sharedElementTargetNames = dVar2.h().getSharedElementTargetNames();
                    kotlin.jvm.internal.q.f(sharedElementTargetNames, "lastIn.fragment.sharedElementTargetNames");
                    if (z10) {
                        dVar.h().getEnterTransitionCallback();
                        dVar2.h().getExitTransitionCallback();
                        qVarA = p293vb.w.a(null, null);
                    } else {
                        dVar.h().getExitTransitionCallback();
                        dVar2.h().getEnterTransitionCallback();
                        qVarA = p293vb.w.a(null, null);
                    }
                    android.support.v4.media.session.b.a(qVarA.a());
                    android.support.v4.media.session.b.a(qVarA.b());
                    int i12 = 0;
                    for (int size2 = sharedElementSourceNames.size(); i12 < size2; size2 = size2) {
                        String str = sharedElementSourceNames.get(i12);
                        kotlin.jvm.internal.q.f(str, "exitingNames[i]");
                        String str2 = sharedElementTargetNames.get(i12);
                        kotlin.jvm.internal.q.f(str2, "enteringNames[i]");
                        aVar.put(str, str2);
                        i12++;
                    }
                    if (I.N0(2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        for (Iterator<String> it3 = sharedElementTargetNames.iterator(); it3.hasNext(); it3 = it3) {
                            Log.v("FragmentManager", "Name: " + it3.next());
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        for (Iterator<String> it4 = sharedElementSourceNames.iterator(); it4.hasNext(); it4 = it4) {
                            Log.v("FragmentManager", "Name: " + it4.next());
                        }
                    }
                    View view = dVar.h().mView;
                    kotlin.jvm.internal.q.f(view, "firstOut.fragment.mView");
                    I(aVar2, view);
                    aVar2.n(sharedElementSourceNames);
                    aVar.n(aVar2.keySet());
                    View view2 = dVar2.h().mView;
                    kotlin.jvm.internal.q.f(view2, "lastIn.fragment.mView");
                    I(aVar3, view2);
                    aVar3.n(sharedElementTargetNames);
                    aVar3.n(aVar.values());
                    S.c(aVar, aVar3);
                    Collection collectionKeySet = aVar.keySet();
                    kotlin.jvm.internal.q.f(collectionKeySet, "sharedElementNameMapping.keys");
                    J(aVar2, collectionKeySet);
                    Collection collectionValues = aVar.values();
                    kotlin.jvm.internal.q.f(collectionValues, "sharedElementNameMapping.values");
                    J(aVar3, collectionValues);
                    if (aVar.isEmpty()) {
                        break;
                    }
                } else {
                    it = it2;
                    arrayList = arrayList3;
                }
                it2 = it;
                arrayList3 = arrayList;
            }
            Log.i("FragmentManager", "Ignoring shared elements transition " + objB + " between " + dVar + " and " + dVar2 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
            arrayList4.clear();
            arrayList5.clear();
            it2 = it;
            arrayList3 = arrayList;
        }
        ArrayList arrayList9 = arrayList3;
        if (objB == null) {
            if (arrayList9.isEmpty()) {
                return;
            }
            Iterator it5 = arrayList9.iterator();
            while (it5.hasNext()) {
                if (((h) it5.next()).f() == null) {
                }
            }
            return;
        }
        g gVar = new g(arrayList9, dVar, dVar2, u10, objB, arrayList4, arrayList5, aVar, sharedElementTargetNames, sharedElementSourceNames, aVar2, aVar3, z10);
        Iterator it6 = arrayList9.iterator();
        while (it6.hasNext()) {
            ((h) it6.next()).a().b(gVar);
        }
    }

    private final void I(Map map, View view) {
        String strI = AbstractC1099b0.I(view);
        if (strI != null) {
            map.put(strI, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    kotlin.jvm.internal.q.f(child, "child");
                    I(map, child);
                }
            }
        }
    }

    private final void J(p242s.a aVar, Collection collection) {
        Set entries = aVar.entrySet();
        kotlin.jvm.internal.q.f(entries, "entries");
        AbstractC2399p.I(entries, new i(collection));
    }

    private final void K(List list) {
        Fragment fragmentH = ((Z.d) AbstractC2399p.m0(list)).h();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Z.d dVar = (Z.d) it.next();
            dVar.h().mAnimationInfo.f13656c = fragmentH.mAnimationInfo.f13656c;
            dVar.h().mAnimationInfo.f13657d = fragmentH.mAnimationInfo.f13657d;
            dVar.h().mAnimationInfo.f13658e = fragmentH.mAnimationInfo.f13658e;
            dVar.h().mAnimationInfo.f13659f = fragmentH.mAnimationInfo.f13659f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
    @Override // androidx.fragment.app.Z
    public void d(List operations, boolean z10) {
        Object obj;
        Object next;
        kotlin.jvm.internal.q.g(operations, "operations");
        Iterator it = operations.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Z.d dVar = (Z.d) next;
            Z.d.b.a aVar = Z.d.b.f13884a;
            View view = dVar.h().mView;
            kotlin.jvm.internal.q.f(view, "operation.fragment.mView");
            Z.d.b bVarA = aVar.a(view);
            Z.d.b bVar = Z.d.b.VISIBLE;
            if (bVarA == bVar && dVar.g() != bVar) {
                break;
            }
        }
        Z.d dVar2 = (Z.d) next;
        ListIterator listIterator = operations.listIterator(operations.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            Z.d dVar3 = (Z.d) objPrevious;
            Z.d.b.a aVar2 = Z.d.b.f13884a;
            View view2 = dVar3.h().mView;
            kotlin.jvm.internal.q.f(view2, "operation.fragment.mView");
            Z.d.b bVarA2 = aVar2.a(view2);
            Z.d.b bVar2 = Z.d.b.VISIBLE;
            if (bVarA2 != bVar2 && dVar3.g() == bVar2) {
                obj = objPrevious;
                break;
            }
        }
        Z.d dVar4 = (Z.d) obj;
        if (I.N0(2)) {
            Log.v("FragmentManager", "Executing operations from " + dVar2 + " to " + dVar4);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        K(operations);
        Iterator it2 = operations.iterator();
        while (it2.hasNext()) {
            final Z.d dVar5 = (Z.d) it2.next();
            arrayList.add(new b(dVar5, z10));
            boolean z11 = false;
            if (z10) {
                if (dVar5 == dVar2) {
                    z11 = true;
                }
            } else if (dVar5 == dVar4) {
                z11 = true;
            }
            arrayList2.add(new h(dVar5, z10, z11));
            dVar5.a(new Runnable() { // from class: androidx.fragment.app.d
                @Override // java.lang.Runnable
                public final void run() {
                    C1177f.G(this.f13913a, dVar5);
                }
            });
        }
        H(arrayList2, z10, dVar2, dVar4);
        F(arrayList);
    }
}
