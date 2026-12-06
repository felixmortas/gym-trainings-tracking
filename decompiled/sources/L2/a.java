package L2;

import G2.n;
import S2.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p323y2.k;

/* JADX INFO: loaded from: classes.dex */
public class a implements k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0099a f4428f = new C0099a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f4429g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f4431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f4432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0099a f4433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final L2.b f4434e;

    /* JADX INFO: renamed from: L2.a$a, reason: collision with other inner class name */
    static class C0099a {
        C0099a() {
        }

        p271u2.a a(p271u2.a.InterfaceC0633a interfaceC0633a, p271u2.c cVar, ByteBuffer byteBuffer, int i10) {
            return new p271u2.e(interfaceC0633a, cVar, byteBuffer, i10);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f4435a = l.g(0);

        b() {
        }

        synchronized p271u2.d a(ByteBuffer byteBuffer) {
            p271u2.d dVar;
            try {
                dVar = (p271u2.d) this.f4435a.poll();
                if (dVar == null) {
                    dVar = new p271u2.d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return dVar.p(byteBuffer);
        }

        synchronized void b(p271u2.d dVar) {
            dVar.a();
            this.f4435a.offer(dVar);
        }
    }

    public a(Context context, List list, B2.d dVar, B2.b bVar) {
        this(context, list, dVar, bVar, f4429g, f4428f);
    }

    private e c(ByteBuffer byteBuffer, int i10, int i11, p271u2.d dVar, p323y2.i iVar) {
        StringBuilder sb2;
        long jB = S2.g.b();
        try {
            p271u2.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = iVar.a(i.f4475a) == p323y2.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                p271u2.a aVarA = this.f4433d.a(this.f4434e, cVarC, byteBuffer, e(cVarC, i10, i11));
                aVarA.d(config);
                aVarA.b();
                Bitmap bitmapA = aVarA.a();
                if (bitmapA == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb2 = new StringBuilder();
                    }
                    return null;
                }
                e eVar = new e(new c(this.f4430a, aVarA, n.a(), i10, i11, bitmapA));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + S2.g.a(jB));
                }
                return eVar;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb2 = new StringBuilder();
            sb2.append("Decoded GIF from stream in ");
            sb2.append(S2.g.a(jB));
            Log.v("BufferGifDecoder", sb2.toString());
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + S2.g.a(jB));
            }
            throw th;
        }
    }

    private static int e(p271u2.c cVar, int i10, int i11) {
        int iMin = Math.min(cVar.a() / i11, cVar.d() / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i10 + "x" + i11 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e b(ByteBuffer byteBuffer, int i10, int i11, p323y2.i iVar) {
        p271u2.d dVarA = this.f4432c.a(byteBuffer);
        try {
            return c(byteBuffer, i10, i11, dVarA, iVar);
        } finally {
            this.f4432c.b(dVarA);
        }
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, p323y2.i iVar) {
        return !((Boolean) iVar.a(i.f4476b)).booleanValue() && com.bumptech.glide.load.a.g(this.f4431b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List list, B2.d dVar, B2.b bVar, b bVar2, C0099a c0099a) {
        this.f4430a = context.getApplicationContext();
        this.f4431b = list;
        this.f4433d = c0099a;
        this.f4434e = new L2.b(dVar, bVar);
        this.f4432c = bVar2;
    }
}
