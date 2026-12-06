package p020b5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import com.github.penfeizhou.animation.io.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.github.penfeizhou.animation.decode.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f16874A = "b";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p034c5.b f16875w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f16876x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Paint f16877y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C0300b f16878z;

    /* JADX INFO: renamed from: b5.b$b, reason: collision with other inner class name */
    private static class C0300b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        byte f16879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Rect f16880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ByteBuffer f16881c;

        private C0300b() {
            this.f16880b = new Rect();
        }
    }

    public b(p157l5.b bVar, com.github.penfeizhou.animation.decode.b.j jVar) {
        super(bVar, jVar);
        Paint paint = new Paint();
        this.f16877y = paint;
        this.f16878z = new C0300b();
        paint.setAntiAlias(true);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void K() {
        this.f16878z.f16881c = null;
        this.f16875w = null;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void M(com.github.penfeizhou.animation.decode.a aVar) {
        if (aVar == null || this.f20727p == null) {
            return;
        }
        try {
            Bitmap bitmapH = H(this.f20727p.width() / this.f20722k, this.f20727p.height() / this.f20722k);
            Canvas canvas = (Canvas) this.f20725n.get(bitmapH);
            if (canvas == null) {
                canvas = new Canvas(bitmapH);
                this.f20725n.put(bitmapH, canvas);
            }
            Canvas canvas2 = canvas;
            if (aVar instanceof c) {
                this.f20726o.rewind();
                bitmapH.copyPixelsFromBuffer(this.f20726o);
                if (this.f20716e == 0) {
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                } else {
                    canvas2.save();
                    canvas2.clipRect(this.f16878z.f16880b);
                    C0300b c0300b = this.f16878z;
                    byte b10 = c0300b.f16879a;
                    if (b10 == 1) {
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else if (b10 == 2) {
                        c0300b.f16881c.rewind();
                        bitmapH.copyPixelsFromBuffer(this.f16878z.f16881c);
                    }
                    canvas2.restore();
                }
                if (((c) aVar).f16886b == 2) {
                    C0300b c0300b2 = this.f16878z;
                    if (c0300b2.f16879a != 2) {
                        c0300b2.f16881c.rewind();
                        bitmapH.copyPixelsToBuffer(this.f16878z.f16881c);
                    }
                }
                this.f16878z.f16879a = ((c) aVar).f16886b;
                canvas2.save();
                if (((c) aVar).f16885a == 0) {
                    int i10 = aVar.frameX;
                    int i11 = this.f20722k;
                    int i12 = aVar.frameY;
                    canvas2.clipRect(i10 / i11, i12 / i11, (i10 + aVar.frameWidth) / i11, (i12 + aVar.frameHeight) / i11);
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                }
                Rect rect = this.f16878z.f16880b;
                int i13 = aVar.frameX;
                int i14 = this.f20722k;
                int i15 = aVar.frameY;
                rect.set(i13 / i14, i15 / i14, (i13 + aVar.frameWidth) / i14, (i15 + aVar.frameHeight) / i14);
                canvas2.restore();
            }
            Bitmap bitmapH2 = H(aVar.frameWidth, aVar.frameHeight);
            J(aVar.draw(canvas2, this.f16877y, this.f20722k, bitmapH2, C()));
            J(bitmapH2);
            this.f20726o.rewind();
            bitmapH.copyPixelsToBuffer(this.f20726o);
            J(bitmapH);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public p034c5.a A(Reader reader) {
        return new p034c5.a(reader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public p034c5.b C() {
        if (this.f16875w == null) {
            this.f16875w = new p034c5.b();
        }
        return this.f16875w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Rect I(p034c5.a aVar) throws d.a {
        List<e> listB = d.b(aVar);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[0];
        c cVar = null;
        boolean z10 = false;
        int i10 = 0;
        int i11 = 0;
        for (e eVar : listB) {
            boolean z11 = eVar instanceof i;
            if (z11) {
                Log.e(f16874A, "chunk read reach to end");
                break;
            }
            if (eVar instanceof p020b5.a) {
                this.f16876x = ((p020b5.a) eVar).f16873f;
                z10 = true;
            } else if (eVar instanceof f) {
                cVar = new c(aVar, (f) eVar);
                cVar.f16889e = arrayList;
                cVar.f16887c = bArr;
                this.f20715d.add(cVar);
            } else if (eVar instanceof g) {
                if (cVar != null) {
                    cVar.f16888d.add(eVar);
                }
            } else if (eVar instanceof h) {
                if (!z10) {
                    k kVar = new k(aVar);
                    kVar.frameWidth = i10;
                    kVar.frameHeight = i11;
                    this.f20715d.add(kVar);
                    this.f16876x = 1;
                    break;
                }
                if (cVar != null) {
                    cVar.f16888d.add(eVar);
                }
            } else if (eVar instanceof j) {
                j jVar = (j) eVar;
                i10 = jVar.f16909e;
                i11 = jVar.f16910f;
                bArr = jVar.f16911g;
            } else if (!z11) {
                arrayList.add(eVar);
            }
        }
        int i12 = i10 * i11;
        int i13 = this.f20722k;
        this.f20726o = ByteBuffer.allocate(((i12 / (i13 * i13)) + 1) * 4);
        C0300b c0300b = this.f16878z;
        int i14 = this.f20722k;
        c0300b.f16881c = ByteBuffer.allocate(((i12 / (i14 * i14)) + 1) * 4);
        return new Rect(0, 0, i10, i11);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int x() {
        return this.f16876x;
    }
}
