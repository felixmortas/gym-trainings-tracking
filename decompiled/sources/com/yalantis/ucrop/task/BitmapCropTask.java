package com.yalantis.ucrop.task;

import N9.a;
import O9.b;
import O9.c;
import O9.d;
import Q9.e;
import Q9.f;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapCropTask extends AsyncTask<Void, Void, Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap f27191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f27192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f27193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f27194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f27195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f27196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f27197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Bitmap.CompressFormat f27198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f27199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f27200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f27201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c f27202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final a f27203m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f27204n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f27205o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f27206p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f27207q;

    static {
        System.loadLibrary("ucrop");
    }

    public BitmapCropTask(Bitmap bitmap, d dVar, b bVar, a aVar) {
        this.f27191a = bitmap;
        this.f27192b = dVar.a();
        this.f27193c = dVar.c();
        this.f27194d = dVar.d();
        this.f27195e = dVar.b();
        this.f27196f = bVar.f();
        this.f27197g = bVar.g();
        this.f27198h = bVar.a();
        this.f27199i = bVar.b();
        this.f27200j = bVar.d();
        this.f27201k = bVar.e();
        this.f27202l = bVar.c();
        this.f27203m = aVar;
    }

    private boolean a(float f10) throws Throwable {
        p043d0.a aVar = new p043d0.a(this.f27200j);
        this.f27206p = Math.round((this.f27192b.left - this.f27193c.left) / this.f27194d);
        this.f27207q = Math.round((this.f27192b.top - this.f27193c.top) / this.f27194d);
        this.f27204n = Math.round(this.f27192b.width() / this.f27194d);
        int iRound = Math.round(this.f27192b.height() / this.f27194d);
        this.f27205o = iRound;
        boolean zE = e(this.f27204n, iRound);
        Log.i("BitmapCropTask", "Should crop: " + zE);
        if (!zE) {
            e.a(this.f27200j, this.f27201k);
            return false;
        }
        boolean zCropCImg = cropCImg(this.f27200j, this.f27201k, this.f27206p, this.f27207q, this.f27204n, this.f27205o, this.f27195e, f10, this.f27198h.ordinal(), this.f27199i, this.f27202l.a(), this.f27202l.b());
        if (zCropCImg && this.f27198h.equals(Bitmap.CompressFormat.JPEG)) {
            f.b(aVar, this.f27204n, this.f27205o, this.f27201k);
        }
        return zCropCImg;
    }

    public static native boolean cropCImg(String str, String str2, int i10, int i11, int i12, int i13, float f10, float f11, int i14, int i15, int i16, int i17);

    private float d() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z10 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.f27200j, options);
        if (this.f27202l.a() != 90 && this.f27202l.a() != 270) {
            z10 = false;
        }
        this.f27194d /= Math.min((z10 ? options.outHeight : options.outWidth) / this.f27191a.getWidth(), (z10 ? options.outWidth : options.outHeight) / this.f27191a.getHeight());
        if (this.f27196f <= 0 || this.f27197g <= 0) {
            return 1.0f;
        }
        float fWidth = this.f27192b.width() / this.f27194d;
        float fHeight = this.f27192b.height() / this.f27194d;
        int i10 = this.f27196f;
        if (fWidth <= i10 && fHeight <= this.f27197g) {
            return 1.0f;
        }
        float fMin = Math.min(i10 / fWidth, this.f27197g / fHeight);
        this.f27194d /= fMin;
        return fMin;
    }

    private boolean e(int i10, int i11) {
        int iRound = Math.round(Math.max(i10, i11) / 1000.0f) + 1;
        if (this.f27196f <= 0 || this.f27197g <= 0) {
            float f10 = iRound;
            if (Math.abs(this.f27192b.left - this.f27193c.left) <= f10 && Math.abs(this.f27192b.top - this.f27193c.top) <= f10 && Math.abs(this.f27192b.bottom - this.f27193c.bottom) <= f10 && Math.abs(this.f27192b.right - this.f27193c.right) <= f10 && this.f27195e == 0.0f) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.f27191a;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.f27193c.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            a(d());
            this.f27191a = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Throwable th) {
        a aVar = this.f27203m;
        if (aVar != null) {
            if (th != null) {
                aVar.b(th);
            } else {
                this.f27203m.a(Uri.fromFile(new File(this.f27201k)), this.f27206p, this.f27207q, this.f27204n, this.f27205o);
            }
        }
    }
}
