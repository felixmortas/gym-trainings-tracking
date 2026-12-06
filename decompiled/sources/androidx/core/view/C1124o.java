package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: renamed from: androidx.core.view.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1124o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1126p f13020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f13021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f13022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VelocityTracker f13023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f13024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f13026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f13028j;

    /* JADX INFO: renamed from: androidx.core.view.o$a */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: renamed from: androidx.core.view.o$b */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public C1124o(Context context, InterfaceC1126p interfaceC1126p) {
        this(context, interfaceC1126p, new b() { // from class: androidx.core.view.m
            @Override // androidx.core.view.C1124o.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                C1124o.c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: androidx.core.view.n
            @Override // androidx.core.view.C1124o.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return C1124o.f(velocityTracker, motionEvent, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = AbstractC1105e0.i(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = AbstractC1105e0.h(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f13026h == source && this.f13027i == deviceId && this.f13025g == i10) {
            return false;
        }
        this.f13021c.a(this.f13019a, this.f13028j, motionEvent, i10);
        this.f13026h = source;
        this.f13027i = deviceId;
        this.f13025g = i10;
        return true;
    }

    private float e(MotionEvent motionEvent, int i10) {
        if (this.f13023e == null) {
            this.f13023e = VelocityTracker.obtain();
        }
        return this.f13022d.a(this.f13023e, motionEvent, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        Y.a(velocityTracker, motionEvent);
        Y.b(velocityTracker, 1000);
        return Y.d(velocityTracker, i10);
    }

    public void g(MotionEvent motionEvent, int i10) {
        boolean zD = d(motionEvent, i10);
        if (this.f13028j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f13023e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f13023e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i10) * this.f13020b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f13024f) && fSignum != 0.0f)) {
            this.f13020b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f13028j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fE, i11));
        this.f13024f = this.f13020b.a(fMax) ? fMax : 0.0f;
    }

    C1124o(Context context, InterfaceC1126p interfaceC1126p, b bVar, a aVar) {
        this.f13025g = -1;
        this.f13026h = -1;
        this.f13027i = -1;
        this.f13028j = new int[]{ViewDefaults.NUMBER_OF_LINES, 0};
        this.f13019a = context;
        this.f13020b = interfaceC1126p;
        this.f13021c = bVar;
        this.f13022d = aVar;
    }
}
