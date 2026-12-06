package Q9;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6209e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6210f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f6213i;

    public interface a {
        boolean a(h hVar);
    }

    public static class b implements a {
    }

    public h(a aVar) {
        this.f6213i = aVar;
    }

    private float a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return b((float) Math.toDegrees((float) Math.atan2(f11 - f13, f10 - f12)), (float) Math.toDegrees((float) Math.atan2(f15 - f17, f14 - f16)));
    }

    private float b(float f10, float f11) {
        float f12 = (f11 % 360.0f) - (f10 % 360.0f);
        this.f6211g = f12;
        if (f12 < -180.0f) {
            this.f6211g = f12 + 360.0f;
        } else if (f12 > 180.0f) {
            this.f6211g = f12 - 360.0f;
        }
        return this.f6211g;
    }

    public float c() {
        return this.f6211g;
    }

    public boolean d(MotionEvent motionEvent) {
        h hVar;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f6207c = motionEvent.getX();
            this.f6208d = motionEvent.getY();
            this.f6209e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
            this.f6211g = 0.0f;
            this.f6212h = true;
        } else if (actionMasked == 1) {
            this.f6209e = -1;
        } else if (actionMasked != 2) {
            if (actionMasked == 5) {
                this.f6205a = motionEvent.getX();
                this.f6206b = motionEvent.getY();
                this.f6210f = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                this.f6211g = 0.0f;
                this.f6212h = true;
            } else if (actionMasked == 6) {
                this.f6210f = -1;
            }
        } else if (this.f6209e != -1 && this.f6210f != -1 && motionEvent.getPointerCount() > this.f6210f) {
            float x10 = motionEvent.getX(this.f6209e);
            float y10 = motionEvent.getY(this.f6209e);
            float x11 = motionEvent.getX(this.f6210f);
            float y11 = motionEvent.getY(this.f6210f);
            if (this.f6212h) {
                this.f6211g = 0.0f;
                this.f6212h = false;
                hVar = this;
            } else {
                a(this.f6205a, this.f6206b, this.f6207c, this.f6208d, x11, y11, x10, y10);
                hVar = this;
            }
            a aVar = hVar.f6213i;
            if (aVar != null) {
                aVar.a(this);
            }
            hVar.f6205a = x11;
            hVar.f6206b = y11;
            hVar.f6207c = x10;
            hVar.f6208d = y10;
        }
        return true;
    }
}
