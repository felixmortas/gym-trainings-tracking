package com.swmansion.rnscreens;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends C1972t {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f26763r = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList f26764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set f26765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f26766j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f26767k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private K f26768l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f26769m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26770n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f26771o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f26772p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f26773q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(InterfaceC1978z interfaceC1978z, r.d dVar) {
            if (dVar == null) {
                dVar = interfaceC1978z.getScreen().getStackAnimation();
            }
            return (Build.VERSION.SDK_INT >= 33 || dVar == r.d.SLIDE_FROM_BOTTOM || dVar == r.d.FADE_FROM_BOTTOM || dVar == r.d.IOS_FROM_RIGHT || dVar == r.d.IOS_FROM_LEFT) && dVar != r.d.NONE;
        }

        private a() {
        }
    }

    private final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Canvas f26774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f26775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f26776c;

        public b() {
        }

        public final void a() {
            B.this.J(this);
            this.f26774a = null;
            this.f26775b = null;
            this.f26776c = 0L;
        }

        public final Canvas b() {
            return this.f26774a;
        }

        public final View c() {
            return this.f26775b;
        }

        public final long d() {
            return this.f26776c;
        }

        public final void e(Canvas canvas) {
            this.f26774a = canvas;
        }

        public final void f(View view) {
            this.f26775b = view;
        }

        public final void g(long j10) {
            this.f26776c = j10;
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f26779b;

        static {
            int[] iArr = new int[r.e.values().length];
            try {
                iArr[r.e.FORM_SHEET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f26778a = iArr;
            int[] iArr2 = new int[r.d.values().length];
            try {
                iArr2[r.d.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[r.d.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[r.d.FADE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[r.d.SLIDE_FROM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[r.d.SLIDE_FROM_LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[r.d.SLIDE_FROM_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[r.d.FADE_FROM_BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[r.d.IOS_FROM_RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[r.d.IOS_FROM_LEFT.ordinal()] = 9;
            } catch (NoSuchFieldError unused10) {
            }
            f26779b = iArr2;
        }
    }

    public B(Context context) {
        super(context);
        this.f26764h = new ArrayList();
        this.f26765i = new HashSet();
        this.f26766j = new ArrayList();
        this.f26767k = new ArrayList();
    }

    private final void E() {
        int surfaceId = UIManagerHelper.getSurfaceId(this);
        Context context = getContext();
        kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new I9.t(surfaceId, getId()));
        }
    }

    private final void F() {
        List<b> list = this.f26767k;
        this.f26767k = new ArrayList();
        for (b bVar : list) {
            bVar.a();
            this.f26766j.add(bVar);
        }
    }

    private final b G() {
        if (this.f26766j.isEmpty()) {
            return new b();
        }
        List list = this.f26766j;
        return (b) list.remove(AbstractC2399p.m(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(InterfaceC1978z interfaceC1978z) {
        r screen;
        if (interfaceC1978z == null || (screen = interfaceC1978z.getScreen()) == null) {
            return;
        }
        screen.bringToFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(b bVar) {
        Canvas canvasB = bVar.b();
        kotlin.jvm.internal.q.d(canvasB);
        super.drawChild(canvasB, bVar.c(), bVar.d());
    }

    private final void K(InterfaceC1978z interfaceC1978z) {
        K k10;
        if (this.f27044a.size() > 1 && interfaceC1978z != null && (k10 = this.f26768l) != null && k10.getScreen().n()) {
            ArrayList arrayList = this.f27044a;
            for (InterfaceC1978z interfaceC1978z2 : AbstractC2399p.M(AbstractC2399p.w0(arrayList, Ob.k.q(0, arrayList.size() - 1)))) {
                interfaceC1978z2.getScreen().d(4);
                if (kotlin.jvm.internal.q.b(interfaceC1978z2, interfaceC1978z)) {
                    break;
                }
            }
        }
        r topScreen = getTopScreen();
        if (topScreen != null) {
            topScreen.d(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.rnscreens.C1972t
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public K c(r screen) {
        kotlin.jvm.internal.q.g(screen, "screen");
        return c.f26778a[screen.getStackPresentation().ordinal()] == 1 ? new J(screen) : new J(screen);
    }

    public final void D(K screenFragment) {
        kotlin.jvm.internal.q.g(screenFragment, "screenFragment");
        this.f26765i.add(screenFragment);
        v();
    }

    public final void I() {
        if (this.f26769m) {
            return;
        }
        E();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.q.g(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (this.f26767k.size() < this.f26772p) {
            this.f26771o = false;
        }
        this.f26772p = this.f26767k.size();
        if (this.f26771o && this.f26767k.size() >= 2) {
            List list = this.f26767k;
            Collections.swap(list, list.size() - 1, this.f26767k.size() - 2);
        }
        F();
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View child, long j10) {
        kotlin.jvm.internal.q.g(canvas, "canvas");
        kotlin.jvm.internal.q.g(child, "child");
        List list = this.f26767k;
        b bVarG = G();
        bVarG.e(canvas);
        bVarG.f(child);
        bVarG.g(j10);
        list.add(bVarG);
        return true;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        kotlin.jvm.internal.q.g(view, "view");
        super.endViewTransition(view);
        if (this.f26769m) {
            this.f26769m = false;
            E();
        }
    }

    public final ArrayList<K> getFragments() {
        return this.f26764h;
    }

    public final boolean getGoingForward() {
        return this.f26773q;
    }

    public final r getRootScreen() {
        Object next;
        r screen;
        Iterator it = this.f27044a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (AbstractC2399p.V(this.f26765i, (InterfaceC1978z) next));
        InterfaceC1978z interfaceC1978z = (InterfaceC1978z) next;
        if (interfaceC1978z == null || (screen = interfaceC1978z.getScreen()) == null) {
            throw new IllegalStateException("[RNScreens] Stack has no root screen set");
        }
        return screen;
    }

    @Override // com.swmansion.rnscreens.C1972t
    public r getTopScreen() {
        K k10 = this.f26768l;
        if (k10 != null) {
            return k10.getScreen();
        }
        return null;
    }

    @Override // com.swmansion.rnscreens.C1972t
    public boolean n(InterfaceC1978z interfaceC1978z) {
        return super.n(interfaceC1978z) && !AbstractC2399p.V(this.f26765i, interfaceC1978z);
    }

    @Override // com.swmansion.rnscreens.C1972t
    protected void p() {
        Iterator it = this.f26764h.iterator();
        while (it.hasNext()) {
            ((K) it.next()).i();
        }
    }

    @Override // com.swmansion.rnscreens.C1972t, android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        kotlin.jvm.internal.q.g(view, "view");
        if (this.f26770n) {
            this.f26770n = false;
            this.f26771o = true;
        }
        super.removeView(view);
    }

    public final void setGoingForward(boolean z10) {
        this.f26773q = z10;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        kotlin.jvm.internal.q.g(view, "view");
        super.startViewTransition(view);
        this.f26769m = true;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x022b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x022d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0246  */
    /* JADX WARN: Code duplicated, block: B:138:0x0269 A[LOOP:4: B:136:0x0263->B:138:0x0269, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x003f A[EDGE_INSN: B:142:0x003f->B:17:0x003f BREAK  A[LOOP:0: B:4:0x0010->B:16:0x003d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x003a A[DONT_INVERT, PHI: r3 r4
      0x003a: PHI (r3v9 com.swmansion.rnscreens.z) = (r3v8 com.swmansion.rnscreens.z), (r3v8 com.swmansion.rnscreens.z), (r3v10 com.swmansion.rnscreens.z) binds: [B:5:0x001c, B:7:0x0028, B:12:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x003a: PHI (r4v3 com.swmansion.rnscreens.z) = (r4v2 com.swmansion.rnscreens.z), (r4v2 com.swmansion.rnscreens.z), (r4v5 com.swmansion.rnscreens.z) binds: [B:5:0x001c, B:7:0x0028, B:12:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x003d A[LOOP:0: B:4:0x0010->B:16:0x003d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    @Override // com.swmansion.rnscreens.C1972t
    public void t() {
        r.d stackAnimation;
        boolean z10;
        r screen;
        ArrayList arrayList;
        r screen2;
        this.f26770n = false;
        int size = this.f27044a.size() - 1;
        final InterfaceC1978z interfaceC1978z = null;
        InterfaceC1978z interfaceC1978z2 = null;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                InterfaceC1978z interfaceC1978zM = m(size);
                if (!AbstractC2399p.V(this.f26765i, interfaceC1978zM) && interfaceC1978zM.getScreen().getActivityState() != r.a.INACTIVE) {
                    if (interfaceC1978z == null) {
                        interfaceC1978z = interfaceC1978zM;
                    } else {
                        interfaceC1978z2 = interfaceC1978zM;
                    }
                    if (!interfaceC1978zM.getScreen().n()) {
                        break;
                    }
                    if (i10 < 0) {
                        break;
                        break;
                    }
                    size = i10;
                } else if (i10 < 0) {
                    break;
                } else {
                    size = i10;
                }
            }
        }
        boolean z11 = true;
        if (AbstractC2399p.V(this.f26764h, interfaceC1978z)) {
            K k10 = this.f26768l;
            if (k10 == null || kotlin.jvm.internal.q.b(k10, interfaceC1978z)) {
                stackAnimation = null;
                z10 = true;
            } else {
                K k11 = this.f26768l;
                stackAnimation = (k11 == null || (screen = k11.getScreen()) == null) ? null : screen.getStackAnimation();
                z10 = false;
            }
        } else {
            K k12 = this.f26768l;
            if (k12 == null || interfaceC1978z == null) {
                if (k12 != null || interfaceC1978z == null) {
                    stackAnimation = null;
                } else {
                    stackAnimation = r.d.NONE;
                    this.f26773q = true;
                }
                z10 = true;
            } else {
                z10 = (k12 != null && this.f27044a.contains(k12)) || (interfaceC1978z.getScreen().getReplaceAnimation() == r.c.PUSH);
                if (z10) {
                    screen2 = interfaceC1978z.getScreen();
                } else {
                    K k13 = this.f26768l;
                    if (k13 == null || (screen2 = k13.getScreen()) == null) {
                        stackAnimation = null;
                    }
                }
                stackAnimation = screen2.getStackAnimation();
            }
        }
        androidx.fragment.app.Q qG = g();
        if (stackAnimation != null) {
            if (z10) {
                switch (c.f26779b[stackAnimation.ordinal()]) {
                    case 1:
                        qG.r(AbstractC1968o.f26944a, AbstractC1968o.f26945b);
                        break;
                    case 2:
                        int i11 = AbstractC1968o.f26960q;
                        qG.r(i11, i11);
                        break;
                    case 3:
                        qG.r(AbstractC1968o.f26949f, AbstractC1968o.f26950g);
                        break;
                    case 4:
                        qG.r(AbstractC1968o.f26966w, AbstractC1968o.f26968y);
                        break;
                    case 5:
                        qG.r(AbstractC1968o.f26965v, AbstractC1968o.f26969z);
                        break;
                    case 6:
                        qG.r(AbstractC1968o.f26964u, AbstractC1968o.f26963t);
                        break;
                    case 7:
                        qG.r(AbstractC1968o.f26948e, AbstractC1968o.f26962s);
                        break;
                    case 8:
                        qG.r(AbstractC1968o.f26959p, AbstractC1968o.f26957n);
                        break;
                    case Spacing.BLOCK /* 9 */:
                        qG.r(AbstractC1968o.f26955l, AbstractC1968o.f26953j);
                        break;
                    default:
                        throw new p293vb.o();
                }
            } else {
                switch (c.f26779b[stackAnimation.ordinal()]) {
                    case 1:
                        qG.r(AbstractC1968o.f26946c, AbstractC1968o.f26947d);
                        break;
                    case 2:
                        int i12 = AbstractC1968o.f26960q;
                        qG.r(i12, i12);
                        break;
                    case 3:
                        qG.r(AbstractC1968o.f26949f, AbstractC1968o.f26950g);
                        break;
                    case 4:
                        qG.r(AbstractC1968o.f26965v, AbstractC1968o.f26969z);
                        break;
                    case 5:
                        qG.r(AbstractC1968o.f26966w, AbstractC1968o.f26968y);
                        break;
                    case 6:
                        qG.r(AbstractC1968o.f26963t, AbstractC1968o.f26967x);
                        break;
                    case 7:
                        qG.r(AbstractC1968o.f26961r, AbstractC1968o.f26951h);
                        break;
                    case 8:
                        qG.r(AbstractC1968o.f26956m, AbstractC1968o.f26958o);
                        break;
                    case Spacing.BLOCK /* 9 */:
                        qG.r(AbstractC1968o.f26952i, AbstractC1968o.f26954k);
                        break;
                    default:
                        throw new p293vb.o();
                }
            }
        }
        this.f26773q = z10;
        if (z10 && interfaceC1978z != null && f26763r.b(interfaceC1978z, stackAnimation) && interfaceC1978z2 == null) {
            this.f26770n = true;
        }
        Iterator it = this.f26764h.iterator();
        kotlin.jvm.internal.q.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.q.f(next, "next(...)");
            K k14 = (K) next;
            if (!this.f27044a.contains(k14) || this.f26765i.contains(k14)) {
                qG.m(k14.c());
            }
        }
        Iterator it2 = this.f27044a.iterator();
        kotlin.jvm.internal.q.f(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next2 = it2.next();
            kotlin.jvm.internal.q.f(next2, "next(...)");
            InterfaceC1978z interfaceC1978z3 = (InterfaceC1978z) next2;
            if (interfaceC1978z3 == interfaceC1978z2) {
                if (interfaceC1978z2 == null && !interfaceC1978z2.c().isAdded()) {
                    Iterator it3 = this.f27044a.iterator();
                    kotlin.jvm.internal.q.f(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        Object next3 = it3.next();
                        kotlin.jvm.internal.q.f(next3, "next(...)");
                        InterfaceC1978z interfaceC1978z4 = (InterfaceC1978z) next3;
                        if (z11) {
                            if (interfaceC1978z4 == interfaceC1978z2) {
                                z11 = false;
                            }
                        }
                        qG.b(getId(), interfaceC1978z4.c()).p(new Runnable() { // from class: com.swmansion.rnscreens.A
                            @Override // java.lang.Runnable
                            public final void run() {
                                B.H(interfaceC1978z);
                            }
                        });
                    }
                } else if (interfaceC1978z != null && !interfaceC1978z.c().isAdded()) {
                    qG.b(getId(), interfaceC1978z.c());
                }
                this.f26768l = interfaceC1978z instanceof K ? (K) interfaceC1978z : null;
                this.f26764h.clear();
                ArrayList arrayList2 = this.f26764h;
                ArrayList<InterfaceC1978z> arrayList3 = this.f27044a;
                arrayList = new ArrayList(AbstractC2399p.u(arrayList3, 10));
                for (InterfaceC1978z interfaceC1978z5 : arrayList3) {
                    kotlin.jvm.internal.q.e(interfaceC1978z5, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragmentWrapper");
                    arrayList.add((K) interfaceC1978z5);
                }
                arrayList2.addAll(arrayList);
                K(interfaceC1978z2);
                qG.j();
            }
            if ((interfaceC1978z3 != interfaceC1978z && !AbstractC2399p.V(this.f26765i, interfaceC1978z3)) || interfaceC1978z3.getScreen().getActivityState() == r.a.INACTIVE) {
                qG.m(interfaceC1978z3.c());
            }
        }
        if (interfaceC1978z2 == null) {
            if (interfaceC1978z != null) {
                qG.b(getId(), interfaceC1978z.c());
            }
        } else if (interfaceC1978z != null) {
            qG.b(getId(), interfaceC1978z.c());
        }
        this.f26768l = interfaceC1978z instanceof K ? (K) interfaceC1978z : null;
        this.f26764h.clear();
        ArrayList arrayList4 = this.f26764h;
        ArrayList<InterfaceC1978z> arrayList5 = this.f27044a;
        arrayList = new ArrayList(AbstractC2399p.u(arrayList5, 10));
        while (r1.hasNext()) {
            kotlin.jvm.internal.q.e(interfaceC1978z5, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragmentWrapper");
            arrayList.add((K) interfaceC1978z5);
        }
        arrayList4.addAll(arrayList);
        K(interfaceC1978z2);
        qG.j();
    }

    @Override // com.swmansion.rnscreens.C1972t
    public void w() {
        this.f26765i.clear();
        super.w();
    }

    @Override // com.swmansion.rnscreens.C1972t
    public void y(int i10) {
        Set set = this.f26765i;
        kotlin.jvm.internal.O.a(set).remove(m(i10));
        super.y(i10);
    }
}
