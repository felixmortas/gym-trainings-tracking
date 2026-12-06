package p231r1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.common.collect.AbstractC1768x;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.List;
import p191o0.A;
import p191o0.B;
import p191o0.InterfaceC2247h;
import p191o0.N;
import p191o0.q;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f35016h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f35017i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f35018j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f35019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f35020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f35021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f35022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0618a f35023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f35024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f35025g;

    /* JADX INFO: renamed from: r1.a$a, reason: collision with other inner class name */
    private static final class C0618a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f35027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f35028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f35029d;

        public C0618a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f35026a = i10;
            this.f35027b = iArr;
            this.f35028c = iArr2;
            this.f35029d = iArr3;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f35032c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f35033d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f35034e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f35035f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f35030a = i10;
            this.f35031b = i11;
            this.f35032c = i12;
            this.f35033d = i13;
            this.f35034e = i14;
            this.f35035f = i15;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f35037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f35038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f35039d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f35036a = i10;
            this.f35037b = z10;
            this.f35038c = bArr;
            this.f35039d = bArr2;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f35042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray f35043d;

        public d(int i10, int i11, int i12, SparseArray sparseArray) {
            this.f35040a = i10;
            this.f35041b = i11;
            this.f35042c = i12;
            this.f35043d = sparseArray;
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35045b;

        public e(int i10, int i11) {
            this.f35044a = i10;
            this.f35045b = i11;
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f35047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f35048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f35049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f35050e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f35051f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f35052g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f35053h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f35054i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f35055j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray f35056k;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, SparseArray sparseArray) {
            this.f35046a = i10;
            this.f35047b = z10;
            this.f35048c = i11;
            this.f35049d = i12;
            this.f35050e = i13;
            this.f35051f = i14;
            this.f35052g = i15;
            this.f35053h = i16;
            this.f35054i = i17;
            this.f35055j = i18;
            this.f35056k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray sparseArray = fVar.f35056k;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                this.f35056k.put(sparseArray.keyAt(i10), (g) sparseArray.valueAt(i10));
            }
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f35059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f35060d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f35061e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f35062f;

        public g(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f35057a = i10;
            this.f35058b = i11;
            this.f35059c = i12;
            this.f35060d = i13;
            this.f35061e = i14;
            this.f35062f = i15;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray f35065c = new SparseArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray f35066d = new SparseArray();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray f35067e = new SparseArray();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray f35068f = new SparseArray();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray f35069g = new SparseArray();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f35070h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f35071i;

        public h(int i10, int i11) {
            this.f35063a = i10;
            this.f35064b = i11;
        }

        public void a() {
            this.f35065c.clear();
            this.f35066d.clear();
            this.f35067e.clear();
            this.f35068f.clear();
            this.f35069g.clear();
            this.f35070h = null;
            this.f35071i = null;
        }
    }

    public a(List list) {
        B b10 = new B((byte[]) list.get(0));
        int iN = b10.N();
        int iN2 = b10.N();
        Paint paint = new Paint();
        this.f35019a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f35020b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f35021c = new Canvas();
        this.f35022d = new b(719, 575, 0, 719, 0, 575);
        this.f35023e = new C0618a(0, e(), f(), g());
        this.f35024f = new h(iN, iN2);
    }

    private static byte[] d(int i10, int i11, A a10) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) a10.h(i11);
        }
        return bArr;
    }

    private static int[] e() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = h(SetSpanOperation.SPAN_MAX_PRIORITY, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = h(SetSpanOperation.SPAN_MAX_PRIORITY, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] g() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = SetSpanOperation.SPAN_MAX_PRIORITY;
            if (i10 < 8) {
                int i12 = (i10 & 1) != 0 ? 255 : 0;
                int i13 = (i10 & 2) != 0 ? 255 : 0;
                if ((i10 & 4) == 0) {
                    i11 = 0;
                }
                iArr[i10] = h(63, i12, i13, i11);
            } else {
                int i14 = i10 & 136;
                if (i14 == 0) {
                    iArr[i10] = h(SetSpanOperation.SPAN_MAX_PRIORITY, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i14 == 8) {
                    iArr[i10] = h(127, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i14 == 128) {
                    iArr[i10] = h(SetSpanOperation.SPAN_MAX_PRIORITY, ((i10 & 1) != 0 ? 43 : 0) + 127 + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + 127 + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + 127 + ((i10 & 64) == 0 ? 0 : 85));
                } else if (i14 == 136) {
                    iArr[i10] = h(SetSpanOperation.SPAN_MAX_PRIORITY, ((i10 & 1) != 0 ? 43 : 0) + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + ((i10 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int h(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    private static int i(A a10, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iH;
        int iH2;
        boolean z10 = false;
        while (true) {
            int iH3 = a10.h(2);
            if (iH3 != 0) {
                z10 = z10;
                i12 = 1;
            } else {
                if (a10.g()) {
                    iH = a10.h(3) + 3;
                    iH2 = a10.h(2);
                } else {
                    if (a10.g()) {
                        i12 = 1;
                    } else {
                        int iH4 = a10.h(2);
                        if (iH4 == 0) {
                            z10 = true;
                        } else if (iH4 == 1) {
                            i12 = 2;
                        } else if (iH4 == 2) {
                            iH = a10.h(4) + 12;
                            iH2 = a10.h(2);
                        } else if (iH4 != 3) {
                            z10 = z10;
                        } else {
                            iH = a10.h(8) + 29;
                            iH2 = a10.h(2);
                        }
                        iH3 = 0;
                        i12 = 0;
                    }
                    iH3 = 0;
                }
                z10 = z10;
                i12 = iH;
                iH3 = iH2;
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z10 = z10;
        }
    }

    private static int j(A a10, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iH;
        int iH2;
        boolean z10 = false;
        while (true) {
            int iH3 = a10.h(4);
            if (iH3 != 0) {
                z10 = z10;
                i12 = 1;
            } else if (a10.g()) {
                if (a10.g()) {
                    int iH4 = a10.h(2);
                    if (iH4 == 0) {
                        i12 = 1;
                        iH3 = 0;
                    } else if (iH4 == 1) {
                        iH3 = 0;
                        i12 = 2;
                        z10 = z10;
                    } else if (iH4 == 2) {
                        iH = a10.h(4) + 9;
                        iH2 = a10.h(4);
                    } else if (iH4 != 3) {
                        z10 = z10;
                        iH3 = 0;
                        i12 = 0;
                    } else {
                        iH = a10.h(8) + 25;
                        iH2 = a10.h(4);
                    }
                } else {
                    iH = a10.h(2) + 4;
                    iH2 = a10.h(4);
                }
                z10 = z10;
                i12 = iH;
                iH3 = iH2;
            } else {
                int iH5 = a10.h(3);
                if (iH5 != 0) {
                    i12 = iH5 + 2;
                    iH3 = 0;
                } else {
                    z10 = true;
                    iH3 = 0;
                    i12 = 0;
                }
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z10 = z10;
        }
    }

    private static int k(A a10, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int iH;
        boolean z11 = false;
        while (true) {
            int iH2 = a10.h(8);
            if (iH2 != 0) {
                z10 = z11;
                iH = 1;
            } else if (a10.g()) {
                z10 = z11;
                iH = a10.h(7);
                iH2 = a10.h(8);
            } else {
                int iH3 = a10.h(7);
                if (iH3 != 0) {
                    z10 = z11;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    z10 = true;
                    iH2 = 0;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i10, i11, i10 + iH, 1 + i11, paint);
            }
            i10 += iH;
            if (z10) {
                return i10;
            }
            z11 = z10;
        }
    }

    private static void l(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        A a10 = new A(bArr);
        byte[] bArrD = null;
        byte[] bArrD2 = null;
        int i13 = i11;
        int i14 = i12;
        byte[] bArrD3 = null;
        while (a10.b() != 0) {
            int iH = a10.h(8);
            if (iH != 240) {
                switch (iH) {
                    case 16:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        if (i10 != 3) {
                            if (i10 == 2) {
                                bArr3 = bArrD2 == null ? f35016h : bArrD2;
                            } else {
                                bArr2 = null;
                            }
                            i13 = i(a10, iArr2, bArr2, i13, i14, paint2, canvas2);
                            a10.c();
                        } else {
                            bArr3 = bArrD3 == null ? f35017i : bArrD3;
                        }
                        bArr2 = bArr3;
                        i13 = i(a10, iArr2, bArr2, i13, i14, paint2, canvas2);
                        a10.c();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        paint2 = paint3;
                        i13 = j(a10, iArr2, i10 == 3 ? bArrD == null ? f35018j : bArrD : null, i13, i14, paint2, canvas2);
                        a10.c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        i13 = k(a10, iArr2, null, i13, i14, paint2, canvas2);
                        break;
                    default:
                        switch (iH) {
                            case com.amazon.c.a.a.c.f18035h /* 32 */:
                                bArrD2 = d(4, 4, a10);
                                break;
                            case 33:
                                bArrD3 = d(4, 8, a10);
                                break;
                            case 34:
                                bArrD = d(16, 8, a10);
                                break;
                        }
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        break;
                }
            } else {
                iArr2 = iArr;
                paint2 = paint;
                canvas2 = canvas;
                i14 += 2;
                i13 = i11;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    private static void m(c cVar, C0618a c0618a, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i10 == 3) {
            iArr = c0618a.f35029d;
        } else {
            iArr = i10 == 2 ? c0618a.f35028c : c0618a.f35027b;
        }
        int[] iArr2 = iArr;
        l(cVar.f35038c, iArr2, i10, i11, i12, paint, canvas);
        l(cVar.f35039d, iArr2, i10, i11, i12 + 1, paint, canvas);
    }

    private p205p1.e n(A a10) {
        int i10;
        while (a10.b() >= 48 && a10.h(8) == 15) {
            t(a10, this.f35024f);
        }
        h hVar = this.f35024f;
        d dVar = hVar.f35071i;
        if (dVar == null) {
            return new p205p1.e(AbstractC1768x.w(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.f35070h;
        if (bVar == null) {
            bVar = this.f35022d;
        }
        Bitmap bitmap = this.f35025g;
        if (bitmap == null || bVar.f35030a + 1 != bitmap.getWidth() || bVar.f35031b + 1 != this.f35025g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f35030a + 1, bVar.f35031b + 1, Bitmap.Config.ARGB_8888);
            this.f35025g = bitmapCreateBitmap;
            this.f35021c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = dVar.f35043d;
        int i11 = 0;
        while (i11 < sparseArray.size()) {
            this.f35021c.save();
            e eVar = (e) sparseArray.valueAt(i11);
            f fVar = (f) this.f35024f.f35065c.get(sparseArray.keyAt(i11));
            int i12 = eVar.f35044a + bVar.f35032c;
            int i13 = eVar.f35045b + bVar.f35034e;
            this.f35021c.clipRect(i12, i13, Math.min(fVar.f35048c + i12, bVar.f35033d), Math.min(fVar.f35049d + i13, bVar.f35035f));
            C0618a c0618a = (C0618a) this.f35024f.f35066d.get(fVar.f35052g);
            if (c0618a == null && (c0618a = (C0618a) this.f35024f.f35068f.get(fVar.f35052g)) == null) {
                c0618a = this.f35023e;
            }
            C0618a c0618a2 = c0618a;
            SparseArray sparseArray2 = fVar.f35056k;
            int i14 = 0;
            while (i14 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i14);
                g gVar = (g) sparseArray2.valueAt(i14);
                c cVar = (c) this.f35024f.f35067e.get(iKeyAt);
                if (cVar == null) {
                    cVar = (c) this.f35024f.f35069g.get(iKeyAt);
                }
                if (cVar != null) {
                    m(cVar, c0618a2, fVar.f35051f, gVar.f35059c + i12, gVar.f35060d + i13, cVar.f35037b ? null : this.f35019a, this.f35021c);
                }
                i14++;
                sparseArray = sparseArray;
            }
            SparseArray sparseArray3 = sparseArray;
            if (fVar.f35047b) {
                int i15 = fVar.f35051f;
                if (i15 == 3) {
                    i10 = c0618a2.f35029d[fVar.f35053h];
                } else {
                    i10 = i15 == 2 ? c0618a2.f35028c[fVar.f35054i] : c0618a2.f35027b[fVar.f35055j];
                }
                this.f35020b.setColor(i10);
                this.f35021c.drawRect(i12, i13, fVar.f35048c + i12, fVar.f35049d + i13, this.f35020b);
            }
            arrayList.add(new n0.a.b().f(Bitmap.createBitmap(this.f35025g, i12, i13, fVar.f35048c, fVar.f35049d)).k(i12 / bVar.f35030a).l(0).h(i13 / bVar.f35031b, 0).i(0).n(fVar.f35048c / bVar.f35030a).g(fVar.f35049d / bVar.f35031b).a());
            this.f35021c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f35021c.restore();
            i11++;
            sparseArray = sparseArray3;
        }
        return new p205p1.e(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    private static C0618a o(A a10, int i10) {
        int[] iArr;
        int iH;
        int i11;
        int iH2;
        int iH3;
        int iH4;
        int i12 = 8;
        int iH5 = a10.h(8);
        a10.r(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int[] iArrE = e();
        int[] iArrF = f();
        int[] iArrG = g();
        while (i14 > 0) {
            int iH6 = a10.h(i12);
            int iH7 = a10.h(i12);
            if ((iH7 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
                iArr = iArrE;
            } else {
                iArr = (iH7 & 64) != 0 ? iArrF : iArrG;
            }
            if ((iH7 & 1) != 0) {
                iH3 = a10.h(i12);
                iH4 = a10.h(i12);
                iH = a10.h(i12);
                iH2 = a10.h(i12);
                i11 = i14 - 6;
            } else {
                int iH8 = a10.h(6) << i13;
                int iH9 = a10.h(4) << 4;
                iH = a10.h(4) << 4;
                i11 = i14 - 4;
                iH2 = a10.h(i13) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH2 = 255;
                iH4 = 0;
                iH = 0;
            }
            double d10 = iH3;
            double d11 = iH4 - 128;
            double d12 = iH - 128;
            iArr[iH6] = h((byte) (255 - (iH2 & SetSpanOperation.SPAN_MAX_PRIORITY)), N.p((int) (d10 + (1.402d * d11)), 0, SetSpanOperation.SPAN_MAX_PRIORITY), N.p((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, SetSpanOperation.SPAN_MAX_PRIORITY), N.p((int) (d10 + (d12 * 1.772d)), 0, SetSpanOperation.SPAN_MAX_PRIORITY));
            i14 = i11;
            iH5 = iH5;
            i12 = 8;
            i13 = 2;
        }
        return new C0618a(iH5, iArrE, iArrF, iArrG);
    }

    private static b p(A a10) {
        int i10;
        int i11;
        int i12;
        int iH;
        a10.r(4);
        boolean zG = a10.g();
        a10.r(3);
        int iH2 = a10.h(16);
        int iH3 = a10.h(16);
        if (zG) {
            int iH4 = a10.h(16);
            int iH5 = a10.h(16);
            int iH6 = a10.h(16);
            iH = a10.h(16);
            i12 = iH5;
            i11 = iH6;
            i10 = iH4;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = iH2;
            iH = iH3;
        }
        return new b(iH2, iH3, i10, i12, i11, iH);
    }

    private static c q(A a10) {
        byte[] bArr;
        int iH = a10.h(16);
        a10.r(4);
        int iH2 = a10.h(2);
        boolean zG = a10.g();
        a10.r(1);
        byte[] bArr2 = N.f33114f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = a10.h(16);
                int iH4 = a10.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    a10.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    a10.k(bArr, 0, iH4);
                }
            }
            return new c(iH, zG, bArr2, bArr);
        }
        a10.r(a10.h(8) * 16);
        bArr = bArr2;
        return new c(iH, zG, bArr2, bArr);
    }

    private static d r(A a10, int i10) {
        int iH = a10.h(8);
        int iH2 = a10.h(4);
        int iH3 = a10.h(2);
        a10.r(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int iH4 = a10.h(8);
            a10.r(8);
            i11 -= 6;
            sparseArray.put(iH4, new e(a10.h(16), a10.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f s(A a10, int i10) {
        int i11;
        int iH;
        int iH2;
        char c10;
        int iH3 = a10.h(8);
        int i12 = 4;
        a10.r(4);
        boolean zG = a10.g();
        a10.r(3);
        int i13 = 16;
        int iH4 = a10.h(16);
        int iH5 = a10.h(16);
        int iH6 = a10.h(3);
        int iH7 = a10.h(3);
        int i14 = 2;
        a10.r(2);
        int iH8 = a10.h(8);
        int iH9 = a10.h(8);
        int iH10 = a10.h(4);
        int iH11 = a10.h(2);
        a10.r(2);
        int i15 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i15 > 0) {
            int iH12 = a10.h(i13);
            int iH13 = a10.h(i14);
            int iH14 = a10.h(i14);
            int iH15 = a10.h(12);
            a10.r(i12);
            int iH16 = a10.h(12);
            int i16 = i15 - 6;
            if (iH13 != 1) {
                i11 = 2;
                if (iH13 != 2) {
                    iH2 = 0;
                    iH = 0;
                    i15 = i16;
                    c10 = '\b';
                }
                sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
                i13 = 16;
                i14 = i11;
                i12 = 4;
            } else {
                i11 = 2;
            }
            c10 = '\b';
            i15 -= 8;
            iH2 = a10.h(8);
            iH = a10.h(8);
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
            i13 = 16;
            i14 = i11;
            i12 = 4;
        }
        return new f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    private static void t(A a10, h hVar) {
        f fVar;
        int iH = a10.h(8);
        int iH2 = a10.h(16);
        int iH3 = a10.h(16);
        int iD = a10.d() + iH3;
        if (iH3 * 8 > a10.b()) {
            q.h("DvbParser", "Data field length exceeds limit");
            a10.r(a10.b());
            return;
        }
        switch (iH) {
            case 16:
                if (iH2 == hVar.f35063a) {
                    d dVar = hVar.f35071i;
                    d dVarR = r(a10, iH3);
                    if (dVarR.f35042c != 0) {
                        hVar.f35071i = dVarR;
                        hVar.f35065c.clear();
                        hVar.f35066d.clear();
                        hVar.f35067e.clear();
                    } else if (dVar != null && dVar.f35041b != dVarR.f35041b) {
                        hVar.f35071i = dVarR;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f35071i;
                if (iH2 == hVar.f35063a && dVar2 != null) {
                    f fVarS = s(a10, iH3);
                    if (dVar2.f35042c == 0 && (fVar = (f) hVar.f35065c.get(fVarS.f35046a)) != null) {
                        fVarS.a(fVar);
                    }
                    hVar.f35065c.put(fVarS.f35046a, fVarS);
                }
                break;
            case 18:
                if (iH2 == hVar.f35063a) {
                    C0618a c0618aO = o(a10, iH3);
                    hVar.f35066d.put(c0618aO.f35026a, c0618aO);
                } else if (iH2 == hVar.f35064b) {
                    C0618a c0618aO2 = o(a10, iH3);
                    hVar.f35068f.put(c0618aO2.f35026a, c0618aO2);
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                if (iH2 == hVar.f35063a) {
                    c cVarQ = q(a10);
                    hVar.f35067e.put(cVarQ.f35036a, cVarQ);
                } else if (iH2 == hVar.f35064b) {
                    c cVarQ2 = q(a10);
                    hVar.f35069g.put(cVarQ2.f35036a, cVarQ2);
                }
                break;
            case 20:
                if (iH2 == hVar.f35063a) {
                    hVar.f35070h = p(a10);
                }
                break;
        }
        a10.s(iD - a10.d());
    }

    @Override // p205p1.s
    public void a(byte[] bArr, int i10, int i11, s.b bVar, InterfaceC2247h interfaceC2247h) {
        A a10 = new A(bArr, i11 + i10);
        a10.p(i10);
        interfaceC2247h.accept(n(a10));
    }

    @Override // p205p1.s
    public int c() {
        return 2;
    }

    @Override // p205p1.s
    public void reset() {
        this.f35024f.a();
    }
}
