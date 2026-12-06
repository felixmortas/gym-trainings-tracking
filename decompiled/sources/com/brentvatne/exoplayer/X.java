package com.brentvatne.exoplayer;

import A0.C0680l;
import J0.C0789f;
import J0.l0;
import N0.C0819a;
import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.media3.exoplayer.C1219f;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import androidx.media3.ui.PlayerView;
import com.facebook.hermes.intl.Constants;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewDefaults;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p152l0.C2197d;
import p152l0.C2212t;

/* JADX INFO: loaded from: classes.dex */
public class X extends FrameLayout implements LifecycleEventListener, l0.F.d, O0.d.a, p245s2.b, A0.t {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private static final CookieManager f18802C0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f18803A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private O0.e.a f18804A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f18805B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final Handler f18806B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f18807C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f18808D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Handler f18809E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Runnable f18810F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Runnable f18811G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f18812H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f18813I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private p193o2.e f18814Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private ArrayList f18815R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f18816S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f18817T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private p193o2.i f18818U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f18819V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private String f18820W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final p206p2.V f18821a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private String f18822a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D f18823b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private String f18824b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O0.i f18825c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private String f18826c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C1364l f18827d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private String f18828d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DialogC1366n f18829e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private String f18830e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r0.g.a f18831f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f18832f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ExoPlayer f18833g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f18834g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private N0.n f18835h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private o2.c.a f18836h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f18837i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f18838i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ServiceConnection f18839j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f18840j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private P0.a f18841k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f18842k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18843l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    protected boolean f18844l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f18845m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f18846m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f18847n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f18848n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f18849o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f18850o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f18851p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final ThemedReactContext f18852p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18853q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final AudioManager f18854q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f18855r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final p245s2.a f18856r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f18857s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final p245s2.c f18858s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f18859t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final AudioManager.OnAudioFocusChangeListener f18860t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f18861u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private long f18862u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private PictureInPictureParams.Builder f18863v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private long f18864v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f18865w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private long f18866w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f18867x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f18868x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private EnumC1353a f18869y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f18870y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f18871z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final String f18872z0;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                X.this.e2();
                sendMessageDelayed(obtainMessage(1), Math.round(X.this.f18842k0));
            }
        }
    }

    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            p219q2.a.b("ReactExoplayerView", "Could not register ExoPlayer");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            X.this.getClass();
            try {
                if (X.this.f18852p0.getCurrentActivity() == null) {
                    p219q2.a.f("ReactExoplayerView", "Could not register ExoPlayer: currentActivity is null");
                } else {
                    X.E0(X.this);
                    throw null;
                }
            } catch (Exception e10) {
                p219q2.a.b("ReactExoplayerView", "Could not register ExoPlayer: " + e10.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            try {
                X.E0(X.this);
            } catch (Exception unused) {
            }
            X.this.getClass();
        }
    }

    class c implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p230r0.g f18875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Uri f18876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f18877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p230r0.g f18878d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Uri f18879e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f18880f;

        c(p230r0.g gVar, Uri uri, long j10) {
            this.f18878d = gVar;
            this.f18879e = uri;
            this.f18880f = j10;
            this.f18875a = gVar;
            this.f18876b = uri;
            this.f18877c = j10 * 1000;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList call() {
            int i10;
            ArrayList arrayList = new ArrayList();
            try {
                p334z0.c cVarB = p321y0.g.b(this.f18875a, this.f18876b);
                int iE = cVarB.e();
                int i11 = 0;
                while (i11 < iE) {
                    p334z0.g gVarD = cVarB.d(i11);
                    int i12 = 0;
                    while (i12 < gVarD.f39006c.size()) {
                        p334z0.a aVar = (p334z0.a) gVarD.f39006c.get(i12);
                        if (aVar.f38960b != 2) {
                            i10 = i11;
                        } else {
                            int i13 = 0;
                            boolean z10 = false;
                            while (true) {
                                if (i13 >= aVar.f38961c.size()) {
                                    i10 = i11;
                                    break;
                                }
                                p334z0.j jVar = (p334z0.j) aVar.f38961c.get(i13);
                                C2212t c2212t = jVar.f39019b;
                                if (X.this.u1(c2212t)) {
                                    i10 = i11;
                                    if (jVar.f39021d <= this.f18877c) {
                                        break;
                                    }
                                    arrayList.add(X.this.f1(c2212t, i13));
                                    z10 = true;
                                } else {
                                    i10 = i11;
                                }
                                i13++;
                                i11 = i10;
                            }
                            if (z10) {
                                return arrayList;
                            }
                        }
                        i12++;
                        i11 = i10;
                    }
                    i11++;
                }
                return null;
            } catch (Exception e10) {
                p219q2.a.f("ReactExoplayerView", "error in getVideoTrackInfoFromManifest:" + e10.getMessage());
                return null;
            }
        }
    }

    class d extends androidx.activity.F {
        d(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.F
        public void d() {
            X.this.setFullscreen(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class e implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X f18883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ThemedReactContext f18884b;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            this.f18883a.f18833g.f(this.f18883a.f18871z * 0.8f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            this.f18883a.f18833g.f(this.f18883a.f18871z * 1.0f);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
            Activity currentActivity = this.f18884b.getCurrentActivity();
            if (i10 == -2) {
                this.f18883a.f18821a.f33683s.invoke(Boolean.FALSE);
            } else if (i10 == -1) {
                this.f18883a.f18865w = false;
                this.f18883a.f18821a.f33683s.invoke(Boolean.FALSE);
                if (currentActivity != null) {
                    final X x10 = this.f18883a;
                    Objects.requireNonNull(x10);
                    currentActivity.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.Y
                        @Override // java.lang.Runnable
                        public final void run() {
                            x10.L1();
                        }
                    });
                }
                this.f18883a.f18854q0.abandonAudioFocus(this);
            } else if (i10 == 1) {
                this.f18883a.f18865w = true;
                this.f18883a.f18821a.f33683s.invoke(Boolean.TRUE);
            }
            if (this.f18883a.f18833g == null || currentActivity == null) {
                return;
            }
            if (i10 == -3) {
                if (this.f18883a.f18859t) {
                    return;
                }
                currentActivity.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.Z
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18889a.d();
                    }
                });
            } else {
                if (i10 != 1 || this.f18883a.f18859t) {
                    return;
                }
                currentActivity.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18897a.e();
                    }
                });
            }
        }

        private e(X x10, ThemedReactContext themedReactContext) {
            this.f18883a = x10;
            this.f18884b = themedReactContext;
        }
    }

    private class f extends C1219f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f18885l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Runtime f18886m;

        /* JADX WARN: Illegal instructions before constructor call */
        public f(O0.g gVar, p193o2.b bVar) {
            int iK = bVar.k();
            o2.b.a aVar = p193o2.b.f33206l;
            super(gVar, iK != aVar.b() ? bVar.k() : 50000, bVar.i() != aVar.b() ? bVar.i() : 50000, bVar.e() != aVar.b() ? bVar.e() : 2500, bVar.d() != aVar.b() ? bVar.d() : 5000, -1, true, bVar.c() != aVar.b() ? bVar.c() : 0, false);
            this.f18886m = Runtime.getRuntime();
            this.f18885l = (int) Math.floor(((double) ((ActivityManager) X.this.f18852p0.getSystemService("activity")).getMemoryClass()) * (bVar.j() != aVar.a() ? bVar.j() : 1.0d) * 1024.0d * 1024.0d);
        }
    }

    static {
        CookieManager cookieManager = new CookieManager();
        f18802C0 = cookieManager;
        cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ORIGINAL_SERVER);
    }

    public X(ThemedReactContext themedReactContext, D d10) {
        super(themedReactContext);
        this.f18841k = null;
        this.f18843l = false;
        this.f18859t = false;
        this.f18861u = false;
        this.f18865w = false;
        this.f18867x = 1.0f;
        this.f18869y = EnumC1353a.SPEAKER;
        this.f18871z = 1.0f;
        this.f18803A = 0;
        this.f18805B = false;
        this.f18807C = false;
        this.f18808D = false;
        this.f18812H = false;
        this.f18813I = false;
        this.f18814Q = new p193o2.e();
        this.f18815R = new ArrayList();
        this.f18816S = false;
        this.f18817T = -1L;
        this.f18818U = new p193o2.i();
        this.f18828d0 = "disabled";
        this.f18834g0 = true;
        this.f18840j0 = true;
        this.f18842k0 = 250.0f;
        this.f18844l0 = false;
        this.f18846m0 = false;
        this.f18848n0 = false;
        this.f18850o0 = false;
        this.f18862u0 = -1L;
        this.f18864v0 = -1L;
        this.f18866w0 = -1L;
        this.f18868x0 = false;
        this.f18870y0 = 1;
        this.f18872z0 = String.valueOf(UUID.randomUUID());
        this.f18806B0 = new a(Looper.getMainLooper());
        this.f18852p0 = themedReactContext;
        this.f18821a = new p206p2.V();
        this.f18823b = d10;
        this.f18825c = d10.c();
        if (Build.VERSION.SDK_INT >= 26 && this.f18863v == null) {
            this.f18863v = H.a();
        }
        this.f18809E = new Handler();
        a1();
        this.f18854q0 = (AudioManager) themedReactContext.getSystemService("audio");
        themedReactContext.addLifecycleEventListener(this);
        this.f18856r0 = new p245s2.a(themedReactContext);
        this.f18860t0 = new e(themedReactContext);
        this.f18858s0 = new p245s2.c(this, themedReactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A1(final p193o2.i iVar, Activity activity, final X x10) {
        if (this.f18868x0 && iVar == this.f18818U) {
            return;
        }
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.J
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18774a.z1(iVar, x10);
                }
            });
        } else {
            p219q2.a.b("ReactExoplayerView", "Failed to initialize Player!, null activity");
            this.f18821a.f33667c.invoke("Failed to initialize Player!", new Exception("Current Activity is null!"), "1001");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B1(final p193o2.i iVar, final X x10, final Activity activity) {
        if (this.f18868x0 && iVar == this.f18818U) {
            return;
        }
        try {
            if (iVar.p() == null) {
                return;
            }
            if (this.f18833g == null) {
                q1(x10);
                this.f18811G = C1377z.d(this.f18852p0, this);
                C1377z.h(this.f18852p0, this.f18863v, this.f18861u);
            }
            if (this.f18818U.s() || this.f18818U.q() || this.f18818U.c().f() <= 0) {
                this.f18812H = false;
            } else {
                C.f18771a.b(getContext(), this.f18818U.c().f());
                this.f18812H = true;
            }
            if (this.f18837i) {
                this.f18827d.f();
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.brentvatne.exoplayer.W
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18798a.A1(iVar, activity, x10);
                    }
                });
            } else if (iVar == this.f18818U) {
                s1(iVar);
            }
        } catch (Exception e10) {
            x10.f18837i = true;
            p219q2.a.b("ReactExoplayerView", "Failed to initialize Player! 2");
            p219q2.a.b("ReactExoplayerView", e10.toString());
            e10.printStackTrace();
            this.f18821a.f33667c.invoke(e10.toString(), e10, "1001");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C1(int i10) {
        this.f18821a.f33679o.invoke(Boolean.valueOf(i10 == 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D1(boolean z10) {
        setFullscreen(!this.f18851p);
    }

    static /* bridge */ /* synthetic */ B E0(X x10) {
        x10.getClass();
        return null;
    }

    private /* synthetic */ K0.a E1(l0.x.b bVar) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F1() {
        if (this.f18827d != null) {
            g2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G1() {
        this.f18821a.f33674j.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H1() {
        this.f18821a.f33676l.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I1(long j10, long j11, int i10, int i11, ArrayList arrayList, ArrayList arrayList2, String str) {
        ArrayList<p193o2.m> videoTrackInfoFromManifest = getVideoTrackInfoFromManifest();
        if (videoTrackInfoFromManifest != null) {
            this.f18807C = true;
        }
        this.f18821a.f33666b.e(Long.valueOf(j10), Long.valueOf(j11), Integer.valueOf(i10), Integer.valueOf(i11), arrayList, arrayList2, videoTrackInfoFromManifest, str);
        g2();
    }

    private void J1(boolean z10) {
        if (this.f18857s == z10) {
            return;
        }
        if (this.f18855r && this.f18816S && !z10) {
            this.f18821a.f33671g.invoke(Long.valueOf(this.f18833g.p0()), Long.valueOf(this.f18817T));
            this.f18816S = false;
        }
        this.f18857s = z10;
        this.f18821a.f33678n.invoke(Boolean.valueOf(z10));
    }

    private void K1() {
        this.f18854q0.abandonAudioFocus(this.f18860t0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L1() {
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer != null && exoPlayer.L()) {
            setPlayWhenReady(false);
        }
        setKeepScreenOn(false);
    }

    private void M1(View view) {
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        view.layout(view.getLeft(), view.getTop(), view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    private void N0() {
        c2();
    }

    private void N1() {
        M1(this.f18827d);
    }

    private void O0() {
        setRepeatModifier(this.f18819V);
        setMutedModifier(this.f18859t);
    }

    private void O1() {
        if (this.f18827d == null || this.f18833g == null || !this.f18848n0) {
            return;
        }
        d2();
    }

    private r0.g.a P0(boolean z10) {
        return C1361i.f(this.f18852p0, z10 ? this.f18825c : null, this.f18818U.j());
    }

    private void P1() {
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer == null) {
            return;
        }
        if (this.f18843l) {
            P0.a aVar = new P0.a("RNVExoplayer");
            this.f18841k = aVar;
            this.f18833g.X(aVar);
        } else {
            P0.a aVar2 = this.f18841k;
            if (aVar2 != null) {
                exoPlayer.J(aVar2);
                this.f18841k = null;
            }
        }
    }

    private A0.u Q0(UUID uuid, p193o2.f fVar) throws A0.N {
        if (p191o0.N.f33109a < 18) {
            return null;
        }
        try {
            r2.c.a aVar = p232r2.c.f35075d;
            InterfaceC1359g interfaceC1359gE = aVar.a().e();
            if (interfaceC1359gE == null) {
                interfaceC1359gE = new C1358f(R0(false));
            }
            A0.u uVarA = interfaceC1359gE.a(uuid, fVar);
            if (uVarA == null) {
                this.f18821a.f33667c.invoke("Failed to build DRM session manager", new Exception("DRM session manager is null"), "3007");
            }
            A0.u uVarF = aVar.a().f(this.f18818U, uVarA);
            return uVarF != null ? uVarF : uVarA;
        } catch (A0.N e10) {
            throw e10;
        } catch (Exception e11) {
            this.f18821a.f33667c.invoke(e11.toString(), e11, "3006");
            return null;
        }
    }

    private void Q1() {
        Runnable runnable;
        if (this.f18833g != null) {
            f2();
            this.f18833g.release();
            this.f18833g.t(this);
            C1377z.h(this.f18852p0, this.f18863v, false);
            Runnable runnable2 = this.f18811G;
            if (runnable2 != null) {
                runnable2.run();
            }
            this.f18835h = null;
            p232r2.c.f35075d.a().a(this.f18872z0, this.f18833g);
            this.f18833g = null;
        }
        this.f18806B0.removeMessages(1);
        this.f18856r0.a();
        this.f18858s0.b();
        this.f18825c.h(this);
        Handler handler = this.f18809E;
        if (handler == null || (runnable = this.f18810F) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f18810F = null;
    }

    private p230r0.r R0(boolean z10) {
        return C1361i.g(this.f18852p0, z10 ? this.f18825c : null, this.f18818U.j());
    }

    private boolean R1() {
        return this.f18832f0 || this.f18818U.p() == null || this.f18865w || this.f18854q0.requestAudioFocus(this.f18860t0, 3, 1) == 1;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0154  */
    /* JADX WARN: Code duplicated, block: B:61:0x0183  */
    /* JADX WARN: Code duplicated, block: B:62:0x0188  */
    /* JADX WARN: Code duplicated, block: B:70:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d4 A[RETURN] */
    private J0.D S0(Uri uri, String str, final A0.u uVar, long j10, long j11) {
        String lastPathSegment;
        int iE0;
        J0.D.a factory;
        J0.D.a aVarE;
        final O0.e.a aVar;
        l0.x.c cVarH;
        p152l0.x xVarA;
        J0.D dC;
        if (uri == null) {
            throw new IllegalStateException("Invalid video uri");
        }
        if ("rtsp".equals(str)) {
            iE0 = 3;
        } else {
            if (TextUtils.isEmpty(str)) {
                lastPathSegment = uri.getLastPathSegment();
            } else {
                lastPathSegment = "." + str;
            }
            iE0 = p191o0.N.E0(lastPathSegment);
        }
        this.f18823b.a(this.f18838i0);
        l0.x.c cVarH2 = new l0.x.c().h(uri);
        p152l0.z zVarA = C1356d.a(this.f18818U.k());
        if (zVarA != null) {
            cVarH2.d(zVarA);
        }
        List listT0 = T0();
        if (listT0 != null) {
            cVarH2.f(listT0);
        }
        this.f18818U.b();
        cVarH2.b(C1356d.b(this.f18818U.c()).f());
        ArrayList arrayList = new ArrayList();
        A0.w c0680l = uVar != null ? new A0.w() { // from class: com.brentvatne.exoplayer.L
            @Override // A0.w
            public final A0.u a(p152l0.x xVar) {
                return X.Z(uVar, xVar);
            }
        } : new C0680l();
        if (iE0 != 0) {
            if (iE0 == 1) {
                factory = new SsMediaSource.Factory(new androidx.media3.exoplayer.smoothstreaming.a.C0270a(this.f18831f), P0(false));
            } else if (iE0 == 2) {
                r0.g.a aVarA = this.f18831f;
                if (this.f18812H && !this.f18813I) {
                    aVarA = C.f18771a.a(R0(true));
                }
                aVarE = new HlsMediaSource.Factory(aVarA).i(this.f18818U.o());
            } else {
                if (iE0 == 3) {
                    p219q2.a.b("Exo Player Exception", "RTSP is not enabled!");
                    throw new IllegalStateException("RTSP is not enabled!");
                }
                if (iE0 != 4) {
                    throw new IllegalStateException("Unsupported type: " + iE0);
                }
                if ("asset".equals(uri.getScheme())) {
                    try {
                        aVarE = new J0.W.b(C1361i.b(this.f18852p0, uri));
                    } catch (Exception unused) {
                        throw new IllegalStateException("cannot open input file:" + uri);
                    }
                } else {
                    aVarE = ("file".equals(uri.getScheme()) || !this.f18812H) ? new J0.W.b(this.f18831f) : new J0.W.b(C.f18771a.a(R0(true)));
                }
            }
            aVar = this.f18804A0;
            if (aVar != null) {
                Objects.requireNonNull(aVar);
                aVarE = aVarE.e(new O0.e.a() { // from class: com.brentvatne.exoplayer.M
                    @Override // O0.e.a
                    public final O0.e a(p152l0.x xVar) {
                        return aVar.a(xVar);
                    }
                });
            }
            r2.c.a aVar2 = p232r2.c.f35075d;
            J0.D.a aVar3 = (J0.D.a) I.a(aVar2.a().i(this.f18818U, aVarE, this.f18831f), aVarE);
            cVarH2.e(arrayList);
            cVarH = aVar2.a().h(this.f18818U, cVarH2);
            if (cVarH != null) {
                xVarA = cVarH.a();
            } else {
                xVarA = cVarH2.a();
            }
            dC = aVar3.f(c0680l).d(this.f18823b.b(this.f18818U.l())).c(xVarA);
            if (j10 < 0 && j11 >= 0) {
                return new C0789f(dC, j10 * 1000, j11 * 1000);
            }
            if (j10 >= 0) {
                return new C0789f(dC, 1000 * j10, Long.MIN_VALUE);
            }
            if (j11 >= 0) {
                return new C0789f(dC, 0L, j11 * 1000);
            }
            return dC;
        }
        factory = new DashMediaSource.Factory(new androidx.media3.exoplayer.dash.d.a(this.f18831f), P0(false));
        aVarE = factory;
        aVar = this.f18804A0;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
            aVarE = aVarE.e(new O0.e.a() { // from class: com.brentvatne.exoplayer.M
                @Override // O0.e.a
                public final O0.e a(p152l0.x xVar) {
                    return aVar.a(xVar);
                }
            });
        }
        r2.c.a aVar4 = p232r2.c.f35075d;
        J0.D.a aVar5 = (J0.D.a) I.a(aVar4.a().i(this.f18818U, aVarE, this.f18831f), aVarE);
        cVarH2.e(arrayList);
        cVarH = aVar4.a().h(this.f18818U, cVarH2);
        if (cVarH != null) {
            xVarA = cVarH.a();
        } else {
            xVarA = cVarH2.a();
        }
        dC = aVar5.f(c0680l).d(this.f18823b.b(this.f18818U.l())).c(xVarA);
        if (j10 < 0) {
        }
        if (j10 >= 0) {
            return new C0789f(dC, 1000 * j10, Long.MIN_VALUE);
        }
        if (j11 >= 0) {
            return new C0789f(dC, 0L, j11 * 1000);
        }
        return dC;
    }

    private void S1() {
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer != null) {
            if (!exoPlayer.L()) {
                setPlayWhenReady(true);
            }
            setKeepScreenOn(this.f18840j0);
        }
    }

    private List T0() {
        String str;
        if (this.f18818U.m() == null || this.f18818U.m().a().isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (p193o2.g gVar : this.f18818U.m().a()) {
            try {
                String str2 = "external-subtitle-" + i10;
                String strF = gVar.f();
                if (strF == null || strF.isEmpty()) {
                    strF = "External " + (i10 + 1);
                    if (gVar.e() != null && !gVar.e().isEmpty()) {
                        strF = strF + " (" + gVar.e() + ")";
                    }
                }
                l0.x.k.a aVarO = new l0.x.k.a(gVar.h()).k(str2).n(gVar.g()).l(strF).o(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                if (gVar.e() != null && !gVar.e().isEmpty()) {
                    aVarO.m(gVar.e());
                }
                if (i10 == 0 && ((str = this.f18828d0) == null || "disabled".equals(str))) {
                    aVarO.p(1);
                } else {
                    aVarO.p(0);
                }
                arrayList.add(aVarO.i());
                p219q2.a.a("ReactExoplayerView", "Created subtitle configuration: " + str2 + " - " + strF + " (" + gVar.g() + ")");
                i10++;
            } catch (Exception e10) {
                p219q2.a.b("ReactExoplayerView", "Error creating SubtitleConfiguration for URI " + gVar.h() + ": " + e10.getMessage());
            }
        }
        if (!arrayList.isEmpty()) {
            p219q2.a.a("ReactExoplayerView", "Built " + arrayList.size() + " external subtitle configurations");
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private void U0(EnumC1353a enumC1353a) {
        if (this.f18833g != null) {
            int iC = enumC1353a.c();
            this.f18833g.m(new C2197d.e().c(p191o0.N.P(iC)).b(p191o0.N.M(iC)).a(), false);
            AudioManager audioManager = (AudioManager) this.f18852p0.getSystemService("audio");
            boolean z10 = enumC1353a == EnumC1353a.SPEAKER;
            audioManager.setMode(z10 ? 0 : 3);
            audioManager.setSpeakerphoneOn(z10);
        }
    }

    private void U1(String str, String str2) {
        int iK1;
        String str3;
        String str4;
        if (this.f18833g == null || this.f18835h == null) {
            return;
        }
        p219q2.a.a("ReactExoplayerView", "selectTextTrackInternal: type=" + str + ", value=" + str2);
        N0.n.e.a aVarG = this.f18835h.c().a();
        if ("disabled".equals(str) || str2 == null) {
            aVarG.N(3, true);
        } else {
            aVarG.N(3, false);
            aVarG.E(3);
            N0.z.a aVarO = this.f18835h.o();
            if (aVarO != null && (iK1 = k1(3)) != -1) {
                l0 l0VarF = aVarO.f(iK1);
                boolean z10 = false;
                for (int i10 = 0; i10 < l0VarF.f4046a; i10++) {
                    p152l0.L lB = l0VarF.b(i10);
                    for (int i11 = 0; i11 < lB.f31122a; i11++) {
                        C2212t c2212tA = lB.a(i11);
                        if (("language".equals(str) && (str4 = c2212tA.f31410d) != null && str4.equals(str2)) || (("title".equals(str) && (str3 = c2212tA.f31408b) != null && str3.equals(str2)) || ("index".equals(str) && p219q2.b.i(str2, -1) == i11))) {
                            aVarG.h0(new p152l0.M(lB, Arrays.asList(Integer.valueOf(i11))));
                            z10 = true;
                            break;
                        }
                    }
                    if (z10) {
                        break;
                    }
                }
                if (!z10) {
                    p219q2.a.f("ReactExoplayerView", "Text track not found for type=" + str + ", value=" + str2 + ". Keeping current selection.");
                }
            }
        }
        try {
            this.f18835h.m(aVarG.D());
            this.f18809E.postDelayed(new Runnable() { // from class: com.brentvatne.exoplayer.Q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18790a.F1();
                }
            }, 100L);
        } catch (Exception e10) {
            p219q2.a.b("ReactExoplayerView", "Error setting text track parameters: " + e10.getMessage());
        }
    }

    private void W0() {
        try {
            ServiceConnection serviceConnection = this.f18839j;
            if (serviceConnection != null) {
                this.f18852p0.unbindService(serviceConnection);
            }
        } catch (Exception unused) {
            p219q2.a.f("ReactExoplayerView", "Cloud not cleanup playback service");
        }
    }

    private void X0() {
        this.f18806B0.removeMessages(1);
    }

    private void Y0() {
        this.f18845m = -1;
        this.f18847n = -9223372036854775807L;
    }

    public static /* synthetic */ A0.u Z(A0.u uVar, p152l0.x xVar) {
        return uVar;
    }

    private void Z1() {
        if (!this.f18850o0 || this.f18833g == null) {
            return;
        }
        this.f18839j = new b();
        Intent intent = new Intent(this.f18852p0, (Class<?>) c0.class);
        intent.setAction("androidx.media3.session.MediaSessionService");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            this.f18852p0.startForegroundService(intent);
        } else {
            this.f18852p0.startService(intent);
        }
        this.f18852p0.bindService(intent, this.f18839j, i10 >= 29 ? 4097 : 1);
    }

    private void a1() {
        CookieHandler cookieHandler = CookieHandler.getDefault();
        CookieManager cookieManager = f18802C0;
        if (cookieHandler != cookieManager) {
            CookieHandler.setDefault(cookieManager);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        C1364l c1364l = new C1364l(getContext());
        this.f18827d = c1364l;
        c1364l.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.brentvatne.exoplayer.U
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                this.f18793a.y1(view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
        this.f18827d.setLayoutParams(layoutParams);
        addView(this.f18827d, 0, layoutParams);
        this.f18827d.setFocusable(this.f18834g0);
    }

    private void a2() {
        this.f18806B0.sendEmptyMessage(1);
    }

    private void b2() {
        K1();
        Q1();
    }

    private void c2() {
        C1364l c1364l = this.f18827d;
        if (c1364l == null) {
            return;
        }
        c1364l.setControllerShowTimeoutMs(5000);
        this.f18827d.setControllerAutoShow(true);
        this.f18827d.setControllerHideOnTouch(true);
        d2();
    }

    private void d2() {
        C1364l c1364l = this.f18827d;
        if (c1364l == null) {
            return;
        }
        c1364l.setUseController(!this.f18814Q.a());
    }

    private p193o2.l e1(C2212t c2212t, int i10, N0.A a10, p152l0.L l10) {
        p193o2.l lVar = new p193o2.l();
        lVar.g(i10);
        String str = c2212t.f31420n;
        if (str != null) {
            lVar.i(str);
        }
        String str2 = c2212t.f31410d;
        if (str2 != null) {
            lVar.h(str2);
        }
        String str3 = c2212t.f31408b;
        if (str3 != null) {
            lVar.k(str3);
        }
        lVar.j(w1(a10, l10, i10));
        return lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e2() {
        if (this.f18833g != null) {
            if (this.f18827d != null && v1() && this.f18848n0) {
                this.f18827d.e();
            }
            long jK = (((long) this.f18833g.k()) * this.f18833g.B()) / 100;
            long jB = this.f18833g.B();
            long jP0 = this.f18833g.p0();
            if (jP0 > jB) {
                jP0 = jB;
            }
            if (this.f18862u0 == jP0 && this.f18864v0 == jK && this.f18866w0 == jB) {
                return;
            }
            this.f18862u0 = jP0;
            this.f18864v0 = jK;
            this.f18866w0 = jB;
            this.f18821a.f33668d.invoke(Long.valueOf(jP0), Long.valueOf(jK), Long.valueOf(this.f18833g.B()), Double.valueOf(j1(jP0)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p193o2.m f1(C2212t c2212t, int i10) {
        p193o2.m mVar = new p193o2.m();
        int i11 = c2212t.f31426t;
        if (i11 == -1) {
            i11 = 0;
        }
        mVar.o(i11);
        int i12 = c2212t.f31427u;
        if (i12 == -1) {
            i12 = 0;
        }
        mVar.k(i12);
        int i13 = c2212t.f31415i;
        mVar.i(i13 != -1 ? i13 : 0);
        mVar.m(c2212t.f31429w);
        String str = c2212t.f31416j;
        if (str != null) {
            mVar.j(str);
        }
        String strValueOf = c2212t.f31407a;
        if (strValueOf == null) {
            strValueOf = String.valueOf(i10);
        }
        mVar.n(strValueOf);
        mVar.l(i10);
        return mVar;
    }

    private void f2() {
        this.f18845m = this.f18833g.e0();
        this.f18847n = this.f18833g.b0() ? Math.max(0L, this.f18833g.p0()) : -9223372036854775807L;
    }

    private void g1() {
        p1();
        setControls(this.f18848n0);
        O0();
    }

    private void g2() {
        if (this.f18827d == null) {
            return;
        }
        this.f18827d.setShowSubtitleButton(!(this.f18818U.m() == null || this.f18818U.m().a().isEmpty()) || m1());
    }

    private ArrayList<p193o2.l> getAudioTrackInfo() {
        ArrayList<p193o2.l> arrayList = new ArrayList<>();
        N0.n nVar = this.f18835h;
        if (nVar != null) {
            N0.z.a aVarO = nVar.o();
            int iK1 = k1(1);
            if (aVarO != null && iK1 != -1) {
                l0 l0VarF = aVarO.f(iK1);
                N0.A a10 = this.f18833g.c().a(1);
                for (int i10 = 0; i10 < l0VarF.f4046a; i10++) {
                    p152l0.L lB = l0VarF.b(i10);
                    C2212t c2212tA = lB.a(0);
                    boolean z10 = a10 != null && a10.m() == lB;
                    p193o2.l lVarE1 = e1(c2212tA, i10, a10, lB);
                    int i11 = c2212tA.f31415i;
                    if (i11 == -1) {
                        i11 = 0;
                    }
                    lVarE1.f(i11);
                    lVarE1.j(z10);
                    arrayList.add(lVarE1);
                }
            }
        }
        return arrayList;
    }

    private ArrayList<p193o2.l> getBasicAudioTrackInfo() {
        ArrayList<p193o2.l> arrayList = new ArrayList<>();
        N0.n nVar = this.f18835h;
        if (nVar != null) {
            N0.z.a aVarO = nVar.o();
            int iK1 = k1(1);
            if (aVarO != null && iK1 != -1) {
                l0 l0VarF = aVarO.f(iK1);
                for (int i10 = 0; i10 < l0VarF.f4046a; i10++) {
                    C2212t c2212tA = l0VarF.b(i10).a(0);
                    p193o2.l lVar = new p193o2.l();
                    lVar.g(i10);
                    String str = c2212tA.f31410d;
                    if (str == null) {
                        str = "unknown";
                    }
                    lVar.h(str);
                    String str2 = c2212tA.f31408b;
                    if (str2 == null) {
                        str2 = "Track " + (i10 + 1);
                    }
                    lVar.k(str2);
                    lVar.j(false);
                    String str3 = c2212tA.f31420n;
                    if (str3 != null) {
                        lVar.i(str3);
                    }
                    int i11 = c2212tA.f31415i;
                    if (i11 == -1) {
                        i11 = 0;
                    }
                    lVar.f(i11);
                    arrayList.add(lVar);
                }
                p219q2.a.a("ReactExoplayerView", "getBasicAudioTrackInfo: returning " + arrayList.size() + " audio tracks (no selection status)");
            }
        }
        return arrayList;
    }

    private ArrayList<p193o2.l> getBasicTextTrackInfo() {
        ArrayList<p193o2.l> arrayList = new ArrayList<>();
        N0.n nVar = this.f18835h;
        if (nVar != null) {
            N0.z.a aVarO = nVar.o();
            int iK1 = k1(3);
            if (aVarO != null && iK1 != -1) {
                l0 l0VarF = aVarO.f(iK1);
                for (int i10 = 0; i10 < l0VarF.f4046a; i10++) {
                    p152l0.L lB = l0VarF.b(i10);
                    for (int i11 = 0; i11 < lB.f31122a; i11++) {
                        C2212t c2212tA = lB.a(i11);
                        p193o2.l lVar = new p193o2.l();
                        lVar.g(arrayList.size());
                        String str = c2212tA.f31420n;
                        if (str != null) {
                            lVar.i(str);
                        }
                        String str2 = c2212tA.f31410d;
                        if (str2 != null) {
                            lVar.h(str2);
                        }
                        String str3 = c2212tA.f31407a;
                        boolean z10 = str3 != null && str3.startsWith("external-subtitle-");
                        String str4 = c2212tA.f31408b;
                        if (str4 != null && !str4.isEmpty()) {
                            lVar.k(c2212tA.f31408b);
                        } else if (z10) {
                            lVar.k("External " + (i11 + 1));
                        } else {
                            lVar.k("Track " + (arrayList.size() + 1));
                        }
                        lVar.j(false);
                        arrayList.add(lVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private ArrayList<p193o2.l> getTextTrackInfo() {
        ArrayList<p193o2.l> arrayList = new ArrayList<>();
        N0.n nVar = this.f18835h;
        if (nVar != null) {
            N0.z.a aVarO = nVar.o();
            int iK1 = k1(3);
            if (aVarO != null && iK1 != -1) {
                N0.A a10 = this.f18833g.c().a(3);
                l0 l0VarF = aVarO.f(iK1);
                for (int i10 = 0; i10 < l0VarF.f4046a; i10++) {
                    p152l0.L lB = l0VarF.b(i10);
                    for (int i11 = 0; i11 < lB.f31122a; i11++) {
                        C2212t c2212tA = lB.a(i11);
                        p193o2.l lVarE1 = e1(c2212tA, i11, a10, lB);
                        String str = c2212tA.f31407a;
                        boolean z10 = str != null && str.startsWith("external-subtitle-");
                        w1(a10, lB, i11);
                        lVarE1.g(arrayList.size());
                        if (lVarE1.d() == null || lVarE1.d().isEmpty()) {
                            if (z10) {
                                lVarE1.k("External " + (i11 + 1));
                            } else {
                                lVarE1.k("Track " + (arrayList.size() + 1));
                            }
                        }
                        arrayList.add(lVarE1);
                    }
                }
            }
        }
        return arrayList;
    }

    private ArrayList<p193o2.m> getVideoTrackInfo() {
        ArrayList<p193o2.m> arrayList = new ArrayList<>();
        N0.n nVar = this.f18835h;
        if (nVar != null) {
            N0.z.a aVarO = nVar.o();
            int iK1 = k1(2);
            if (aVarO != null && iK1 != -1) {
                l0 l0VarF = aVarO.f(iK1);
                for (int i10 = 0; i10 < l0VarF.f4046a; i10++) {
                    p152l0.L lB = l0VarF.b(i10);
                    for (int i11 = 0; i11 < lB.f31122a; i11++) {
                        C2212t c2212tA = lB.a(i11);
                        if (u1(c2212tA)) {
                            arrayList.add(f1(c2212tA, i11));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private ArrayList<p193o2.m> getVideoTrackInfoFromManifest() {
        return l1(0);
    }

    private void h2() {
        final int i10;
        int i11;
        if (this.f18833g.h() || !this.f18849o) {
            return;
        }
        int i12 = 0;
        this.f18849o = false;
        String str = this.f18820W;
        if (str != null) {
            V1(str, this.f18822a0);
        }
        String str2 = this.f18824b0;
        if (str2 != null) {
            Y1(str2, this.f18826c0);
        }
        String str3 = this.f18828d0;
        if (str3 != null) {
            W1(str3, this.f18830e0);
        }
        C2212t c2212tB = this.f18833g.b();
        boolean z10 = c2212tB != null && ((i11 = c2212tB.f31429w) == 90 || i11 == 270);
        if (c2212tB != null) {
            i10 = z10 ? c2212tB.f31427u : c2212tB.f31426t;
        } else {
            i10 = 0;
        }
        if (c2212tB != null) {
            i12 = z10 ? c2212tB.f31426t : c2212tB.f31427u;
        }
        final int i13 = i12;
        final String str4 = c2212tB != null ? c2212tB.f31407a : null;
        final long jB = this.f18833g.B();
        final long jP0 = this.f18833g.p0();
        final ArrayList<p193o2.l> audioTrackInfo = getAudioTrackInfo();
        final ArrayList<p193o2.l> textTrackInfo = getTextTrackInfo();
        if (this.f18818U.e() != -1) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.brentvatne.exoplayer.P
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18782a.I1(jB, jP0, i10, i13, audioTrackInfo, textTrackInfo, str4);
                }
            });
            return;
        }
        this.f18821a.f33666b.e(Long.valueOf(jB), Long.valueOf(jP0), Integer.valueOf(i10), Integer.valueOf(i13), audioTrackInfo, textTrackInfo, getVideoTrackInfo(), str4);
        g2();
        O1();
    }

    private int i1(l0 l0Var) {
        if (l0Var.f4046a == 0) {
            return -1;
        }
        String language = Locale.getDefault().getLanguage();
        String iSO3Language = Locale.getDefault().getISO3Language();
        for (int i10 = 0; i10 < l0Var.f4046a; i10++) {
            String str = l0Var.b(i10).a(0).f31410d;
            if (str != null && (str.equals(language) || str.equals(iSO3Language))) {
                return i10;
            }
        }
        return 0;
    }

    private ArrayList l1(int i10) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        try {
            ArrayList arrayList = (ArrayList) executorServiceNewSingleThreadExecutor.submit(new c(this.f18831f.a(), this.f18818U.p(), (this.f18818U.e() * 1000) - 100)).get(3000L, TimeUnit.MILLISECONDS);
            if (arrayList == null && i10 < 1) {
                return l1(i10 + 1);
            }
            executorServiceNewSingleThreadExecutor.shutdown();
            return arrayList;
        } catch (Exception e10) {
            p219q2.a.f("ReactExoplayerView", "error in getVideoTrackInfoFromManifest handling request:" + e10.getMessage());
            return null;
        }
    }

    private boolean m1() {
        N0.n nVar;
        N0.z.a aVarO;
        int iK1;
        if (this.f18833g == null || (nVar = this.f18835h) == null || (aVarO = nVar.o()) == null || (iK1 = k1(3)) == -1) {
            return false;
        }
        l0 l0VarF = aVarO.f(iK1);
        for (int i10 = 0; i10 < l0VarF.f4046a; i10++) {
            p152l0.L lB = l0VarF.b(i10);
            for (int i11 = 0; i11 < lB.f31122a; i11++) {
                String str = lB.a(i11).f31407a;
                if (str == null || !str.startsWith("external-subtitle-")) {
                    return true;
                }
            }
        }
        return false;
    }

    private K0.b n1(J0.D d10, p193o2.i iVar) {
        iVar.b();
        iVar.p();
        return null;
    }

    private void o1() {
        this.f18813I = p232r2.c.f35075d.a().k(this.f18818U);
        final Activity currentActivity = this.f18852p0.getCurrentActivity();
        final p193o2.i iVar = this.f18818U;
        Runnable runnable = new Runnable() { // from class: com.brentvatne.exoplayer.V
            @Override // java.lang.Runnable
            public final void run() {
                this.f18794a.B1(iVar, this, currentActivity);
            }
        };
        this.f18810F = runnable;
        this.f18809E.postDelayed(runnable, 1L);
    }

    private void p1() {
        this.f18827d.setPlayer(this.f18833g);
        this.f18827d.setControllerVisibilityListener(new PlayerView.d() { // from class: com.brentvatne.exoplayer.N
            @Override // androidx.media3.ui.PlayerView.d
            public final void a(int i10) {
                this.f18780a.C1(i10);
            }
        });
        this.f18827d.setFullscreenButtonClickListener(new PlayerView.e() { // from class: com.brentvatne.exoplayer.O
            @Override // androidx.media3.ui.PlayerView.e
            public final void a(boolean z10) {
                this.f18781a.D1(z10);
            }
        });
        c2();
    }

    private void q1(X x10) {
        N0.n nVar = new N0.n(getContext(), new C0819a.b());
        x10.f18835h = nVar;
        N0.n.e.a aVarG = this.f18835h.G();
        int i10 = this.f18803A;
        if (i10 == 0) {
            i10 = ViewDefaults.NUMBER_OF_LINES;
        }
        nVar.e0(aVarG.t0(i10));
        f fVar = new f(new O0.g(true, 65536), this.f18818U.c());
        long jG = this.f18818U.c().g();
        if (jG > 0) {
            this.f18823b.d(jG);
            this.f18825c = this.f18823b.c();
        }
        p282v0.m mVarJ = new p282v0.m(getContext()).m(0).l(true).j();
        J0.r rVar = new J0.r(this.f18831f);
        if (this.f18812H && !this.f18813I) {
            rVar.p(C.f18771a.a(R0(true)));
        }
        rVar.s(new K0.a.InterfaceC0091a() { // from class: com.brentvatne.exoplayer.K
            @Override // K0.a.InterfaceC0091a
            public final K0.a a(l0.x.b bVar) {
                X.w0(this.f18777a, bVar);
                return null;
            }
        }, this.f18827d.getPlayerView());
        this.f18833g = new ExoPlayer.b(getContext(), mVarJ).m(x10.f18835h).j(this.f18825c).k(fVar).l(rVar).i();
        p232r2.c.f35075d.a().b(this.f18872z0, this.f18833g);
        P1();
        this.f18833g.l(x10);
        this.f18833g.f(this.f18859t ? 0.0f : this.f18871z * 1.0f);
        this.f18827d.setPlayer(this.f18833g);
        this.f18856r0.b(x10);
        this.f18858s0.c();
        this.f18825c.i(new Handler(), x10);
        setPlayWhenReady(!this.f18855r);
        this.f18837i = true;
        this.f18833g.d(new p152l0.E(this.f18867x, 1.0f));
        U0(this.f18869y);
        if (this.f18850o0) {
            Z1();
        }
    }

    private A0.u r1() {
        UUID uuidC0;
        int i10;
        p193o2.f fVarH = this.f18818U.h();
        if (fVarH == null || fVarH.c() == null || (uuidC0 = p191o0.N.c0(fVarH.c())) == null) {
            return null;
        }
        try {
            p219q2.a.a("ReactExoplayerView", "drm buildDrmSessionManager");
            return Q0(uuidC0, fVarH);
        } catch (A0.N e10) {
            if (p191o0.N.f33109a < 18) {
                i10 = p232r2.a.f35072a;
            } else {
                i10 = e10.f121a == 1 ? p232r2.a.f35074c : p232r2.a.f35073b;
            }
            this.f18821a.f33667c.invoke(getResources().getString(i10), e10, "3003");
            return null;
        }
    }

    private void s1(p193o2.i iVar) {
        ExoPlayer exoPlayer;
        if (iVar.p() == null) {
            return;
        }
        A0.u uVarR1 = r1();
        if (uVarR1 == null && iVar.h() != null && iVar.h().c() != null) {
            p219q2.a.b("ReactExoplayerView", "Failed to initialize DRM Session Manager Framework!");
            return;
        }
        J0.D dS0 = S0(iVar.p(), iVar.i(), uVarR1, iVar.g(), iVar.f());
        J0.D d10 = (J0.D) I.a(n1(dS0, iVar), dS0);
        while (true) {
            exoPlayer = this.f18833g;
            if (exoPlayer != null) {
                break;
            }
            try {
                wait();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                p219q2.a.b("ReactExoplayerView", e10.toString());
            }
        }
        int i10 = this.f18845m;
        if (i10 != -1) {
            exoPlayer.I(i10, this.f18847n);
            this.f18833g.l0(d10, false);
        } else if (iVar.n() > 0) {
            this.f18833g.i0(d10, iVar.n());
        } else {
            this.f18833g.l0(d10, true);
        }
        this.f18833g.a();
        this.f18837i = false;
        N1();
        this.f18821a.f33665a.invoke();
        this.f18849o = true;
        g1();
    }

    private void setPlayWhenReady(boolean z10) {
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer == null) {
            return;
        }
        if (!z10) {
            exoPlayer.s(false);
            return;
        }
        boolean zR1 = R1();
        this.f18865w = zR1;
        if (zR1) {
            this.f18833g.s(true);
        }
    }

    private static boolean t1(p152l0.D d10) {
        return d10.f31034a == 1002;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean u1(C2212t c2212t) {
        int i10 = c2212t.f31426t;
        if (i10 == -1) {
            i10 = 0;
        }
        int i11 = c2212t.f31427u;
        if (i11 == -1) {
            i11 = 0;
        }
        float f10 = c2212t.f31428v;
        if (f10 == -1.0f) {
            f10 = 0.0f;
        }
        String str = c2212t.f31420n;
        if (str == null) {
            return true;
        }
        try {
            return E0.F.s(str, false, false).u(i10, i11, f10);
        } catch (Exception unused) {
            return true;
        }
    }

    private boolean v1() {
        ExoPlayer exoPlayer = this.f18833g;
        return exoPlayer != null && exoPlayer.h();
    }

    public static /* synthetic */ K0.a w0(X x10, l0.x.b bVar) {
        x10.E1(bVar);
        return null;
    }

    private static boolean w1(N0.A a10, p152l0.L l10, int i10) {
        return (a10 == null || a10.m() != l10 || a10.l(i10) == -1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        C1377z.j(this.f18852p0, this.f18863v, this.f18827d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1(p193o2.i iVar, X x10) {
        if (this.f18868x0 && iVar == this.f18818U) {
            return;
        }
        try {
            s1(iVar);
        } catch (Exception e10) {
            x10.f18837i = true;
            p219q2.a.b("ReactExoplayerView", "Failed to initialize Player! 1");
            p219q2.a.b("ReactExoplayerView", e10.toString());
            e10.printStackTrace();
            this.f18821a.f33667c.invoke(e10.toString(), e10, "1001");
        }
    }

    @Override // A0.t
    public void D(int i10, J0.D.b bVar) {
        p219q2.a.a("DRM Info", "onDrmKeysLoaded");
    }

    @Override // O0.d.a
    public void G(int i10, long j10, long j11) {
        int i11;
        int i12;
        if (this.f18846m0) {
            ExoPlayer exoPlayer = this.f18833g;
            int i13 = 0;
            if (exoPlayer == null) {
                this.f18821a.f33669e.invoke(Long.valueOf(j11), 0, 0, null);
                return;
            }
            C2212t c2212tB = exoPlayer.b();
            boolean z10 = c2212tB != null && ((i12 = c2212tB.f31429w) == 90 || i12 == 270);
            if (c2212tB != null) {
                i11 = z10 ? c2212tB.f31427u : c2212tB.f31426t;
            } else {
                i11 = 0;
            }
            if (c2212tB != null) {
                i13 = z10 ? c2212tB.f31426t : c2212tB.f31427u;
            }
            this.f18821a.f33669e.invoke(Long.valueOf(j11), Integer.valueOf(i13), Integer.valueOf(i11), c2212tB != null ? c2212tB.f31407a : null);
        }
    }

    @Override // A0.t
    public void I(int i10, J0.D.b bVar, int i11) {
        p219q2.a.a("DRM Info", "onDrmSessionAcquired");
    }

    @Override // A0.t
    public void K(int i10, J0.D.b bVar, Exception exc) {
        p219q2.a.a("DRM Info", "onDrmSessionManagerError");
        this.f18821a.f33667c.invoke("onDrmSessionManagerError", exc, "3002");
    }

    @Override // l0.F.d
    public void M(p152l0.F f10, l0.F.c cVar) {
        String str;
        String str2;
        if (cVar.a(4) || cVar.a(5)) {
            int iC0 = f10.c0();
            boolean zL = f10.L();
            String str3 = "onStateChanged: playWhenReady=" + zL + ", playbackState=";
            this.f18821a.f33684t.invoke(Float.valueOf((zL && iC0 == 3) ? 1.0f : 0.0f));
            if (iC0 != 1) {
                if (iC0 == 2) {
                    str2 = str3 + "buffering";
                    J1(true);
                    X0();
                    setKeepScreenOn(this.f18840j0);
                } else if (iC0 == 3) {
                    str = str3 + "ready";
                    this.f18821a.f33677m.invoke();
                    J1(false);
                    X0();
                    a2();
                    h2();
                    if (this.f18808D && this.f18807C) {
                        this.f18808D = false;
                        X1(2, this.f18824b0, this.f18826c0);
                    }
                    C1364l c1364l = this.f18827d;
                    if (c1364l != null) {
                        c1364l.i();
                    }
                    setKeepScreenOn(this.f18840j0);
                } else if (iC0 != 4) {
                    str2 = str3 + "unknown";
                } else {
                    str2 = str3 + "ended";
                    e2();
                    this.f18821a.f33672h.invoke();
                    K1();
                    setKeepScreenOn(false);
                }
                p219q2.a.a("ReactExoplayerView", str2);
            }
            str = str3 + "idle";
            this.f18821a.f33680p.invoke();
            X0();
            if (!f10.L()) {
                setKeepScreenOn(false);
            }
            str2 = str;
            p219q2.a.a("ReactExoplayerView", str2);
        }
    }

    @Override // l0.F.d
    public void T(p152l0.D d10) {
        String str = "ExoPlaybackException: " + p152l0.D.b(d10.f31034a);
        String str2 = "2" + d10.f31034a;
        int i10 = d10.f31034a;
        if ((i10 == 6000 || i10 == 6002 || i10 == 6004 || i10 == 6006 || i10 == 6007) && !this.f18805B) {
            this.f18805B = true;
            this.f18837i = true;
            f2();
            o1();
            setPlayWhenReady(true);
            return;
        }
        this.f18821a.f33667c.invoke(str, d10, str2);
        this.f18837i = true;
        if (!t1(d10)) {
            f2();
            return;
        }
        Y0();
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer != null) {
            exoPlayer.n();
            this.f18833g.a();
        }
    }

    public void T1(long j10) {
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer != null) {
            exoPlayer.W(j10);
        }
    }

    @Override // A0.t
    public void V(int i10, J0.D.b bVar) {
        p219q2.a.a("DRM Info", "onDrmKeysRestored");
    }

    public void V0() {
        b2();
        this.f18852p0.removeLifecycleEventListener(this);
        Q1();
        this.f18868x0 = true;
    }

    public void V1(String str, String str2) {
        this.f18820W = str;
        this.f18822a0 = str2;
        if (this.f18848n0 || this.f18833g == null || this.f18835h == null) {
            return;
        }
        X1(1, str, str2);
    }

    public void W1(String str, String str2) {
        this.f18828d0 = str;
        this.f18830e0 = str2;
        U1(str, str2);
    }

    @Override // A0.t
    public void X(int i10, J0.D.b bVar) {
        p219q2.a.a("DRM Info", "onDrmSessionReleased");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0173  */
    /* JADX WARN: Code duplicated, block: B:35:0x007a A[EDGE_INSN: B:35:0x007a->B:120:0x01a1 BREAK  A[LOOP:0: B:27:0x005f->B:34:0x0077]] */
    /* JADX WARN: Code duplicated, block: B:85:0x0123  */
    public void X1(int i10, String str, String str2) {
        N0.z.a aVarO;
        int iI1;
        int i11;
        int i12;
        boolean z10;
        int i13;
        int i14;
        if (this.f18833g == null || this.f18835h == null || this.f18848n0) {
            return;
        }
        int iK1 = k1(i10);
        int i15 = -1;
        if (iK1 == -1 || (aVarO = this.f18835h.o()) == null) {
            return;
        }
        l0 l0VarF = aVarO.f(iK1);
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        arrayList.add(0);
        String str3 = TextUtils.isEmpty(str) ? Constants.COLLATION_DEFAULT : str;
        if ("disabled".equals(str3)) {
            b1(iK1);
            return;
        }
        if ("language".equals(str3)) {
            iI1 = 0;
            while (true) {
                if (iI1 >= l0VarF.f4046a) {
                    iI1 = -1;
                    break;
                }
                String str4 = l0VarF.b(iI1).a(0).f31410d;
                if (str4 != null && str4.equals(str2)) {
                    break;
                } else {
                    iI1++;
                }
            }
        } else if ("title".equals(str3)) {
            iI1 = 0;
            while (true) {
                if (iI1 >= l0VarF.f4046a) {
                    iI1 = -1;
                    break;
                }
                String str5 = l0VarF.b(iI1).a(0).f31408b;
                if (str5 != null && str5.equals(str2)) {
                    break;
                } else {
                    iI1++;
                }
            }
        } else if ("index".equals(str3)) {
            int i17 = p219q2.b.i(str2, -1);
            if (i17 == -1) {
                iI1 = -1;
                break;
            }
            if (i10 == 2 && l0VarF.f4046a == 1) {
                if (i17 < l0VarF.b(0).f31122a) {
                    arrayList.set(0, Integer.valueOf(i17));
                }
                iI1 = 0;
            } else {
                if (i17 >= l0VarF.f4046a) {
                    iI1 = -1;
                    break;
                }
                iI1 = i17;
            }
        } else if ("resolution".equals(str3)) {
            int i18 = p219q2.b.i(str2, -1);
            if (i18 != -1) {
                int i19 = -1;
                int i20 = 0;
                while (i20 < l0VarF.f4046a) {
                    p152l0.L lB = l0VarF.b(i20);
                    C2212t c2212t = null;
                    int i21 = i15;
                    int i22 = i16;
                    C2212t c2212t2 = null;
                    while (true) {
                        if (i22 >= lB.f31122a) {
                            i11 = i20;
                            c2212t = c2212t2;
                            i12 = i21;
                            z10 = false;
                            break;
                        }
                        C2212t c2212tA = lB.a(i22);
                        int i23 = c2212tA.f31427u;
                        if (i23 == i18) {
                            arrayList.set(0, Integer.valueOf(i22));
                            i11 = i20;
                            i19 = i11;
                            z10 = true;
                            i12 = -1;
                            break;
                        }
                        int i24 = i20;
                        if (this.f18807C) {
                            if (c2212t2 != null) {
                                if ((c2212tA.f31415i > c2212t2.f31415i || i23 > c2212t2.f31427u) && i23 < i18) {
                                    i21 = i22;
                                    c2212t2 = c2212tA;
                                }
                            } else if (i23 < i18) {
                                i21 = i22;
                                c2212t2 = c2212tA;
                            }
                        }
                        i22++;
                        i20 = i24;
                    }
                    if (c2212t == null && this.f18807C && !z10) {
                        int i25 = ViewDefaults.NUMBER_OF_LINES;
                        for (int i26 = 0; i26 < lB.f31122a; i26++) {
                            int i27 = lB.a(i26).f31427u;
                            if (i27 < i25) {
                                arrayList.set(0, Integer.valueOf(i26));
                                i19 = i11;
                                i25 = i27;
                            }
                        }
                    }
                    if (c2212t != null && i12 != -1) {
                        arrayList.set(0, Integer.valueOf(i12));
                        i19 = i11;
                    }
                    i20 = i11 + 1;
                    i15 = -1;
                    i16 = 0;
                }
                iI1 = i19;
            } else {
                iI1 = -1;
            }
            i15 = -1;
        } else {
            if (i10 == 3 && p191o0.N.f33109a > 18) {
                CaptioningManager captioningManager = (CaptioningManager) this.f18852p0.getSystemService("captioning");
                if (captioningManager == null || !captioningManager.isEnabled()) {
                    iI1 = -1;
                } else {
                    iI1 = i1(l0VarF);
                }
            } else if (i10 == 1) {
                iI1 = i1(l0VarF);
            } else {
                i15 = -1;
                iI1 = -1;
            }
            i15 = -1;
        }
        if (iI1 == i15 && i10 == 2 && l0VarF.f4046a != 0) {
            p152l0.L lB2 = l0VarF.b(0);
            arrayList = new ArrayList(lB2.f31122a);
            for (int i28 = 0; i28 < lB2.f31122a; i28++) {
                arrayList.add(Integer.valueOf(i28));
            }
            int i29 = 0;
            for (int i30 = 0; i30 < arrayList.size(); i30++) {
                if (u1(lB2.a(i30))) {
                    i29++;
                }
            }
            if (arrayList.size() != 1) {
                ArrayList arrayList2 = new ArrayList(i29 + 1);
                for (int i31 = 0; i31 < arrayList.size(); i31++) {
                    if (u1(lB2.a(i31))) {
                        arrayList2.add((Integer) arrayList.get(i31));
                    }
                }
                arrayList = arrayList2;
            }
            i14 = -1;
            i13 = 0;
        } else {
            i13 = iI1;
            i14 = -1;
        }
        if (i13 == i14) {
            b1(iK1);
            return;
        }
        try {
            p152l0.M m10 = new p152l0.M(l0VarF.b(i13), arrayList);
            N0.n.e.a aVarW0 = this.f18835h.c().a().n0(true).o0(true).p0(true).w0(iK1, false);
            if (i10 != 1 || !str3.equals(Constants.COLLATION_DEFAULT)) {
                aVarW0.E(m10.a());
            }
            if (i10 == 2 && x1()) {
                int i32 = this.f18803A;
                aVarW0.t0(i32 == 0 ? ViewDefaults.NUMBER_OF_LINES : i32);
            } else {
                aVarW0.h0(m10);
            }
            if (i10 == 1) {
                aVarW0.q0(false);
                aVarW0.r0(false);
                p219q2.a.a("ReactExoplayerView", "Audio track selection: group=" + i13 + ", tracks=" + arrayList + ", override=" + m10);
            }
            this.f18835h.m(aVarW0.D());
            p219q2.a.a("ReactExoplayerView", "Applied track selection for type: " + i10 + ", group: " + i13);
        } catch (Exception e10) {
            p219q2.a.b("ReactExoplayerView", "Error applying track selection: " + e10.getMessage());
            e10.printStackTrace();
        }
    }

    public void Y1(String str, String str2) {
        this.f18824b0 = str;
        this.f18826c0 = str2;
        if (this.f18849o) {
            return;
        }
        X1(2, str, str2);
    }

    public void Z0() {
        ExoPlayer exoPlayer;
        if (this.f18818U.p() != null && (exoPlayer = this.f18833g) != null) {
            exoPlayer.stop();
            this.f18833g.j();
        }
        this.f18818U = new p193o2.i();
        this.f18831f = null;
        Y0();
    }

    public void b1(int i10) {
        N0.n nVar = this.f18835h;
        if (nVar == null) {
            return;
        }
        this.f18835h.m(nVar.c().a().w0(i10, true).D());
    }

    @Override // l0.F.d
    public void c0(boolean z10) {
    }

    public void c1() {
        PictureInPictureParams pictureInPictureParamsBuild;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f18863v.setActions(C1377z.q(this.f18852p0, this.f18855r, this.f18858s0));
            if (this.f18833g.c0() == 3) {
                this.f18863v.setAspectRatio(C1377z.k(this.f18833g));
            }
            pictureInPictureParamsBuild = this.f18863v.build();
        } else {
            pictureInPictureParamsBuild = null;
        }
        C1377z.p(this.f18852p0, pictureInPictureParamsBuild);
    }

    public void d1() {
        Activity currentActivity = this.f18852p0.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) currentActivity.getWindow().getDecorView().findViewById(R.id.content);
        if (!this.f18815R.isEmpty()) {
            if (this.f18827d.getParent().equals(viewGroup)) {
                viewGroup.removeView(this.f18827d);
            }
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                viewGroup.getChildAt(i10).setVisibility(((Integer) this.f18815R.get(i10)).intValue());
            }
            this.f18815R.clear();
        }
        if (currentActivity.isInPictureInPictureMode()) {
            currentActivity.moveTaskToBack(false);
        }
    }

    @Override // l0.F.d
    public void g0(float f10) {
        this.f18821a.f33685u.invoke(Float.valueOf(f10));
    }

    public boolean getPreventsDisplaySleepDuringVideoPlayback() {
        return this.f18840j0;
    }

    @Override // A0.t
    public void h0(int i10, J0.D.b bVar) {
        p219q2.a.a("DRM Info", "onDrmKeysRemoved");
    }

    public void h1(Promise promise) {
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer != null) {
            promise.resolve(Float.valueOf(exoPlayer.p0() / 1000.0f));
        } else {
            promise.reject("PLAYER_NOT_AVAILABLE", "Player is not initialized.");
        }
    }

    @Override // l0.F.d
    public void j(p152l0.E e10) {
        this.f18821a.f33684t.invoke(Float.valueOf(e10.f31040a));
    }

    public double j1(long j10) {
        l0.K.c cVar = new l0.K.c();
        if (!this.f18833g.C().q()) {
            this.f18833g.C().n(this.f18833g.e0(), cVar);
        }
        return cVar.f31109f + j10;
    }

    @Override // p245s2.b
    public void k() {
        this.f18821a.f33682r.invoke();
    }

    public int k1(int i10) {
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer == null) {
            return -1;
        }
        int iN = exoPlayer.N();
        for (int i11 = 0; i11 < iN; i11++) {
            if (this.f18833g.H(i11) == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        W0();
        super.onDetachedFromWindow();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        V0();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.f18853q = true;
        Activity currentActivity = this.f18852p0.getCurrentActivity();
        int i10 = p191o0.N.f33109a;
        boolean z10 = i10 >= 24 && currentActivity != null && currentActivity.isInPictureInPictureMode();
        boolean z11 = i10 >= 24 && currentActivity != null && currentActivity.isInMultiWindowMode();
        if (this.f18844l0 || z10 || z11) {
            return;
        }
        setPlayWhenReady(false);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        if (!this.f18844l0 || !this.f18853q) {
            setPlayWhenReady(!this.f18855r);
        }
        this.f18853q = false;
    }

    @Override // l0.F.d
    public void p(p152l0.A a10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < a10.w(); i10++) {
            l0.A.b bVarV = a10.v(i10);
            if (bVarV instanceof p086g1.i) {
                p086g1.i iVar = (p086g1.i) a10.v(i10);
                arrayList.add(new p193o2.k(iVar.f28279a, iVar instanceof p086g1.n ? ((p086g1.n) iVar).f28292c : ""));
            } else if (bVarV instanceof p044d1.a) {
                p044d1.a aVar = (p044d1.a) bVarV;
                arrayList.add(new p193o2.k(aVar.f27422a, aVar.f27423b));
            } else {
                p219q2.a.a("ReactExoplayerView", "unhandled metadata " + bVarV);
            }
        }
        this.f18821a.f33681q.invoke(arrayList);
    }

    @Override // l0.F.d
    public void q0(l0.F.e eVar, l0.F.e eVar2, int i10) {
        if (i10 == 1) {
            this.f18816S = true;
            this.f18817T = eVar2.f31062g;
            if (this.f18807C) {
                X1(2, this.f18824b0, this.f18826c0);
            }
        }
        if (this.f18837i) {
            f2();
        }
        if (this.f18807C) {
            X1(2, this.f18824b0, this.f18826c0);
            this.f18808D = true;
        }
        if (i10 == 0 && this.f18833g.h0() == 1) {
            e2();
            this.f18821a.f33672h.invoke();
        }
    }

    @Override // l0.F.d
    public void r0(p152l0.O o10) {
        p219q2.a.a("ReactExoplayerView", "onTracksChanged called - updating track information, controls=" + this.f18848n0);
        if (this.f18848n0) {
            ArrayList<p193o2.l> basicTextTrackInfo = getBasicTextTrackInfo();
            ArrayList<p193o2.l> basicAudioTrackInfo = getBasicAudioTrackInfo();
            ArrayList<p193o2.m> videoTrackInfo = getVideoTrackInfo();
            this.f18821a.f33687w.invoke(basicTextTrackInfo);
            this.f18821a.f33686v.invoke(basicAudioTrackInfo);
            this.f18821a.f33688x.invoke(videoTrackInfo);
        } else {
            ArrayList<p193o2.l> textTrackInfo = getTextTrackInfo();
            ArrayList<p193o2.l> audioTrackInfo = getAudioTrackInfo();
            ArrayList<p193o2.m> videoTrackInfo2 = getVideoTrackInfo();
            this.f18821a.f33687w.invoke(textTrackInfo);
            this.f18821a.f33686v.invoke(audioTrackInfo);
            this.f18821a.f33688x.invoke(videoTrackInfo2);
            Iterator<p193o2.l> it = audioTrackInfo.iterator();
            while (it.hasNext()) {
                it.next().e();
            }
        }
        g2();
    }

    @Override // l0.F.d
    public void s(p178n0.b bVar) {
        if (bVar.f32378a.isEmpty() || ((p178n0.a) bVar.f32378a.get(0)).f32341a == null) {
            return;
        }
        this.f18821a.f33689y.invoke(((p178n0.a) bVar.f32378a.get(0)).f32341a.toString());
    }

    @Override // l0.F.d
    public void s0(boolean z10) {
        if (z10 && this.f18816S) {
            this.f18821a.f33671g.invoke(Long.valueOf(this.f18833g.p0()), Long.valueOf(this.f18817T));
        }
        C1377z.i(this.f18852p0, this.f18863v, this.f18858s0, !z10);
        this.f18821a.f33670f.invoke(Boolean.valueOf(z10), Boolean.valueOf(this.f18816S));
        if (z10) {
            this.f18816S = false;
        }
    }

    public void setAudioOutput(EnumC1353a enumC1353a) {
        if (this.f18869y != enumC1353a) {
            this.f18869y = enumC1353a;
            U0(enumC1353a);
        }
    }

    public void setBufferingStrategy(o2.c.a aVar) {
        this.f18836h0 = aVar;
    }

    public void setCmcdConfigurationFactory(O0.e.a aVar) {
        this.f18804A0 = aVar;
    }

    public void setControls(boolean z10) {
        this.f18848n0 = z10;
        C1364l c1364l = this.f18827d;
        if (c1364l != null) {
            c1364l.setUseController(z10);
            if (z10) {
                this.f18827d.setControllerAutoShow(true);
                this.f18827d.setControllerHideOnTouch(true);
                this.f18827d.setControllerShowTimeoutMs(5000);
            }
        }
        if (z10) {
            N0();
        }
        O1();
    }

    public void setControlsStyles(p193o2.e eVar) {
        this.f18814Q = eVar;
        O1();
    }

    public void setDebug(boolean z10) {
        this.f18843l = z10;
        P1();
    }

    public void setDisableDisconnectError(boolean z10) {
        this.f18838i0 = z10;
    }

    public void setDisableFocus(boolean z10) {
        this.f18832f0 = z10;
    }

    public void setEnterPictureInPictureOnLeave(boolean z10) {
        this.f18861u = z10;
        if (this.f18833g != null) {
            C1377z.h(this.f18852p0, this.f18863v, z10);
        }
    }

    @Override // android.view.View
    public void setFocusable(boolean z10) {
        this.f18834g0 = z10;
        this.f18827d.setFocusable(z10);
    }

    public void setFullscreen(boolean z10) {
        if (z10 == this.f18851p) {
            return;
        }
        this.f18851p = z10;
        if (this.f18852p0.getCurrentActivity() == null) {
            return;
        }
        if (this.f18851p) {
            this.f18829e = new DialogC1366n(getContext(), this.f18827d, this, null, new d(true), this.f18814Q);
            this.f18821a.f33673i.invoke();
            DialogC1366n dialogC1366n = this.f18829e;
            if (dialogC1366n != null) {
                dialogC1366n.show();
            }
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.S
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18791a.G1();
                }
            });
            return;
        }
        this.f18821a.f33675k.invoke();
        DialogC1366n dialogC1366n2 = this.f18829e;
        if (dialogC1366n2 != null) {
            dialogC1366n2.dismiss();
            N1();
            setControls(this.f18848n0);
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.brentvatne.exoplayer.T
            @Override // java.lang.Runnable
            public final void run() {
                this.f18792a.H1();
            }
        });
    }

    protected void setIsInPictureInPicture(boolean z10) {
        this.f18821a.f33664A.invoke(Boolean.valueOf(z10));
        DialogC1366n dialogC1366n = this.f18829e;
        if (dialogC1366n != null && dialogC1366n.isShowing()) {
            if (z10) {
                this.f18829e.d();
                return;
            }
            return;
        }
        Activity currentActivity = this.f18852p0.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) currentActivity.getWindow().getDecorView().findViewById(R.id.content);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (!z10) {
            viewGroup.removeView(this.f18827d);
            if (this.f18815R.isEmpty()) {
                return;
            }
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                viewGroup.getChildAt(i10).setVisibility(((Integer) this.f18815R.get(i10)).intValue());
            }
            addView(this.f18827d, 0, layoutParams);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f18827d.getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.f18827d);
        }
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            if (viewGroup.getChildAt(i11) != this.f18827d) {
                this.f18815R.add(Integer.valueOf(viewGroup.getChildAt(i11).getVisibility()));
                viewGroup.getChildAt(i11).setVisibility(8);
            }
        }
        viewGroup.addView(this.f18827d, layoutParams);
    }

    public void setMaxBitRateModifier(int i10) {
        this.f18803A = i10;
        if (this.f18833g == null || !x1()) {
            return;
        }
        N0.n nVar = this.f18835h;
        N0.n.e.a aVarG = nVar.G();
        int i11 = this.f18803A;
        if (i11 == 0) {
            i11 = ViewDefaults.NUMBER_OF_LINES;
        }
        nVar.e0(aVarG.t0(i11));
    }

    public void setMutedModifier(boolean z10) {
        this.f18859t = z10;
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer != null) {
            exoPlayer.f(z10 ? 0.0f : this.f18871z);
        }
    }

    public void setPausedModifier(boolean z10) {
        this.f18855r = z10;
        if (this.f18833g != null) {
            if (z10) {
                L1();
            } else {
                S1();
            }
        }
    }

    public void setPlayInBackground(boolean z10) {
        this.f18844l0 = z10;
    }

    public void setPreventsDisplaySleepDuringVideoPlayback(boolean z10) {
        this.f18840j0 = z10;
    }

    public void setProgressUpdateInterval(float f10) {
        this.f18842k0 = f10;
    }

    public void setRateModifier(float f10) {
        if (f10 <= 0.0f) {
            p219q2.a.f("ReactExoplayerView", "cannot set rate <= 0");
            return;
        }
        this.f18867x = f10;
        if (this.f18833g != null) {
            this.f18833g.d(new p152l0.E(this.f18867x, 1.0f));
        }
    }

    public void setRepeatModifier(boolean z10) {
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer != null) {
            if (z10) {
                exoPlayer.f0(1);
            } else {
                exoPlayer.f0(0);
            }
        }
        this.f18819V = z10;
    }

    public void setReportBandwidth(boolean z10) {
        this.f18846m0 = z10;
    }

    public void setResizeModeModifier(int i10) {
        C1364l c1364l = this.f18827d;
        if (c1364l != null) {
            c1364l.setResizeMode(i10);
        }
    }

    public void setShowNotificationControls(boolean z10) {
        this.f18850o0 = z10;
        ServiceConnection serviceConnection = this.f18839j;
        if (serviceConnection == null && z10) {
            Z1();
        } else {
            if (z10 || serviceConnection == null) {
                return;
            }
            W0();
        }
    }

    public void setShutterColor(Integer num) {
        this.f18827d.setShutterColor(num.intValue());
    }

    public void setSrc(p193o2.i iVar) {
        if (iVar.p() == null) {
            Z0();
            return;
        }
        Y0();
        boolean zR = iVar.r(this.f18818U);
        this.f18805B = false;
        this.f18818U = iVar;
        r0.g.a aVarF = C1361i.f(this.f18852p0, this.f18825c, iVar.j());
        this.f18831f = (r0.g.a) I.a(p232r2.c.f35075d.a().g(iVar, aVarF), aVarF);
        if (iVar.d() != null) {
            setCmcdConfigurationFactory(new C1355c(iVar.d()).h());
        } else {
            setCmcdConfigurationFactory(null);
        }
        if (zR) {
            return;
        }
        this.f18837i = true;
        o1();
    }

    public void setSubtitleStyle(p193o2.j jVar) {
        this.f18827d.setSubtitleStyle(jVar);
    }

    public void setViewType(int i10) {
        this.f18827d.k(i10);
    }

    public void setVolumeModifier(float f10) {
        this.f18871z = f10;
        ExoPlayer exoPlayer = this.f18833g;
        if (exoPlayer != null) {
            exoPlayer.f(f10);
        }
    }

    public boolean x1() {
        String str = this.f18824b0;
        return str == null || "auto".equals(str);
    }

    @Override // l0.F.d
    public void f0(p152l0.K k10, int i10) {
    }
}
