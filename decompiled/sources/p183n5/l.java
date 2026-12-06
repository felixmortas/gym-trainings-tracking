package p183n5;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.github.penfeizhou.animation.decode.a;
import com.github.penfeizhou.animation.decode.b;
import com.github.penfeizhou.animation.io.Reader;

/* JADX INFO: loaded from: classes2.dex */
public class l extends b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f32581A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f32582B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f32583C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private p196o5.b f32584D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Paint f32585w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Paint f32586x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f32587y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f32588z;

    public l(p157l5.b bVar, b.j jVar) {
        super(bVar, jVar);
        Paint paint = new Paint();
        this.f32585w = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void M(a aVar) {
        Bitmap bitmapH;
        Bitmap bitmapH2;
        int i10;
        if (aVar == null || this.f20727p == null || this.f20727p.width() <= 0 || this.f20727p.height() <= 0 || (bitmapH = H(this.f20727p.width() / this.f20722k, this.f20727p.height() / this.f20722k)) == null) {
            return;
        }
        Canvas canvas = (Canvas) this.f20725n.get(bitmapH);
        if (canvas == null) {
            canvas = new Canvas(bitmapH);
            this.f20725n.put(bitmapH, canvas);
        }
        Canvas canvas2 = canvas;
        this.f20726o.rewind();
        bitmapH.copyPixelsFromBuffer(this.f20726o);
        int i11 = this.f20716e;
        if (i11 != 0) {
            a aVar2 = (a) this.f20715d.get(i11 - 1);
            if ((aVar2 instanceof d) && ((d) aVar2).f32568d) {
                int i12 = aVar2.frameX;
                int i13 = this.f20722k;
                int i14 = aVar2.frameY;
                canvas2.drawRect((i12 * 2.0f) / i13, (i14 * 2.0f) / i13, ((i12 * 2) + aVar2.frameWidth) / i13, ((i14 * 2) + aVar2.frameHeight) / i13, this.f32585w);
            }
        } else if (this.f32582B) {
            canvas2.drawColor(0, PorterDuff.Mode.SRC);
        } else {
            canvas2.drawColor(this.f32583C, PorterDuff.Mode.SRC);
        }
        int i15 = aVar.frameWidth;
        if (i15 <= 0 || (i10 = aVar.frameHeight) <= 0) {
            bitmapH2 = null;
        } else {
            int i16 = this.f20722k;
            bitmapH2 = H(i15 / i16, i10 / i16);
        }
        Bitmap bitmap = bitmapH2;
        J(aVar.draw(canvas2, this.f32586x, this.f20722k, bitmap, C()));
        J(bitmap);
        this.f20726o.rewind();
        bitmapH.copyPixelsToBuffer(this.f20726o);
        J(bitmapH);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public p196o5.a A(Reader reader) {
        return new p196o5.a(reader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public p196o5.b C() {
        if (this.f32584D == null) {
            this.f32584D = new p196o5.b();
        }
        return this.f32584D;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Rect I(p196o5.a aVar) {
        boolean z10 = false;
        boolean z11 = false;
        for (e eVar : m.b(aVar)) {
            if (eVar instanceof k) {
                k kVar = (k) eVar;
                this.f32588z = kVar.f32579e;
                this.f32581A = kVar.f32580f;
                this.f32582B = kVar.d();
                z11 = true;
            } else if (eVar instanceof b) {
                b bVar = (b) eVar;
                this.f32583C = bVar.f32551d;
                this.f32587y = bVar.f32552e;
                z10 = true;
            } else if (eVar instanceof c) {
                this.f20715d.add(new d(aVar, (c) eVar));
            }
        }
        if (!z10) {
            if (!z11) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(aVar.toInputStream(), null, options);
                this.f32588z = options.outWidth;
                this.f32581A = options.outHeight;
            }
            this.f20715d.add(new h(aVar, this.f32588z, this.f32581A));
            this.f32587y = 1;
        }
        Paint paint = new Paint();
        this.f32586x = paint;
        paint.setAntiAlias(true);
        if (!this.f32582B) {
            this.f32585w.setColor(this.f32583C);
        }
        return new Rect(0, 0, this.f32588z, this.f32581A);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int x() {
        return this.f32587y;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void K() {
    }
}
