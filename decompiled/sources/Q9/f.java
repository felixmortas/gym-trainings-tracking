package Q9;

import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f6200b = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f6201c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f6202a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f6203a;

        public a(byte[] bArr, int i10) {
            this.f6203a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
        }

        public short a(int i10) {
            return this.f6203a.getShort(i10);
        }

        public int b(int i10) {
            return this.f6203a.getInt(i10);
        }

        public int c() {
            return this.f6203a.remaining();
        }

        public void d(ByteOrder byteOrder) {
            this.f6203a.order(byteOrder);
        }
    }

    private interface b {
        int a();

        int b(byte[] bArr, int i10);

        short c();

        long skip(long j10);
    }

    private static class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f6204a;

        public c(InputStream inputStream) {
            this.f6204a = inputStream;
        }

        @Override // Q9.f.b
        public int a() {
            return ((this.f6204a.read() << 8) & 65280) | (this.f6204a.read() & SetSpanOperation.SPAN_MAX_PRIORITY);
        }

        @Override // Q9.f.b
        public int b(byte[] bArr, int i10) throws IOException {
            int i11 = i10;
            while (i11 > 0) {
                int i12 = this.f6204a.read(bArr, i10 - i11, i11);
                if (i12 == -1) {
                    break;
                }
                i11 -= i12;
            }
            return i10 - i11;
        }

        @Override // Q9.f.b
        public short c() {
            return (short) (this.f6204a.read() & SetSpanOperation.SPAN_MAX_PRIORITY);
        }

        @Override // Q9.f.b
        public long skip(long j10) throws IOException {
            if (j10 < 0) {
                return 0L;
            }
            long j11 = j10;
            while (j11 > 0) {
                long jSkip = this.f6204a.skip(j11);
                if (jSkip <= 0) {
                    if (this.f6204a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j11 -= jSkip;
            }
            return j10 - j11;
        }
    }

    public f(InputStream inputStream) {
        this.f6202a = new c(inputStream);
    }

    private static int a(int i10, int i11) {
        return i10 + 2 + (i11 * 12);
    }

    public static void b(p043d0.a aVar, int i10, int i11, String str) throws Throwable {
        String[] strArr = {"FNumber", "DateTime", "DateTimeDigitized", "ExposureTime", "Flash", "FocalLength", "GPSAltitude", "GPSAltitudeRef", "GPSDateStamp", "GPSLatitude", "GPSLatitudeRef", "GPSLongitude", "GPSLongitudeRef", "GPSProcessingMethod", "GPSTimeStamp", "PhotographicSensitivity", "Make", "Model", "SubSecTime", "SubSecTimeDigitized", "SubSecTimeOriginal", "WhiteBalance"};
        try {
            p043d0.a aVar2 = new p043d0.a(str);
            for (int i12 = 0; i12 < 22; i12++) {
                String str2 = strArr[i12];
                String strH = aVar.h(str2);
                if (!TextUtils.isEmpty(strH)) {
                    aVar2.a0(str2, strH);
                }
            }
            aVar2.a0("ImageWidth", String.valueOf(i10));
            aVar2.a0("ImageLength", String.valueOf(i11));
            aVar2.a0("Orientation", "0");
            aVar2.W();
        } catch (IOException e10) {
            Log.d("ImageHeaderParser", e10.getMessage());
        }
    }

    private static boolean d(int i10) {
        return (i10 & 65496) == 65496 || i10 == 19789 || i10 == 18761;
    }

    private boolean e(byte[] bArr, int i10) {
        boolean z10 = bArr != null && i10 > f6200b.length;
        if (z10) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = f6200b;
                if (i11 >= bArr2.length) {
                    break;
                }
                if (bArr[i11] != bArr2[i11]) {
                    return false;
                }
                i11++;
            }
        }
        return z10;
    }

    private int f() {
        short sC;
        int iA;
        long j10;
        long jSkip;
        do {
            short sC2 = this.f6202a.c();
            if (sC2 != 255) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Unknown segmentId=" + ((int) sC2));
                }
                return -1;
            }
            sC = this.f6202a.c();
            if (sC == 218) {
                return -1;
            }
            if (sC == 217) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iA = this.f6202a.a() - 2;
            if (sC == 225) {
                return iA;
            }
            j10 = iA;
            jSkip = this.f6202a.skip(j10);
        } while (jSkip == j10);
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to skip enough data, type: " + ((int) sC) + ", wanted to skip: " + iA + ", but actually skipped: " + jSkip);
        }
        return -1;
    }

    private static int g(a aVar) {
        ByteOrder byteOrder;
        short sA = aVar.a(6);
        if (sA == 19789) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else if (sA == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Unknown endianness = " + ((int) sA));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        aVar.d(byteOrder);
        int iB = aVar.b(10) + 6;
        short sA2 = aVar.a(iB);
        for (int i10 = 0; i10 < sA2; i10++) {
            int iA = a(iB, i10);
            short sA3 = aVar.a(iA);
            if (sA3 == 274) {
                short sA4 = aVar.a(iA + 2);
                if (sA4 >= 1 && sA4 <= 12) {
                    int iB2 = aVar.b(iA + 4);
                    if (iB2 >= 0) {
                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                            Log.d("ImageHeaderParser", "Got tagIndex=" + i10 + " tagType=" + ((int) sA3) + " formatCode=" + ((int) sA4) + " componentCount=" + iB2);
                        }
                        int i11 = iB2 + f6201c[sA4];
                        if (i11 <= 4) {
                            int i12 = iA + 8;
                            if (i12 >= 0 && i12 <= aVar.c()) {
                                if (i11 >= 0 && i11 + i12 <= aVar.c()) {
                                    return aVar.a(i12);
                                }
                                if (Log.isLoggable("ImageHeaderParser", 3)) {
                                    Log.d("ImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sA3));
                                }
                            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                                Log.d("ImageHeaderParser", "Illegal tagValueOffset=" + i12 + " tagType=" + ((int) sA3));
                            }
                        } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                            Log.d("ImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sA4));
                        }
                    } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                        Log.d("ImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Got invalid format code = " + ((int) sA4));
                }
            }
        }
        return -1;
    }

    private int h(byte[] bArr, int i10) {
        int iB = this.f6202a.b(bArr, i10);
        if (iB == i10) {
            if (e(bArr, i10)) {
                return g(new a(bArr, i10));
            }
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to read exif segment data, length: " + i10 + ", actually read: " + iB);
        }
        return -1;
    }

    public int c() {
        int iA = this.f6202a.a();
        if (d(iA)) {
            int iF = f();
            if (iF != -1) {
                return h(new byte[iF], iF);
            }
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
            }
            return -1;
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Parser doesn't handle magic number: " + iA);
        }
        return -1;
    }
}
