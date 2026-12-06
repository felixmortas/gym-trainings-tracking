package U9;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class c extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f8478c = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f8479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8480b;

    public c(Context context) {
        super(context);
        this.f8479a = new f();
        a(null, 0);
    }

    private void a(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f8495a, i10, 0);
        this.f8480b = typedArrayObtainStyledAttributes.getColor(h.f8496b, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private a getBlurAlgorithm() {
        return Build.VERSION.SDK_INT >= 31 ? new p() : new q(getContext());
    }

    public e b(boolean z10) {
        return this.f8479a.c(z10);
    }

    public e c(boolean z10) {
        return this.f8479a.b(z10);
    }

    public e d(float f10) {
        return this.f8479a.g(f10);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.f8479a.f(canvas)) {
            super.draw(canvas);
        }
    }

    public e e(int i10) {
        this.f8480b = i10;
        return this.f8479a.a(i10);
    }

    public e f(ViewGroup viewGroup) {
        return g(viewGroup, getBlurAlgorithm());
    }

    public e g(ViewGroup viewGroup, a aVar) {
        this.f8479a.destroy();
        g gVar = new g(this, viewGroup, this.f8480b, aVar);
        this.f8479a = gVar;
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isHardwareAccelerated()) {
            this.f8479a.c(true);
        } else {
            Log.e(f8478c, "BlurView can't be used in not hardware-accelerated window!");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f8479a.c(false);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f8479a.e();
    }
}
