package androidx.media3.ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.AttachedSurfaceControl;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.SurfaceSyncGroup;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.ui.PlayerView;
import com.google.common.collect.AbstractC1768x;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import p152l0.C2194a;
import p152l0.InterfaceC2196c;
import p152l0.InterfaceC2210q;
import p152l0.K;
import p152l0.O;
import p152l0.T;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class PlayerView extends FrameLayout implements InterfaceC2196c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f15204A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f15205B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private CharSequence f15206C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f15207D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f15208E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f15209F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f15210G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f15211H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f15212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AspectRatioFrameLayout f15213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f15214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f15215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f15216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f15217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ImageView f15218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ImageView f15219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SubtitleView f15220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View f15221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TextView f15222k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C1242d f15223l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final FrameLayout f15224m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final FrameLayout f15225n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Handler f15226o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Class f15227p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Method f15228q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f15229r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p152l0.F f15230s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f15231t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f15232u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C1242d.m f15233v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private e f15234w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f15235x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f15236y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f15237z;

    private static class b {
        public static void a(SurfaceView surfaceView) {
            surfaceView.setSurfaceLifecycle(2);
        }
    }

    private final class c implements l0.F.d, View.OnLayoutChangeListener, View.OnClickListener, C1242d.m, C1242d.InterfaceC0271d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K.b f15238a = new K.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f15239b;

        public c() {
        }

        @Override // androidx.media3.ui.C1242d.InterfaceC0271d
        public void D(boolean z10) {
            if (PlayerView.this.f15234w != null) {
                PlayerView.this.f15234w.a(z10);
            }
        }

        @Override // l0.F.d
        public void F(int i10) {
            PlayerView.this.Z();
            PlayerView.this.c0();
            PlayerView.this.b0();
        }

        @Override // l0.F.d
        public void R() {
            if (PlayerView.this.f15214c != null) {
                PlayerView.this.f15214c.setVisibility(4);
                if (PlayerView.this.E()) {
                    PlayerView.this.J();
                } else {
                    PlayerView.this.G();
                }
            }
        }

        @Override // l0.F.d
        public void U(int i10, int i11) {
            if (N.f33109a == 34 && (PlayerView.this.f15215d instanceof SurfaceView)) {
                f fVar = (f) AbstractC2240a.e(PlayerView.this.f15217f);
                Handler handler = PlayerView.this.f15226o;
                SurfaceView surfaceView = (SurfaceView) PlayerView.this.f15215d;
                final PlayerView playerView = PlayerView.this;
                fVar.d(handler, surfaceView, new Runnable() { // from class: C1.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        playerView.invalidate();
                    }
                });
            }
        }

        @Override // l0.F.d
        public void a(T t10) {
            if (t10.equals(T.f31243e) || PlayerView.this.f15230s == null || PlayerView.this.f15230s.c0() == 1) {
                return;
            }
            PlayerView.this.Y();
        }

        @Override // androidx.media3.ui.C1242d.m
        public void k(int i10) {
            PlayerView.this.a0();
            if (PlayerView.this.f15232u != null) {
                PlayerView.this.f15232u.a(i10);
            }
        }

        @Override // l0.F.d
        public void o0(boolean z10, int i10) {
            PlayerView.this.Z();
            PlayerView.this.b0();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.X();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            PlayerView.y((TextureView) view, PlayerView.this.f15211H);
        }

        @Override // l0.F.d
        public void q0(l0.F.e eVar, l0.F.e eVar2, int i10) {
            if (PlayerView.this.M() && PlayerView.this.f15209F) {
                PlayerView.this.I();
            }
        }

        @Override // l0.F.d
        public void r0(O o10) {
            p152l0.F f10 = (p152l0.F) AbstractC2240a.e(PlayerView.this.f15230s);
            K kC = f10.y(17) ? f10.C() : K.f31072a;
            if (kC.q()) {
                this.f15239b = null;
            } else if (!f10.y(30) || f10.u().b()) {
                Object obj = this.f15239b;
                if (obj != null) {
                    int iB = kC.b(obj);
                    if (iB != -1) {
                        if (f10.e0() == kC.f(iB, this.f15238a).f31083c) {
                            return;
                        }
                    }
                    this.f15239b = null;
                }
            } else {
                this.f15239b = kC.g(f10.Q(), this.f15238a, true).f31082b;
            }
            PlayerView.this.d0(false);
        }

        @Override // l0.F.d
        public void s(p178n0.b bVar) {
            if (PlayerView.this.f15220i != null) {
                PlayerView.this.f15220i.setCues(bVar.f32378a);
            }
        }
    }

    public interface d {
        void a(int i10);
    }

    public interface e {
        void a(boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SurfaceSyncGroup f15241a;

        private f() {
        }

        public static /* synthetic */ void a(f fVar, SurfaceView surfaceView, Runnable runnable) {
            fVar.getClass();
            AttachedSurfaceControl rootSurfaceControl = surfaceView.getRootSurfaceControl();
            if (rootSurfaceControl == null) {
                return;
            }
            SurfaceSyncGroup surfaceSyncGroupA = C1.m.a("exo-sync-b-334901521");
            fVar.f15241a = surfaceSyncGroupA;
            AbstractC2240a.g(surfaceSyncGroupA.add(rootSurfaceControl, new Runnable() { // from class: androidx.media3.ui.y
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.f.b();
                }
            }));
            runnable.run();
            rootSurfaceControl.applyTransactionOnDraw(C1.n.a());
        }

        public static /* synthetic */ void b() {
        }

        public void c() {
            SurfaceSyncGroup surfaceSyncGroup = this.f15241a;
            if (surfaceSyncGroup != null) {
                surfaceSyncGroup.markSyncReady();
                this.f15241a = null;
            }
        }

        public void d(Handler handler, final SurfaceView surfaceView, final Runnable runnable) {
            handler.post(new Runnable() { // from class: androidx.media3.ui.x
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.f.a(this.f15435a, surfaceView, runnable);
                }
            });
        }
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    private void A() {
        View view = this.f15214c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void B(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(N.b0(context, resources, C1.v.f1215a));
        imageView.setBackgroundColor(resources.getColor(C1.t.f1210a));
    }

    private static void C(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(N.b0(context, resources, C1.v.f1215a));
        imageView.setBackgroundColor(resources.getColor(C1.t.f1210a, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E() {
        p152l0.F f10 = this.f15230s;
        return f10 != null && this.f15229r != null && f10.y(30) && f10.u().c(4);
    }

    private boolean F() {
        p152l0.F f10 = this.f15230s;
        return f10 != null && f10.y(30) && f10.u().c(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        J();
        ImageView imageView = this.f15218g;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
        }
    }

    private void H() {
        ImageView imageView = this.f15219h;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f15219h.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        ImageView imageView = this.f15218g;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    private boolean K(int i10) {
        return i10 == 19 || i10 == 270 || i10 == 22 || i10 == 271 || i10 == 20 || i10 == 269 || i10 == 21 || i10 == 268 || i10 == 23;
    }

    private boolean L() {
        Drawable drawable;
        ImageView imageView = this.f15218g;
        return (imageView == null || (drawable = imageView.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean M() {
        p152l0.F f10 = this.f15230s;
        return f10 != null && f10.y(16) && this.f15230s.h() && this.f15230s.L();
    }

    private void N(boolean z10) {
        if (!(M() && this.f15209F) && g0()) {
            boolean z11 = this.f15223l.c0() && this.f15223l.getShowTimeoutMs() <= 0;
            boolean zT = T();
            if (z10 || z11 || zT) {
                V(zT);
            }
        }
    }

    private void P(final Bitmap bitmap) {
        this.f15226o.post(new Runnable() { // from class: C1.j
            @Override // java.lang.Runnable
            public final void run() {
                PlayerView.a(this.f1206a, bitmap);
            }
        });
    }

    private boolean Q(p152l0.F f10) {
        byte[] bArr;
        if (f10 == null || !f10.y(18) || (bArr = f10.o0().f31680i) == null) {
            return false;
        }
        return R(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    private boolean R(Drawable drawable) {
        if (this.f15219h != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.f15235x == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                O(this.f15213b, width);
                this.f15219h.setScaleType(scaleType);
                this.f15219h.setImageDrawable(drawable);
                this.f15219h.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private static void S(AspectRatioFrameLayout aspectRatioFrameLayout, int i10) {
        aspectRatioFrameLayout.setResizeMode(i10);
    }

    private boolean T() {
        p152l0.F f10 = this.f15230s;
        if (f10 == null) {
            return true;
        }
        int iC0 = f10.c0();
        if (!this.f15208E) {
            return false;
        }
        if (this.f15230s.y(17) && this.f15230s.C().q()) {
            return false;
        }
        return iC0 == 1 || iC0 == 4 || !((p152l0.F) AbstractC2240a.e(this.f15230s)).L();
    }

    private void V(boolean z10) {
        if (g0()) {
            this.f15223l.setShowTimeoutMs(z10 ? 0 : this.f15207D);
            this.f15223l.n0();
        }
    }

    private void W() {
        ImageView imageView = this.f15218g;
        if (imageView != null) {
            imageView.setVisibility(0);
            e0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        if (!g0() || this.f15230s == null) {
            return;
        }
        if (!this.f15223l.c0()) {
            N(true);
        } else if (this.f15210G) {
            this.f15223l.Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        p152l0.F f10 = this.f15230s;
        T tS = f10 != null ? f10.S() : T.f31243e;
        int i10 = tS.f31248a;
        int i11 = tS.f31249b;
        int i12 = tS.f31250c;
        float f11 = (i11 == 0 || i10 == 0) ? 0.0f : (i10 * tS.f31251d) / i11;
        View view = this.f15215d;
        if (view instanceof TextureView) {
            if (f11 > 0.0f && (i12 == 90 || i12 == 270)) {
                f11 = 1.0f / f11;
            }
            if (this.f15211H != 0) {
                view.removeOnLayoutChangeListener(this.f15212a);
            }
            this.f15211H = i12;
            if (i12 != 0) {
                this.f15215d.addOnLayoutChangeListener(this.f15212a);
            }
            y((TextureView) this.f15215d, this.f15211H);
        }
        O(this.f15213b, this.f15216e ? 0.0f : f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public void Z() {
        boolean z10;
        if (this.f15221j != null) {
            p152l0.F f10 = this.f15230s;
            if (f10 == null || f10.c0() != 2) {
                z10 = false;
            } else {
                int i10 = this.f15204A;
                z10 = true;
                if (i10 != 2 && (i10 != 1 || !this.f15230s.L())) {
                    z10 = false;
                }
            }
            this.f15221j.setVisibility(z10 ? 0 : 8);
        }
    }

    public static /* synthetic */ void a(PlayerView playerView, Bitmap bitmap) {
        playerView.getClass();
        playerView.setImage(new BitmapDrawable(playerView.getResources(), bitmap));
        if (playerView.F()) {
            return;
        }
        playerView.W();
        playerView.A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        C1242d c1242d = this.f15223l;
        if (c1242d == null || !this.f15231t) {
            setContentDescription(null);
        } else if (c1242d.c0()) {
            setContentDescription(this.f15210G ? getResources().getString(C1.B.f1099e) : null);
        } else {
            setContentDescription(getResources().getString(C1.B.f1106l));
        }
    }

    public static /* synthetic */ Object b(PlayerView playerView, Object obj, Method method, Object[] objArr) {
        playerView.getClass();
        if (!method.getName().equals("onImageAvailable")) {
            return null;
        }
        playerView.P((Bitmap) objArr[1]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        if (M() && this.f15209F) {
            I();
        } else {
            N(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        TextView textView = this.f15222k;
        if (textView != null) {
            CharSequence charSequence = this.f15206C;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f15222k.setVisibility(0);
            } else {
                p152l0.F f10 = this.f15230s;
                if (f10 != null) {
                    f10.r();
                }
                this.f15222k.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(boolean z10) {
        p152l0.F f10 = this.f15230s;
        boolean z11 = false;
        boolean z12 = (f10 == null || !f10.y(30) || f10.u().b()) ? false : true;
        if (!this.f15205B && (!z12 || z10)) {
            H();
            A();
            G();
        }
        if (z12) {
            boolean zF = F();
            boolean zE = E();
            if (!zF && !zE) {
                A();
                G();
            }
            View view = this.f15214c;
            if (view != null && view.getVisibility() == 4 && L()) {
                z11 = true;
            }
            if (zE && !zF && z11) {
                A();
                W();
            } else if (zF && !zE && z11) {
                G();
            }
            if (zF || zE || !f0() || !(Q(f10) || R(this.f15237z))) {
                H();
            }
        }
    }

    private void e0() {
        Drawable drawable;
        ImageView imageView = this.f15218g;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float width = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.f15236y == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (this.f15218g.getVisibility() == 0) {
            O(this.f15213b, width);
        }
        this.f15218g.setScaleType(scaleType);
    }

    private boolean f0() {
        if (this.f15235x == 0) {
            return false;
        }
        AbstractC2240a.i(this.f15219h);
        return true;
    }

    private boolean g0() {
        if (!this.f15231t) {
            return false;
        }
        AbstractC2240a.i(this.f15223l);
        return true;
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.f15218g;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        e0();
    }

    private void setImageOutput(p152l0.F f10) {
        Class cls = this.f15227p;
        if (cls == null || !cls.isAssignableFrom(f10.getClass())) {
            return;
        }
        try {
            ((Method) AbstractC2240a.e(this.f15228q)).invoke(f10, AbstractC2240a.e(this.f15229r));
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(TextureView textureView, int i10) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i10 != 0) {
            float f10 = width / 2.0f;
            float f11 = height / 2.0f;
            matrix.postRotate(i10, f10, f11);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f10, f11);
        }
        textureView.setTransform(matrix);
    }

    private void z(p152l0.F f10) {
        Class cls = this.f15227p;
        if (cls == null || !cls.isAssignableFrom(f10.getClass())) {
            return;
        }
        try {
            ((Method) AbstractC2240a.e(this.f15228q)).invoke(f10, null);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean D(KeyEvent keyEvent) {
        return g0() && this.f15223l.U(keyEvent);
    }

    public void I() {
        C1242d c1242d = this.f15223l;
        if (c1242d != null) {
            c1242d.Y();
        }
    }

    protected void O(AspectRatioFrameLayout aspectRatioFrameLayout, float f10) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f10);
        }
    }

    public void U() {
        V(T());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        f fVar;
        super.dispatchDraw(canvas);
        if (N.f33109a != 34 || (fVar = this.f15217f) == null) {
            return;
        }
        fVar.c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        p152l0.F f10 = this.f15230s;
        if (f10 != null && f10.y(16) && this.f15230s.h()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zK = K(keyEvent.getKeyCode());
        if (zK && g0() && !this.f15223l.c0()) {
            N(true);
            return true;
        }
        if (D(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            N(true);
            return true;
        }
        if (zK && g0()) {
            N(true);
        }
        return false;
    }

    public List<C2194a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f15225n;
        if (frameLayout != null) {
            arrayList.add(new C2194a.C0575a(frameLayout, 4).b("Transparent overlay does not impact viewability").a());
        }
        C1242d c1242d = this.f15223l;
        if (c1242d != null) {
            arrayList.add(new C2194a.C0575a(c1242d, 1).a());
        }
        return AbstractC1768x.r(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) AbstractC2240a.j(this.f15224m, "exo_ad_overlay must be present for ad playback");
    }

    public int getArtworkDisplayMode() {
        return this.f15235x;
    }

    public boolean getControllerAutoShow() {
        return this.f15208E;
    }

    public boolean getControllerHideOnTouch() {
        return this.f15210G;
    }

    public int getControllerShowTimeoutMs() {
        return this.f15207D;
    }

    public Drawable getDefaultArtwork() {
        return this.f15237z;
    }

    public int getImageDisplayMode() {
        return this.f15236y;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f15225n;
    }

    public p152l0.F getPlayer() {
        return this.f15230s;
    }

    public int getResizeMode() {
        AbstractC2240a.i(this.f15213b);
        return this.f15213b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f15220i;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.f15235x != 0;
    }

    public boolean getUseController() {
        return this.f15231t;
    }

    public View getVideoSurfaceView() {
        return this.f15215d;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!g0() || this.f15230s == null) {
            return false;
        }
        N(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        X();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i10) {
        AbstractC2240a.g(i10 == 0 || this.f15219h != null);
        if (this.f15235x != i10) {
            this.f15235x = i10;
            d0(false);
        }
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.b bVar) {
        AbstractC2240a.i(this.f15213b);
        this.f15213b.setAspectRatioListener(bVar);
    }

    public void setControllerAnimationEnabled(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setAnimationEnabled(z10);
    }

    public void setControllerAutoShow(boolean z10) {
        this.f15208E = z10;
    }

    public void setControllerHideDuringAds(boolean z10) {
        this.f15209F = z10;
    }

    public void setControllerHideOnTouch(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15210G = z10;
        a0();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(C1242d.InterfaceC0271d interfaceC0271d) {
        AbstractC2240a.i(this.f15223l);
        this.f15234w = null;
        this.f15223l.setOnFullScreenModeChangedListener(interfaceC0271d);
    }

    public void setControllerShowTimeoutMs(int i10) {
        AbstractC2240a.i(this.f15223l);
        this.f15207D = i10;
        if (this.f15223l.c0()) {
            U();
        }
    }

    public void setControllerVisibilityListener(d dVar) {
        this.f15232u = dVar;
        if (dVar != null) {
            setControllerVisibilityListener((C1242d.m) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        AbstractC2240a.g(this.f15222k != null);
        this.f15206C = charSequence;
        c0();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f15237z != drawable) {
            this.f15237z = drawable;
            d0(false);
        }
    }

    public void setErrorMessageProvider(InterfaceC2210q interfaceC2210q) {
        if (interfaceC2210q != null) {
            c0();
        }
    }

    public void setFullscreenButtonClickListener(e eVar) {
        AbstractC2240a.i(this.f15223l);
        this.f15234w = eVar;
        this.f15223l.setOnFullScreenModeChangedListener(this.f15212a);
    }

    public void setImageDisplayMode(int i10) {
        AbstractC2240a.g(this.f15218g != null);
        if (this.f15236y != i10) {
            this.f15236y = i10;
            e0();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z10) {
        if (this.f15205B != z10) {
            this.f15205B = z10;
            d0(false);
        }
    }

    public void setPlayer(p152l0.F f10) {
        AbstractC2240a.g(Looper.myLooper() == Looper.getMainLooper());
        AbstractC2240a.a(f10 == null || f10.D() == Looper.getMainLooper());
        p152l0.F f11 = this.f15230s;
        if (f11 == f10) {
            return;
        }
        if (f11 != null) {
            f11.t(this.f15212a);
            if (f11.y(27)) {
                View view = this.f15215d;
                if (view instanceof TextureView) {
                    f11.R((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    f11.g0((SurfaceView) view);
                }
            }
            z(f11);
        }
        SubtitleView subtitleView = this.f15220i;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f15230s = f10;
        if (g0()) {
            this.f15223l.setPlayer(f10);
        }
        Z();
        c0();
        d0(true);
        if (f10 == null) {
            I();
            return;
        }
        if (f10.y(27)) {
            View view2 = this.f15215d;
            if (view2 instanceof TextureView) {
                f10.G((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                f10.o((SurfaceView) view2);
            }
            if (!f10.y(30) || f10.u().d(2)) {
                Y();
            }
        }
        if (this.f15220i != null && f10.y(28)) {
            this.f15220i.setCues(f10.w().f32378a);
        }
        f10.l(this.f15212a);
        setImageOutput(f10);
        N(false);
    }

    public void setRepeatToggleModes(int i10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setRepeatToggleModes(i10);
    }

    public void setResizeMode(int i10) {
        AbstractC2240a.i(this.f15213b);
        this.f15213b.setResizeMode(i10);
    }

    public void setShowBuffering(int i10) {
        if (this.f15204A != i10) {
            this.f15204A = i10;
            Z();
        }
    }

    public void setShowFastForwardButton(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setShowFastForwardButton(z10);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setShowMultiWindowTimeBar(z10);
    }

    public void setShowNextButton(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setShowNextButton(z10);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setShowPlayButtonIfPlaybackIsSuppressed(z10);
    }

    public void setShowPreviousButton(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setShowPreviousButton(z10);
    }

    public void setShowRewindButton(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setShowRewindButton(z10);
    }

    public void setShowShuffleButton(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setShowShuffleButton(z10);
    }

    public void setShowSubtitleButton(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setShowSubtitleButton(z10);
    }

    public void setShowVrButton(boolean z10) {
        AbstractC2240a.i(this.f15223l);
        this.f15223l.setShowVrButton(z10);
    }

    public void setShutterBackgroundColor(int i10) {
        View view = this.f15214c;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    @Deprecated
    public void setUseArtwork(boolean z10) {
        setArtworkDisplayMode(!z10 ? 1 : 0);
    }

    public void setUseController(boolean z10) {
        boolean z11 = true;
        AbstractC2240a.g((z10 && this.f15223l == null) ? false : true);
        if (!z10 && !hasOnClickListeners()) {
            z11 = false;
        }
        setClickable(z11);
        if (this.f15231t == z10) {
            return;
        }
        this.f15231t = z10;
        if (g0()) {
            this.f15223l.setPlayer(this.f15230s);
        } else {
            C1242d c1242d = this.f15223l;
            if (c1242d != null) {
                c1242d.Y();
                this.f15223l.setPlayer(null);
            }
        }
        a0();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f15215d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i10);
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z14;
        boolean z15;
        a aVar;
        boolean z16;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        int i20;
        super(context, attributeSet, i10);
        c cVar = new c();
        this.f15212a = cVar;
        this.f15226o = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.f15213b = null;
            this.f15214c = null;
            this.f15215d = null;
            this.f15216e = false;
            this.f15217f = null;
            this.f15218g = null;
            this.f15219h = null;
            this.f15220i = null;
            this.f15221j = null;
            this.f15222k = null;
            this.f15223l = null;
            this.f15224m = null;
            this.f15225n = null;
            this.f15227p = null;
            this.f15228q = null;
            this.f15229r = null;
            ImageView imageView = new ImageView(context);
            if (N.f33109a >= 23) {
                C(context, getResources(), imageView);
            } else {
                B(context, getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i21 = C1.z.f1287c;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1.D.f1151b0, i10, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C1.D.f1175n0);
                int color = typedArrayObtainStyledAttributes.getColor(C1.D.f1175n0, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1167j0, i21);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1179p0, true);
                int i22 = typedArrayObtainStyledAttributes.getInt(C1.D.f1153c0, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1157e0, 0);
                int i23 = typedArrayObtainStyledAttributes.getInt(C1.D.f1163h0, 0);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1181q0, true);
                int i24 = typedArrayObtainStyledAttributes.getInt(C1.D.f1177o0, 1);
                int i25 = typedArrayObtainStyledAttributes.getInt(C1.D.f1169k0, 0);
                i11 = typedArrayObtainStyledAttributes.getInt(C1.D.f1173m0, 5000);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1161g0, true);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1155d0, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(C1.D.f1171l0, 0);
                this.f15205B = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1165i0, this.f15205B);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1159f0, true);
                typedArrayObtainStyledAttributes.recycle();
                i14 = resourceId2;
                z11 = z19;
                z14 = zHasValue;
                i15 = i25;
                z13 = z21;
                i12 = resourceId;
                z10 = z18;
                z12 = z20;
                z15 = z17;
                i17 = i23;
                i19 = i22;
                i18 = color;
                i16 = i24;
                i13 = integer;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i11 = 5000;
            i12 = i21;
            z10 = true;
            z11 = true;
            z12 = true;
            z13 = true;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 1;
            i17 = 0;
            i18 = 0;
            i19 = 1;
            z14 = false;
            z15 = true;
        }
        LayoutInflater.from(context).inflate(i12, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(C1.x.f1265i);
        this.f15213b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            S(aspectRatioFrameLayout, i15);
        }
        View viewFindViewById = findViewById(C1.x.f1250N);
        this.f15214c = viewFindViewById;
        if (viewFindViewById != null && z14) {
            viewFindViewById.setBackgroundColor(i18);
        }
        if (aspectRatioFrameLayout != null && i16 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i16 == 2) {
                this.f15215d = new TextureView(context);
            } else {
                if (i16 == 3) {
                    try {
                        int i26 = R0.l.f6326m;
                        this.f15215d = (View) R0.l.class.getConstructor(Context.class).newInstance(context);
                        z16 = true;
                    } catch (Exception e10) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e10);
                    }
                } else if (i16 != 4) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    if (N.f33109a >= 34) {
                        b.a(surfaceView);
                    }
                    this.f15215d = surfaceView;
                } else {
                    try {
                        int i27 = Q0.n.f6033b;
                        this.f15215d = (View) Q0.n.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e11) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                    }
                }
                this.f15215d.setLayoutParams(layoutParams);
                this.f15215d.setOnClickListener(cVar);
                this.f15215d.setClickable(false);
                aspectRatioFrameLayout.addView(this.f15215d, 0);
                aVar = null;
            }
            z16 = false;
            this.f15215d.setLayoutParams(layoutParams);
            this.f15215d.setOnClickListener(cVar);
            this.f15215d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f15215d, 0);
            aVar = null;
        } else {
            aVar = null;
            this.f15215d = null;
            z16 = false;
        }
        this.f15216e = z16;
        this.f15217f = N.f33109a == 34 ? new f() : null;
        this.f15224m = (FrameLayout) findViewById(C1.x.f1257a);
        this.f15225n = (FrameLayout) findViewById(C1.x.f1238B);
        this.f15218g = (ImageView) findViewById(C1.x.f1277u);
        this.f15236y = i17;
        try {
            cls = ExoPlayer.class;
            ImageOutput imageOutput = ImageOutput.f14927a;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new InvocationHandler() { // from class: C1.i
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return PlayerView.b(this.f1205a, obj, method2, objArr);
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            objNewProxyInstance = null;
            method = null;
        }
        this.f15227p = cls;
        this.f15228q = method;
        this.f15229r = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(C1.x.f1258b);
        this.f15219h = imageView2;
        this.f15235x = (!z15 || i19 == 0 || imageView2 == null) ? 0 : i19;
        if (i14 != 0) {
            this.f15237z = androidx.core.content.c.e(getContext(), i14);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(C1.x.f1253Q);
        this.f15220i = subtitleView;
        if (subtitleView != null) {
            subtitleView.e();
            subtitleView.f();
        }
        View viewFindViewById2 = findViewById(C1.x.f1262f);
        this.f15221j = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f15204A = i13;
        TextView textView = (TextView) findViewById(C1.x.f1270n);
        this.f15222k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C1242d c1242d = (C1242d) findViewById(C1.x.f1266j);
        View viewFindViewById3 = findViewById(C1.x.f1267k);
        if (c1242d != null) {
            this.f15223l = c1242d;
            i20 = 0;
        } else if (viewFindViewById3 != null) {
            i20 = 0;
            C1242d c1242d2 = new C1242d(context, null, 0, attributeSet);
            this.f15223l = c1242d2;
            c1242d2.setId(C1.x.f1266j);
            c1242d2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(c1242d2, iIndexOfChild);
        } else {
            i20 = 0;
            this.f15223l = null;
        }
        C1242d c1242d3 = this.f15223l;
        this.f15207D = c1242d3 != null ? i11 : i20;
        this.f15210G = z11;
        this.f15208E = z12;
        this.f15209F = z13;
        this.f15231t = (!z10 || c1242d3 == null) ? i20 : 1;
        if (c1242d3 != null) {
            c1242d3.Z();
            this.f15223l.S(this.f15212a);
        }
        if (z10) {
            setClickable(true);
        }
        a0();
    }

    @Deprecated
    public void setControllerVisibilityListener(C1242d.m mVar) {
        AbstractC2240a.i(this.f15223l);
        C1242d.m mVar2 = this.f15233v;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            this.f15223l.j0(mVar2);
        }
        this.f15233v = mVar;
        if (mVar != null) {
            this.f15223l.S(mVar);
            setControllerVisibilityListener((d) null);
        }
    }
}
