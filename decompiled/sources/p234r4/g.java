package p234r4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.os.Build;
import com.facebook.imagepipeline.image.h;
import java.io.OutputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p019b4.b;
import p019b4.c;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f35123d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f35126c = "SimpleImageTranscoder";

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bitmap.CompressFormat b(c cVar) {
            if (cVar == null) {
                return Bitmap.CompressFormat.JPEG;
            }
            if (cVar == b.f16848b) {
                return Bitmap.CompressFormat.JPEG;
            }
            if (cVar == b.f16849c) {
                return Bitmap.CompressFormat.PNG;
            }
            return b.a(cVar) ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
        }

        private a() {
        }
    }

    public g(boolean z10, int i10) {
        this.f35124a = z10;
        this.f35125b = i10;
    }

    private final int e(h hVar, p075f4.h hVar2, p075f4.g gVar) {
        if (this.f35124a) {
            return p234r4.a.b(hVar2, gVar, hVar, this.f35125b);
        }
        return 1;
    }

    @Override // p234r4.c
    public String a() {
        return this.f35126c;
    }

    @Override // p234r4.c
    public boolean b(h encodedImage, p075f4.h hVar, p075f4.g gVar) {
        q.g(encodedImage, "encodedImage");
        if (hVar == null) {
            hVar = p075f4.h.f28064c.a();
        }
        return this.f35124a && p234r4.a.b(hVar, gVar, encodedImage, this.f35125b) > 1;
    }

    @Override // p234r4.c
    public boolean c(c imageFormat) {
        q.g(imageFormat, "imageFormat");
        return imageFormat == b.f16858l || imageFormat == b.f16848b;
    }

    @Override // p234r4.c
    public b d(h encodedImage, OutputStream outputStream, p075f4.h hVar, p075f4.g gVar, c cVar, Integer num, ColorSpace colorSpace) throws Throwable {
        Bitmap bitmapCreateBitmap;
        q.g(encodedImage, "encodedImage");
        q.g(outputStream, "outputStream");
        Integer num2 = num == null ? 85 : num;
        p075f4.h hVarA = hVar == null ? p075f4.h.f28064c.a() : hVar;
        int iE = e(encodedImage, hVarA, gVar);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = iE;
        if (colorSpace != null && Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = colorSpace;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(encodedImage.V(), null, options);
            if (bitmapDecodeStream == null) {
                p298w3.a.m("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                return new b(2);
            }
            Matrix matrixG = e.g(encodedImage, hVarA);
            if (matrixG != null) {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrixG, false);
                } catch (OutOfMemoryError e10) {
                    e = e10;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    p298w3.a.n("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    b bVar = new b(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return bVar;
                } catch (Throwable th) {
                    th = th;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    throw th;
                }
            } else {
                bitmapCreateBitmap = bitmapDecodeStream;
            }
            try {
                try {
                    bitmapCreateBitmap.compress(f35123d.b(cVar), num2.intValue(), outputStream);
                    b bVar2 = new b(iE > 1 ? 0 : 1);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return bVar2;
                } catch (OutOfMemoryError e11) {
                    e = e11;
                    p298w3.a.n("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    b bVar3 = new b(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return bVar3;
                }
            } catch (Throwable th2) {
                th = th2;
                bitmapCreateBitmap.recycle();
                bitmapDecodeStream.recycle();
                throw th;
            }
        } catch (OutOfMemoryError e12) {
            p298w3.a.n("SimpleImageTranscoder", "Out-Of-Memory during transcode", e12);
            return new b(2);
        }
    }
}
