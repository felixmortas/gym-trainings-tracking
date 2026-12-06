package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C1081k;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.H;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.q0;
import androidx.appcompat.widget.r0;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1123n0;
import androidx.core.view.AbstractC1133t;
import androidx.core.view.AbstractC1135u;
import androidx.core.view.C1119l0;
import androidx.core.view.I;
import androidx.core.view.L0;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1211o;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
class h extends androidx.appcompat.app.g implements androidx.appcompat.view.menu.g.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final p242s.k f10789q0 = new p242s.k();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final boolean f10790r0 = false;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final int[] f10791s0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final boolean f10792t0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final boolean f10793u0 = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f10794A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    ViewGroup f10795B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private TextView f10796C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private View f10797D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f10798E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f10799F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    boolean f10800G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    boolean f10801H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f10802I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    boolean f10803Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    boolean f10804R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f10805S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private u[] f10806T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private u f10807U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f10808V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f10809W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f10810X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    boolean f10811Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private Configuration f10812Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f10813a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f10814b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f10815c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f10816d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private q f10817e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private q f10818f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    boolean f10819g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    int f10820h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Runnable f10821i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Object f10822j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f10823j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Context f10824k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private Rect f10825k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window f10826l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Rect f10827l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private o f10828m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private androidx.appcompat.app.s f10829m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final androidx.appcompat.app.e f10830n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private w f10831n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    AbstractC1068a f10832o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private OnBackInvokedDispatcher f10833o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    MenuInflater f10834p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private OnBackInvokedCallback f10835p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f10836q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private H f10837r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C0219h f10838s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private v f10839t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    androidx.appcompat.view.b f10840u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ActionBarContextView f10841v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    PopupWindow f10842w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Runnable f10843x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    C1119l0 f10844y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f10845z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            if ((hVar.f10820h0 & 1) != 0) {
                hVar.k0(0);
            }
            h hVar2 = h.this;
            if ((hVar2.f10820h0 & 4096) != 0) {
                hVar2.k0(108);
            }
            h hVar3 = h.this;
            hVar3.f10819g0 = false;
            hVar3.f10820h0 = 0;
        }
    }

    class b implements I {
        b() {
        }

        @Override // androidx.core.view.I
        public L0 b(View view, L0 l10) {
            int iL = l10.l();
            int iG1 = h.this.g1(l10, null);
            if (iL != iG1) {
                l10 = l10.q(l10.j(), iG1, l10.k(), l10.i());
            }
            return AbstractC1099b0.Z(view, l10);
        }
    }

    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            h.this.i0();
        }
    }

    class d implements Runnable {

        class a extends AbstractC1123n0 {
            a() {
            }

            @Override // androidx.core.view.InterfaceC1121m0
            public void b(View view) {
                h.this.f10841v.setAlpha(1.0f);
                h.this.f10844y.g(null);
                h.this.f10844y = null;
            }

            @Override // androidx.core.view.AbstractC1123n0, androidx.core.view.InterfaceC1121m0
            public void c(View view) {
                h.this.f10841v.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f10842w.showAtLocation(hVar.f10841v, 55, 0, 0);
            h.this.l0();
            if (!h.this.W0()) {
                h.this.f10841v.setAlpha(1.0f);
                h.this.f10841v.setVisibility(0);
            } else {
                h.this.f10841v.setAlpha(0.0f);
                h hVar2 = h.this;
                hVar2.f10844y = AbstractC1099b0.e(hVar2.f10841v).b(1.0f);
                h.this.f10844y.g(new a());
            }
        }
    }

    class e extends AbstractC1123n0 {
        e() {
        }

        @Override // androidx.core.view.InterfaceC1121m0
        public void b(View view) {
            h.this.f10841v.setAlpha(1.0f);
            h.this.f10844y.g(null);
            h.this.f10844y = null;
        }

        @Override // androidx.core.view.AbstractC1123n0, androidx.core.view.InterfaceC1121m0
        public void c(View view) {
            h.this.f10841v.setVisibility(0);
            if (h.this.f10841v.getParent() instanceof View) {
                AbstractC1099b0.k0((View) h.this.f10841v.getParent());
            }
        }
    }

    private class f implements InterfaceC1069b {
        f() {
        }
    }

    interface g {
        boolean a(int i10);

        View onCreatePanelView(int i10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$h, reason: collision with other inner class name */
    private final class C0219h implements androidx.appcompat.view.menu.m.a {
        C0219h() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(androidx.appcompat.view.menu.g gVar, boolean z10) {
            h.this.b0(gVar);
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean b(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackX0 = h.this.x0();
            if (callbackX0 == null) {
                return true;
            }
            callbackX0.onMenuOpened(108, gVar);
            return true;
        }
    }

    class i implements androidx.appcompat.view.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.appcompat.view.b.a f10854a;

        class a extends AbstractC1123n0 {
            a() {
            }

            @Override // androidx.core.view.InterfaceC1121m0
            public void b(View view) {
                h.this.f10841v.setVisibility(8);
                h hVar = h.this;
                PopupWindow popupWindow = hVar.f10842w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (hVar.f10841v.getParent() instanceof View) {
                    AbstractC1099b0.k0((View) h.this.f10841v.getParent());
                }
                h.this.f10841v.k();
                h.this.f10844y.g(null);
                h hVar2 = h.this;
                hVar2.f10844y = null;
                AbstractC1099b0.k0(hVar2.f10795B);
            }
        }

        public i(androidx.appcompat.view.b.a aVar) {
            this.f10854a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f10854a.a(bVar);
            h hVar = h.this;
            if (hVar.f10842w != null) {
                hVar.f10826l.getDecorView().removeCallbacks(h.this.f10843x);
            }
            h hVar2 = h.this;
            if (hVar2.f10841v != null) {
                hVar2.l0();
                h hVar3 = h.this;
                hVar3.f10844y = AbstractC1099b0.e(hVar3.f10841v).b(0.0f);
                h.this.f10844y.g(new a());
            }
            h hVar4 = h.this;
            androidx.appcompat.app.e eVar = hVar4.f10830n;
            if (eVar != null) {
                eVar.onSupportActionModeFinished(hVar4.f10840u);
            }
            h hVar5 = h.this;
            hVar5.f10840u = null;
            AbstractC1099b0.k0(hVar5.f10795B);
            h.this.e1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f10854a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f10854a.c(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, Menu menu) {
            AbstractC1099b0.k0(h.this.f10795B);
            return this.f10854a.d(bVar, menu);
        }
    }

    static class j {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.densityDpi;
            int i11 = configuration2.densityDpi;
            if (i10 != i11) {
                configuration3.densityDpi = i11;
            }
        }

        static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    static class k {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static I.h b(Configuration configuration) {
            return I.h.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(I.h hVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(hVar.h()));
        }

        static void d(Configuration configuration, I.h hVar) {
            configuration.setLocales(LocaleList.forLanguageTags(hVar.h()));
        }
    }

    static class m {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    static class n {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final h hVar) {
            Objects.requireNonNull(hVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.p
                public final void onBackInvoked() {
                    hVar.F0();
                }
            };
            androidx.appcompat.app.l.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.l.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.k.a(obj2));
        }
    }

    class o extends androidx.appcompat.view.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g f10857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10858c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f10859d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f10860e;

        o(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f10859d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f10859d = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f10858c = true;
                callback.onContentChanged();
            } finally {
                this.f10858c = false;
            }
        }

        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f10860e = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f10860e = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f10859d) {
                return a().dispatchKeyEvent(keyEvent);
            }
            return h.this.j0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || h.this.I0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(g gVar) {
            this.f10857b = gVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            androidx.appcompat.view.f.a aVar = new androidx.appcompat.view.f.a(h.this.f10824k, callback);
            androidx.appcompat.view.b bVarS = h.this.S(aVar);
            if (bVarS != null) {
                return aVar.e(bVarS);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f10858c) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.g)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View viewOnCreatePanelView;
            g gVar = this.f10857b;
            return (gVar == null || (viewOnCreatePanelView = gVar.onCreatePanelView(i10)) == null) ? super.onCreatePanelView(i10) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            h.this.L0(i10);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f10860e) {
                a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                h.this.M0(i10);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar = menu instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menu : null;
            if (i10 == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.a0(true);
            }
            g gVar2 = this.f10857b;
            boolean zOnPreparePanel = gVar2 != null && gVar2.a(i10);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            }
            if (gVar != null) {
                gVar.a0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i10) {
            androidx.appcompat.view.menu.g gVar;
            u uVarV0 = h.this.v0(0, true);
            if (uVarV0 == null || (gVar = uVarV0.f10879j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, gVar, i10);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (h.this.D0() && i10 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    private class p extends q {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f10862c;

        p(Context context) {
            super();
            this.f10862c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.h.q
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.h.q
        public int c() {
            return k.a(this.f10862c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.h.q
        public void d() {
            h.this.f();
        }
    }

    abstract class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f10864a;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                q.this.d();
            }
        }

        q() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f10864a;
            if (broadcastReceiver != null) {
                try {
                    h.this.f10824k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f10864a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f10864a == null) {
                this.f10864a = new a();
            }
            h.this.f10824k.registerReceiver(this.f10864a, intentFilterB);
        }
    }

    private class r extends q {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final B f10867c;

        r(B b10) {
            super();
            this.f10867c = b10;
        }

        @Override // androidx.appcompat.app.h.q
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.h.q
        public int c() {
            return this.f10867c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.h.q
        public void d() {
            h.this.f();
        }
    }

    private static class s {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    private class t extends ContentFrameLayout {
        public t(Context context) {
            super(context);
        }

        private boolean b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return h.this.j0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            h.this.d0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(p112i.a.b(getContext(), i10));
        }
    }

    protected static final class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f10873d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f10874e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f10875f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f10876g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f10877h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f10878i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.g f10879j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.e f10880k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f10881l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f10882m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f10883n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f10884o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f10885p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f10886q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f10887r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f10888s;

        u(int i10) {
            this.f10870a = i10;
        }

        androidx.appcompat.view.menu.n a(androidx.appcompat.view.menu.m.a aVar) {
            if (this.f10879j == null) {
                return null;
            }
            if (this.f10880k == null) {
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(this.f10881l, p098h.g.f28997j);
                this.f10880k = eVar;
                eVar.c(aVar);
                this.f10879j.b(this.f10880k);
            }
            return this.f10880k.j(this.f10876g);
        }

        public boolean b() {
            if (this.f10877h == null) {
                return false;
            }
            return this.f10878i != null || this.f10880k.i().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.e eVar;
            androidx.appcompat.view.menu.g gVar2 = this.f10879j;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.O(this.f10880k);
            }
            this.f10879j = gVar;
            if (gVar == null || (eVar = this.f10880k) == null) {
                return;
            }
            gVar.b(eVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(p098h.a.f28852a, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(p098h.a.f28842C, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(p098h.i.f29023b, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f10881l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(p098h.j.f29269y0);
            this.f10871b = typedArrayObtainStyledAttributes.getResourceId(p098h.j.f29032B0, 0);
            this.f10875f = typedArrayObtainStyledAttributes.getResourceId(p098h.j.f29027A0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final class v implements androidx.appcompat.view.menu.m.a {
        v() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(androidx.appcompat.view.menu.g gVar, boolean z10) {
            androidx.appcompat.view.menu.g gVarD = gVar.D();
            boolean z11 = gVarD != gVar;
            h hVar = h.this;
            if (z11) {
                gVar = gVarD;
            }
            u uVarO0 = hVar.o0(gVar);
            if (uVarO0 != null) {
                if (!z11) {
                    h.this.e0(uVarO0, z10);
                } else {
                    h.this.a0(uVarO0.f10870a, uVarO0, gVarD);
                    h.this.e0(uVarO0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean b(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackX0;
            if (gVar != gVar.D()) {
                return true;
            }
            h hVar = h.this;
            if (!hVar.f10800G || (callbackX0 = hVar.x0()) == null || h.this.f10811Y) {
                return true;
            }
            callbackX0.onMenuOpened(108, gVar);
            return true;
        }
    }

    h(Activity activity, androidx.appcompat.app.e eVar) {
        this(activity, null, eVar, activity);
    }

    private boolean A0(u uVar) {
        uVar.d(q0());
        uVar.f10876g = new t(uVar.f10881l);
        uVar.f10872c = 81;
        return true;
    }

    private boolean B0(u uVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f10824k;
        int i10 = uVar.f10870a;
        if ((i10 == 0 || i10 == 108) && this.f10837r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(p098h.a.f28855d, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(p098h.a.f28856e, typedValue, true);
            } else {
                theme.resolveAttribute(p098h.a.f28856e, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        gVar.R(this);
        uVar.c(gVar);
        return true;
    }

    private void C0(int i10) {
        this.f10820h0 = (1 << i10) | this.f10820h0;
        if (this.f10819g0) {
            return;
        }
        AbstractC1099b0.f0(this.f10826l.getDecorView(), this.f10821i0);
        this.f10819g0 = true;
    }

    private boolean H0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        u uVarV0 = v0(i10, true);
        if (uVarV0.f10884o) {
            return false;
        }
        return R0(uVarV0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean K0(int i10, KeyEvent keyEvent) {
        boolean zR0;
        H h10;
        if (this.f10840u != null) {
            return false;
        }
        boolean zB = true;
        u uVarV0 = v0(i10, true);
        if (i10 != 0 || (h10 = this.f10837r) == null || !h10.a() || ViewConfiguration.get(this.f10824k).hasPermanentMenuKey()) {
            boolean z10 = uVarV0.f10884o;
            if (z10 || uVarV0.f10883n) {
                e0(uVarV0, true);
                zB = z10;
            } else if (uVarV0.f10882m) {
                if (uVarV0.f10887r) {
                    uVarV0.f10882m = false;
                    zR0 = R0(uVarV0, keyEvent);
                } else {
                    zR0 = true;
                }
                if (zR0) {
                    O0(uVarV0, keyEvent);
                } else {
                    zB = false;
                }
            } else {
                zB = false;
            }
        } else if (this.f10837r.e()) {
            zB = this.f10837r.b();
        } else if (this.f10811Y || !R0(uVarV0, keyEvent)) {
            zB = false;
        } else {
            zB = this.f10837r.c();
        }
        if (zB) {
            AudioManager audioManager = (AudioManager) this.f10824k.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return zB;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return zB;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    private void O0(u uVar, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (uVar.f10884o || this.f10811Y) {
            return;
        }
        if (uVar.f10870a == 0 && (this.f10824k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackX0 = x0();
        if (callbackX0 != null && !callbackX0.onMenuOpened(uVar.f10870a, uVar.f10879j)) {
            e0(uVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f10824k.getSystemService("window");
        if (windowManager != null && R0(uVar, keyEvent)) {
            ViewGroup viewGroup = uVar.f10876g;
            if (viewGroup != null && !uVar.f10886q) {
                View view = uVar.f10878i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                uVar.f10883n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, uVar.f10873d, uVar.f10874e, 1002, 8519680, -3);
                layoutParams2.gravity = uVar.f10872c;
                layoutParams2.windowAnimations = uVar.f10875f;
                windowManager.addView(uVar.f10876g, layoutParams2);
                uVar.f10884o = true;
                if (uVar.f10870a == 0) {
                    e1();
                }
            }
            if (viewGroup == null) {
                if (!A0(uVar) || uVar.f10876g == null) {
                    return;
                }
            } else if (uVar.f10886q && viewGroup.getChildCount() > 0) {
                uVar.f10876g.removeAllViews();
            }
            if (!z0(uVar) || !uVar.b()) {
                uVar.f10886q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = uVar.f10877h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            uVar.f10876g.setBackgroundResource(uVar.f10871b);
            ViewParent parent = uVar.f10877h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(uVar.f10877h);
            }
            uVar.f10876g.addView(uVar.f10877h, layoutParams3);
            if (!uVar.f10877h.hasFocus()) {
                uVar.f10877h.requestFocus();
            }
            i10 = -2;
            uVar.f10883n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, uVar.f10873d, uVar.f10874e, 1002, 8519680, -3);
            layoutParams4.gravity = uVar.f10872c;
            layoutParams4.windowAnimations = uVar.f10875f;
            windowManager.addView(uVar.f10876g, layoutParams4);
            uVar.f10884o = true;
            if (uVar.f10870a == 0) {
                e1();
            }
        }
    }

    private boolean Q0(u uVar, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.g gVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((uVar.f10882m || R0(uVar, keyEvent)) && (gVar = uVar.f10879j) != null) {
            zPerformShortcut = gVar.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.f10837r == null) {
            e0(uVar, true);
        }
        return zPerformShortcut;
    }

    private boolean R0(u uVar, KeyEvent keyEvent) {
        H h10;
        H h11;
        H h12;
        if (this.f10811Y) {
            return false;
        }
        if (uVar.f10882m) {
            return true;
        }
        u uVar2 = this.f10807U;
        if (uVar2 != null && uVar2 != uVar) {
            e0(uVar2, false);
        }
        Window.Callback callbackX0 = x0();
        if (callbackX0 != null) {
            uVar.f10878i = callbackX0.onCreatePanelView(uVar.f10870a);
        }
        int i10 = uVar.f10870a;
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (h12 = this.f10837r) != null) {
            h12.f();
        }
        if (uVar.f10878i == null && (!z10 || !(P0() instanceof z))) {
            androidx.appcompat.view.menu.g gVar = uVar.f10879j;
            if (gVar == null || uVar.f10887r) {
                if (gVar == null && (!B0(uVar) || uVar.f10879j == null)) {
                    return false;
                }
                if (z10 && this.f10837r != null) {
                    if (this.f10838s == null) {
                        this.f10838s = new C0219h();
                    }
                    this.f10837r.d(uVar.f10879j, this.f10838s);
                }
                uVar.f10879j.d0();
                if (!callbackX0.onCreatePanelMenu(uVar.f10870a, uVar.f10879j)) {
                    uVar.c(null);
                    if (z10 && (h10 = this.f10837r) != null) {
                        h10.d(null, this.f10838s);
                    }
                    return false;
                }
                uVar.f10887r = false;
            }
            uVar.f10879j.d0();
            Bundle bundle = uVar.f10888s;
            if (bundle != null) {
                uVar.f10879j.P(bundle);
                uVar.f10888s = null;
            }
            if (!callbackX0.onPreparePanel(0, uVar.f10878i, uVar.f10879j)) {
                if (z10 && (h11 = this.f10837r) != null) {
                    h11.d(null, this.f10838s);
                }
                uVar.f10879j.c0();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            uVar.f10885p = z11;
            uVar.f10879j.setQwertyMode(z11);
            uVar.f10879j.c0();
        }
        uVar.f10882m = true;
        uVar.f10883n = false;
        this.f10807U = uVar;
        return true;
    }

    private void S0(boolean z10) {
        H h10 = this.f10837r;
        if (h10 == null || !h10.a() || (ViewConfiguration.get(this.f10824k).hasPermanentMenuKey() && !this.f10837r.g())) {
            u uVarV0 = v0(0, true);
            uVarV0.f10886q = true;
            e0(uVarV0, false);
            O0(uVarV0, null);
            return;
        }
        Window.Callback callbackX0 = x0();
        if (this.f10837r.e() && z10) {
            this.f10837r.b();
            if (this.f10811Y) {
                return;
            }
            callbackX0.onPanelClosed(108, v0(0, true).f10879j);
            return;
        }
        if (callbackX0 == null || this.f10811Y) {
            return;
        }
        if (this.f10819g0 && (this.f10820h0 & 1) != 0) {
            this.f10826l.getDecorView().removeCallbacks(this.f10821i0);
            this.f10821i0.run();
        }
        u uVarV1 = v0(0, true);
        androidx.appcompat.view.menu.g gVar = uVarV1.f10879j;
        if (gVar == null || uVarV1.f10887r || !callbackX0.onPreparePanel(0, uVarV1.f10878i, gVar)) {
            return;
        }
        callbackX0.onMenuOpened(108, uVarV1.f10879j);
        this.f10837r.c();
    }

    private int T0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i10 != 9) {
            return i10;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean U(boolean z10) {
        return V(z10, true);
    }

    private boolean V(boolean z10, boolean z11) {
        if (this.f10811Y) {
            return false;
        }
        int iZ = Z();
        int iE0 = E0(this.f10824k, iZ);
        I.h hVarY = Build.VERSION.SDK_INT < 33 ? Y(this.f10824k) : null;
        if (!z11 && hVarY != null) {
            hVarY = u0(this.f10824k.getResources().getConfiguration());
        }
        boolean zD1 = d1(iE0, hVarY, z10);
        if (iZ == 0) {
            t0(this.f10824k).e();
        } else {
            q qVar = this.f10817e0;
            if (qVar != null) {
                qVar.a();
            }
        }
        if (iZ == 3) {
            s0(this.f10824k).e();
            return zD1;
        }
        q qVar2 = this.f10818f0;
        if (qVar2 != null) {
            qVar2.a();
        }
        return zD1;
    }

    private void W() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f10795B.findViewById(R.id.content);
        View decorView = this.f10826l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f10824k.obtainStyledAttributes(p098h.j.f29269y0);
        typedArrayObtainStyledAttributes.getValue(p098h.j.f29077K0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(p098h.j.f29082L0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(p098h.j.f29067I0)) {
            typedArrayObtainStyledAttributes.getValue(p098h.j.f29067I0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(p098h.j.f29072J0)) {
            typedArrayObtainStyledAttributes.getValue(p098h.j.f29072J0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(p098h.j.f29057G0)) {
            typedArrayObtainStyledAttributes.getValue(p098h.j.f29057G0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(p098h.j.f29062H0)) {
            typedArrayObtainStyledAttributes.getValue(p098h.j.f29062H0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void X(Window window) {
        if (this.f10826l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof o) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        o oVar = new o(callback);
        this.f10828m = oVar;
        window.setCallback(oVar);
        g0 g0VarU = g0.u(this.f10824k, null, f10791s0);
        Drawable drawableH = g0VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        g0VarU.w();
        this.f10826l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f10833o0 != null) {
            return;
        }
        O(null);
    }

    private boolean X0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f10826l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || AbstractC1099b0.R((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int Z() {
        int i10 = this.f10813a0;
        return i10 != -100 ? i10 : androidx.appcompat.app.g.o();
    }

    private void a1() {
        if (this.f10794A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private androidx.appcompat.app.d b1() {
        for (Context baseContext = this.f10824k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.d) {
                return (androidx.appcompat.app.d) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void c0() {
        q qVar = this.f10817e0;
        if (qVar != null) {
            qVar.a();
        }
        q qVar2 = this.f10818f0;
        if (qVar2 != null) {
            qVar2.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c1(Configuration configuration) {
        Activity activity = (Activity) this.f10822j;
        if (activity instanceof InterfaceC1211o) {
            if (((InterfaceC1211o) activity).getLifecycle().b().b(AbstractC1203g.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f10810X || this.f10811Y) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    private boolean d1(int i10, I.h hVar, boolean z10) {
        boolean z11;
        Configuration configurationF0 = f0(this.f10824k, i10, hVar, null, false);
        int iR0 = r0(this.f10824k);
        Configuration configuration = this.f10812Z;
        if (configuration == null) {
            configuration = this.f10824k.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationF0.uiMode & 48;
        I.h hVarU0 = u0(configuration);
        I.h hVarU1 = hVar == null ? null : u0(configurationF0);
        int i13 = i11 != i12 ? 512 : 0;
        if (hVarU1 != null && !hVarU0.equals(hVarU1)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~iR0) & i13) != 0 && z10 && this.f10809W && (f10792t0 || this.f10810X)) {
            Object obj = this.f10822j;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z11 = false;
            } else {
                androidx.core.app.b.t((Activity) this.f10822j);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            f1(i12, hVarU1, (iR0 & i13) == i13, null);
        }
        if (z12) {
            Object obj2 = this.f10822j;
            if (obj2 instanceof androidx.appcompat.app.d) {
                if ((i13 & 512) != 0) {
                    ((androidx.appcompat.app.d) obj2).onNightModeChanged(i10);
                }
                if ((i13 & 4) != 0) {
                    ((androidx.appcompat.app.d) this.f10822j).onLocalesChanged(hVar);
                }
            }
        }
        if (z12 && hVarU1 != null) {
            V0(u0(this.f10824k.getResources().getConfiguration()));
        }
        return z12;
    }

    private Configuration f0(Context context, int i10, I.h hVar, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (hVar != null) {
            U0(configuration2, hVar);
        }
        return configuration2;
    }

    private void f1(int i10, I.h hVar, boolean z10, Configuration configuration) {
        Resources resources = this.f10824k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (hVar != null) {
            U0(configuration2, hVar);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            y.a(resources);
        }
        int i11 = this.f10814b0;
        if (i11 != 0) {
            this.f10824k.setTheme(i11);
            this.f10824k.getTheme().applyStyle(this.f10814b0, true);
        }
        if (z10 && (this.f10822j instanceof Activity)) {
            c1(configuration2);
        }
    }

    private ViewGroup g0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f10824k.obtainStyledAttributes(p098h.j.f29269y0);
        if (!typedArrayObtainStyledAttributes.hasValue(p098h.j.f29042D0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29087M0, false)) {
            I(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29042D0, false)) {
            I(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29047E0, false)) {
            I(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29052F0, false)) {
            I(10);
        }
        this.f10803Q = typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29274z0, false);
        typedArrayObtainStyledAttributes.recycle();
        n0();
        this.f10826l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f10824k);
        if (this.f10804R) {
            viewGroup = this.f10802I ? (ViewGroup) layoutInflaterFrom.inflate(p098h.g.f29002o, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(p098h.g.f29001n, (ViewGroup) null);
        } else if (this.f10803Q) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(p098h.g.f28993f, (ViewGroup) null);
            this.f10801H = false;
            this.f10800G = false;
        } else if (this.f10800G) {
            TypedValue typedValue = new TypedValue();
            this.f10824k.getTheme().resolveAttribute(p098h.a.f28855d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f10824k, typedValue.resourceId) : this.f10824k).inflate(p098h.g.f29003p, (ViewGroup) null);
            H h10 = (H) viewGroup.findViewById(p098h.f.f28978q);
            this.f10837r = h10;
            h10.setWindowCallback(x0());
            if (this.f10801H) {
                this.f10837r.h(109);
            }
            if (this.f10798E) {
                this.f10837r.h(2);
            }
            if (this.f10799F) {
                this.f10837r.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f10800G + ", windowActionBarOverlay: " + this.f10801H + ", android:windowIsFloating: " + this.f10803Q + ", windowActionModeOverlay: " + this.f10802I + ", windowNoTitle: " + this.f10804R + " }");
        }
        AbstractC1099b0.B0(viewGroup, new b());
        if (this.f10837r == null) {
            this.f10796C = (TextView) viewGroup.findViewById(p098h.f.f28958N);
        }
        r0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(p098h.f.f28963b);
        ViewGroup viewGroup2 = (ViewGroup) this.f10826l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f10826l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void h1(View view) {
        view.setBackgroundColor((AbstractC1099b0.L(view) & 8192) != 0 ? androidx.core.content.c.c(this.f10824k, p098h.c.f28880b) : androidx.core.content.c.c(this.f10824k, p098h.c.f28879a));
    }

    private void m0() {
        if (this.f10794A) {
            return;
        }
        this.f10795B = g0();
        CharSequence charSequenceW0 = w0();
        if (!TextUtils.isEmpty(charSequenceW0)) {
            H h10 = this.f10837r;
            if (h10 != null) {
                h10.setWindowTitle(charSequenceW0);
            } else if (P0() != null) {
                P0().x(charSequenceW0);
            } else {
                TextView textView = this.f10796C;
                if (textView != null) {
                    textView.setText(charSequenceW0);
                }
            }
        }
        W();
        N0(this.f10795B);
        this.f10794A = true;
        u uVarV0 = v0(0, false);
        if (this.f10811Y) {
            return;
        }
        if (uVarV0 == null || uVarV0.f10879j == null) {
            C0(108);
        }
    }

    private void n0() {
        if (this.f10826l == null) {
            Object obj = this.f10822j;
            if (obj instanceof Activity) {
                X(((Activity) obj).getWindow());
            }
        }
        if (this.f10826l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration p0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            int i14 = Build.VERSION.SDK_INT;
            l.a(configuration, configuration2, configuration3);
            int i15 = configuration.touchscreen;
            int i16 = configuration2.touchscreen;
            if (i15 != i16) {
                configuration3.touchscreen = i16;
            }
            int i17 = configuration.keyboard;
            int i18 = configuration2.keyboard;
            if (i17 != i18) {
                configuration3.keyboard = i18;
            }
            int i19 = configuration.keyboardHidden;
            int i20 = configuration2.keyboardHidden;
            if (i19 != i20) {
                configuration3.keyboardHidden = i20;
            }
            int i21 = configuration.navigation;
            int i22 = configuration2.navigation;
            if (i21 != i22) {
                configuration3.navigation = i22;
            }
            int i23 = configuration.navigationHidden;
            int i24 = configuration2.navigationHidden;
            if (i23 != i24) {
                configuration3.navigationHidden = i24;
            }
            int i25 = configuration.orientation;
            int i26 = configuration2.orientation;
            if (i25 != i26) {
                configuration3.orientation = i26;
            }
            int i27 = configuration.screenLayout & 15;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 15)) {
                configuration3.screenLayout |= i28 & 15;
            }
            int i29 = configuration.screenLayout & 192;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 192)) {
                configuration3.screenLayout |= i30 & 192;
            }
            int i31 = configuration.screenLayout & 48;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 48)) {
                configuration3.screenLayout |= i32 & 48;
            }
            int i33 = configuration.screenLayout & 768;
            int i34 = configuration2.screenLayout;
            if (i33 != (i34 & 768)) {
                configuration3.screenLayout |= i34 & 768;
            }
            if (i14 >= 26) {
                m.a(configuration, configuration2, configuration3);
            }
            int i35 = configuration.uiMode & 15;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 15)) {
                configuration3.uiMode |= i36 & 15;
            }
            int i37 = configuration.uiMode & 48;
            int i38 = configuration2.uiMode;
            if (i37 != (i38 & 48)) {
                configuration3.uiMode |= i38 & 48;
            }
            int i39 = configuration.screenWidthDp;
            int i40 = configuration2.screenWidthDp;
            if (i39 != i40) {
                configuration3.screenWidthDp = i40;
            }
            int i41 = configuration.screenHeightDp;
            int i42 = configuration2.screenHeightDp;
            if (i41 != i42) {
                configuration3.screenHeightDp = i42;
            }
            int i43 = configuration.smallestScreenWidthDp;
            int i44 = configuration2.smallestScreenWidthDp;
            if (i43 != i44) {
                configuration3.smallestScreenWidthDp = i44;
            }
            j.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int r0(Context context) {
        if (!this.f10816d0 && (this.f10822j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f10822j.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.f10815c0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.f10815c0 = 0;
            }
        }
        this.f10816d0 = true;
        return this.f10815c0;
    }

    private q s0(Context context) {
        if (this.f10818f0 == null) {
            this.f10818f0 = new p(context);
        }
        return this.f10818f0;
    }

    private q t0(Context context) {
        if (this.f10817e0 == null) {
            this.f10817e0 = new r(B.a(context));
        }
        return this.f10817e0;
    }

    private void y0() {
        m0();
        if (this.f10800G && this.f10832o == null) {
            Object obj = this.f10822j;
            if (obj instanceof Activity) {
                this.f10832o = new C((Activity) this.f10822j, this.f10801H);
            } else if (obj instanceof Dialog) {
                this.f10832o = new C((Dialog) this.f10822j);
            }
            AbstractC1068a abstractC1068a = this.f10832o;
            if (abstractC1068a != null) {
                abstractC1068a.r(this.f10823j0);
            }
        }
    }

    private boolean z0(u uVar) {
        View view = uVar.f10878i;
        if (view != null) {
            uVar.f10877h = view;
            return true;
        }
        if (uVar.f10879j == null) {
            return false;
        }
        if (this.f10839t == null) {
            this.f10839t = new v();
        }
        View view2 = (View) uVar.a(this.f10839t);
        uVar.f10877h = view2;
        return view2 != null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.g
    public void A() {
        if (this.f10822j instanceof Activity) {
            androidx.appcompat.app.g.G(this);
        }
        if (this.f10819g0) {
            this.f10826l.getDecorView().removeCallbacks(this.f10821i0);
        }
        this.f10811Y = true;
        if (this.f10813a0 != -100) {
            Object obj = this.f10822j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f10789q0.put(this.f10822j.getClass().getName(), Integer.valueOf(this.f10813a0));
            } else {
                f10789q0.remove(this.f10822j.getClass().getName());
            }
        } else {
            f10789q0.remove(this.f10822j.getClass().getName());
        }
        AbstractC1068a abstractC1068a = this.f10832o;
        if (abstractC1068a != null) {
            abstractC1068a.n();
        }
        c0();
    }

    @Override // androidx.appcompat.app.g
    public void B(Bundle bundle) {
        m0();
    }

    @Override // androidx.appcompat.app.g
    public void C() {
        AbstractC1068a abstractC1068aU = u();
        if (abstractC1068aU != null) {
            abstractC1068aU.v(true);
        }
    }

    @Override // androidx.appcompat.app.g
    public void D(Bundle bundle) {
    }

    public boolean D0() {
        return this.f10845z;
    }

    @Override // androidx.appcompat.app.g
    public void E() {
        V(true, false);
    }

    int E0(Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return t0(context).c();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return s0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i10;
    }

    @Override // androidx.appcompat.app.g
    public void F() {
        AbstractC1068a abstractC1068aU = u();
        if (abstractC1068aU != null) {
            abstractC1068aU.v(false);
        }
    }

    boolean F0() {
        boolean z10 = this.f10808V;
        this.f10808V = false;
        u uVarV0 = v0(0, false);
        if (uVarV0 != null && uVarV0.f10884o) {
            if (!z10) {
                e0(uVarV0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f10840u;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        AbstractC1068a abstractC1068aU = u();
        return abstractC1068aU != null && abstractC1068aU.h();
    }

    boolean G0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.f10808V = (keyEvent.getFlags() & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
        } else if (i10 == 82) {
            H0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public boolean I(int i10) {
        int iT0 = T0(i10);
        if (this.f10804R && iT0 == 108) {
            return false;
        }
        if (this.f10800G && iT0 == 1) {
            this.f10800G = false;
        }
        if (iT0 == 1) {
            a1();
            this.f10804R = true;
            return true;
        }
        if (iT0 == 2) {
            a1();
            this.f10798E = true;
            return true;
        }
        if (iT0 == 5) {
            a1();
            this.f10799F = true;
            return true;
        }
        if (iT0 == 10) {
            a1();
            this.f10802I = true;
            return true;
        }
        if (iT0 == 108) {
            a1();
            this.f10800G = true;
            return true;
        }
        if (iT0 != 109) {
            return this.f10826l.requestFeature(iT0);
        }
        a1();
        this.f10801H = true;
        return true;
    }

    boolean I0(int i10, KeyEvent keyEvent) {
        AbstractC1068a abstractC1068aU = u();
        if (abstractC1068aU != null && abstractC1068aU.o(i10, keyEvent)) {
            return true;
        }
        u uVar = this.f10807U;
        if (uVar != null && Q0(uVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            u uVar2 = this.f10807U;
            if (uVar2 != null) {
                uVar2.f10883n = true;
            }
            return true;
        }
        if (this.f10807U == null) {
            u uVarV0 = v0(0, true);
            R0(uVarV0, keyEvent);
            boolean zQ0 = Q0(uVarV0, keyEvent.getKeyCode(), keyEvent, 1);
            uVarV0.f10882m = false;
            if (zQ0) {
                return true;
            }
        }
        return false;
    }

    boolean J0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                K0(0, keyEvent);
                return true;
            }
        } else if (F0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public void K(int i10) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.f10795B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f10824k).inflate(i10, viewGroup);
        this.f10828m.c(this.f10826l.getCallback());
    }

    @Override // androidx.appcompat.app.g
    public void L(View view) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.f10795B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f10828m.c(this.f10826l.getCallback());
    }

    void L0(int i10) {
        AbstractC1068a abstractC1068aU;
        if (i10 != 108 || (abstractC1068aU = u()) == null) {
            return;
        }
        abstractC1068aU.i(true);
    }

    @Override // androidx.appcompat.app.g
    public void M(View view, ViewGroup.LayoutParams layoutParams) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.f10795B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f10828m.c(this.f10826l.getCallback());
    }

    void M0(int i10) {
        if (i10 == 108) {
            AbstractC1068a abstractC1068aU = u();
            if (abstractC1068aU != null) {
                abstractC1068aU.i(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            u uVarV0 = v0(i10, true);
            if (uVarV0.f10884o) {
                e0(uVarV0, false);
            }
        }
    }

    void N0(ViewGroup viewGroup) {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.g
    public void O(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.O(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f10833o0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f10835p0) != null) {
            n.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f10835p0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f10822j;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f10833o0 = onBackInvokedDispatcher;
            } else {
                this.f10833o0 = n.a((Activity) this.f10822j);
            }
        } else {
            this.f10833o0 = onBackInvokedDispatcher;
        }
        e1();
    }

    @Override // androidx.appcompat.app.g
    public void P(Toolbar toolbar) {
        if (this.f10822j instanceof Activity) {
            AbstractC1068a abstractC1068aU = u();
            if (abstractC1068aU instanceof C) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f10834p = null;
            if (abstractC1068aU != null) {
                abstractC1068aU.n();
            }
            this.f10832o = null;
            if (toolbar != null) {
                z zVar = new z(toolbar, w0(), this.f10828m);
                this.f10832o = zVar;
                this.f10828m.e(zVar.f10923c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f10828m.e(null);
            }
            w();
        }
    }

    final AbstractC1068a P0() {
        return this.f10832o;
    }

    @Override // androidx.appcompat.app.g
    public void Q(int i10) {
        this.f10814b0 = i10;
    }

    @Override // androidx.appcompat.app.g
    public final void R(CharSequence charSequence) {
        this.f10836q = charSequence;
        H h10 = this.f10837r;
        if (h10 != null) {
            h10.setWindowTitle(charSequence);
            return;
        }
        if (P0() != null) {
            P0().x(charSequence);
            return;
        }
        TextView textView = this.f10796C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.view.b S(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.app.e eVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f10840u;
        if (bVar != null) {
            bVar.c();
        }
        i iVar = new i(aVar);
        AbstractC1068a abstractC1068aU = u();
        if (abstractC1068aU != null) {
            androidx.appcompat.view.b bVarY = abstractC1068aU.y(iVar);
            this.f10840u = bVarY;
            if (bVarY != null && (eVar = this.f10830n) != null) {
                eVar.onSupportActionModeStarted(bVarY);
            }
        }
        if (this.f10840u == null) {
            this.f10840u = Z0(iVar);
        }
        e1();
        return this.f10840u;
    }

    void U0(Configuration configuration, I.h hVar) {
        l.d(configuration, hVar);
    }

    void V0(I.h hVar) {
        l.c(hVar);
    }

    final boolean W0() {
        ViewGroup viewGroup;
        return this.f10794A && (viewGroup = this.f10795B) != null && AbstractC1099b0.S(viewGroup);
    }

    I.h Y(Context context) {
        I.h hVarT;
        if (Build.VERSION.SDK_INT >= 33 || (hVarT = androidx.appcompat.app.g.t()) == null) {
            return null;
        }
        I.h hVarU0 = u0(context.getApplicationContext().getResources().getConfiguration());
        I.h hVarB = x.b(hVarT, hVarU0);
        return hVarB.f() ? hVarU0 : hVarB;
    }

    boolean Y0() {
        if (this.f10833o0 == null) {
            return false;
        }
        u uVarV0 = v0(0, false);
        return (uVarV0 != null && uVarV0.f10884o) || this.f10840u != null;
    }

    androidx.appcompat.view.b Z0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.view.b bVarOnWindowStartingSupportActionMode;
        Context dVar;
        androidx.appcompat.app.e eVar;
        l0();
        androidx.appcompat.view.b bVar = this.f10840u;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof i)) {
            aVar = new i(aVar);
        }
        androidx.appcompat.app.e eVar2 = this.f10830n;
        if (eVar2 == null || this.f10811Y) {
            bVarOnWindowStartingSupportActionMode = null;
        } else {
            try {
                bVarOnWindowStartingSupportActionMode = eVar2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
                bVarOnWindowStartingSupportActionMode = null;
            }
        }
        if (bVarOnWindowStartingSupportActionMode != null) {
            this.f10840u = bVarOnWindowStartingSupportActionMode;
        } else {
            if (this.f10841v == null) {
                if (this.f10803Q) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f10824k.getTheme();
                    theme.resolveAttribute(p098h.a.f28855d, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f10824k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f10824k, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f10824k;
                    }
                    this.f10841v = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, p098h.a.f28857f);
                    this.f10842w = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f10842w.setContentView(this.f10841v);
                    this.f10842w.setWidth(-1);
                    dVar.getTheme().resolveAttribute(p098h.a.f28853b, typedValue, true);
                    this.f10841v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f10842w.setHeight(-2);
                    this.f10843x = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f10795B.findViewById(p098h.f.f28970i);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(q0()));
                        this.f10841v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f10841v != null) {
                l0();
                this.f10841v.k();
                androidx.appcompat.view.e eVar3 = new androidx.appcompat.view.e(this.f10841v.getContext(), this.f10841v, aVar, this.f10842w == null);
                if (aVar.b(eVar3, eVar3.e())) {
                    eVar3.k();
                    this.f10841v.h(eVar3);
                    this.f10840u = eVar3;
                    if (W0()) {
                        this.f10841v.setAlpha(0.0f);
                        C1119l0 c1119l0B = AbstractC1099b0.e(this.f10841v).b(1.0f);
                        this.f10844y = c1119l0B;
                        c1119l0B.g(new e());
                    } else {
                        this.f10841v.setAlpha(1.0f);
                        this.f10841v.setVisibility(0);
                        if (this.f10841v.getParent() instanceof View) {
                            AbstractC1099b0.k0((View) this.f10841v.getParent());
                        }
                    }
                    if (this.f10842w != null) {
                        this.f10826l.getDecorView().post(this.f10843x);
                    }
                } else {
                    this.f10840u = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f10840u;
        if (bVar2 != null && (eVar = this.f10830n) != null) {
            eVar.onSupportActionModeStarted(bVar2);
        }
        e1();
        return this.f10840u;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        u uVarO0;
        Window.Callback callbackX0 = x0();
        if (callbackX0 == null || this.f10811Y || (uVarO0 = o0(gVar.D())) == null) {
            return false;
        }
        return callbackX0.onMenuItemSelected(uVarO0.f10870a, menuItem);
    }

    void a0(int i10, u uVar, Menu menu) {
        if (menu == null) {
            if (uVar == null && i10 >= 0) {
                u[] uVarArr = this.f10806T;
                if (i10 < uVarArr.length) {
                    uVar = uVarArr[i10];
                }
            }
            if (uVar != null) {
                menu = uVar.f10879j;
            }
        }
        if ((uVar == null || uVar.f10884o) && !this.f10811Y) {
            this.f10828m.d(this.f10826l.getCallback(), i10, menu);
        }
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        S0(true);
    }

    void b0(androidx.appcompat.view.menu.g gVar) {
        if (this.f10805S) {
            return;
        }
        this.f10805S = true;
        this.f10837r.i();
        Window.Callback callbackX0 = x0();
        if (callbackX0 != null && !this.f10811Y) {
            callbackX0.onPanelClosed(108, gVar);
        }
        this.f10805S = false;
    }

    void d0(int i10) {
        e0(v0(i10, true), true);
    }

    @Override // androidx.appcompat.app.g
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        m0();
        ((ViewGroup) this.f10795B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f10828m.c(this.f10826l.getCallback());
    }

    void e0(u uVar, boolean z10) {
        ViewGroup viewGroup;
        H h10;
        if (z10 && uVar.f10870a == 0 && (h10 = this.f10837r) != null && h10.e()) {
            b0(uVar.f10879j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f10824k.getSystemService("window");
        if (windowManager != null && uVar.f10884o && (viewGroup = uVar.f10876g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                a0(uVar.f10870a, uVar, null);
            }
        }
        uVar.f10882m = false;
        uVar.f10883n = false;
        uVar.f10884o = false;
        uVar.f10877h = null;
        uVar.f10886q = true;
        if (this.f10807U == uVar) {
            this.f10807U = null;
        }
        if (uVar.f10870a == 0) {
            e1();
        }
    }

    void e1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zY0 = Y0();
            if (zY0 && this.f10835p0 == null) {
                this.f10835p0 = n.b(this.f10833o0, this);
            } else {
                if (zY0 || (onBackInvokedCallback = this.f10835p0) == null) {
                    return;
                }
                n.c(this.f10833o0, onBackInvokedCallback);
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public boolean f() {
        return U(true);
    }

    final int g1(L0 l10, Rect rect) {
        int iL;
        boolean z10;
        boolean z11;
        if (l10 != null) {
            iL = l10.l();
        } else {
            iL = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f10841v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f10841v.getLayoutParams();
            boolean z12 = true;
            if (this.f10841v.isShown()) {
                if (this.f10825k0 == null) {
                    this.f10825k0 = new Rect();
                    this.f10827l0 = new Rect();
                }
                Rect rect2 = this.f10825k0;
                Rect rect3 = this.f10827l0;
                if (l10 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(l10.j(), l10.l(), l10.k(), l10.i());
                }
                r0.a(this.f10795B, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                L0 l0G = AbstractC1099b0.G(this.f10795B);
                int iJ = l0G == null ? 0 : l0G.j();
                int iK = l0G == null ? 0 : l0G.k();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.f10797D != null) {
                    View view = this.f10797D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iJ || marginLayoutParams2.rightMargin != iK) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iJ;
                            marginLayoutParams2.rightMargin = iK;
                            this.f10797D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f10824k);
                    this.f10797D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iJ;
                    layoutParams.rightMargin = iK;
                    this.f10795B.addView(this.f10797D, -1, layoutParams);
                }
                View view3 = this.f10797D;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    h1(this.f10797D);
                }
                if (!this.f10802I && z12) {
                    iL = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.f10841v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f10797D;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return iL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View h0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        boolean zX0 = false;
        if (this.f10829m0 == null) {
            String string = this.f10824k.obtainStyledAttributes(p098h.j.f29269y0).getString(p098h.j.f29037C0);
            if (string == null) {
                this.f10829m0 = new androidx.appcompat.app.s();
            } else {
                try {
                    this.f10829m0 = (androidx.appcompat.app.s) this.f10824k.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f10829m0 = new androidx.appcompat.app.s();
                }
            }
        }
        boolean z11 = f10790r0;
        if (z11) {
            if (this.f10831n0 == null) {
                this.f10831n0 = new w();
            }
            if (this.f10831n0.a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zX0 = X0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zX0 = true;
                }
                z10 = zX0;
            }
        } else {
            z10 = zX0;
        }
        return this.f10829m0.r(view, str, context, attributeSet, z10, z11, true, q0.d());
    }

    @Override // androidx.appcompat.app.g
    public Context i(Context context) {
        Context context2;
        this.f10809W = true;
        int iE0 = E0(context, Z());
        if (androidx.appcompat.app.g.x(context)) {
            androidx.appcompat.app.g.T(context);
        }
        I.h hVarY = Y(context);
        if (f10793u0 && (context instanceof ContextThemeWrapper)) {
            context2 = context;
            try {
                s.a((ContextThemeWrapper) context2, f0(context2, iE0, hVarY, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(f0(context2, iE0, hVarY, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f10792t0) {
            return super.i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = j.a(context2, configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationF0 = f0(context2, iE0, hVarY, !configuration2.equals(configuration3) ? p0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, p098h.i.f29024c);
        dVar.a(configurationF0);
        try {
            if (context2.getTheme() != null) {
                B.h.f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.i(dVar);
    }

    void i0() {
        androidx.appcompat.view.menu.g gVar;
        H h10 = this.f10837r;
        if (h10 != null) {
            h10.i();
        }
        if (this.f10842w != null) {
            this.f10826l.getDecorView().removeCallbacks(this.f10843x);
            if (this.f10842w.isShowing()) {
                try {
                    this.f10842w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f10842w = null;
        }
        l0();
        u uVarV0 = v0(0, false);
        if (uVarV0 == null || (gVar = uVarV0.f10879j) == null) {
            return;
        }
        gVar.close();
    }

    boolean j0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f10822j;
        if (((obj instanceof AbstractC1133t.a) || (obj instanceof androidx.appcompat.app.r)) && (decorView = this.f10826l.getDecorView()) != null && AbstractC1133t.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f10828m.b(this.f10826l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? G0(keyCode, keyEvent) : J0(keyCode, keyEvent);
    }

    void k0(int i10) {
        u uVarV0;
        u uVarV1 = v0(i10, true);
        if (uVarV1.f10879j != null) {
            Bundle bundle = new Bundle();
            uVarV1.f10879j.Q(bundle);
            if (bundle.size() > 0) {
                uVarV1.f10888s = bundle;
            }
            uVarV1.f10879j.d0();
            uVarV1.f10879j.clear();
        }
        uVarV1.f10887r = true;
        uVarV1.f10886q = true;
        if ((i10 != 108 && i10 != 0) || this.f10837r == null || (uVarV0 = v0(0, false)) == null) {
            return;
        }
        uVarV0.f10882m = false;
        R0(uVarV0, null);
    }

    @Override // androidx.appcompat.app.g
    public View l(int i10) {
        m0();
        return this.f10826l.findViewById(i10);
    }

    void l0() {
        C1119l0 c1119l0 = this.f10844y;
        if (c1119l0 != null) {
            c1119l0.c();
        }
    }

    @Override // androidx.appcompat.app.g
    public Context n() {
        return this.f10824k;
    }

    u o0(Menu menu) {
        u[] uVarArr = this.f10806T;
        int length = uVarArr != null ? uVarArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            u uVar = uVarArr[i10];
            if (uVar != null && uVar.f10879j == menu) {
                return uVar;
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return h0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.g
    public final InterfaceC1069b p() {
        return new f();
    }

    @Override // androidx.appcompat.app.g
    public int q() {
        return this.f10813a0;
    }

    final Context q0() {
        AbstractC1068a abstractC1068aU = u();
        Context contextK = abstractC1068aU != null ? abstractC1068aU.k() : null;
        return contextK == null ? this.f10824k : contextK;
    }

    @Override // androidx.appcompat.app.g
    public MenuInflater s() {
        if (this.f10834p == null) {
            y0();
            AbstractC1068a abstractC1068a = this.f10832o;
            this.f10834p = new androidx.appcompat.view.g(abstractC1068a != null ? abstractC1068a.k() : this.f10824k);
        }
        return this.f10834p;
    }

    @Override // androidx.appcompat.app.g
    public AbstractC1068a u() {
        y0();
        return this.f10832o;
    }

    I.h u0(Configuration configuration) {
        return l.b(configuration);
    }

    @Override // androidx.appcompat.app.g
    public void v() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f10824k);
        if (layoutInflaterFrom.getFactory() == null) {
            AbstractC1135u.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof h) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    protected u v0(int i10, boolean z10) {
        u[] uVarArr = this.f10806T;
        if (uVarArr == null || uVarArr.length <= i10) {
            u[] uVarArr2 = new u[i10 + 1];
            if (uVarArr != null) {
                System.arraycopy(uVarArr, 0, uVarArr2, 0, uVarArr.length);
            }
            this.f10806T = uVarArr2;
            uVarArr = uVarArr2;
        }
        u uVar = uVarArr[i10];
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(i10);
        uVarArr[i10] = uVar2;
        return uVar2;
    }

    @Override // androidx.appcompat.app.g
    public void w() {
        if (P0() == null || u().l()) {
            return;
        }
        C0(0);
    }

    final CharSequence w0() {
        Object obj = this.f10822j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f10836q;
    }

    final Window.Callback x0() {
        return this.f10826l.getCallback();
    }

    @Override // androidx.appcompat.app.g
    public void y(Configuration configuration) {
        AbstractC1068a abstractC1068aU;
        if (this.f10800G && this.f10794A && (abstractC1068aU = u()) != null) {
            abstractC1068aU.m(configuration);
        }
        C1081k.b().g(this.f10824k);
        this.f10812Z = new Configuration(this.f10824k.getResources().getConfiguration());
        V(false, false);
    }

    @Override // androidx.appcompat.app.g
    public void z(Bundle bundle) {
        String strC;
        this.f10809W = true;
        U(false);
        n0();
        Object obj = this.f10822j;
        if (obj instanceof Activity) {
            try {
                strC = androidx.core.app.j.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                AbstractC1068a abstractC1068aP0 = P0();
                if (abstractC1068aP0 == null) {
                    this.f10823j0 = true;
                } else {
                    abstractC1068aP0.r(true);
                }
            }
            androidx.appcompat.app.g.d(this);
        }
        this.f10812Z = new Configuration(this.f10824k.getResources().getConfiguration());
        this.f10810X = true;
    }

    h(Dialog dialog, androidx.appcompat.app.e eVar) {
        this(dialog.getContext(), dialog.getWindow(), eVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private h(Context context, Window window, androidx.appcompat.app.e eVar, Object obj) {
        androidx.appcompat.app.d dVarB1;
        this.f10844y = null;
        this.f10845z = true;
        this.f10813a0 = -100;
        this.f10821i0 = new a();
        this.f10824k = context;
        this.f10830n = eVar;
        this.f10822j = obj;
        if (this.f10813a0 == -100 && (obj instanceof Dialog) && (dVarB1 = b1()) != null) {
            this.f10813a0 = dVarB1.getDelegate().q();
        }
        if (this.f10813a0 == -100) {
            p242s.k kVar = f10789q0;
            Integer num = (Integer) kVar.get(obj.getClass().getName());
            if (num != null) {
                this.f10813a0 = num.intValue();
                kVar.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            X(window);
        }
        C1081k.h();
    }
}
