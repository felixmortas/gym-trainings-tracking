package U9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes2.dex */
public class p implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8499c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f8501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f8502f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RenderNode f8497a = o.a("BlurViewNode");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f8500d = 1.0f;

    @Override // U9.a
    public Bitmap.Config a() {
        return Bitmap.Config.ARGB_8888;
    }

    @Override // U9.a
    public boolean b() {
        return true;
    }

    @Override // U9.a
    public void c(Canvas canvas, Bitmap bitmap) {
        if (canvas.isHardwareAccelerated()) {
            canvas.drawRenderNode(this.f8497a);
            return;
        }
        if (this.f8501e == null) {
            this.f8501e = new q(this.f8502f);
        }
        this.f8501e.e(bitmap, this.f8500d);
        this.f8501e.c(canvas, bitmap);
    }

    @Override // U9.a
    public float d() {
        return 6.0f;
    }

    @Override // U9.a
    public void destroy() {
        this.f8497a.discardDisplayList();
        a aVar = this.f8501e;
        if (aVar != null) {
            aVar.destroy();
        }
    }

    @Override // U9.a
    public Bitmap e(Bitmap bitmap, float f10) {
        this.f8500d = f10;
        if (bitmap.getHeight() != this.f8498b || bitmap.getWidth() != this.f8499c) {
            this.f8498b = bitmap.getHeight();
            int width = bitmap.getWidth();
            this.f8499c = width;
            this.f8497a.setPosition(0, 0, width, this.f8498b);
        }
        this.f8497a.beginRecording().drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        this.f8497a.endRecording();
        this.f8497a.setRenderEffect(RenderEffect.createBlurEffect(f10, f10, Shader.TileMode.MIRROR));
        return bitmap;
    }

    void f(Context context) {
        this.f8502f = context;
    }
}
