package F9;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.K;
import p306wb.AbstractC2392i;

/* JADX INFO: renamed from: F9.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0771d {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final b f2689J = new b(null);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static MotionEvent.PointerProperties[] f2690K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static MotionEvent.PointerCoords[] f2691L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static short f2692M;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private i f2693A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private r f2694B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private e f2695C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f2696D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f2697E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f2698F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f2699G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f2700H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f2701I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f2702a = new int[12];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f2704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f2706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f2708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f2709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private WritableArray f2713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private WritableArray f2714m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2715n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2716o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c[] f2717p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2718q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float[] f2719r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private short f2720s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f2721t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f2722u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f2723v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f2724w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f2725x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f2726y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f2727z;

    /* JADX INFO: renamed from: F9.d$a */
    public static final class a extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC0771d handler, MotionEvent event, IllegalArgumentException e10) {
            super(Rb.m.f("\n    handler: " + K.b(handler.getClass()).d() + "\n    state: " + handler.Q() + "\n    view: " + handler.U() + "\n    orchestrator: " + handler.N() + "\n    isEnabled: " + handler.b0() + "\n    isActive: " + handler.X() + "\n    isAwaiting: " + handler.Y() + "\n    trackedPointersCount: " + handler.f2703b + "\n    trackedPointers: " + AbstractC2392i.W(handler.f2702a, ", ", null, null, 0, null, null, 62, null) + "\n    while handling event: " + event + "\n    "), e10);
            kotlin.jvm.internal.q.g(handler, "handler");
            kotlin.jvm.internal.q.g(event, "event");
            kotlin.jvm.internal.q.g(e10, "e");
        }
    }

    /* JADX INFO: renamed from: F9.d$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(float f10) {
            return !Float.isNaN(f10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(int i10) {
            if (AbstractC0771d.f2690K == null) {
                AbstractC0771d.f2690K = new MotionEvent.PointerProperties[12];
                AbstractC0771d.f2691L = new MotionEvent.PointerCoords[12];
            }
            while (i10 > 0) {
                MotionEvent.PointerProperties[] pointerPropertiesArr = AbstractC0771d.f2690K;
                MotionEvent.PointerCoords[] pointerCoordsArr = null;
                if (pointerPropertiesArr == null) {
                    kotlin.jvm.internal.q.v("pointerProps");
                    pointerPropertiesArr = null;
                }
                int i11 = i10 - 1;
                if (pointerPropertiesArr[i11] != null) {
                    return;
                }
                MotionEvent.PointerProperties[] pointerPropertiesArr2 = AbstractC0771d.f2690K;
                if (pointerPropertiesArr2 == null) {
                    kotlin.jvm.internal.q.v("pointerProps");
                    pointerPropertiesArr2 = null;
                }
                pointerPropertiesArr2[i11] = new MotionEvent.PointerProperties();
                MotionEvent.PointerCoords[] pointerCoordsArr2 = AbstractC0771d.f2691L;
                if (pointerCoordsArr2 == null) {
                    kotlin.jvm.internal.q.v("pointerCoords");
                } else {
                    pointerCoordsArr = pointerCoordsArr2;
                }
                pointerCoordsArr[i11] = new MotionEvent.PointerCoords();
                i10--;
            }
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: F9.d$c */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f2729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f2730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f2731d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f2732e;

        public c(int i10, float f10, float f11, float f12, float f13) {
            this.f2728a = i10;
            this.f2729b = f10;
            this.f2730c = f11;
            this.f2731d = f12;
            this.f2732e = f13;
        }

        public final float a() {
            return this.f2731d;
        }

        public final float b() {
            return this.f2732e;
        }

        public final int c() {
            return this.f2728a;
        }

        public final float d() {
            return this.f2729b;
        }

        public final float e() {
            return this.f2730c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f2728a == cVar.f2728a && Float.compare(this.f2729b, cVar.f2729b) == 0 && Float.compare(this.f2730c, cVar.f2730c) == 0 && Float.compare(this.f2731d, cVar.f2731d) == 0 && Float.compare(this.f2732e, cVar.f2732e) == 0;
        }

        public final void f(float f10) {
            this.f2731d = f10;
        }

        public final void g(float f10) {
            this.f2732e = f10;
        }

        public final void h(float f10) {
            this.f2729b = f10;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.f2728a) * 31) + Float.hashCode(this.f2729b)) * 31) + Float.hashCode(this.f2730c)) * 31) + Float.hashCode(this.f2731d)) * 31) + Float.hashCode(this.f2732e);
        }

        public final void i(float f10) {
            this.f2730c = f10;
        }

        public String toString() {
            return "PointerData(pointerId=" + this.f2728a + ", x=" + this.f2729b + ", y=" + this.f2730c + ", absoluteX=" + this.f2731d + ", absoluteY=" + this.f2732e + ")";
        }
    }

    public AbstractC0771d() {
        int[] iArr = new int[2];
        for (int i10 = 0; i10 < 2; i10++) {
            iArr[i10] = 0;
        }
        this.f2704c = iArr;
        this.f2711j = true;
        c[] cVarArr = new c[12];
        for (int i11 = 0; i11 < 12; i11++) {
            cVarArr[i11] = null;
        }
        this.f2717p = cVarArr;
        this.f2696D = 3;
    }

    private final void A() {
        this.f2714m = null;
        for (c cVar : this.f2717p) {
            if (cVar != null) {
                m(cVar);
            }
        }
    }

    private final int C() {
        int[] iArr;
        int i10 = 0;
        while (i10 < this.f2703b) {
            int i11 = 0;
            while (true) {
                iArr = this.f2702a;
                if (i11 >= iArr.length || iArr[i11] == i10) {
                    break;
                }
                i11++;
            }
            if (i11 == iArr.length) {
                break;
            }
            i10++;
        }
        return i10;
    }

    private final void D0(MotionEvent motionEvent) {
        int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
        int i10 = 1;
        if (toolType == 1) {
            i10 = 0;
        } else if (toolType != 2) {
            i10 = 3;
            if (toolType == 3) {
                i10 = 2;
            }
        }
        this.f2696D = i10;
    }

    private final Activity F(Context context) {
        if (context instanceof ReactContext) {
            return ((ReactContext) context).getCurrentActivity();
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return F(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private final boolean Z(int i10) {
        int i11 = this.f2697E;
        if (i11 == 0) {
            return i10 == 1;
        }
        return (i10 & i11) != 0;
    }

    private final void e0(int i10) {
        UiThreadUtil.assertOnUiThread();
        if (this.f2707f == i10) {
            return;
        }
        if (this.f2716o > 0 && (i10 == 5 || i10 == 3 || i10 == 1)) {
            p();
        }
        int i11 = this.f2707f;
        this.f2707f = i10;
        if (i10 == 4) {
            short s10 = f2692M;
            f2692M = (short) (s10 + 1);
            this.f2720s = s10;
        }
        i iVar = this.f2693A;
        kotlin.jvm.internal.q.d(iVar);
        iVar.A(this, i10, i11);
        l0(i10, i11);
    }

    private final boolean f0(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != this.f2703b) {
            return true;
        }
        int length = this.f2702a.length;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = this.f2702a[i10];
            if (i11 != -1 && i11 != i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    private final MotionEvent k(MotionEvent motionEvent) {
        int actionIndex;
        MotionEvent.PointerProperties[] pointerPropertiesArr;
        MotionEvent.PointerProperties[] pointerPropertiesArr2;
        MotionEvent.PointerCoords[] pointerCoordsArr;
        if (!f0(motionEvent)) {
            return motionEvent;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = 2;
        int i11 = 0;
        if (actionMasked == 0) {
            actionIndex = motionEvent.getActionIndex();
            if (this.f2702a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f2703b == 1) {
                    i10 = 0;
                } else {
                    i10 = 5;
                }
            }
        } else if (actionMasked == 1) {
            actionIndex = motionEvent.getActionIndex();
            if (this.f2702a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f2703b == 1) {
                    i10 = 1;
                } else {
                    i10 = 6;
                }
            }
        } else if (actionMasked == 5) {
            actionIndex = motionEvent.getActionIndex();
            if (this.f2702a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f2703b == 1) {
                    i10 = 0;
                } else {
                    i10 = 5;
                }
            }
        } else if (actionMasked != 6) {
            i10 = actionMasked;
            actionIndex = -1;
        } else {
            actionIndex = motionEvent.getActionIndex();
            if (this.f2702a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f2703b == 1) {
                    i10 = 1;
                } else {
                    i10 = 6;
                }
            }
        }
        f2689J.d(this.f2703b);
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        int pointerCount = motionEvent.getPointerCount();
        int i12 = i10;
        int i13 = 0;
        while (true) {
            pointerPropertiesArr = null;
            MotionEvent.PointerCoords[] pointerCoordsArr2 = null;
            if (i11 >= pointerCount) {
                break;
            }
            int pointerId = motionEvent.getPointerId(i11);
            if (this.f2702a[pointerId] != -1) {
                MotionEvent.PointerProperties[] pointerPropertiesArr3 = f2690K;
                if (pointerPropertiesArr3 == null) {
                    kotlin.jvm.internal.q.v("pointerProps");
                    pointerPropertiesArr3 = null;
                }
                motionEvent.getPointerProperties(i11, pointerPropertiesArr3[i13]);
                MotionEvent.PointerProperties[] pointerPropertiesArr4 = f2690K;
                if (pointerPropertiesArr4 == null) {
                    kotlin.jvm.internal.q.v("pointerProps");
                    pointerPropertiesArr4 = null;
                }
                MotionEvent.PointerProperties pointerProperties = pointerPropertiesArr4[i13];
                kotlin.jvm.internal.q.d(pointerProperties);
                pointerProperties.id = this.f2702a[pointerId];
                MotionEvent.PointerCoords[] pointerCoordsArr3 = f2691L;
                if (pointerCoordsArr3 == null) {
                    kotlin.jvm.internal.q.v("pointerCoords");
                } else {
                    pointerCoordsArr2 = pointerCoordsArr3;
                }
                motionEvent.getPointerCoords(i11, pointerCoordsArr2[i13]);
                if (i11 == actionIndex) {
                    i12 |= i13 << 8;
                }
                i13++;
            }
            i11++;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr5 = f2690K;
        if (pointerPropertiesArr5 == null) {
            kotlin.jvm.internal.q.v("pointerProps");
            pointerPropertiesArr5 = null;
        }
        if (pointerPropertiesArr5.length != 0) {
            MotionEvent.PointerCoords[] pointerCoordsArr4 = f2691L;
            if (pointerCoordsArr4 == null) {
                kotlin.jvm.internal.q.v("pointerCoords");
                pointerCoordsArr4 = null;
            }
            if (pointerCoordsArr4.length != 0) {
                try {
                    long downTime = motionEvent.getDownTime();
                    long eventTime = motionEvent.getEventTime();
                    MotionEvent.PointerProperties[] pointerPropertiesArr6 = f2690K;
                    if (pointerPropertiesArr6 == null) {
                        kotlin.jvm.internal.q.v("pointerProps");
                        pointerPropertiesArr2 = null;
                    } else {
                        pointerPropertiesArr2 = pointerPropertiesArr6;
                    }
                    MotionEvent.PointerCoords[] pointerCoordsArr5 = f2691L;
                    if (pointerCoordsArr5 == null) {
                        kotlin.jvm.internal.q.v("pointerCoords");
                        pointerCoordsArr = null;
                    } else {
                        pointerCoordsArr = pointerCoordsArr5;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(downTime, eventTime, i12, i13, pointerPropertiesArr2, pointerCoordsArr, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
                    float f10 = -rawX;
                    float f11 = -rawY;
                    motionEvent.offsetLocation(f10, f11);
                    motionEventObtain.offsetLocation(f10, f11);
                    return motionEventObtain;
                } catch (IllegalArgumentException e10) {
                    throw new a(this, motionEvent, e10);
                }
            }
        }
        MotionEvent.PointerCoords[] pointerCoordsArr6 = f2691L;
        if (pointerCoordsArr6 == null) {
            kotlin.jvm.internal.q.v("pointerCoords");
            pointerCoordsArr6 = null;
        }
        int length = pointerCoordsArr6.length;
        MotionEvent.PointerProperties[] pointerPropertiesArr7 = f2690K;
        if (pointerPropertiesArr7 == null) {
            kotlin.jvm.internal.q.v("pointerProps");
        } else {
            pointerPropertiesArr = pointerPropertiesArr7;
        }
        throw new IllegalStateException("pointerCoords.size=" + length + ", pointerProps.size=" + pointerPropertiesArr.length);
    }

    private final void l(c cVar) {
        if (this.f2713l == null) {
            this.f2713l = Arguments.createArray();
        }
        WritableArray writableArray = this.f2713l;
        kotlin.jvm.internal.q.d(writableArray);
        writableArray.pushMap(s(cVar));
    }

    private final void m(c cVar) {
        if (this.f2714m == null) {
            this.f2714m = Arguments.createArray();
        }
        WritableArray writableArray = this.f2714m;
        kotlin.jvm.internal.q.d(writableArray);
        writableArray.pushMap(s(cVar));
    }

    private final void p() {
        this.f2715n = 4;
        this.f2713l = null;
        A();
        for (c cVar : this.f2717p) {
            if (cVar != null) {
                l(cVar);
            }
        }
        this.f2716o = 0;
        AbstractC2392i.q(this.f2717p, null, 0, 0, 6, null);
        w();
    }

    private final WritableMap s(c cVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", cVar.c());
        writableMapCreateMap.putDouble("x", PixelUtil.toDIPFromPixel(cVar.d()));
        writableMapCreateMap.putDouble("y", PixelUtil.toDIPFromPixel(cVar.e()));
        writableMapCreateMap.putDouble("absoluteX", PixelUtil.toDIPFromPixel(cVar.a()));
        writableMapCreateMap.putDouble("absoluteY", PixelUtil.toDIPFromPixel(cVar.b()));
        return writableMapCreateMap;
    }

    private final void v(MotionEvent motionEvent, MotionEvent motionEvent2) {
        this.f2713l = null;
        this.f2715n = 1;
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        this.f2717p[pointerId] = new c(pointerId, motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), (motionEvent2.getX(motionEvent.getActionIndex()) + (motionEvent2.getRawX() - motionEvent2.getX())) - this.f2704c[0], (motionEvent2.getY(motionEvent.getActionIndex()) + (motionEvent2.getRawY() - motionEvent2.getY())) - this.f2704c[1]);
        this.f2716o++;
        c cVar = this.f2717p[pointerId];
        kotlin.jvm.internal.q.d(cVar);
        l(cVar);
        A();
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(AbstractC0771d abstractC0771d) {
        abstractC0771d.o();
    }

    private final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        this.f2713l = null;
        this.f2715n = 2;
        float rawX = motionEvent2.getRawX() - motionEvent2.getX();
        float rawY = motionEvent2.getRawY() - motionEvent2.getY();
        int pointerCount = motionEvent.getPointerCount();
        int i10 = 0;
        for (int i11 = 0; i11 < pointerCount; i11++) {
            c cVar = this.f2717p[motionEvent.getPointerId(i11)];
            if (cVar != null && (cVar.d() != motionEvent.getX(i11) || cVar.e() != motionEvent.getY(i11))) {
                cVar.h(motionEvent.getX(i11));
                cVar.i(motionEvent.getY(i11));
                cVar.f((motionEvent2.getX(i11) + rawX) - this.f2704c[0]);
                cVar.g((motionEvent2.getY(i11) + rawY) - this.f2704c[1]);
                l(cVar);
                i10++;
            }
        }
        if (i10 > 0) {
            A();
            w();
        }
    }

    private final void y(MotionEvent motionEvent, MotionEvent motionEvent2) {
        A();
        this.f2713l = null;
        this.f2715n = 3;
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        this.f2717p[pointerId] = new c(pointerId, motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), (motionEvent2.getX(motionEvent.getActionIndex()) + (motionEvent2.getRawX() - motionEvent2.getX())) - this.f2704c[0], (motionEvent2.getY(motionEvent.getActionIndex()) + (motionEvent2.getRawY() - motionEvent2.getY())) - this.f2704c[1]);
        c cVar = this.f2717p[pointerId];
        kotlin.jvm.internal.q.d(cVar);
        l(cVar);
        this.f2717p[pointerId] = null;
        this.f2716o--;
        w();
    }

    public final AbstractC0771d A0(int i10) {
        this.f2697E = i10;
        return this;
    }

    public final void B() {
        int i10 = this.f2707f;
        if (i10 == 4 || i10 == 0 || i10 == 2) {
            e0(1);
        }
    }

    public final void B0(boolean z10) {
        this.f2718q = z10;
    }

    public final AbstractC0771d C0(r rVar) {
        this.f2694B = rVar;
        return this;
    }

    public final int D() {
        return this.f2712k;
    }

    public final int E() {
        return this.f2698F;
    }

    public final AbstractC0771d E0(boolean z10) {
        AbstractC0771d abstractC0771dQ0 = q0();
        abstractC0771dQ0.f2726y = z10;
        return abstractC0771dQ0;
    }

    public final void F0(boolean z10) {
        this.f2701I = z10;
    }

    public final short G() {
        return this.f2720s;
    }

    public final void G0(int i10) {
        this.f2705d = i10;
    }

    public final float H() {
        return (this.f2721t + this.f2724w) - this.f2704c[0];
    }

    protected final boolean H0(MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        if (sourceEvent.getToolType(0) == 3) {
            if (sourceEvent.getAction() == 0 || sourceEvent.getAction() == 1 || sourceEvent.getAction() == 6 || sourceEvent.getAction() == 5 || !(sourceEvent.getAction() == 2 || Z(sourceEvent.getActionButton()))) {
                return false;
            }
            if (sourceEvent.getAction() == 2 && !Z(sourceEvent.getButtonState())) {
                return false;
            }
        }
        return true;
    }

    public final float I() {
        return (this.f2722u + this.f2725x) - this.f2704c[1];
    }

    public boolean I0(AbstractC0771d handler) {
        e eVar;
        kotlin.jvm.internal.q.g(handler, "handler");
        if (handler == this || (eVar = this.f2695C) == null) {
            return false;
        }
        return eVar.a(this, handler);
    }

    public final float J() {
        return this.f2721t;
    }

    public boolean J0(AbstractC0771d handler) {
        kotlin.jvm.internal.q.g(handler, "handler");
        if (handler == this) {
            return true;
        }
        e eVar = this.f2695C;
        if (eVar != null) {
            return eVar.c(this, handler);
        }
        return false;
    }

    public final float K() {
        return this.f2722u;
    }

    public boolean K0(AbstractC0771d handler) {
        e eVar;
        kotlin.jvm.internal.q.g(handler, "handler");
        if (handler == this || (eVar = this.f2695C) == null) {
            return false;
        }
        return eVar.b(this, handler);
    }

    public final boolean L() {
        return this.f2718q;
    }

    public final boolean L0(AbstractC0771d handler) {
        e eVar;
        kotlin.jvm.internal.q.g(handler, "handler");
        if (handler == this || (eVar = this.f2695C) == null) {
            return false;
        }
        return eVar.d(this, handler);
    }

    public final int M() {
        return this.f2727z;
    }

    public final void M0(int i10) {
        int[] iArr = this.f2702a;
        if (iArr[i10] == -1) {
            iArr[i10] = C();
            this.f2703b++;
        }
    }

    protected final i N() {
        return this.f2693A;
    }

    public final void N0(int i10) {
        int[] iArr = this.f2702a;
        if (iArr[i10] != -1) {
            iArr[i10] = -1;
            this.f2703b--;
        }
    }

    public final int O() {
        return this.f2696D;
    }

    protected final PointF O0(PointF point) {
        PointF pointFK;
        kotlin.jvm.internal.q.g(point, "point");
        i iVar = this.f2693A;
        if (iVar != null && (pointFK = iVar.K(this.f2706e, point)) != null) {
            return pointFK;
        }
        point.x = Float.NaN;
        point.y = Float.NaN;
        return point;
    }

    public final boolean P() {
        return this.f2701I;
    }

    public final void P0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        if (event.getActionMasked() == 0 || event.getActionMasked() == 5) {
            v(event, sourceEvent);
            x(event, sourceEvent);
        } else if (event.getActionMasked() == 1 || event.getActionMasked() == 6) {
            x(event, sourceEvent);
            y(event, sourceEvent);
        } else if (event.getActionMasked() == 2) {
            x(event, sourceEvent);
        }
    }

    public final int Q() {
        return this.f2707f;
    }

    public final boolean Q0() {
        int i10;
        return (!this.f2711j || (i10 = this.f2707f) == 1 || i10 == 3 || i10 == 5 || this.f2703b <= 0) ? false : true;
    }

    public final int R() {
        return this.f2705d;
    }

    public final void R0(Function0 closure) {
        kotlin.jvm.internal.q.g(closure, "closure");
        this.f2710i = true;
        closure.invoke();
        this.f2710i = false;
    }

    public final int S() {
        return this.f2715n;
    }

    public final int T() {
        return this.f2716o;
    }

    public final View U() {
        return this.f2706e;
    }

    public final void V(MotionEvent transformedEvent, MotionEvent sourceEvent) {
        int i10;
        kotlin.jvm.internal.q.g(transformedEvent, "transformedEvent");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        if (!this.f2711j || (i10 = this.f2707f) == 3 || i10 == 1 || i10 == 5 || this.f2703b < 1) {
            return;
        }
        try {
            MotionEvent[] motionEventArr = {k(transformedEvent), k(sourceEvent)};
            MotionEvent motionEvent = motionEventArr[0];
            MotionEvent motionEvent2 = motionEventArr[1];
            this.f2708g = motionEvent.getX();
            this.f2709h = motionEvent.getY();
            this.f2727z = motionEvent.getPointerCount();
            boolean zD0 = d0(this.f2706e, this.f2708g, this.f2709h);
            this.f2710i = zD0;
            if (this.f2726y && !zD0) {
                int i11 = this.f2707f;
                if (i11 == 4) {
                    o();
                    return;
                } else {
                    if (i11 == 2) {
                        B();
                        return;
                    }
                    return;
                }
            }
            k kVar = k.f2753a;
            this.f2721t = kVar.b(motionEvent, true);
            this.f2722u = kVar.c(motionEvent, true);
            this.f2724w = motionEvent.getRawX() - motionEvent.getX();
            this.f2725x = motionEvent.getRawY() - motionEvent.getY();
            if (sourceEvent.getAction() == 0 || sourceEvent.getAction() == 9 || sourceEvent.getAction() == 7) {
                D0(sourceEvent);
            }
            if (sourceEvent.getAction() == 9 || sourceEvent.getAction() == 7 || sourceEvent.getAction() == 10) {
                i0(motionEvent, motionEvent2);
            } else {
                h0(motionEvent, motionEvent2);
            }
            if (!kotlin.jvm.internal.q.b(motionEvent, transformedEvent)) {
                motionEvent.recycle();
            }
            if (kotlin.jvm.internal.q.b(motionEvent2, sourceEvent)) {
                return;
            }
            motionEvent2.recycle();
        } catch (a unused) {
            B();
        }
    }

    public final boolean W(AbstractC0771d other) {
        kotlin.jvm.internal.q.g(other, "other");
        int length = this.f2702a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f2702a[i10] != -1 && other.f2702a[i10] != -1) {
                return true;
            }
        }
        return false;
    }

    public final boolean X() {
        return this.f2699G;
    }

    public final boolean Y() {
        return this.f2700H;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0018, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a0(F9.AbstractC0771d r4) {
        /*
            r3 = this;
            java.lang.String r0 = "of"
            kotlin.jvm.internal.q.g(r4, r0)
            android.view.View r0 = r3.f2706e
            r1 = 0
            if (r0 == 0) goto Lf
            android.view.ViewParent r0 = r0.getParent()
            goto L10
        Lf:
            r0 = r1
        L10:
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L17
            android.view.View r0 = (android.view.View) r0
            goto L18
        L17:
            r0 = r1
        L18:
            if (r0 == 0) goto L2f
            android.view.View r2 = r4.f2706e
            boolean r2 = kotlin.jvm.internal.q.b(r0, r2)
            if (r2 == 0) goto L24
            r4 = 1
            return r4
        L24:
            android.view.ViewParent r0 = r0.getParent()
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L17
            android.view.View r0 = (android.view.View) r0
            goto L18
        L2f:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: F9.AbstractC0771d.a0(F9.d):boolean");
    }

    public final boolean b0() {
        return this.f2711j;
    }

    public final boolean c0() {
        return this.f2710i;
    }

    public final boolean d0(View view, float f10, float f11) {
        float f12;
        E9.g.a aVar = E9.g.f2018a;
        kotlin.jvm.internal.q.d(view);
        if (aVar.e(view)) {
            return aVar.c(view, f10, f11);
        }
        float width = view.getWidth();
        float height = view.getHeight();
        float[] fArr = this.f2719r;
        float f13 = 0.0f;
        if (fArr != null) {
            float f14 = fArr[0];
            float f15 = fArr[1];
            float f16 = fArr[2];
            float f17 = fArr[3];
            b bVar = f2689J;
            float f18 = bVar.c(f14) ? 0.0f - f14 : 0.0f;
            f13 = bVar.c(f15) ? 0.0f - f15 : 0.0f;
            if (bVar.c(f16)) {
                width += f16;
            }
            if (bVar.c(f17)) {
                height += f17;
            }
            float f19 = fArr[4];
            float f20 = fArr[5];
            if (bVar.c(f19)) {
                if (!bVar.c(f14)) {
                    f18 = width - f19;
                } else if (!bVar.c(f16)) {
                    width = f19 + f18;
                }
            }
            if (bVar.c(f20)) {
                if (!bVar.c(f15)) {
                    f13 = height - f20;
                } else if (!bVar.c(f17)) {
                    height = f20 + f13;
                }
            }
            f12 = f13;
            f13 = f18;
        } else {
            f12 = 0.0f;
        }
        return f13 <= f10 && f10 <= width && f12 <= f11 && f11 <= height;
    }

    protected abstract void h0(MotionEvent motionEvent, MotionEvent motionEvent2);

    public final void i() {
        j(false);
    }

    protected void i0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
    }

    public void j(boolean z10) {
        if (!this.f2723v || z10) {
            int i10 = this.f2707f;
            if (i10 == 0 || i10 == 2) {
                e0(4);
            }
        }
    }

    public final void m0(View view, i iVar) {
        if (this.f2706e != null || this.f2693A != null) {
            throw new IllegalStateException("Already prepared or hasn't been reset");
        }
        Arrays.fill(this.f2702a, -1);
        this.f2703b = 0;
        this.f2707f = 0;
        this.f2706e = view;
        this.f2693A = iVar;
        Activity activityF = F(view != null ? view.getContext() : null);
        View viewFindViewById = activityF != null ? activityF.findViewById(R.id.content) : null;
        if (viewFindViewById != null) {
            viewFindViewById.getLocationOnScreen(this.f2704c);
        } else {
            int[] iArr = this.f2704c;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        j0();
    }

    public final void n() {
        if (this.f2707f == 0) {
            e0(2);
        }
    }

    public final void n0() {
        this.f2706e = null;
        this.f2693A = null;
        Arrays.fill(this.f2702a, -1);
        this.f2703b = 0;
        this.f2716o = 0;
        AbstractC2392i.q(this.f2717p, null, 0, 0, 6, null);
        this.f2715n = 0;
        k0();
    }

    public final void o() {
        int i10 = this.f2707f;
        if (i10 == 4 || i10 == 0 || i10 == 2 || this.f2700H) {
            g0();
            e0(3);
        }
    }

    public void o0() {
        this.f2718q = false;
        this.f2723v = false;
        this.f2726y = false;
        this.f2711j = true;
        this.f2719r = null;
    }

    public final WritableArray q() {
        WritableArray writableArray = this.f2714m;
        this.f2714m = null;
        return writableArray;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC0771d q0() {
        kotlin.jvm.internal.q.e(this, "null cannot be cast to non-null type ConcreteGestureHandlerT of com.swmansion.gesturehandler.core.GestureHandler");
        return this;
    }

    public final WritableArray r() {
        WritableArray writableArray = this.f2713l;
        this.f2713l = null;
        return writableArray;
    }

    public final void r0(int i10) {
        this.f2712k = i10;
    }

    public final void s0(int i10) {
        this.f2698F = i10;
    }

    public void t(MotionEvent event) {
        kotlin.jvm.internal.q.g(event, "event");
        r rVar = this.f2694B;
        if (rVar != null) {
            rVar.a(q0(), event);
        }
    }

    public final void t0(boolean z10) {
        this.f2699G = z10;
    }

    public String toString() {
        String simpleName;
        View view = this.f2706e;
        if (view == null) {
            simpleName = null;
        } else {
            kotlin.jvm.internal.q.d(view);
            simpleName = view.getClass().getSimpleName();
        }
        return getClass().getSimpleName() + "@[" + this.f2705d + "]:" + simpleName;
    }

    public void u(int i10, int i11) {
        r rVar = this.f2694B;
        if (rVar != null) {
            rVar.b(q0(), i10, i11);
        }
    }

    public final void u0(boolean z10) {
        this.f2700H = z10;
    }

    public final AbstractC0771d v0(boolean z10) {
        final AbstractC0771d abstractC0771dQ0 = q0();
        if (abstractC0771dQ0.f2706e != null && abstractC0771dQ0.f2711j != z10) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: F9.c
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC0771d.w0(this.f2688a);
                }
            });
        }
        abstractC0771dQ0.f2711j = z10;
        return abstractC0771dQ0;
    }

    public void w() {
        r rVar;
        if (this.f2713l == null || (rVar = this.f2694B) == null) {
            return;
        }
        rVar.c(q0());
    }

    public final AbstractC0771d x0(float f10, float f11, float f12, float f13, float f14, float f15) {
        AbstractC0771d abstractC0771dQ0 = q0();
        if (abstractC0771dQ0.f2719r == null) {
            abstractC0771dQ0.f2719r = new float[6];
        }
        float[] fArr = abstractC0771dQ0.f2719r;
        kotlin.jvm.internal.q.d(fArr);
        fArr[0] = f10;
        float[] fArr2 = abstractC0771dQ0.f2719r;
        kotlin.jvm.internal.q.d(fArr2);
        fArr2[1] = f11;
        float[] fArr3 = abstractC0771dQ0.f2719r;
        kotlin.jvm.internal.q.d(fArr3);
        fArr3[2] = f12;
        float[] fArr4 = abstractC0771dQ0.f2719r;
        kotlin.jvm.internal.q.d(fArr4);
        fArr4[3] = f13;
        float[] fArr5 = abstractC0771dQ0.f2719r;
        kotlin.jvm.internal.q.d(fArr5);
        fArr5[4] = f14;
        float[] fArr6 = abstractC0771dQ0.f2719r;
        kotlin.jvm.internal.q.d(fArr6);
        fArr6[5] = f15;
        b bVar = f2689J;
        if (bVar.c(f14) && bVar.c(f10) && bVar.c(f12)) {
            throw new IllegalArgumentException("Cannot have all of left, right and width defined");
        }
        if (bVar.c(f14) && !bVar.c(f10) && !bVar.c(f12)) {
            throw new IllegalArgumentException("When width is set one of left or right pads need to be defined");
        }
        if (bVar.c(f15) && bVar.c(f13) && bVar.c(f11)) {
            throw new IllegalArgumentException("Cannot have all of top, bottom and height defined");
        }
        if (!bVar.c(f15) || bVar.c(f13) || bVar.c(f11)) {
            return abstractC0771dQ0;
        }
        throw new IllegalArgumentException("When height is set one of top or bottom pads need to be defined");
    }

    public final AbstractC0771d y0(e eVar) {
        AbstractC0771d abstractC0771dQ0 = q0();
        abstractC0771dQ0.f2695C = eVar;
        return abstractC0771dQ0;
    }

    public final void z() {
        int i10 = this.f2707f;
        if (i10 == 2 || i10 == 4) {
            e0(5);
        }
    }

    public final AbstractC0771d z0(boolean z10) {
        AbstractC0771d abstractC0771dQ0 = q0();
        abstractC0771dQ0.f2723v = z10;
        return abstractC0771dQ0;
    }

    protected void g0() {
    }

    protected void j0() {
    }

    protected void k0() {
    }

    public void p0() {
    }

    protected void l0(int i10, int i11) {
    }
}
