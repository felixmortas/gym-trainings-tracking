package U9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: loaded from: classes2.dex */
public class q implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RenderScript f8504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScriptIntrinsicBlur f8505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Allocation f8506d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f8503a = new Paint(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8507e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8508f = -1;

    public q(Context context) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        this.f8504b = renderScriptCreate;
        this.f8505c = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
    }

    private boolean f(Bitmap bitmap) {
        return bitmap.getHeight() == this.f8508f && bitmap.getWidth() == this.f8507e;
    }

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
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f8503a);
    }

    @Override // U9.a
    public float d() {
        return 6.0f;
    }

    @Override // U9.a
    public final void destroy() {
        this.f8505c.destroy();
        this.f8504b.destroy();
        Allocation allocation = this.f8506d;
        if (allocation != null) {
            allocation.destroy();
        }
    }

    @Override // U9.a
    public Bitmap e(Bitmap bitmap, float f10) {
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.f8504b, bitmap);
        if (!f(bitmap)) {
            Allocation allocation = this.f8506d;
            if (allocation != null) {
                allocation.destroy();
            }
            this.f8506d = Allocation.createTyped(this.f8504b, allocationCreateFromBitmap.getType());
            this.f8507e = bitmap.getWidth();
            this.f8508f = bitmap.getHeight();
        }
        this.f8505c.setRadius(f10);
        this.f8505c.setInput(allocationCreateFromBitmap);
        this.f8505c.forEach(this.f8506d);
        this.f8506d.copyTo(bitmap);
        allocationCreateFromBitmap.destroy();
        return bitmap;
    }
}
