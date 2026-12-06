package p291v9;

import C.d;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.L0;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.views.view.ReactViewGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p161l9.k;
import p174m9.f;
import p187n9.c;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends ReactViewGroup {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f36817n = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThemedReactContext f36818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f36819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f36820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f36821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f36823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f36824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p187n9.a f36825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f36826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f36827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f36828k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final f f36829l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private VelocityTracker f36830m;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ThemedReactContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        this.f36818a = reactContext;
        this.f36825h = new c();
        this.f36827j = true;
        this.f36828k = new Rect();
        this.f36829l = new f();
    }

    private final void b() {
        this.f36829l.n();
        f();
    }

    private final void c(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.f36830m;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        this.f36820c = motionEvent.getX();
        this.f36821d = motionEvent.getY();
        k.a(this, this.f36828k);
        this.f36822e = this.f36828k.top;
    }

    private final void d(MotionEvent motionEvent) {
        d dVarF;
        k.a(this, this.f36828k);
        int i10 = this.f36828k.top - this.f36822e;
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, i10);
        VelocityTracker velocityTracker = this.f36830m;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEventObtain);
        }
        float x10 = motionEventObtain.getX() - this.f36820c;
        float y10 = motionEventObtain.getY() - this.f36821d;
        if (!this.f36819b) {
            this.f36819b = Math.abs(y10) > Math.abs(x10) && Math.abs(y10) >= ((float) ViewConfiguration.get(getContext()).getScaledTouchSlop());
        }
        if (this.f36819b) {
            if (this.f36829l.t()) {
                if (this.f36823f == 0) {
                    this.f36823f = this.f36829l.q();
                }
                int iA = this.f36825h.a(Lb.a.d(y10), getWindowHeight() - ((int) motionEvent.getRawY()), this.f36829l.q(), this.f36824g);
                if (iA != 0) {
                    this.f36829l.r(iA);
                }
            } else if (!this.f36829l.u()) {
                L0 l0G = AbstractC1099b0.G(this);
                if (this.f36825h.a(Lb.a.d(y10), getWindowHeight() - ((int) motionEvent.getRawY()), (l0G == null || (dVarF = l0G.f(L0.n.b())) == null) ? 0 : dVarF.f903d, this.f36824g) != 0) {
                    if (g(y10, l0G != null && l0G.p(L0.n.b()))) {
                        f.y(this.f36829l, this, null, 2, null);
                    }
                }
            }
            this.f36821d = motionEvent.getY();
            this.f36820c = motionEvent.getX();
            this.f36822e = this.f36828k.top;
        }
    }

    private final void e(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.f36830m;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        VelocityTracker velocityTracker2 = this.f36830m;
        if (velocityTracker2 != null) {
            velocityTracker2.computeCurrentVelocity(500);
        }
        VelocityTracker velocityTracker3 = this.f36830m;
        this.f36829l.l((this.f36829l.t() && this.f36823f == this.f36829l.q()) ? null : velocityTracker3 != null ? Float.valueOf(velocityTracker3.getYVelocity()) : null);
        f();
    }

    private final void f() {
        this.f36819b = false;
        this.f36820c = 0.0f;
        this.f36821d = 0.0f;
        this.f36822e = 0;
        this.f36823f = 0;
        this.f36828k.setEmpty();
        VelocityTracker velocityTracker = this.f36830m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f36830m = null;
    }

    private final boolean g(float f10, boolean z10) {
        if (f10 < 0.0f) {
            return !z10 && this.f36826i;
        }
        return f10 > 0.0f && z10 && this.f36827j;
    }

    private final int getWindowHeight() {
        Rect bounds;
        WindowManager windowManager;
        if (Build.VERSION.SDK_INT >= 30) {
            Activity currentActivity = this.f36818a.getCurrentActivity();
            WindowMetrics currentWindowMetrics = (currentActivity == null || (windowManager = currentActivity.getWindowManager()) == null) ? null : windowManager.getCurrentWindowMetrics();
            if (currentWindowMetrics != null && (bounds = currentWindowMetrics.getBounds()) != null) {
                return bounds.height();
            }
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f36830m == null) {
            this.f36830m = VelocityTracker.obtain();
        }
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            c(motionEvent);
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            d(motionEvent);
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            e(motionEvent);
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            b();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setInterpolator(String interpolator) {
        q.g(interpolator, "interpolator");
        p187n9.a cVar = (p187n9.a) h.a().get(interpolator);
        if (cVar == null) {
            cVar = new c();
        }
        this.f36825h = cVar;
    }

    public final void setOffset(double d10) {
        this.f36824g = (int) p161l9.f.b((float) d10);
    }

    public final void setScrollKeyboardOffScreenWhenVisible(boolean z10) {
        this.f36827j = z10;
    }

    public final void setScrollKeyboardOnScreenWhenNotVisible(boolean z10) {
        this.f36826i = z10;
    }
}
