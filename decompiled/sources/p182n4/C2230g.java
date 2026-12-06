package p182n4;

import android.graphics.Bitmap;
import p260t4.c;
import p285v3.k;
import p337z3.g;

/* JADX INFO: renamed from: n4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2230g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f32509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f32510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f32513e;

    /* JADX INFO: renamed from: n4.g$a */
    class a implements g {
        a() {
        }

        @Override // p337z3.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void release(Bitmap bitmap) {
            try {
                C2230g.this.a(bitmap);
            } finally {
                bitmap.recycle();
            }
        }
    }

    public C2230g(int i10, int i11) {
        k.b(Boolean.valueOf(i10 > 0));
        k.b(Boolean.valueOf(i11 > 0));
        this.f32511c = i10;
        this.f32512d = i11;
        this.f32513e = new a();
    }

    public synchronized void a(Bitmap bitmap) {
        int iJ = c.j(bitmap);
        k.c(this.f32509a > 0, "No bitmaps registered.");
        long j10 = iJ;
        k.d(j10 <= this.f32510b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(iJ), Long.valueOf(this.f32510b));
        this.f32510b -= j10;
        this.f32509a--;
    }

    public synchronized int b() {
        return this.f32509a;
    }

    public synchronized int c() {
        return this.f32511c;
    }

    public synchronized int d() {
        return this.f32512d;
    }

    public g e() {
        return this.f32513e;
    }

    public synchronized long f() {
        return this.f32510b;
    }

    public synchronized boolean g(Bitmap bitmap) {
        int iJ = c.j(bitmap);
        int i10 = this.f32509a;
        if (i10 < this.f32511c) {
            long j10 = this.f32510b;
            long j11 = iJ;
            if (j10 + j11 <= this.f32512d) {
                this.f32509a = i10 + 1;
                this.f32510b = j10 + j11;
                return true;
            }
        }
        return false;
    }
}
