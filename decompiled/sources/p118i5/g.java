package p118i5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.github.penfeizhou.animation.gif.decode.GifFrame;
import com.github.penfeizhou.animation.gif.io.GifReader;
import com.github.penfeizhou.animation.io.Reader;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class g extends com.github.penfeizhou.animation.decode.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f29538A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p131j5.a f29539w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Paint f29540x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f29541y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final b f29542z;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ByteBuffer f29543a;

        private b() {
        }
    }

    public g(p157l5.b bVar, com.github.penfeizhou.animation.decode.b.j jVar) {
        super(bVar, jVar);
        this.f29539w = new p131j5.a();
        Paint paint = new Paint();
        this.f29540x = paint;
        this.f29541y = 0;
        this.f29542z = new b();
        this.f29538A = 1;
        paint.setAntiAlias(true);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void K() {
        this.f29542z.f29543a = null;
        this.f29539w = null;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void M(com.github.penfeizhou.animation.decode.a aVar) {
        GifFrame gifFrame = (GifFrame) aVar;
        Bitmap bitmapH = H(this.f20727p.width() / this.f20722k, this.f20727p.height() / this.f20722k);
        Canvas canvas = (Canvas) this.f20725n.get(bitmapH);
        if (canvas == null) {
            canvas = new Canvas(bitmapH);
            this.f20725n.put(bitmapH, canvas);
        }
        this.f20726o.rewind();
        bitmapH.copyPixelsFromBuffer(this.f20726o);
        int i10 = !gifFrame.transparencyFlag() ? this.f29541y : 0;
        int i11 = this.f20716e;
        if (i11 == 0) {
            bitmapH.eraseColor(i10);
        } else {
            GifFrame gifFrame2 = (GifFrame) this.f20715d.get(i11 - 1);
            canvas.save();
            int i12 = gifFrame2.frameX;
            int i13 = this.f20722k;
            int i14 = gifFrame2.frameY;
            canvas.clipRect(i12 / i13, i14 / i13, (i12 + gifFrame2.frameWidth) / i13, (i14 + gifFrame2.frameHeight) / i13);
            int i15 = gifFrame2.disposalMethod;
            if (i15 == 2) {
                canvas.drawColor(this.f29541y, PorterDuff.Mode.CLEAR);
            } else if (i15 == 3) {
                this.f29542z.f29543a.rewind();
                canvas.drawColor(this.f29541y, PorterDuff.Mode.CLEAR);
                Bitmap bitmapH2 = H(this.f20727p.width() / this.f20722k, this.f20727p.height() / this.f20722k);
                bitmapH2.copyPixelsFromBuffer(this.f29542z.f29543a);
                canvas.drawBitmap(bitmapH2, 0.0f, 0.0f, this.f29540x);
                J(bitmapH2);
            }
            canvas.restore();
            if (gifFrame.disposalMethod == 3 && gifFrame2.disposalMethod != 3) {
                this.f20726o.rewind();
                this.f29542z.f29543a.rewind();
                this.f29542z.f29543a.put(this.f20726o);
            }
        }
        int i16 = aVar.frameWidth;
        int i17 = this.f20722k;
        Bitmap bitmapH3 = H(i16 / i17, aVar.frameHeight / i17);
        gifFrame.draw(canvas, this.f29540x, this.f20722k, bitmapH3, C());
        canvas.drawColor(i10, PorterDuff.Mode.DST_OVER);
        J(bitmapH3);
        this.f20726o.rewind();
        bitmapH.copyPixelsToBuffer(this.f20726o);
        J(bitmapH);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public GifReader A(Reader reader) {
        return new GifReader(reader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public p131j5.a C() {
        if (this.f29539w == null) {
            this.f29539w = new p131j5.a();
        }
        return this.f29539w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Rect I(GifReader gifReader) {
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        c cVar = null;
        i iVar = null;
        for (p118i5.b bVar : h.c(gifReader)) {
            if (bVar instanceof k) {
                k kVar = (k) bVar;
                i11 = kVar.f29556a;
                i12 = kVar.f29557b;
                if (kVar.b()) {
                    i10 = kVar.f29559d & 255;
                }
            } else if (bVar instanceof c) {
                cVar = (c) bVar;
            } else if (bVar instanceof i) {
                iVar = (i) bVar;
            } else if (bVar instanceof j) {
                this.f20715d.add(new GifFrame(gifReader, cVar, iVar, (j) bVar));
            } else if (bVar instanceof p118i5.a) {
                p118i5.a aVar = (p118i5.a) bVar;
                if ("NETSCAPE2.0".equals(aVar.f29532b)) {
                    int i13 = aVar.f29531a;
                    if (i13 == 0) {
                        this.f29538A = 0;
                    } else if (i13 > 0) {
                        this.f29538A = i13 + 1;
                    }
                }
            }
        }
        int i14 = this.f20722k;
        long j10 = (((((long) i11) * ((long) i12)) / (((long) i14) * ((long) i14))) + 1) * 4;
        int i15 = (int) j10;
        try {
            this.f20726o = ByteBuffer.allocate(i15);
            this.f29542z.f29543a = ByteBuffer.allocate(i15);
            if (cVar != null && i10 >= 0 && i10 < cVar.b().length) {
                int i16 = cVar.b()[i10];
                this.f29541y = Color.rgb(i16 & SetSpanOperation.SPAN_MAX_PRIORITY, (i16 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY, (i16 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
            }
            return new Rect(0, 0, i11, i12);
        } catch (OutOfMemoryError e10) {
            Log.e("GifDecoder", String.format("OutOfMemoryError in GifDecoder: Buffer needed: %.2fMB (%,d bytes)", Double.valueOf(j10 / 1048576.0d), Long.valueOf(j10)));
            this.f20726o = null;
            this.f29542z.f29543a = null;
            throw e10;
        }
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int t(int i10, int i11) {
        return 1;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int x() {
        return this.f29538A;
    }
}
