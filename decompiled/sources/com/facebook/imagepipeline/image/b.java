package com.facebook.imagepipeline.image;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class b extends a implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f19597f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p337z3.a f19598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Bitmap f19599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f19600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f19602e;

    protected b(Bitmap bitmap, p337z3.g gVar, m mVar, int i10, int i11) {
        this.f19599b = (Bitmap) p285v3.k.g(bitmap);
        this.f19598a = p337z3.a.j0(this.f19599b, (p337z3.g) p285v3.k.g(gVar));
        this.f19600c = mVar;
        this.f19601d = i10;
        this.f19602e = i11;
    }

    private synchronized p337z3.a a0() {
        p337z3.a aVar;
        aVar = this.f19598a;
        this.f19598a = null;
        this.f19599b = null;
        return aVar;
    }

    private static int b0(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getHeight();
    }

    private static int d0(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getWidth();
    }

    public static boolean f0() {
        return f19597f;
    }

    @Override // com.facebook.imagepipeline.image.e
    public int H0() {
        return this.f19601d;
    }

    @Override // com.facebook.imagepipeline.image.c
    public Bitmap Y0() {
        return this.f19599b;
    }

    @Override // com.facebook.imagepipeline.image.d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        p337z3.a aVarA0 = a0();
        if (aVarA0 != null) {
            aVarA0.close();
        }
    }

    @Override // com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.j
    public int getHeight() {
        int i10;
        return (this.f19601d % 180 != 0 || (i10 = this.f19602e) == 5 || i10 == 7) ? d0(this.f19599b) : b0(this.f19599b);
    }

    @Override // com.facebook.imagepipeline.image.a, com.facebook.imagepipeline.image.d
    public m getQualityInfo() {
        return this.f19600c;
    }

    @Override // com.facebook.imagepipeline.image.d
    public int getSizeInBytes() {
        return p260t4.c.j(this.f19599b);
    }

    @Override // com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.j
    public int getWidth() {
        int i10;
        return (this.f19601d % 180 != 0 || (i10 = this.f19602e) == 5 || i10 == 7) ? b0(this.f19599b) : d0(this.f19599b);
    }

    @Override // com.facebook.imagepipeline.image.d
    public synchronized boolean isClosed() {
        return this.f19598a == null;
    }

    @Override // com.facebook.imagepipeline.image.e
    public int p0() {
        return this.f19602e;
    }

    protected b(p337z3.a aVar, m mVar, int i10, int i11) {
        p337z3.a aVar2 = (p337z3.a) p285v3.k.g(aVar.j());
        this.f19598a = aVar2;
        this.f19599b = (Bitmap) aVar2.v();
        this.f19600c = mVar;
        this.f19601d = i10;
        this.f19602e = i11;
    }
}
