package p116i3;

import Ob.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;
import p306wb.I;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0556a f29490d = new C0556a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f29491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f29493c;

    /* JADX INFO: renamed from: i3.a$a, reason: collision with other inner class name */
    public static final class C0556a {
        public /* synthetic */ C0556a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int[] iArr) {
            if (iArr.length == 0) {
                throw new UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i10 = iArr[0];
            I it = new g(1, AbstractC2392i.F(iArr)).iterator();
            while (it.hasNext()) {
                i10 *= iArr[it.b()];
            }
            return i10;
        }

        private C0556a() {
        }
    }

    public a(int[] shape) {
        q.g(shape, "shape");
        this.f29491a = shape;
        int iB = f29490d.b(shape);
        this.f29492b = iB;
        this.f29493c = new float[iB];
    }

    public final float[] a() {
        return this.f29493c;
    }

    public final int b(int i10) {
        return this.f29491a[i10];
    }

    public final int c() {
        return this.f29491a.length;
    }

    public final void d(int[] shape) {
        q.g(shape, "shape");
        this.f29491a = shape;
        int iB = f29490d.b(shape);
        float[] fArr = new float[iB];
        System.arraycopy(this.f29493c, 0, fArr, 0, Math.min(this.f29492b, iB));
        this.f29493c = fArr;
        this.f29492b = iB;
    }
}
