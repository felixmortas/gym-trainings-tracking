package p062e5;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.github.penfeizhou.animation.decode.b;
import com.github.penfeizhou.animation.io.Reader;
import com.github.penfeizhou.animation.io.e;
import org.aomedia.avif.android.AvifDecoder;

/* JADX INFO: loaded from: classes2.dex */
public class a extends b {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AvifDecoder f27661w;

    public a(p157l5.b bVar, b.j jVar) {
        super(bVar, jVar);
        this.f27661w = null;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    public int B() {
        return 1;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected /* bridge */ /* synthetic */ e C() {
        U();
        return null;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void K() {
        AvifDecoder avifDecoder = this.f27661w;
        if (avifDecoder != null) {
            avifDecoder.release();
            this.f27661w = null;
        }
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void M(com.github.penfeizhou.animation.decode.a aVar) {
        Bitmap bitmapH = H(this.f27661w.getWidth(), this.f27661w.getHeight());
        AvifDecoder avifDecoder = this.f27661w;
        if (avifDecoder == null) {
            return;
        }
        int i10 = this.f20716e;
        int i11 = ((b) aVar).f27662a;
        if (i10 != i11) {
            avifDecoder.nthFrame(i11, bitmapH);
        } else if (i10 == 0) {
            avifDecoder.nthFrame(0, bitmapH);
        } else {
            avifDecoder.nextFrame(bitmapH);
        }
        this.f20726o.rewind();
        try {
            bitmapH.copyPixelsToBuffer(this.f20726o);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        J(bitmapH);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public p076f5.a A(Reader reader) {
        return new p076f5.a(reader);
    }

    protected p076f5.b U() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Rect I(p076f5.a aVar) {
        this.f27661w = AvifDecoder.create(aVar.a());
        return new Rect(0, 0, this.f27661w.getWidth(), this.f27661w.getHeight());
    }

    @Override // com.github.penfeizhou.animation.decode.b
    public com.github.penfeizhou.animation.decode.a u(int i10) {
        b bVar = new b(null);
        bVar.f27662a = i10;
        bVar.frameDuration = (int) (this.f27661w.getFrameDurations()[i10] * 1000.0d);
        return bVar;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    public Bitmap v(int i10) {
        if (this.f27661w == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(s().width() / B(), s().height() / B(), Bitmap.Config.ARGB_8888);
        this.f27661w.nthFrame(i10, bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    public int w() {
        AvifDecoder avifDecoder = this.f27661w;
        if (avifDecoder == null) {
            return 0;
        }
        return avifDecoder.getFrameCount();
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int x() {
        AvifDecoder avifDecoder = this.f27661w;
        if (avifDecoder == null) {
            return 0;
        }
        if (avifDecoder.getFrameCount() == 1) {
            return 1;
        }
        return this.f27661w.getRepetitionCount();
    }
}
