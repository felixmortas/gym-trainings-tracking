package com.brentvatne.exoplayer;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.L0;
import androidx.core.view.m1;
import androidx.media3.ui.AbstractC1241c;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC1366n extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1364l f18924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X f18925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.activity.F f18926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p193o2.e f18927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewGroup f18928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FrameLayout f18929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f18930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f18931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Integer f18932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f18933j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f18934k;

    /* JADX INFO: renamed from: com.brentvatne.exoplayer.n$a */
    private static final class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0342a f18935b = new C0342a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f18936a;

        /* JADX INFO: renamed from: com.brentvatne.exoplayer.n$a$a, reason: collision with other inner class name */
        public static final class C0342a {
            public /* synthetic */ C0342a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0342a() {
            }
        }

        public a(DialogC1366n fullScreenPlayerView) {
            kotlin.jvm.internal.q.g(fullScreenPlayerView, "fullScreenPlayerView");
            this.f18936a = new WeakReference(fullScreenPlayerView);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DialogC1366n dialogC1366n = (DialogC1366n) this.f18936a.get();
                if (dialogC1366n != null) {
                    Window window = dialogC1366n.getWindow();
                    if (window != null) {
                        if (dialogC1366n.f18924a.g()) {
                            window.addFlags(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                        } else {
                            window.clearFlags(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                        }
                    }
                    dialogC1366n.f18930g.postDelayed(this, 200L);
                }
            } catch (Exception e10) {
                p219q2.a.b("ExoPlayer Exception", "Failed to flag FLAG_KEEP_SCREEN_ON on fullscreen.");
                p219q2.a.b("ExoPlayer Exception", e10.toString());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC1366n(Context context, C1364l exoPlayerView, X reactExoplayerView, AbstractC1241c abstractC1241c, androidx.activity.F onBackPressedCallback, p193o2.e controlsConfig) {
        super(context, R.style.Theme.Black.NoTitleBar);
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(exoPlayerView, "exoPlayerView");
        kotlin.jvm.internal.q.g(reactExoplayerView, "reactExoplayerView");
        kotlin.jvm.internal.q.g(onBackPressedCallback, "onBackPressedCallback");
        kotlin.jvm.internal.q.g(controlsConfig, "controlsConfig");
        this.f18924a = exoPlayerView;
        this.f18925b = reactExoplayerView;
        this.f18926c = onBackPressedCallback;
        this.f18927d = controlsConfig;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f18929f = frameLayout;
        this.f18930g = new Handler(Looper.getMainLooper());
        this.f18931h = new a(this);
        setContentView(frameLayout, c());
        Window window = getWindow();
        if (window != null) {
            this.f18932i = Integer.valueOf(new m1(window, window.getDecorView()).b());
            L0 l0G = AbstractC1099b0.G(window.getDecorView());
            boolean z10 = false;
            this.f18933j = Boolean.valueOf(l0G != null && l0G.p(L0.n.e()));
            L0 l0G2 = AbstractC1099b0.G(window.getDecorView());
            if (l0G2 != null && l0G2.p(L0.n.f())) {
                z10 = true;
            }
            this.f18934k = Boolean.valueOf(z10);
        }
    }

    private final FrameLayout.LayoutParams c() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, 0);
        return layoutParams;
    }

    private final void e() {
        Window window = getWindow();
        if (window != null) {
            i(window, this.f18933j, this.f18934k, this.f18932i);
        }
    }

    private final void f(m1 m1Var, int i10, Boolean bool, Boolean bool2, Integer num) {
        if (bool != null) {
            if (kotlin.jvm.internal.q.b(bool, bool2)) {
                bool = null;
            }
            if (bool != null) {
                if (!bool.booleanValue()) {
                    m1Var.g(i10);
                    return;
                }
                m1Var.c(i10);
                if (num != null) {
                    m1Var.f(num.intValue());
                }
            }
        }
    }

    static /* synthetic */ void g(DialogC1366n dialogC1366n, m1 m1Var, int i10, Boolean bool, Boolean bool2, Integer num, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            num = null;
        }
        dialogC1366n.f(m1Var, i10, bool, bool2, num);
    }

    private final void h() {
        Window window = getWindow();
        if (window != null) {
            i(window, Boolean.valueOf(this.f18927d.b()), Boolean.valueOf(this.f18927d.c()), 2);
        }
    }

    private final void i(Window window, Boolean bool, Boolean bool2, Integer num) {
        m1 m1Var = new m1(window, window.getDecorView());
        f(m1Var, L0.n.e(), bool, this.f18933j, num);
        g(this, m1Var, L0.n.f(), bool2, this.f18934k, null, 16, null);
    }

    public final void d() {
        int childCount = this.f18929f.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (this.f18929f.getChildAt(i10) != this.f18924a) {
                this.f18929f.getChildAt(i10).setVisibility(8);
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f18925b.getPreventsDisplaySleepDuringVideoPlayback()) {
            this.f18930g.post(this.f18931h);
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        ViewGroup viewGroup = (ViewGroup) this.f18924a.getParent();
        this.f18928e = viewGroup;
        if (viewGroup != null) {
            viewGroup.removeView(this.f18924a);
        }
        this.f18929f.addView(this.f18924a, c());
        h();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        this.f18930g.removeCallbacks(this.f18931h);
        this.f18929f.removeView(this.f18924a);
        ViewGroup viewGroup = this.f18928e;
        if (viewGroup != null) {
            viewGroup.addView(this.f18924a, c());
        }
        ViewGroup viewGroup2 = this.f18928e;
        if (viewGroup2 != null) {
            viewGroup2.requestLayout();
        }
        this.f18928e = null;
        this.f18926c.d();
        e();
    }
}
