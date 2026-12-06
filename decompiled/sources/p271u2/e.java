package p271u2;

import android.graphics.Bitmap;
import android.util.Log;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f36148u = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f36149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f36150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0633a f36151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f36152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f36153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[] f36154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f36155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f36156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f36157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f36158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f36159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f36160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f36161m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f36162n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f36163o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f36164p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f36165q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f36166r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Boolean f36167s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Bitmap.Config f36168t;

    public e(a.InterfaceC0633a interfaceC0633a, c cVar, ByteBuffer byteBuffer, int i10) {
        this(interfaceC0633a);
        q(cVar, byteBuffer, i10);
    }

    private int i(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f36164p + i10; i18++) {
            byte[] bArr = this.f36157i;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f36149a[bArr[i18] & 255];
            if (i19 != 0) {
                i13 += (i19 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY;
                i14 += (i19 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY;
                i15 += (i19 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY;
                i16 += i19 & SetSpanOperation.SPAN_MAX_PRIORITY;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f36164p + i20; i21++) {
            byte[] bArr2 = this.f36157i;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f36149a[bArr2[i21] & 255];
            if (i22 != 0) {
                i13 += (i22 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY;
                i14 += (i22 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY;
                i15 += (i22 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY;
                i16 += i22 & SetSpanOperation.SPAN_MAX_PRIORITY;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    private void j(b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr = this.f36158j;
        int i14 = bVar.f36123d;
        int i15 = this.f36164p;
        int i16 = i14 / i15;
        int i17 = bVar.f36121b / i15;
        int i18 = bVar.f36122c / i15;
        int i19 = bVar.f36120a / i15;
        boolean z10 = this.f36159k == 0;
        int i20 = this.f36166r;
        int i21 = this.f36165q;
        byte[] bArr = this.f36157i;
        int[] iArr2 = this.f36149a;
        Boolean bool = this.f36167s;
        int i22 = 8;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1;
        while (i24 < i16) {
            int[] iArr3 = iArr;
            if (bVar.f36124e) {
                if (i23 >= i16) {
                    int i26 = i25 + 1;
                    i10 = i16;
                    if (i26 == 2) {
                        i25 = i26;
                        i23 = 4;
                    } else if (i26 == 3) {
                        i25 = i26;
                        i22 = 4;
                        i23 = 2;
                    } else if (i26 != 4) {
                        i25 = i26;
                    } else {
                        i25 = i26;
                        i23 = 1;
                        i22 = 2;
                    }
                } else {
                    i10 = i16;
                }
                i11 = i23 + i22;
            } else {
                i10 = i16;
                i11 = i23;
                i23 = i24;
            }
            int i27 = i23 + i17;
            boolean z11 = i15 == 1;
            if (i27 < i21) {
                int i28 = i27 * i20;
                int i29 = i28 + i19;
                int i30 = i29 + i18;
                int i31 = i28 + i20;
                if (i31 < i30) {
                    i30 = i31;
                }
                i12 = i11;
                int i32 = i24 * i15 * bVar.f36122c;
                if (z11) {
                    int i33 = i29;
                    while (i33 < i30) {
                        int i34 = i33;
                        int i35 = iArr2[bArr[i32] & 255];
                        if (i35 != 0) {
                            iArr3[i34] = i35;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i15;
                        i33 = i34 + 1;
                    }
                } else {
                    int i36 = ((i30 - i29) * i15) + i32;
                    i13 = i15;
                    int i37 = i29;
                    while (i37 < i30) {
                        int i38 = i30;
                        int i39 = i(i32, i36, bVar.f36122c);
                        if (i39 != 0) {
                            iArr3[i37] = i39;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i13;
                        i37++;
                        i30 = i38;
                    }
                }
                i24++;
                i15 = i13;
                iArr = iArr3;
                i16 = i10;
                i23 = i12;
            } else {
                i12 = i11;
            }
            i13 = i15;
            i24++;
            i15 = i13;
            iArr = iArr3;
            i16 = i10;
            i23 = i12;
        }
        if (this.f36167s == null) {
            this.f36167s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    private void k(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f36158j;
        int i10 = bVar2.f36123d;
        int i11 = bVar2.f36121b;
        int i12 = bVar2.f36122c;
        int i13 = bVar2.f36120a;
        boolean z10 = this.f36159k == 0;
        int i14 = this.f36166r;
        byte[] bArr = this.f36157i;
        int[] iArr2 = this.f36149a;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = bVar2.f36122c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int[] iArr3 = iArr;
                int i22 = b11 & 255;
                if (i22 != b10) {
                    int i23 = iArr2[i22];
                    if (i23 != 0) {
                        iArr3[i21] = i23;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                iArr = iArr3;
            }
            i15++;
            bVar2 = bVar;
        }
        Boolean bool = this.f36167s;
        this.f36167s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f36167s == null && z10 && b10 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private void l(b bVar) {
        int i10;
        int i11;
        short s10;
        e eVar = this;
        if (bVar != null) {
            eVar.f36152d.position(bVar.f36129j);
        }
        if (bVar == null) {
            c cVar = eVar.f36160l;
            i10 = cVar.f36136f;
            i11 = cVar.f36137g;
        } else {
            i10 = bVar.f36122c;
            i11 = bVar.f36123d;
        }
        int i12 = i10 * i11;
        byte[] bArr = eVar.f36157i;
        if (bArr == null || bArr.length < i12) {
            eVar.f36157i = eVar.f36151c.b(i12);
        }
        byte[] bArr2 = eVar.f36157i;
        if (eVar.f36154f == null) {
            eVar.f36154f = new short[4096];
        }
        short[] sArr = eVar.f36154f;
        if (eVar.f36155g == null) {
            eVar.f36155g = new byte[4096];
        }
        byte[] bArr3 = eVar.f36155g;
        if (eVar.f36156h == null) {
            eVar.f36156h = new byte[4097];
        }
        byte[] bArr4 = eVar.f36156h;
        int iP = eVar.p();
        int i13 = 1 << iP;
        int i14 = i13 + 1;
        int i15 = i13 + 2;
        int i16 = iP + 1;
        int i17 = (1 << i16) - 1;
        byte b10 = 0;
        for (int i18 = 0; i18 < i13; i18++) {
            sArr[i18] = 0;
            bArr3[i18] = (byte) i18;
        }
        byte[] bArr5 = eVar.f36153e;
        int i19 = i16;
        int i20 = i15;
        int i21 = i17;
        int i22 = 0;
        int iO = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        while (i22 < i12) {
            if (iO == 0) {
                iO = eVar.o();
                if (iO <= 0) {
                    eVar.f36163o = 3;
                    break;
                }
                i23 = b10;
            }
            i25 += (bArr5[i23] & 255) << i24;
            i23++;
            iO--;
            int i30 = i24 + 8;
            i20 = i20;
            int i31 = i19;
            int i32 = i29;
            short[] sArr2 = sArr;
            int i33 = i27;
            while (true) {
                bArr3 = bArr3;
                if (i30 < i31) {
                    i27 = i33;
                    break;
                }
                int i34 = i25 & i21;
                i25 >>= i31;
                i30 -= i31;
                if (i34 == i13) {
                    i31 = i16;
                    i20 = i15;
                    i21 = i17;
                    i32 = -1;
                } else {
                    if (i34 == i14) {
                        i27 = i33;
                        break;
                    }
                    byte[] bArr6 = bArr4;
                    if (i32 == -1) {
                        bArr2[i26] = bArr3[i34];
                        i26++;
                        i22++;
                        i32 = i34;
                        i33 = i32;
                        bArr4 = bArr6;
                    } else {
                        if (i34 >= i20) {
                            bArr6[i28] = (byte) i33;
                            i28++;
                            s10 = i32;
                        } else {
                            s10 = i34;
                        }
                        while (s10 >= i13) {
                            bArr6[i28] = bArr3[s10];
                            i28++;
                            s10 = sArr2[s10];
                        }
                        int i35 = bArr3[s10] & 255;
                        byte b11 = (byte) i35;
                        bArr2[i26] = b11;
                        while (true) {
                            i26++;
                            i22++;
                            if (i28 <= 0) {
                                break;
                            }
                            i28--;
                            bArr2[i26] = bArr6[i28];
                        }
                        if (i20 < 4096) {
                            sArr2[i20] = (short) i32;
                            bArr3[i20] = b11;
                            i20++;
                            if ((i20 & i21) == 0 && i20 < 4096) {
                                i31++;
                                i21 += i20;
                            }
                        }
                        i32 = i34;
                        bArr4 = bArr6;
                        i33 = i35;
                    }
                }
            }
            i24 = i30;
            sArr = sArr2;
            bArr3 = bArr3;
            b10 = 0;
            i29 = i32;
            i19 = i31;
            eVar = this;
        }
        Arrays.fill(bArr2, i26, i12, b10);
    }

    private Bitmap n() {
        Boolean bool = this.f36167s;
        Bitmap bitmapC = this.f36151c.c(this.f36166r, this.f36165q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f36168t);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    private int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.f36152d;
        byteBuffer.get(this.f36153e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    private int p() {
        return this.f36152d.get() & 255;
    }

    private Bitmap r(b bVar, b bVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f36158j;
        int i12 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f36161m;
            if (bitmap2 != null) {
                this.f36151c.a(bitmap2);
            }
            this.f36161m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f36126g == 3 && this.f36161m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i11 = bVar2.f36126g) > 0) {
            if (i11 == 2) {
                if (!bVar.f36125f) {
                    c cVar = this.f36160l;
                    int i13 = cVar.f36142l;
                    if (bVar.f36130k == null || cVar.f36140j != bVar.f36127h) {
                        i12 = i13;
                    }
                }
                int i14 = bVar2.f36123d;
                int i15 = this.f36164p;
                int i16 = i14 / i15;
                int i17 = bVar2.f36121b / i15;
                int i18 = bVar2.f36122c / i15;
                int i19 = bVar2.f36120a / i15;
                int i20 = this.f36166r;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f36166r;
                }
            } else if (i11 == 3 && (bitmap = this.f36161m) != null) {
                int i25 = this.f36166r;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f36165q);
            }
        }
        l(bVar);
        if (bVar.f36124e || this.f36164p != 1) {
            j(bVar);
        } else {
            k(bVar);
        }
        if (this.f36162n && ((i10 = bVar.f36126g) == 0 || i10 == 1)) {
            if (this.f36161m == null) {
                this.f36161m = n();
            }
            Bitmap bitmap3 = this.f36161m;
            int i26 = this.f36166r;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f36165q);
        }
        Bitmap bitmapN = n();
        int i27 = this.f36166r;
        bitmapN.setPixels(iArr, 0, i27, 0, 0, i27, this.f36165q);
        return bitmapN;
    }

    @Override // p271u2.a
    public synchronized Bitmap a() {
        try {
            if (this.f36160l.f36133c <= 0 || this.f36159k < 0) {
                String str = f36148u;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f36160l.f36133c + ", framePointer=" + this.f36159k);
                }
                this.f36163o = 1;
            }
            int i10 = this.f36163o;
            if (i10 != 1 && i10 != 2) {
                this.f36163o = 0;
                if (this.f36153e == null) {
                    this.f36153e = this.f36151c.b(SetSpanOperation.SPAN_MAX_PRIORITY);
                }
                b bVar = (b) this.f36160l.f36135e.get(this.f36159k);
                int i11 = this.f36159k - 1;
                b bVar2 = i11 >= 0 ? (b) this.f36160l.f36135e.get(i11) : null;
                int[] iArr = bVar.f36130k;
                if (iArr == null) {
                    iArr = this.f36160l.f36131a;
                }
                this.f36149a = iArr;
                if (iArr == null) {
                    String str2 = f36148u;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f36159k);
                    }
                    this.f36163o = 1;
                    return null;
                }
                if (bVar.f36125f) {
                    System.arraycopy(iArr, 0, this.f36150b, 0, iArr.length);
                    int[] iArr2 = this.f36150b;
                    this.f36149a = iArr2;
                    iArr2[bVar.f36127h] = 0;
                    if (bVar.f36126g == 2 && this.f36159k == 0) {
                        this.f36167s = Boolean.TRUE;
                    }
                }
                return r(bVar, bVar2);
            }
            String str3 = f36148u;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f36163o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p271u2.a
    public void b() {
        this.f36159k = (this.f36159k + 1) % this.f36160l.f36133c;
    }

    @Override // p271u2.a
    public int c() {
        return this.f36160l.f36133c;
    }

    @Override // p271u2.a
    public void clear() {
        this.f36160l = null;
        byte[] bArr = this.f36157i;
        if (bArr != null) {
            this.f36151c.e(bArr);
        }
        int[] iArr = this.f36158j;
        if (iArr != null) {
            this.f36151c.f(iArr);
        }
        Bitmap bitmap = this.f36161m;
        if (bitmap != null) {
            this.f36151c.a(bitmap);
        }
        this.f36161m = null;
        this.f36152d = null;
        this.f36167s = null;
        byte[] bArr2 = this.f36153e;
        if (bArr2 != null) {
            this.f36151c.e(bArr2);
        }
    }

    @Override // p271u2.a
    public void d(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f36168t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // p271u2.a
    public int e() {
        int i10;
        if (this.f36160l.f36133c <= 0 || (i10 = this.f36159k) < 0) {
            return 0;
        }
        return m(i10);
    }

    @Override // p271u2.a
    public void f() {
        this.f36159k = -1;
    }

    @Override // p271u2.a
    public int g() {
        return this.f36159k;
    }

    @Override // p271u2.a
    public ByteBuffer getData() {
        return this.f36152d;
    }

    @Override // p271u2.a
    public int h() {
        return this.f36152d.limit() + this.f36157i.length + (this.f36158j.length * 4);
    }

    public int m(int i10) {
        if (i10 < 0) {
            return -1;
        }
        c cVar = this.f36160l;
        if (i10 < cVar.f36133c) {
            return ((b) cVar.f36135e.get(i10)).f36128i;
        }
        return -1;
    }

    public synchronized void q(c cVar, ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
            int iHighestOneBit = Integer.highestOneBit(i10);
            this.f36163o = 0;
            this.f36160l = cVar;
            this.f36159k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f36152d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f36152d.order(ByteOrder.LITTLE_ENDIAN);
            this.f36162n = false;
            Iterator it = cVar.f36135e.iterator();
            while (it.hasNext()) {
                if (((b) it.next()).f36126g == 3) {
                    this.f36162n = true;
                    break;
                }
            }
            this.f36164p = iHighestOneBit;
            int i11 = cVar.f36136f;
            this.f36166r = i11 / iHighestOneBit;
            int i12 = cVar.f36137g;
            this.f36165q = i12 / iHighestOneBit;
            this.f36157i = this.f36151c.b(i11 * i12);
            this.f36158j = this.f36151c.d(this.f36166r * this.f36165q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e(a.InterfaceC0633a interfaceC0633a) {
        this.f36150b = new int[256];
        this.f36168t = Bitmap.Config.ARGB_8888;
        this.f36151c = interfaceC0633a;
        this.f36160l = new c();
    }
}
