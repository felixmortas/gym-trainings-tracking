package p310x2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LruCache;
import com.bumptech.glide.integration.webp.WebpFrame;
import com.bumptech.glide.integration.webp.WebpImage;
import java.nio.ByteBuffer;
import p271u2.c;

/* JADX INFO: loaded from: classes.dex */
public class i implements p271u2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f38112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebpImage f38113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p271u2.a.InterfaceC0633a f38114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f38116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.bumptech.glide.integration.webp.a[] f38117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f38121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private o f38122k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Bitmap.Config f38123l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final LruCache f38124m;

    class a extends LruCache {
        a(int i10) {
            super(i10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z10, Integer num, Bitmap bitmap, Bitmap bitmap2) {
            if (bitmap != null) {
                i.this.f38114c.a(bitmap);
            }
        }
    }

    public i(p271u2.a.InterfaceC0633a interfaceC0633a, WebpImage webpImage, ByteBuffer byteBuffer, int i10) {
        this(interfaceC0633a, webpImage, byteBuffer, i10, o.f38147c);
    }

    private void j(int i10, Bitmap bitmap) {
        this.f38124m.remove(Integer.valueOf(i10));
        Bitmap bitmapC = this.f38114c.c(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        bitmapC.eraseColor(0);
        bitmapC.setDensity(bitmap.getDensity());
        Canvas canvas = new Canvas(bitmapC);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        this.f38124m.put(Integer.valueOf(i10), bitmapC);
    }

    private void k(Canvas canvas, com.bumptech.glide.integration.webp.a aVar) {
        int i10 = aVar.f19003b;
        int i11 = this.f38118g;
        int i12 = aVar.f19004c;
        canvas.drawRect(i10 / i11, i12 / i11, (i10 + aVar.f19005d) / i11, (i12 + aVar.f19006e) / i11, this.f38121j);
    }

    private boolean o(com.bumptech.glide.integration.webp.a aVar) {
        return aVar.f19003b == 0 && aVar.f19004c == 0 && aVar.f19005d == this.f38113b.getWidth() && aVar.f19006e == this.f38113b.getHeight();
    }

    private boolean p(int i10) {
        if (i10 == 0) {
            return true;
        }
        com.bumptech.glide.integration.webp.a[] aVarArr = this.f38117f;
        com.bumptech.glide.integration.webp.a aVar = aVarArr[i10];
        com.bumptech.glide.integration.webp.a aVar2 = aVarArr[i10 - 1];
        if (aVar.f19008g || !o(aVar)) {
            return aVar2.f19009h && o(aVar2);
        }
        return true;
    }

    private int q(int i10, Canvas canvas) {
        while (i10 >= 0) {
            com.bumptech.glide.integration.webp.a aVar = this.f38117f[i10];
            if (aVar.f19009h && o(aVar)) {
                return i10 + 1;
            }
            Bitmap bitmap = (Bitmap) this.f38124m.get(Integer.valueOf(i10));
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.setDensity(canvas.getDensity());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                if (aVar.f19009h) {
                    k(canvas, aVar);
                }
                return i10 + 1;
            }
            if (p(i10)) {
                return i10;
            }
            i10--;
        }
        return 0;
    }

    private void r(int i10, Canvas canvas) {
        com.bumptech.glide.integration.webp.a aVar = this.f38117f[i10];
        int i11 = aVar.f19005d;
        int i12 = this.f38118g;
        int i13 = i11 / i12;
        int i14 = aVar.f19006e / i12;
        int i15 = aVar.f19003b / i12;
        int i16 = aVar.f19004c / i12;
        if (i13 == 0 || i14 == 0) {
            return;
        }
        WebpFrame frame = this.f38113b.getFrame(i10);
        try {
            Bitmap bitmapC = this.f38114c.c(i13, i14, this.f38123l);
            bitmapC.eraseColor(0);
            bitmapC.setDensity(canvas.getDensity());
            frame.renderFrame(i13, i14, bitmapC);
            canvas.drawBitmap(bitmapC, i15, i16, (Paint) null);
            this.f38114c.a(bitmapC);
        } catch (IllegalArgumentException | IllegalStateException unused) {
            Log.e("WebpDecoder", "Rendering of frame failed. Frame number: " + i10);
        } finally {
            frame.dispose();
        }
    }

    @Override // p271u2.a
    public Bitmap a() {
        Bitmap bitmap;
        int iG = g();
        Bitmap bitmapC = this.f38114c.c(this.f38120i, this.f38119h, Bitmap.Config.ARGB_8888);
        bitmapC.eraseColor(0);
        bitmapC.setDensity(DisplayMetrics.DENSITY_DEVICE_STABLE);
        Canvas canvas = new Canvas(bitmapC);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        if (!this.f38122k.c() && (bitmap = (Bitmap) this.f38124m.get(Integer.valueOf(iG))) != null) {
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "hit frame bitmap from memory cache, frameNumber=" + iG);
            }
            bitmap.setDensity(canvas.getDensity());
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return bitmapC;
        }
        int iQ = !p(iG) ? q(iG - 1, canvas) : iG;
        if (Log.isLoggable("WebpDecoder", 3)) {
            Log.d("WebpDecoder", "frameNumber=" + iG + ", nextIndex=" + iQ);
        }
        while (iQ < iG) {
            com.bumptech.glide.integration.webp.a aVar = this.f38117f[iQ];
            if (!aVar.f19008g) {
                k(canvas, aVar);
            }
            r(iQ, canvas);
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "renderFrame, index=" + iQ + ", blend=" + aVar.f19008g + ", dispose=" + aVar.f19009h);
            }
            if (aVar.f19009h) {
                k(canvas, aVar);
            }
            iQ++;
        }
        com.bumptech.glide.integration.webp.a aVar2 = this.f38117f[iG];
        if (!aVar2.f19008g) {
            k(canvas, aVar2);
        }
        r(iG, canvas);
        if (Log.isLoggable("WebpDecoder", 3)) {
            Log.d("WebpDecoder", "renderFrame, index=" + iG + ", blend=" + aVar2.f19008g + ", dispose=" + aVar2.f19009h);
        }
        j(iG, bitmapC);
        return bitmapC;
    }

    @Override // p271u2.a
    public void b() {
        this.f38115d = (this.f38115d + 1) % this.f38113b.getFrameCount();
    }

    @Override // p271u2.a
    public int c() {
        return this.f38113b.getFrameCount();
    }

    @Override // p271u2.a
    public void clear() {
        this.f38113b.dispose();
        this.f38113b = null;
        this.f38124m.evictAll();
        this.f38112a = null;
    }

    @Override // p271u2.a
    public void d(Bitmap.Config config) {
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2) {
            this.f38123l = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config2);
    }

    @Override // p271u2.a
    public int e() {
        int i10;
        if (this.f38116e.length == 0 || (i10 = this.f38115d) < 0) {
            return 0;
        }
        return m(i10);
    }

    @Override // p271u2.a
    public void f() {
        this.f38115d = -1;
    }

    @Override // p271u2.a
    public int g() {
        return this.f38115d;
    }

    @Override // p271u2.a
    public ByteBuffer getData() {
        return this.f38112a;
    }

    @Override // p271u2.a
    public int h() {
        return this.f38113b.getSizeInBytes();
    }

    public o l() {
        return this.f38122k;
    }

    public int m(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = this.f38116e;
        if (i10 < iArr.length) {
            return iArr[i10];
        }
        return -1;
    }

    public int n() {
        if (this.f38113b.getLoopCount() == 0) {
            return 0;
        }
        return this.f38113b.getLoopCount();
    }

    public void s(c cVar, ByteBuffer byteBuffer, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
        }
        int iHighestOneBit = Integer.highestOneBit(i10);
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f38112a = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f38118g = iHighestOneBit;
        this.f38120i = this.f38113b.getWidth() / iHighestOneBit;
        this.f38119h = this.f38113b.getHeight() / iHighestOneBit;
    }

    public i(p271u2.a.InterfaceC0633a interfaceC0633a, WebpImage webpImage, ByteBuffer byteBuffer, int i10, o oVar) {
        this.f38115d = -1;
        this.f38123l = Bitmap.Config.ARGB_8888;
        this.f38114c = interfaceC0633a;
        this.f38113b = webpImage;
        this.f38116e = webpImage.getFrameDurations();
        this.f38117f = new com.bumptech.glide.integration.webp.a[webpImage.getFrameCount()];
        for (int i11 = 0; i11 < this.f38113b.getFrameCount(); i11++) {
            this.f38117f[i11] = this.f38113b.getFrameInfo(i11);
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "mFrameInfos: " + this.f38117f[i11].toString());
            }
        }
        this.f38122k = oVar;
        Paint paint = new Paint();
        this.f38121j = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f38124m = new a(this.f38122k.a() ? webpImage.getFrameCount() : Math.max(5, this.f38122k.b()));
        s(new c(), byteBuffer, i10);
    }
}
