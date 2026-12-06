package R0;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
final class m extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, d.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f6352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f6353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final GestureDetector f6354e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f6350a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f6351b = new PointF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile float f6355f = 3.1415927f;

    public interface a {
        void b(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public m(Context context, a aVar, float f10) {
        this.f6352c = aVar;
        this.f6353d = f10;
        this.f6354e = new GestureDetector(context, this);
    }

    @Override // R0.d.a
    public void a(float[] fArr, float f10) {
        this.f6355f = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f6350a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f6350a.x) / this.f6353d;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f6350a;
        float f12 = (y10 - pointF.y) / this.f6353d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f6355f;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f6351b;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = pointF2.y + (fSin * x10) + (fCos * f12);
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        this.f6352c.b(this.f6351b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f6352c.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f6354e.onTouchEvent(motionEvent);
    }
}
