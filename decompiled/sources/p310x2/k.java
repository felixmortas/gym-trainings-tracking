package p310x2;

import B2.b;
import B2.d;
import H2.C0778g;
import H2.I;
import H2.p;
import H2.v;
import S2.g;
import S2.l;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.airbnb.lottie.utils.Utils;
import com.bumptech.glide.integration.webp.c;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p323y2.h;
import p323y2.i;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f38126e = h.f("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.DisableDecoder", Boolean.FALSE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f38127f = h.f("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.SystemDecoder", Boolean.TRUE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final v.b f38128g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Queue f38129h = l.g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f38130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DisplayMetrics f38131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f38132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f38133d;

    public k(List list, DisplayMetrics displayMetrics, d dVar, b bVar) {
        this.f38133d = list;
        this.f38131b = (DisplayMetrics) S2.k.d(displayMetrics);
        this.f38130a = (d) S2.k.d(dVar);
        this.f38132c = (b) S2.k.d(bVar);
    }

    private static int a(double d10) {
        int iS = s(1.0E9d * d10);
        return s((d10 / ((double) (iS / 1.0E9f))) * ((double) iS));
    }

    private void b(InputStream inputStream, p323y2.b bVar, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        boolean zHasAlpha;
        if (bVar == p323y2.b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = com.bumptech.glide.load.a.f(this.f38133d, inputStream, this.f38132c).hasAlpha();
        } catch (IOException e10) {
            if (Log.isLoggable("WebpDownsampler", 3)) {
                Log.d("WebpDownsampler", "Cannot determine whether the image has alpha or not from header, format " + bVar, e10);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444 || config == Bitmap.Config.ALPHA_8) {
            options.inDither = true;
        }
    }

    static void c(ImageHeaderParser.ImageType imageType, InputStream inputStream, v.b bVar, d dVar, p pVar, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) throws IOException {
        boolean z10;
        int i15;
        int iFloor;
        int iFloor2;
        if (i11 <= 0 || i12 <= 0) {
            return;
        }
        float fB = (i10 == 90 || i10 == 270) ? pVar.b(i12, i11, i13, i14) : pVar.b(i11, i12, i13, i14);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + pVar + ", source: [" + i11 + "x" + i12 + "], target: [" + i13 + "x" + i14 + "]");
        }
        p.g gVarA = pVar.a(i11, i12, i13, i14);
        if (gVarA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f10 = i11;
        float f11 = i12;
        int iS = i11 / s(fB * f10);
        int iS2 = i12 / s(fB * f11);
        p.g gVar = p.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarA == gVar ? Math.max(iS, iS2) : Math.min(iS, iS2)));
        if (gVarA == gVar && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            z10 = true;
            i15 = 0;
            iFloor = (int) Math.ceil(f10 / fMin);
            iFloor2 = (int) Math.ceil(f11 / fMin);
            int i16 = iMax / 8;
            if (i16 > 0) {
                iFloor /= i16;
                iFloor2 /= i16;
            }
        } else {
            z10 = true;
            i15 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f12 = iMax;
                iFloor = (int) Math.floor(f10 / f12);
                iFloor2 = (int) Math.floor(f11 / f12);
            } else if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
                float f13 = iMax;
                iFloor = Math.round(f10 / f13);
                iFloor2 = Math.round(f11 / f13);
            } else if (i11 % iMax == 0 && i12 % iMax == 0) {
                iFloor = i11 / iMax;
                iFloor2 = i12 / iMax;
            } else {
                int[] iArrJ = j(inputStream, options, bVar, dVar);
                iFloor = iArrJ[0];
                iFloor2 = iArrJ[1];
            }
        }
        double dB = pVar.b(iFloor, iFloor2, i13, i14);
        options.inTargetDensity = a(dB);
        options.inDensity = Utils.SECOND_IN_NANOS;
        if (n(options)) {
            options.inScaled = z10;
        } else {
            options.inTargetDensity = i15;
            options.inDensity = i15;
        }
        if (Log.isLoggable("WebpDownsampler", 2)) {
            Log.v("WebpDownsampler", "Calculate scaling, source: [" + i11 + "x" + i12 + "], target: [" + i13 + "x" + i14 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + fB + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dB + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    private Bitmap f(InputStream inputStream, BitmapFactory.Options options, p pVar, p323y2.b bVar, boolean z10, int i10, int i11, boolean z11, v.b bVar2) throws IOException {
        int i12;
        int i13;
        BitmapFactory.Options options2;
        Bitmap bitmap;
        long jB = g.b();
        int[] iArrJ = j(inputStream, options, bVar2, this.f38130a);
        int i14 = iArrJ[0];
        int i15 = iArrJ[1];
        String str = options.outMimeType;
        boolean z12 = (i14 == -1 || i15 == -1) ? false : z10;
        int iB = com.bumptech.glide.load.a.b(this.f38133d, inputStream, this.f38132c);
        int iJ = I.j(iB);
        boolean zM = I.m(iB);
        int i16 = i10 == Integer.MIN_VALUE ? i14 : i10;
        if (i11 == Integer.MIN_VALUE) {
            i13 = i16;
            i12 = i15;
        } else {
            int i17 = i16;
            i12 = i11;
            i13 = i17;
        }
        ImageHeaderParser.ImageType imageTypeF = com.bumptech.glide.load.a.f(this.f38133d, inputStream, this.f38132c);
        c(imageTypeF, inputStream, bVar2, this.f38130a, pVar, iJ, i14, i15, i13, i12, options);
        int i18 = i13;
        int i19 = i12;
        b(inputStream, bVar, z12, zM, options, i18, i19);
        if (u(imageTypeF)) {
            if (z11) {
                options2 = options;
            } else {
                float f10 = n(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i20 = options.inSampleSize;
                float f11 = i14;
                float f12 = i20;
                int iCeil = (int) Math.ceil(f11 / f12);
                int iCeil2 = (int) Math.ceil(i15 / f12);
                int iRound = Math.round(iCeil * f10);
                int iRound2 = Math.round(iCeil2 * f10);
                if (Log.isLoggable("WebpDownsampler", 2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Calculated target [");
                    sb2.append(iRound);
                    sb2.append("x");
                    sb2.append(iRound2);
                    sb2.append("] for source [");
                    sb2.append(i14);
                    sb2.append("x");
                    sb2.append(i15);
                    sb2.append("], sampleSize: ");
                    sb2.append(i20);
                    sb2.append(", targetDensity: ");
                    options2 = options;
                    sb2.append(options2.inTargetDensity);
                    sb2.append(", density: ");
                    sb2.append(options2.inDensity);
                    sb2.append(", density multiplier: ");
                    sb2.append(f10);
                    Log.v("WebpDownsampler", sb2.toString());
                } else {
                    options2 = options;
                }
                i18 = iRound;
                i19 = iRound2;
            }
            if (i18 > 0 && i19 > 0) {
                t(options2, this.f38130a, i18, i19);
            }
        } else {
            options2 = options;
        }
        Bitmap bitmapG = g(inputStream, options2, bVar2, this.f38130a);
        bVar2.b(this.f38130a, bitmapG);
        if (Log.isLoggable("WebpDownsampler", 2)) {
            bitmap = bitmapG;
            o(i14, i15, str, options2, bitmap, i10, i11, jB);
        } else {
            bitmap = bitmapG;
        }
        if (bitmap == null) {
            return null;
        }
        bitmap.setDensity(this.f38131b.densityDpi);
        Bitmap bitmapN = I.n(this.f38130a, bitmap, iB);
        if (!bitmap.equals(bitmapN)) {
            this.f38130a.c(bitmap);
        }
        return bitmapN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Bitmap g(java.io.InputStream r6, android.graphics.BitmapFactory.Options r7, H2.v.b r8, B2.d r9) throws java.io.IOException {
        /*
            java.lang.String r0 = "WebpDownsampler"
            boolean r1 = r7.inJustDecodeBounds
            if (r1 == 0) goto Lc
            r1 = 10485760(0xa00000, float:1.469368E-38)
            r6.mark(r1)
            goto Lf
        Lc:
            r8.a()
        Lf:
            int r1 = r7.outWidth
            int r2 = r7.outHeight
            java.lang.String r3 = r7.outMimeType
            java.util.concurrent.locks.Lock r4 = H2.I.i()
            r4.lock()
            r4 = 0
            android.graphics.Bitmap r8 = com.bumptech.glide.integration.webp.WebpBitmapFactory.decodeStream(r6, r4, r7)     // Catch: java.lang.IllegalArgumentException -> L30 java.lang.Throwable -> L5d
            java.util.concurrent.locks.Lock r9 = H2.I.i()
            r9.unlock()
            boolean r7 = r7.inJustDecodeBounds
            if (r7 == 0) goto L2f
            r6.reset()
        L2f:
            return r8
        L30:
            r5 = move-exception
            java.io.IOException r1 = p(r5, r1, r2, r3, r7)     // Catch: java.lang.Throwable -> L5d
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto L41
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L5d
        L41:
            android.graphics.Bitmap r0 = r7.inBitmap     // Catch: java.lang.Throwable -> L5d
            if (r0 == 0) goto L5c
            r6.reset()     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L5d
            android.graphics.Bitmap r0 = r7.inBitmap     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L5d
            r9.c(r0)     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L5d
            r7.inBitmap = r4     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L5d
            android.graphics.Bitmap r6 = g(r6, r7, r8, r9)     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L5d
            java.util.concurrent.locks.Lock r7 = H2.I.i()
            r7.unlock()
            return r6
        L5b:
            throw r1     // Catch: java.lang.Throwable -> L5d
        L5c:
            throw r1     // Catch: java.lang.Throwable -> L5d
        L5d:
            r6 = move-exception
            java.util.concurrent.locks.Lock r7 = H2.I.i()
            r7.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p310x2.k.g(java.io.InputStream, android.graphics.BitmapFactory$Options, H2.v$b, B2.d):android.graphics.Bitmap");
    }

    private static String h(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options i() {
        BitmapFactory.Options options;
        Queue queue = f38129h;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            r(options);
        }
        return options;
    }

    private static int[] j(InputStream inputStream, BitmapFactory.Options options, v.b bVar, d dVar) throws IOException {
        options.inJustDecodeBounds = true;
        g(inputStream, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String k(BitmapFactory.Options options) {
        return h(options.inBitmap);
    }

    private static boolean n(BitmapFactory.Options options) {
        int i10;
        int i11 = options.inTargetDensity;
        return i11 > 0 && (i10 = options.inDensity) > 0 && i11 != i10;
    }

    private static void o(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        Log.v("WebpDownsampler", "Decoded " + h(bitmap) + " from [" + i10 + "x" + i11 + "] " + str + " with inBitmap " + k(options) + " for [" + i12 + "x" + i13 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + g.a(j10));
    }

    private static IOException p(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i10 + ", outHeight: " + i11 + ", outMimeType: " + str + ", inBitmap: " + k(options), illegalArgumentException);
    }

    private static void q(BitmapFactory.Options options) {
        r(options);
        Queue queue = f38129h;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void r(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int s(double d10) {
        return (int) (d10 + 0.5d);
    }

    private static void t(BitmapFactory.Options options, d dVar, int i10, int i11) {
        if (Build.VERSION.SDK_INT < 26 || options.inPreferredConfig != Bitmap.Config.HARDWARE) {
            options.inBitmap = dVar.e(i10, i11, options.inPreferredConfig);
        }
    }

    private boolean u(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public A2.v d(InputStream inputStream, int i10, int i11, i iVar) {
        return e(inputStream, i10, i11, iVar, f38128g);
    }

    public A2.v e(InputStream inputStream, int i10, int i11, i iVar, v.b bVar) {
        S2.k.a(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.f38132c.d(65536, byte[].class);
        BitmapFactory.Options optionsI = i();
        optionsI.inTempStorage = bArr;
        p323y2.b bVar2 = (p323y2.b) iVar.a(v.f3432f);
        p pVar = (p) iVar.a(v.f3434h);
        boolean zBooleanValue = ((Boolean) iVar.a(v.f3435i)).booleanValue();
        h hVar = v.f3436j;
        try {
            return C0778g.d(f(inputStream, optionsI, pVar, bVar2, iVar.a(hVar) != null && ((Boolean) iVar.a(hVar)).booleanValue(), i10, i11, zBooleanValue, bVar), this.f38130a);
        } finally {
            q(optionsI);
            this.f38132c.f(bArr, byte[].class);
        }
    }

    public boolean l(InputStream inputStream, i iVar) throws IOException {
        if (((Boolean) iVar.a(f38126e)).booleanValue()) {
            return false;
        }
        if (!((Boolean) iVar.a(f38127f)).booleanValue()) {
            return c.g(c.b(inputStream, this.f38132c));
        }
        if (c.f19010a) {
            return false;
        }
        c.e eVarB = c.b(inputStream, this.f38132c);
        return c.g(eVarB) && eVarB != c.e.WEBP_SIMPLE;
    }

    public boolean m(ByteBuffer byteBuffer, i iVar) {
        if (((Boolean) iVar.a(f38126e)).booleanValue()) {
            return false;
        }
        if (!((Boolean) iVar.a(f38127f)).booleanValue()) {
            return c.g(c.c(byteBuffer));
        }
        if (c.f19010a) {
            return false;
        }
        c.e eVarC = c.c(byteBuffer);
        return c.g(eVarC) && eVarC != c.e.WEBP_SIMPLE;
    }

    static class a implements v.b {
        a() {
        }

        @Override // H2.v.b
        public void a() {
        }

        @Override // H2.v.b
        public void b(d dVar, Bitmap bitmap) {
        }
    }
}
