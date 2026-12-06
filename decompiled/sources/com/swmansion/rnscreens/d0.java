package com.swmansion.rnscreens;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.ReactViewGroup;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends ReactViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f26886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f26887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f26888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f26889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f26890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f26891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f26892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f26893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f26895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e0 f26896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f26898m;

    public enum a {
        NONE,
        WORDS,
        SENTENCES,
        CHARACTERS;


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f26904f = Cb.a.a(a());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f26905a = new d("TEXT", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f26906b = new c("PHONE", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f26907c = new C0512b("NUMBER", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f26908d = new a("EMAIL", 3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ b[] f26909e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f26910f;

        static final class a extends b {
            a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.d0.b
            public int b(a capitalize) {
                kotlin.jvm.internal.q.g(capitalize, "capitalize");
                return 32;
            }
        }

        /* JADX INFO: renamed from: com.swmansion.rnscreens.d0$b$b, reason: collision with other inner class name */
        static final class C0512b extends b {
            C0512b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.d0.b
            public int b(a capitalize) {
                kotlin.jvm.internal.q.g(capitalize, "capitalize");
                return 2;
            }
        }

        static final class c extends b {
            c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.d0.b
            public int b(a capitalize) {
                kotlin.jvm.internal.q.g(capitalize, "capitalize");
                return 3;
            }
        }

        static final class d extends b {

            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f26911a;

                static {
                    int[] iArr = new int[a.values().length];
                    try {
                        iArr[a.NONE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[a.WORDS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[a.SENTENCES.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[a.CHARACTERS.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f26911a = iArr;
                }
            }

            d(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.d0.b
            public int b(a capitalize) {
                kotlin.jvm.internal.q.g(capitalize, "capitalize");
                int i10 = a.f26911a[capitalize.ordinal()];
                if (i10 == 1) {
                    return 1;
                }
                if (i10 == 2) {
                    return 8192;
                }
                if (i10 == 3) {
                    return 16384;
                }
                if (i10 == 4) {
                    return 4096;
                }
                throw new p293vb.o();
            }
        }

        static {
            b[] bVarArrA = a();
            f26909e = bVarArrA;
            f26910f = Cb.a.a(bVarArrA);
        }

        public /* synthetic */ b(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f26905a, f26906b, f26907c, f26908d};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f26909e.clone();
        }

        public abstract int b(a aVar);

        private b(String str, int i10) {
            super(str, i10);
        }
    }

    public static final class c implements SearchView.m {
        c() {
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean a(String str) {
            d0.this.o(str);
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean b(String str) {
            d0.this.p(str);
            return true;
        }
    }

    public d0(ReactContext reactContext) {
        super(reactContext);
        this.f26886a = b.f26905a;
        this.f26887b = a.NONE;
        this.f26892g = "";
        this.f26893h = true;
        this.f26895j = true;
        this.f26898m = UIManagerHelper.getSurfaceId(this);
    }

    private final M getHeaderConfig() {
        ViewParent parent = getParent();
        if (parent instanceof O) {
            return ((O) parent).getConfig();
        }
        return null;
    }

    private final J getScreenStackFragment() {
        M headerConfig = getHeaderConfig();
        if (headerConfig != null) {
            return headerConfig.getScreenFragment();
        }
        return null;
    }

    private final void j() {
        t(new I9.o(this.f26898m, getId()));
        setToolbarElementsVisibility(0);
    }

    private final void k(boolean z10) {
        t(z10 ? new I9.p(this.f26898m, getId()) : new I9.m(this.f26898m, getId()));
    }

    private final void m() {
        t(new I9.q(this.f26898m, getId()));
        setToolbarElementsVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(String str) {
        t(new I9.n(this.f26898m, getId(), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(String str) {
        t(new I9.r(this.f26898m, getId(), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p293vb.H r(d0 d0Var, C1956c newSearchView) {
        J screenStackFragment;
        C1956c c1956cC0;
        kotlin.jvm.internal.q.g(newSearchView, "newSearchView");
        if (d0Var.f26896k == null) {
            d0Var.f26896k = new e0(newSearchView);
        }
        d0Var.x();
        if (d0Var.f26894i && (screenStackFragment = d0Var.getScreenStackFragment()) != null && (c1956cC0 = screenStackFragment.c0()) != null) {
            c1956cC0.r0();
        }
        return p293vb.H.f36859a;
    }

    private final void setSearchViewListeners(SearchView searchView) {
        searchView.setOnQueryTextListener(new c());
        searchView.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.swmansion.rnscreens.a0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                d0.u(this.f26868a, view, z10);
            }
        });
        searchView.setOnCloseListener(new SearchView.l() { // from class: com.swmansion.rnscreens.b0
            @Override // androidx.appcompat.widget.SearchView.l
            public final boolean a() {
                return d0.v(this.f26870a);
            }
        });
        searchView.setOnSearchClickListener(new View.OnClickListener() { // from class: com.swmansion.rnscreens.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d0.w(this.f26881a, view);
            }
        });
    }

    private final void setToolbarElementsVisibility(int i10) {
        M headerConfig = getHeaderConfig();
        int i11 = 0;
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() - 1 : 0;
        if (configSubviewsCount < 0) {
            return;
        }
        while (true) {
            M headerConfig2 = getHeaderConfig();
            O oG = headerConfig2 != null ? headerConfig2.g(i11) : null;
            if ((oG != null ? oG.getType() : null) != O.a.SEARCH_BAR && oG != null) {
                oG.setVisibility(i10);
            }
            if (i11 == configSubviewsCount) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final void t(Event event) {
        Context context = getContext();
        kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(d0 d0Var, View view, boolean z10) {
        d0Var.k(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(d0 d0Var) {
        d0Var.j();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(d0 d0Var, View view) {
        d0Var.m();
    }

    private final void x() {
        J screenStackFragment = getScreenStackFragment();
        C1956c c1956cC0 = screenStackFragment != null ? screenStackFragment.c0() : null;
        if (c1956cC0 != null) {
            if (!this.f26897l) {
                setSearchViewListeners(c1956cC0);
                this.f26897l = true;
            }
            c1956cC0.setInputType(this.f26886a.b(this.f26887b));
            e0 e0Var = this.f26896k;
            if (e0Var != null) {
                e0Var.h(this.f26888c);
            }
            e0 e0Var2 = this.f26896k;
            if (e0Var2 != null) {
                e0Var2.i(this.f26889d);
            }
            e0 e0Var3 = this.f26896k;
            if (e0Var3 != null) {
                e0Var3.e(this.f26890e);
            }
            e0 e0Var4 = this.f26896k;
            if (e0Var4 != null) {
                e0Var4.f(this.f26891f);
            }
            e0 e0Var5 = this.f26896k;
            if (e0Var5 != null) {
                e0Var5.g(this.f26892g, this.f26895j);
            }
            c1956cC0.setOverrideBackAction(this.f26893h);
        }
    }

    public final a getAutoCapitalize() {
        return this.f26887b;
    }

    public final boolean getAutoFocus() {
        return this.f26894i;
    }

    public final Integer getHeaderIconColor() {
        return this.f26890e;
    }

    public final Integer getHintTextColor() {
        return this.f26891f;
    }

    public final b getInputType() {
        return this.f26886a;
    }

    public final String getPlaceholder() {
        return this.f26892g;
    }

    public final boolean getShouldOverrideBackButton() {
        return this.f26893h;
    }

    public final boolean getShouldShowHintSearchIcon() {
        return this.f26895j;
    }

    public final Integer getTextColor() {
        return this.f26888c;
    }

    public final Integer getTintColor() {
        return this.f26889d;
    }

    public final void h() {
        C1956c c1956cC0;
        J screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c1956cC0 = screenStackFragment.c0()) == null) {
            return;
        }
        c1956cC0.clearFocus();
    }

    public final void i() {
        C1956c c1956cC0;
        J screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c1956cC0 = screenStackFragment.c0()) == null) {
            return;
        }
        c1956cC0.q0();
    }

    public final void l() {
        C1956c c1956cC0;
        J screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c1956cC0 = screenStackFragment.c0()) == null) {
            return;
        }
        c1956cC0.r0();
    }

    public final void n(String str) {
        J screenStackFragment;
        C1956c c1956cC0;
        if (str == null || (screenStackFragment = getScreenStackFragment()) == null || (c1956cC0 = screenStackFragment.c0()) == null) {
            return;
        }
        c1956cC0.setText(str);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        J screenStackFragment = getScreenStackFragment();
        if (screenStackFragment != null) {
            screenStackFragment.m0(new Function1() { // from class: com.swmansion.rnscreens.Z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return d0.r(this.f26866a, (C1956c) obj);
                }
            });
        }
    }

    public final void q(boolean z10) {
    }

    public final void s() {
        x();
    }

    public final void setAutoCapitalize(a aVar) {
        kotlin.jvm.internal.q.g(aVar, "<set-?>");
        this.f26887b = aVar;
    }

    public final void setAutoFocus(boolean z10) {
        this.f26894i = z10;
    }

    public final void setHeaderIconColor(Integer num) {
        this.f26890e = num;
    }

    public final void setHintTextColor(Integer num) {
        this.f26891f = num;
    }

    public final void setInputType(b bVar) {
        kotlin.jvm.internal.q.g(bVar, "<set-?>");
        this.f26886a = bVar;
    }

    public final void setPlaceholder(String str) {
        kotlin.jvm.internal.q.g(str, "<set-?>");
        this.f26892g = str;
    }

    public final void setShouldOverrideBackButton(boolean z10) {
        this.f26893h = z10;
    }

    public final void setShouldShowHintSearchIcon(boolean z10) {
        this.f26895j = z10;
    }

    public final void setTextColor(Integer num) {
        this.f26888c = num;
    }

    public final void setTintColor(Integer num) {
        this.f26889d = num;
    }
}
