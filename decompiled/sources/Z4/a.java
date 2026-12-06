package Z4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends Drawable implements Animatable, com.github.penfeizhou.animation.decode.b.j {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f10093l = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f10094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.github.penfeizhou.animation.decode.b f10095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DrawFilter f10096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f10097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f10098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f10099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f10100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f10101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10102i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Set f10103j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10104k;

    /* JADX INFO: renamed from: Z4.a$a, reason: collision with other inner class name */
    class HandlerC0206a extends Handler {
        HandlerC0206a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Iterator it = new ArrayList(a.this.f10098e).iterator();
                while (it.hasNext()) {
                    ((androidx.vectordrawable.graphics.drawable.b) it.next()).c(a.this);
                }
            } else {
                if (i10 != 2) {
                    return;
                }
                Iterator it2 = new ArrayList(a.this.f10098e).iterator();
                while (it2.hasNext()) {
                    ((androidx.vectordrawable.graphics.drawable.b) it2.next()).b(a.this);
                }
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.invalidateSelf();
        }
    }

    public a(com.github.penfeizhou.animation.decode.b bVar) {
        Paint paint = new Paint();
        this.f10094a = paint;
        this.f10096c = new PaintFlagsDrawFilter(0, 3);
        this.f10097d = new Matrix();
        this.f10098e = new HashSet();
        this.f10100g = new HandlerC0206a(Looper.getMainLooper());
        this.f10101h = new b();
        this.f10102i = true;
        this.f10103j = new HashSet();
        this.f10104k = false;
        paint.setAntiAlias(true);
        this.f10095b = bVar;
    }

    private void e() {
        ArrayList arrayList = new ArrayList();
        Drawable.Callback callback = getCallback();
        boolean z10 = false;
        for (WeakReference weakReference : new HashSet(this.f10103j)) {
            Drawable.Callback callback2 = (Drawable.Callback) weakReference.get();
            if (callback2 == null) {
                arrayList.add(weakReference);
            } else if (callback2 == callback) {
                z10 = true;
            } else {
                callback2.invalidateDrawable(this);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f10103j.remove((WeakReference) it.next());
        }
        if (z10) {
            return;
        }
        this.f10103j.add(new WeakReference(callback));
    }

    private void f() {
        this.f10095b.p(this);
        if (this.f10102i) {
            this.f10095b.P();
        } else {
            if (this.f10095b.G()) {
                return;
            }
            this.f10095b.P();
        }
    }

    private void g() {
        this.f10095b.L(this);
        if (this.f10102i) {
            this.f10095b.R();
        } else {
            this.f10095b.S();
        }
    }

    @Override // com.github.penfeizhou.animation.decode.b.j
    public void a(ByteBuffer byteBuffer) {
        if (isRunning()) {
            Bitmap bitmap = this.f10099f;
            if (bitmap == null || bitmap.isRecycled()) {
                this.f10099f = Bitmap.createBitmap(this.f10095b.s().width() / this.f10095b.B(), this.f10095b.s().height() / this.f10095b.B(), Bitmap.Config.ARGB_8888);
            }
            byteBuffer.rewind();
            if (byteBuffer.remaining() < this.f10099f.getByteCount()) {
                Log.e(f10093l, "onRender:Buffer not large enough for pixels");
            } else {
                this.f10099f.copyPixelsFromBuffer(byteBuffer);
                this.f10100g.post(this.f10101h);
            }
        }
    }

    @Override // com.github.penfeizhou.animation.decode.b.j
    public void b() {
        Message.obtain(this.f10100g, 2).sendToTarget();
    }

    public int d() {
        int iY = this.f10095b.y();
        Bitmap bitmap = this.f10099f;
        if (bitmap != null && !bitmap.isRecycled()) {
            iY += this.f10099f.getAllocationByteCount();
        }
        return Math.max(1, iY);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f10099f;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.setDrawFilter(this.f10096c);
        canvas.drawBitmap(this.f10099f, this.f10097d, this.f10094a);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return super.getCallback();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f10104k) {
            return -1;
        }
        try {
            return this.f10095b.s().height();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f10104k) {
            return -1;
        }
        try {
            return this.f10095b.s().width();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h(boolean z10) {
        this.f10102i = z10;
    }

    public void i(boolean z10) {
        this.f10104k = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        Iterator it = new HashSet(this.f10103j).iterator();
        while (it.hasNext()) {
            Drawable.Callback callback = (Drawable.Callback) ((WeakReference) it.next()).get();
            if (callback != null && callback != getCallback()) {
                callback.invalidateDrawable(this);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f10095b.G();
    }

    @Override // com.github.penfeizhou.animation.decode.b.j
    public void onStart() {
        Message.obtain(this.f10100g, 1).sendToTarget();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f10094a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        int iB = this.f10095b.B();
        int iO = this.f10095b.O(getBounds().width(), getBounds().height());
        float f10 = iO;
        this.f10097d.setScale(((getBounds().width() * 1.0f) * f10) / this.f10095b.s().width(), ((getBounds().height() * 1.0f) * f10) / this.f10095b.s().height());
        if (iO != iB) {
            this.f10099f = Bitmap.createBitmap(this.f10095b.s().width() / iO, this.f10095b.s().height() / iO, Bitmap.Config.ARGB_8888);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10094a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        e();
        if (this.f10102i) {
            if (z10) {
                if (!isRunning()) {
                    f();
                }
            } else if (isRunning()) {
                g();
            }
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f10095b.G()) {
            this.f10095b.R();
        }
        this.f10095b.N();
        f();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        g();
    }
}
