package com.facebook.login.widget;

import F4.E;
import F4.EnumC0751e;
import F4.EnumC0766u;
import F4.H;
import F4.P;
import F4.Q;
import F4.S;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.AbstractC1421m;
import com.facebook.AbstractC1507u;
import com.facebook.C1378a;
import com.facebook.InterfaceC1508v;
import com.facebook.M;
import com.facebook.a0;
import com.facebook.r;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import p286v4.A;
import p286v4.C2302e;
import p286v4.C2319w;
import p286v4.Y;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends AbstractC1507u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f20070k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f20071l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b f20072m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f20073n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k.c f20074o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f20075p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f20076q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private k f20077r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AbstractC1421m f20078s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Lazy f20079t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Float f20080u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f20081v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f20082w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r f20083x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p070f.c f20084y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f20068z = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f20067A = f.class.getName();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private EnumC0751e f20085a = EnumC0751e.FRIENDS;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f20086b = AbstractC2399p.k();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private EnumC0766u f20087c = EnumC0766u.NATIVE_WITH_FALLBACK;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f20088d = "rerequest";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private H f20089e = H.FACEBOOK;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f20090f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f20091g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f20092h;

        public final String a() {
            return this.f20088d;
        }

        public final EnumC0751e b() {
            return this.f20085a;
        }

        public final EnumC0766u c() {
            return this.f20087c;
        }

        public final H d() {
            return this.f20089e;
        }

        public final String e() {
            return this.f20091g;
        }

        public final List f() {
            return this.f20086b;
        }

        public final boolean g() {
            return this.f20092h;
        }

        public final boolean h() {
            return this.f20090f;
        }

        public final void i(String str) {
            q.g(str, "<set-?>");
            this.f20088d = str;
        }

        public final void j(EnumC0751e enumC0751e) {
            q.g(enumC0751e, "<set-?>");
            this.f20085a = enumC0751e;
        }

        public final void k(EnumC0766u enumC0766u) {
            q.g(enumC0766u, "<set-?>");
            this.f20087c = enumC0766u;
        }

        public final void l(H h10) {
            q.g(h10, "<set-?>");
            this.f20089e = h10;
        }

        public final void m(String str) {
            this.f20091g = str;
        }

        public final void n(List list) {
            q.g(list, "<set-?>");
            this.f20086b = list;
        }

        public final void o(boolean z10) {
            this.f20092h = z10;
        }
    }

    protected class c implements View.OnClickListener {
        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(E loginManager, DialogInterface dialogInterface, int i10) {
            if (A4.a.c(c.class)) {
                return;
            }
            try {
                q.g(loginManager, "$loginManager");
                loginManager.x();
            } catch (Throwable th) {
                A4.a.b(th, c.class);
            }
        }

        protected E b() {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                E eC = E.f2312j.c();
                eC.G(f.this.getDefaultAudience());
                eC.J(f.this.getLoginBehavior());
                eC.K(c());
                eC.F(f.this.getAuthType());
                eC.I(d());
                eC.N(f.this.getShouldSkipAccountDeduplication());
                eC.L(f.this.getMessengerPageId());
                eC.M(f.this.getResetMessengerState());
                return eC;
            } catch (Throwable th) {
                A4.a.b(th, this);
                return null;
            }
        }

        protected final H c() {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                return H.FACEBOOK;
            } catch (Throwable th) {
                A4.a.b(th, this);
                return null;
            }
        }

        protected final boolean d() {
            A4.a.c(this);
            return false;
        }

        protected final void e() {
            if (A4.a.c(this)) {
                return;
            }
            try {
                E eB = b();
                p070f.c cVar = f.this.f20084y;
                if (cVar != null) {
                    p084g.a aVarA = cVar.a();
                    q.e(aVarA, "null cannot be cast to non-null type com.facebook.login.LoginManager.FacebookLoginActivityResultContract");
                    E.c cVar2 = (E.c) aVarA;
                    r callbackManager = f.this.getCallbackManager();
                    if (callbackManager == null) {
                        callbackManager = new C2302e();
                    }
                    cVar2.f(callbackManager);
                    cVar.b(f.this.getProperties().f());
                    return;
                }
                if (f.this.getFragment() != null) {
                    Fragment fragment = f.this.getFragment();
                    if (fragment != null) {
                        f fVar = f.this;
                        eB.v(fragment, fVar.getProperties().f(), fVar.getLoggerID());
                        return;
                    }
                    return;
                }
                if (f.this.getNativeFragment() == null) {
                    eB.t(f.this.getActivity(), f.this.getProperties().f(), f.this.getLoggerID());
                    return;
                }
                android.app.Fragment nativeFragment = f.this.getNativeFragment();
                if (nativeFragment != null) {
                    f fVar2 = f.this;
                    eB.u(nativeFragment, fVar2.getProperties().f(), fVar2.getLoggerID());
                }
            } catch (Throwable th) {
                A4.a.b(th, this);
            }
        }

        protected final void f(Context context) {
            String string;
            if (A4.a.c(this)) {
                return;
            }
            try {
                q.g(context, "context");
                final E eB = b();
                if (!f.this.f20069j) {
                    eB.x();
                    return;
                }
                String string2 = f.this.getResources().getString(P.f2368d);
                q.f(string2, "resources.getString(R.st…loginview_log_out_action)");
                String string3 = f.this.getResources().getString(P.f2365a);
                q.f(string3, "resources.getString(R.st…_loginview_cancel_action)");
                a0 a0VarB = a0.f19368h.b();
                if ((a0VarB != null ? a0VarB.getName() : null) != null) {
                    N n10 = N.f30998a;
                    String string4 = f.this.getResources().getString(P.f2370f);
                    q.f(string4, "resources.getString(R.st…k_loginview_logged_in_as)");
                    string = String.format(string4, Arrays.copyOf(new Object[]{a0VarB.getName()}, 1));
                    q.f(string, "format(format, *args)");
                } else {
                    string = f.this.getResources().getString(P.f2371g);
                    q.f(string, "{\n          resources.ge…using_facebook)\n        }");
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setMessage(string).setCancelable(true).setPositiveButton(string2, new DialogInterface.OnClickListener() { // from class: com.facebook.login.widget.g
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        f.c.g(eB, dialogInterface, i10);
                    }
                }).setNegativeButton(string3, (DialogInterface.OnClickListener) null);
                builder.create().show();
            } catch (Throwable th) {
                A4.a.b(th, this);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            if (A4.a.c(this)) {
                return;
            }
            try {
                if (A4.a.c(this)) {
                    return;
                }
                try {
                    q.g(v10, "v");
                    f.this.b(v10);
                    C1378a.c cVar = C1378a.f19351l;
                    C1378a c1378aE = cVar.e();
                    boolean zG = cVar.g();
                    if (zG) {
                        Context context = f.this.getContext();
                        q.f(context, "context");
                        f(context);
                    } else {
                        e();
                    }
                    V2.P p10 = new V2.P(f.this.getContext());
                    Bundle bundle = new Bundle();
                    bundle.putInt("logging_in", c1378aE != null ? 0 : 1);
                    bundle.putInt("access_token_expired", zG ? 1 : 0);
                    p10.g("fb_login_view_usage", bundle);
                } catch (Throwable th) {
                    A4.a.b(th, this);
                }
            } catch (Throwable th2) {
                A4.a.b(th2, this);
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.facebook.login.widget.f$d, still in use, count: 1, list:
      (r0v0 com.facebook.login.widget.f$d) from 0x0032: SPUT (r0v0 com.facebook.login.widget.f$d) (LINE:51) com.facebook.login.widget.f.d.d com.facebook.login.widget.f$d
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class d {
        AUTOMATIC("automatic", 0),
        DISPLAY_ALWAYS("display_always", 1),
        NEVER_DISPLAY("never_display", 2);


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final d f20095d = new d("automatic", 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f20094c = new a(null);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final d a(int i10) {
                for (d dVar : d.values()) {
                    if (dVar.c() == i10) {
                        return dVar;
                    }
                }
                return null;
            }

            public final d b() {
                return d.f20095d;
            }

            private a() {
            }
        }

        static {
        }

        private d(String str, int i10) {
            super(str, i);
            this.f20100a = str;
            this.f20101b = i10;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f20099h.clone();
        }

        public final int c() {
            return this.f20101b;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f20100a;
        }
    }

    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20102a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.AUTOMATIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.DISPLAY_ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.NEVER_DISPLAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20102a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.facebook.login.widget.f$f, reason: collision with other inner class name */
    public static final class C0359f extends AbstractC1421m {
        C0359f() {
        }

        @Override // com.facebook.AbstractC1421m
        protected void d(C1378a c1378a, C1378a c1378a2) {
            f.this.F();
            f.this.D();
        }
    }

    static final class g extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f20104a = new g();

        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E invoke() {
            return E.f2312j.c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected f(Context context, AttributeSet attributeSet, int i10, int i11, String analyticsButtonCreatedEventName, String analyticsButtonTappedEventName) {
        super(context, attributeSet, i10, i11, analyticsButtonCreatedEventName, analyticsButtonTappedEventName);
        q.g(context, "context");
        q.g(analyticsButtonCreatedEventName, "analyticsButtonCreatedEventName");
        q.g(analyticsButtonTappedEventName, "analyticsButtonTappedEventName");
        this.f20072m = new b();
        this.f20074o = k.c.BLUE;
        this.f20075p = d.f20094c.b();
        this.f20076q = 6000L;
        this.f20079t = p293vb.k.a(g.f20104a);
        this.f20081v = SetSpanOperation.SPAN_MAX_PRIORITY;
        String string = UUID.randomUUID().toString();
        q.f(string, "randomUUID().toString()");
        this.f20082w = string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(r.a aVar) {
    }

    private final void H(C2319w c2319w) {
        if (A4.a.c(this) || c2319w == null) {
            return;
        }
        try {
            if (c2319w.m() && getVisibility() == 0) {
                x(c2319w.l());
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void t() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            int i10 = e.f20102a[this.f20075p.ordinal()];
            if (i10 == 1) {
                final String strK = Y.K(getContext());
                M.u().execute(new Runnable() { // from class: com.facebook.login.widget.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.u(strK, this);
                    }
                });
            } else {
                if (i10 != 2) {
                    return;
                }
                String string = getResources().getString(P.f2372h);
                q.f(string, "resources.getString(R.st…facebook_tooltip_default)");
                x(string);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(String appId, final f this$0) {
        q.g(appId, "$appId");
        q.g(this$0, "this$0");
        final C2319w c2319wV = A.v(appId, false);
        this$0.getActivity().runOnUiThread(new Runnable() { // from class: com.facebook.login.widget.e
            @Override // java.lang.Runnable
            public final void run() {
                f.v(this.f20065a, c2319wV);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(f this$0, C2319w c2319w) {
        q.g(this$0, "this$0");
        this$0.H(c2319w);
    }

    private final void x(String str) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            k kVar = new k(str, this);
            kVar.h(this.f20074o);
            kVar.g(this.f20076q);
            kVar.i();
            this.f20077r = kVar;
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final int z(String str) {
        if (A4.a.c(this)) {
            return 0;
        }
        try {
            return getCompoundPaddingLeft() + getCompoundDrawablePadding() + f(str) + getCompoundPaddingRight();
        } catch (Throwable th) {
            A4.a.b(th, this);
            return 0;
        }
    }

    protected final void B(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(context, "context");
            d.a aVar = d.f20094c;
            this.f20075p = aVar.b();
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, S.f2396W, i10, i11);
            q.f(typedArrayObtainStyledAttributes, "context\n            .the…efStyleAttr, defStyleRes)");
            try {
                this.f20069j = typedArrayObtainStyledAttributes.getBoolean(S.f2397X, true);
                setLoginText(typedArrayObtainStyledAttributes.getString(S.f2401a0));
                setLogoutText(typedArrayObtainStyledAttributes.getString(S.f2403b0));
                d dVarA = aVar.a(typedArrayObtainStyledAttributes.getInt(S.f2405c0, aVar.b().c()));
                if (dVarA == null) {
                    dVarA = aVar.b();
                }
                this.f20075p = dVarA;
                if (typedArrayObtainStyledAttributes.hasValue(S.f2398Y)) {
                    this.f20080u = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(S.f2398Y, 0.0f));
                }
                int integer = typedArrayObtainStyledAttributes.getInteger(S.f2399Z, SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f20081v = integer;
                int iMax = Math.max(0, integer);
                this.f20081v = iMax;
                this.f20081v = Math.min(SetSpanOperation.SPAN_MAX_PRIORITY, iMax);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void C(r callbackManager, InterfaceC1508v callback) {
        q.g(callbackManager, "callbackManager");
        q.g(callback, "callback");
        ((E) this.f20079t.getValue()).C(callbackManager, callback);
        r rVar = this.f20083x;
        if (rVar == null) {
            this.f20083x = callbackManager;
        } else if (rVar != callbackManager) {
            Log.w(f20067A, "You're registering a callback on the one Facebook login button with two different callback managers. It's almost wrong and may cause unexpected results. Only the first callback manager will be used for handling activity result with androidx.");
        }
    }

    protected final void D() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            setCompoundDrawablesWithIntrinsicBounds(p112i.a.b(getContext(), p233r3.b.f35092a), (Drawable) null, (Drawable) null, (Drawable) null);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    protected final void E() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Float f10 = this.f20080u;
            if (f10 != null) {
                float fFloatValue = f10.floatValue();
                Drawable background = getBackground();
                if (Build.VERSION.SDK_INT >= 29 && (background instanceof StateListDrawable)) {
                    int stateCount = ((StateListDrawable) background).getStateCount();
                    for (int i10 = 0; i10 < stateCount; i10++) {
                        Drawable stateDrawable = ((StateListDrawable) background).getStateDrawable(i10);
                        GradientDrawable gradientDrawable = stateDrawable instanceof GradientDrawable ? (GradientDrawable) stateDrawable : null;
                        if (gradientDrawable != null) {
                            gradientDrawable.setCornerRadius(fFloatValue);
                        }
                    }
                }
                if (background instanceof GradientDrawable) {
                    ((GradientDrawable) background).setCornerRadius(fFloatValue);
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    protected final void F() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Resources resources = getResources();
            if (!isInEditMode() && C1378a.f19351l.g()) {
                String string = this.f20071l;
                if (string == null) {
                    string = resources.getString(P.f2369e);
                }
                setText(string);
                return;
            }
            String str = this.f20070k;
            if (str != null) {
                setText(str);
                return;
            }
            String string2 = resources.getString(getLoginButtonContinueLabel());
            q.f(string2, "resources.getString(loginButtonContinueLabel)");
            int width = getWidth();
            if (width != 0 && z(string2) > width) {
                string2 = resources.getString(P.f2366b);
                q.f(string2, "resources.getString(R.st…_loginview_log_in_button)");
            }
            setText(string2);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    protected final void G() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            getBackground().setAlpha(this.f20081v);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // com.facebook.AbstractC1507u
    protected void c(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(context, "context");
            super.c(context, attributeSet, i10, i11);
            setInternalOnClickListener(getNewLoginClickListener());
            B(context, attributeSet, i10, i11);
            if (isInEditMode()) {
                setBackgroundColor(getResources().getColor(p233r3.a.f35091a));
                setLoginText("Continue with Facebook");
            } else {
                this.f20078s = new C0359f();
            }
            F();
            E();
            G();
            D();
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final String getAuthType() {
        return this.f20072m.a();
    }

    public final r getCallbackManager() {
        return this.f20083x;
    }

    public final EnumC0751e getDefaultAudience() {
        return this.f20072m.b();
    }

    @Override // com.facebook.AbstractC1507u
    protected int getDefaultRequestCode() {
        if (A4.a.c(this)) {
            return 0;
        }
        try {
            return C2302e.c.Login.b();
        } catch (Throwable th) {
            A4.a.b(th, this);
            return 0;
        }
    }

    @Override // com.facebook.AbstractC1507u
    protected int getDefaultStyleResource() {
        return Q.f2373a;
    }

    public final String getLoggerID() {
        return this.f20082w;
    }

    public final EnumC0766u getLoginBehavior() {
        return this.f20072m.c();
    }

    protected final int getLoginButtonContinueLabel() {
        return P.f2367c;
    }

    protected final Lazy getLoginManagerLazy() {
        return this.f20079t;
    }

    public final H getLoginTargetApp() {
        return this.f20072m.d();
    }

    public final String getLoginText() {
        return this.f20070k;
    }

    public final String getLogoutText() {
        return this.f20071l;
    }

    public final String getMessengerPageId() {
        return this.f20072m.e();
    }

    protected c getNewLoginClickListener() {
        return new c();
    }

    public final List<String> getPermissions() {
        return this.f20072m.f();
    }

    protected final b getProperties() {
        return this.f20072m;
    }

    public final boolean getResetMessengerState() {
        return this.f20072m.g();
    }

    public final boolean getShouldSkipAccountDeduplication() {
        return this.f20072m.h();
    }

    public final long getToolTipDisplayTime() {
        return this.f20076q;
    }

    public final d getToolTipMode() {
        return this.f20075p;
    }

    public final k.c getToolTipStyle() {
        return this.f20074o;
    }

    @Override // com.facebook.AbstractC1507u, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            super.onAttachedToWindow();
            if (getContext() instanceof p070f.f) {
                Object context = getContext();
                q.e(context, "null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
                this.f20084y = ((p070f.f) context).getActivityResultRegistry().m("facebook-login", ((E) this.f20079t.getValue()).i(this.f20083x, this.f20082w), new p070f.b() { // from class: com.facebook.login.widget.d
                    @Override // p070f.b
                    public final void a(Object obj) {
                        f.A((r.a) obj);
                    }
                });
            }
            AbstractC1421m abstractC1421m = this.f20078s;
            if (abstractC1421m == null || !abstractC1421m.c()) {
                return;
            }
            abstractC1421m.e();
            F();
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            super.onDetachedFromWindow();
            p070f.c cVar = this.f20084y;
            if (cVar != null) {
                cVar.d();
            }
            AbstractC1421m abstractC1421m = this.f20078s;
            if (abstractC1421m != null) {
                abstractC1421m.f();
            }
            w();
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // com.facebook.AbstractC1507u, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(canvas, "canvas");
            super.onDraw(canvas);
            if (this.f20073n || isInEditMode()) {
                return;
            }
            this.f20073n = true;
            t();
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            super.onLayout(z10, i10, i11, i12, i13);
            try {
                F();
            } catch (Throwable th) {
                th = th;
                A4.a.b(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            int compoundPaddingTop = getCompoundPaddingTop() + ((int) Math.ceil(Math.abs(fontMetrics.top) + Math.abs(fontMetrics.bottom))) + getCompoundPaddingBottom();
            Resources resources = getResources();
            int iY = y(i10);
            String string = this.f20071l;
            if (string == null) {
                string = resources.getString(P.f2369e);
                q.f(string, "resources.getString(R.st…loginview_log_out_button)");
            }
            setMeasuredDimension(View.resolveSize(Math.max(iY, z(string)), i10), compoundPaddingTop);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onVisibilityChanged(View changedView, int i10) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(changedView, "changedView");
            super.onVisibilityChanged(changedView, i10);
            if (i10 != 0) {
                w();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void setAuthType(String value) {
        q.g(value, "value");
        this.f20072m.i(value);
    }

    public final void setDefaultAudience(EnumC0751e value) {
        q.g(value, "value");
        this.f20072m.j(value);
    }

    public final void setLoginBehavior(EnumC0766u value) {
        q.g(value, "value");
        this.f20072m.k(value);
    }

    protected final void setLoginManagerLazy(Lazy lazy) {
        q.g(lazy, "<set-?>");
        this.f20079t = lazy;
    }

    public final void setLoginTargetApp(H value) {
        q.g(value, "value");
        this.f20072m.l(value);
    }

    public final void setLoginText(String str) {
        this.f20070k = str;
        F();
    }

    public final void setLogoutText(String str) {
        this.f20071l = str;
        F();
    }

    public final void setMessengerPageId(String str) {
        this.f20072m.m(str);
    }

    public final void setPermissions(String... permissions) {
        q.g(permissions, "permissions");
        this.f20072m.n(AbstractC2399p.o(Arrays.copyOf(permissions, permissions.length)));
    }

    public final void setPublishPermissions(List<String> permissions) {
        q.g(permissions, "permissions");
        this.f20072m.n(permissions);
    }

    public final void setReadPermissions(List<String> permissions) {
        q.g(permissions, "permissions");
        this.f20072m.n(permissions);
    }

    public final void setResetMessengerState(boolean z10) {
        this.f20072m.o(z10);
    }

    public final void setToolTipDisplayTime(long j10) {
        this.f20076q = j10;
    }

    public final void setToolTipMode(d dVar) {
        q.g(dVar, "<set-?>");
        this.f20075p = dVar;
    }

    public final void setToolTipStyle(k.c cVar) {
        q.g(cVar, "<set-?>");
        this.f20074o = cVar;
    }

    public final void w() {
        k kVar = this.f20077r;
        if (kVar != null) {
            kVar.d();
        }
        this.f20077r = null;
    }

    protected final int y(int i10) {
        if (A4.a.c(this)) {
            return 0;
        }
        try {
            Resources resources = getResources();
            String string = this.f20070k;
            if (string == null) {
                string = resources.getString(P.f2367c);
                int iZ = z(string);
                if (View.resolveSize(iZ, i10) < iZ) {
                    string = resources.getString(P.f2366b);
                }
            }
            return z(string);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return 0;
        }
    }

    public final void setPermissions(List<String> value) {
        q.g(value, "value");
        this.f20072m.n(value);
    }

    public final void setPublishPermissions(String... permissions) {
        q.g(permissions, "permissions");
        this.f20072m.n(AbstractC2399p.o(Arrays.copyOf(permissions, permissions.length)));
    }

    public final void setReadPermissions(String... permissions) {
        q.g(permissions, "permissions");
        this.f20072m.n(AbstractC2399p.o(Arrays.copyOf(permissions, permissions.length)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        this(context, null, 0, 0, "fb_login_button_create", "fb_login_button_did_tap");
        q.g(context, "context");
    }
}
