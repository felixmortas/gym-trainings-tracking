package p043d0;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.facebook.react.common.assets.ReactFontManager;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.revenuecat.purchases.common.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final SimpleDateFormat f27346V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final SimpleDateFormat f27347W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final e[] f27351a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final e[] f27352b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final e[] f27353c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final e[] f27354d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final e[] f27355e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final e f27356f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final e[] f27357g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final e[] f27358h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final e[] f27359i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final e[] f27360j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    static final e[][] f27361k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final e[] f27362l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final HashMap[] f27363m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final HashMap[] f27364n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Set f27365o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final HashMap f27366p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final Charset f27367q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    static final byte[] f27368r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final byte[] f27369s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final Pattern f27370t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Pattern f27371u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final Pattern f27372v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final Pattern f27374w0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f27378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDescriptor f27379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f27380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f27382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap[] f27383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set f27384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteOrder f27385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f27386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f27387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f27388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f27389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f27390m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f27391n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f27392o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f27393p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f27394q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f27395r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f27396s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f27397t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f27398u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f27399v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final boolean f27373w = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List f27375x = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List f27376y = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f27377z = {8, 8, 8};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[] f27325A = {4};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f27326B = {8};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static final byte[] f27327C = {-1, -40, -1};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final byte[] f27328D = {102, 116, 121, 112};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final byte[] f27329E = {109, 105, 102, 49};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final byte[] f27330F = {104, 101, 105, 99};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final byte[] f27331G = {97, 118, 105, 102};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final byte[] f27332H = {97, 118, 105, 115};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final byte[] f27333I = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final byte[] f27334J = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final byte[] f27335K = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    static final byte[] f27336L = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final byte[] f27337M = {82, 73, 70, 70};

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final byte[] f27338N = {87, 69, 66, 80};

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final byte[] f27339O = {69, 88, 73, 70};

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final byte[] f27340P = {-99, 1, 42};

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final byte[] f27341Q = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final byte[] f27342R = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final byte[] f27343S = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final byte[] f27344T = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final byte[] f27345U = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final String[] f27348X = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final int[] f27349Y = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final byte[] f27350Z = {65, 83, 67, 73, 73, 0, 0, 0};

    private static class c extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DataOutputStream f27408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteOrder f27409b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f27408a = new DataOutputStream(outputStream);
            this.f27409b = byteOrder;
        }

        public void a(ByteOrder byteOrder) {
            this.f27409b = byteOrder;
        }

        public void b(int i10) throws IOException {
            this.f27408a.write(i10);
        }

        public void d(int i10) throws IOException {
            ByteOrder byteOrder = this.f27409b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f27408a.write(i10 & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f27408a.write((i10 >>> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f27408a.write((i10 >>> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f27408a.write((i10 >>> 24) & SetSpanOperation.SPAN_MAX_PRIORITY);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f27408a.write((i10 >>> 24) & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f27408a.write((i10 >>> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f27408a.write((i10 >>> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f27408a.write(i10 & SetSpanOperation.SPAN_MAX_PRIORITY);
            }
        }

        public void i(short s10) throws IOException {
            ByteOrder byteOrder = this.f27409b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f27408a.write(s10 & 255);
                this.f27408a.write((s10 >>> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f27408a.write((s10 >>> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f27408a.write(s10 & 255);
            }
        }

        public void j(long j10) throws IOException {
            if (j10 > 4294967295L) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
            }
            d((int) j10);
        }

        public void k(int i10) throws IOException {
            if (i10 > 65535) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
            }
            i((short) i10);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f27408a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f27408a.write(bArr, i10, i11);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f27411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f27412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f27413d;

        d(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }

        public static d a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f27367q0);
            return new d(1, bytes.length, bytes);
        }

        public static d b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f27349Y[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d10 : dArr) {
                byteBufferWrap.putDouble(d10);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        public static d c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f27349Y[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putInt(i10);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        public static d d(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f27349Y[10] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f27418a);
                byteBufferWrap.putInt((int) fVar.f27419b);
            }
            return new d(10, fVarArr.length, byteBufferWrap.array());
        }

        public static d e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f27367q0);
            return new d(2, bytes.length, bytes);
        }

        public static d f(long j10, ByteOrder byteOrder) {
            return g(new long[]{j10}, byteOrder);
        }

        public static d g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f27349Y[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        public static d h(f fVar, ByteOrder byteOrder) {
            return i(new f[]{fVar}, byteOrder);
        }

        public static d i(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f27349Y[5] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f27418a);
                byteBufferWrap.putInt((int) fVar.f27419b);
            }
            return new d(5, fVarArr.length, byteBufferWrap.array());
        }

        public static d j(int i10, ByteOrder byteOrder) {
            return k(new int[]{i10}, byteOrder);
        }

        public static d k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f27349Y[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        public double l(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objO instanceof String) {
                return Double.parseDouble((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof f[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            f[] fVarArr = (f[]) objO;
            if (fVarArr.length == 1) {
                return fVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int m(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objO instanceof String) {
                return Integer.parseInt((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objO;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String n(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                return null;
            }
            if (objO instanceof String) {
                return (String) objO;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(com.amazon.a.a.o.b.f.f17904a);
                    }
                }
                return sb2.toString();
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(com.amazon.a.a.o.b.f.f17904a);
                    }
                }
                return sb2.toString();
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(com.amazon.a.a.o.b.f.f17904a);
                    }
                }
                return sb2.toString();
            }
            if (!(objO instanceof f[])) {
                return null;
            }
            f[] fVarArr = (f[]) objO;
            while (i10 < fVarArr.length) {
                sb2.append(fVarArr[i10].f27418a);
                sb2.append('/');
                sb2.append(fVarArr[i10].f27419b);
                i10++;
                if (i10 != fVarArr.length) {
                    sb2.append(com.amazon.a.a.o.b.f.f17904a);
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Code duplicated, block: B:172:0x01a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:193:? A[SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0032: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:51), block:B:17:0x0031 */
        Object o(ByteOrder byteOrder) throws Throwable {
            Throwable th;
            IOException iOException;
            b bVar;
            InputStream inputStream;
            byte b10;
            byte b11;
            int length = 0;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(this.f27413d);
                    try {
                        bVar.j(byteOrder);
                        switch (this.f27410a) {
                            case 1:
                            case 6:
                                byte[] bArr = this.f27413d;
                                if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                    String str = new String(bArr, a.f27367q0);
                                    try {
                                        bVar.close();
                                        return str;
                                    } catch (IOException e10) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                        return str;
                                    }
                                }
                                String str2 = new String(new char[]{(char) (b10 + 48)});
                                try {
                                    bVar.close();
                                    return str2;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                    return str2;
                                }
                            case 2:
                            case 7:
                                if (this.f27411b >= a.f27350Z.length) {
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= a.f27350Z.length) {
                                            length = a.f27350Z.length;
                                        } else if (this.f27413d[i10] == a.f27350Z[i10]) {
                                            i10++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                while (length < this.f27411b && (b11 = this.f27413d[length]) != 0) {
                                    if (b11 >= 32) {
                                        sb2.append((char) b11);
                                    } else {
                                        sb2.append('?');
                                    }
                                    length++;
                                }
                                String string = sb2.toString();
                                try {
                                    bVar.close();
                                    return string;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                    return string;
                                }
                            case 3:
                                int[] iArr = new int[this.f27411b];
                                while (length < this.f27411b) {
                                    iArr[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return iArr;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                    return iArr;
                                }
                            case 4:
                                long[] jArr = new long[this.f27411b];
                                while (length < this.f27411b) {
                                    jArr[length] = bVar.i();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return jArr;
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                    return jArr;
                                }
                            case 5:
                                f[] fVarArr = new f[this.f27411b];
                                while (length < this.f27411b) {
                                    fVarArr[length] = new f(bVar.i(), bVar.i(), null);
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return fVarArr;
                                } catch (IOException e15) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                                    return fVarArr;
                                }
                            case 8:
                                int[] iArr2 = new int[this.f27411b];
                                while (length < this.f27411b) {
                                    iArr2[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return iArr2;
                                } catch (IOException e16) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                                    return iArr2;
                                }
                            case Spacing.BLOCK /* 9 */:
                                int[] iArr3 = new int[this.f27411b];
                                while (length < this.f27411b) {
                                    iArr3[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return iArr3;
                                } catch (IOException e17) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                                    return iArr3;
                                }
                            case Spacing.BLOCK_END /* 10 */:
                                f[] fVarArr2 = new f[this.f27411b];
                                while (length < this.f27411b) {
                                    fVarArr2[length] = new f(bVar.readInt(), bVar.readInt(), null);
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return fVarArr2;
                                } catch (IOException e18) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e18);
                                    return fVarArr2;
                                }
                            case Spacing.BLOCK_START /* 11 */:
                                double[] dArr = new double[this.f27411b];
                                while (length < this.f27411b) {
                                    dArr[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return dArr;
                                } catch (IOException e19) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                                    return dArr;
                                }
                            case 12:
                                double[] dArr2 = new double[this.f27411b];
                                while (length < this.f27411b) {
                                    dArr2[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return dArr2;
                                } catch (IOException e20) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e20);
                                    return dArr2;
                                }
                            default:
                                try {
                                    bVar.close();
                                    return null;
                                } catch (IOException e21) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e21);
                                    return null;
                                }
                        }
                    } catch (IOException e22) {
                        iOException = e22;
                        Log.w("ExifInterface", "IOException occurred during reading a value", iOException);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e23) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e23);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        throw th;
                    }
                    try {
                        inputStream2.close();
                        throw th;
                    } catch (IOException e24) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e24);
                        throw th;
                    }
                }
            } catch (IOException e25) {
                iOException = e25;
                bVar = null;
            } catch (Throwable th3) {
                th = th3;
                if (inputStream2 != null) {
                    throw th;
                }
                inputStream2.close();
                throw th;
            }
        }

        public int p() {
            return a.f27349Y[this.f27410a] * this.f27411b;
        }

        public String toString() {
            return "(" + a.f27348X[this.f27410a] + ", data length:" + this.f27413d.length + ")";
        }

        d(int i10, int i11, long j10, byte[] bArr) {
            this.f27410a = i10;
            this.f27411b = i11;
            this.f27412c = j10;
            this.f27413d = bArr;
        }
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f27418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f27419b;

        /* synthetic */ f(long j10, long j11, C0520a c0520a) {
            this(j10, j11);
        }

        public static f b(double d10) {
            long j10;
            long j11;
            long j12 = 1;
            if (d10 >= 9.223372036854776E18d || d10 <= -9.223372036854776E18d) {
                return new f(d10 > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
            }
            double dAbs = Math.abs(d10);
            long j13 = 0;
            long j14 = 1;
            double d11 = dAbs;
            long j15 = 0;
            while (true) {
                double d12 = d11 % 1.0d;
                long j16 = (long) (d11 - d12);
                j10 = j15 + (j16 * j12);
                j11 = (j16 * j13) + j14;
                d11 = 1.0d / d12;
                long j17 = j12;
                if (Math.abs(dAbs - (j10 / j11)) <= 1.0E-8d * dAbs) {
                    break;
                }
                j14 = j13;
                j12 = j10;
                j15 = j17;
                j13 = j11;
            }
            if (d10 < 0.0d) {
                j10 = -j10;
            }
            return new f(j10, j11);
        }

        public double a() {
            return this.f27418a / this.f27419b;
        }

        public String toString() {
            return this.f27418a + "/" + this.f27419b;
        }

        private f(long j10, long j11) {
            if (j11 == 0) {
                this.f27418a = 0L;
                this.f27419b = 1L;
            } else {
                this.f27418a = j10;
                this.f27419b = j11;
            }
        }
    }

    static {
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", SetSpanOperation.SPAN_MAX_PRIORITY, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", ReactFontManager.TypefaceStyle.BOLD, 1)};
        f27351a0 = eVarArr;
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f27352b0 = eVarArr2;
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        f27353c0 = eVarArr3;
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        f27354d0 = eVarArr4;
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", SetSpanOperation.SPAN_MAX_PRIORITY, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f27355e0 = eVarArr5;
        f27356f0 = new e("StripOffsets", 273, 3);
        e[] eVarArr6 = {new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)};
        f27357g0 = eVarArr6;
        e[] eVarArr7 = {new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)};
        f27358h0 = eVarArr7;
        e[] eVarArr8 = {new e("AspectFrame", 4371, 3)};
        f27359i0 = eVarArr8;
        e[] eVarArr9 = {new e("ColorSpace", 55, 3)};
        f27360j0 = eVarArr9;
        e[][] eVarArr10 = {eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, eVarArr6, eVarArr7, eVarArr8, eVarArr9};
        f27361k0 = eVarArr10;
        f27362l0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f27363m0 = new HashMap[eVarArr10.length];
        f27364n0 = new HashMap[eVarArr10.length];
        f27365o0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f27366p0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f27367q0 = charsetForName;
        f27368r0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f27369s0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f27346V = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f27347W = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            e[][] eVarArr11 = f27361k0;
            if (i10 >= eVarArr11.length) {
                HashMap map = f27366p0;
                e[] eVarArr12 = f27362l0;
                map.put(Integer.valueOf(eVarArr12[0].f27414a), 5);
                map.put(Integer.valueOf(eVarArr12[1].f27414a), 1);
                map.put(Integer.valueOf(eVarArr12[2].f27414a), 2);
                map.put(Integer.valueOf(eVarArr12[3].f27414a), 3);
                map.put(Integer.valueOf(eVarArr12[4].f27414a), 7);
                map.put(Integer.valueOf(eVarArr12[5].f27414a), 8);
                f27370t0 = Pattern.compile(".*[1-9].*");
                f27371u0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f27372v0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f27374w0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f27363m0[i10] = new HashMap();
            f27364n0[i10] = new HashMap();
            for (e eVar : eVarArr11[i10]) {
                f27363m0[i10].put(Integer.valueOf(eVar.f27414a), eVar);
                f27364n0[i10].put(eVar.f27415b, eVar);
            }
            i10++;
        }
    }

    public a(String str) throws Throwable {
        e[][] eVarArr = f27361k0;
        this.f27383f = new HashMap[eVarArr.length];
        this.f27384g = new HashSet(eVarArr.length);
        this.f27385h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        B(str);
    }

    private void A(b bVar, HashMap map) throws IOException {
        int i10;
        d dVar = (d) map.get("StripOffsets");
        d dVar2 = (d) map.get("StripByteCounts");
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrC = p043d0.b.c(dVar.o(this.f27385h));
        long[] jArrC2 = p043d0.b.c(dVar2.o(this.f27385h));
        if (jArrC == null || jArrC.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrC2 == null || jArrC2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrC.length != jArrC2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j10 = 0;
        for (long j11 : jArrC2) {
            j10 += j11;
        }
        int i11 = (int) j10;
        byte[] bArr = new byte[i11];
        int i12 = 1;
        this.f27388k = true;
        this.f27387j = true;
        this.f27386i = true;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < jArrC.length) {
            int i16 = (int) jArrC[i13];
            int i17 = (int) jArrC2[i13];
            if (i13 < jArrC.length - i12) {
                i10 = i13;
                if (i16 + i17 != jArrC[i10 + 1]) {
                    this.f27388k = false;
                }
            } else {
                i10 = i13;
            }
            int i18 = i16 - i14;
            if (i18 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                bVar.k(i18);
                int i19 = i14 + i18;
                byte[] bArr2 = new byte[i17];
                try {
                    bVar.readFully(bArr2);
                    i14 = i19 + i17;
                    System.arraycopy(bArr2, 0, bArr, i15, i17);
                    i15 += i17;
                    i13 = i10 + 1;
                    i12 = 1;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", "Failed to read " + i17 + " bytes.");
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", "Failed to skip " + i18 + " bytes.");
                return;
            }
        }
        this.f27391n = bArr;
        if (this.f27388k) {
            this.f27389l = (int) jArrC[0];
            this.f27390m = i11;
        }
    }

    private void B(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f27380c = null;
        this.f27378a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (I(fileInputStream2.getFD())) {
                    this.f27379b = fileInputStream2.getFD();
                } else {
                    this.f27379b = null;
                }
                N(fileInputStream2);
                p043d0.b.b(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                p043d0.b.b(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private int C(byte[] bArr) throws Throwable {
        long j10;
        b bVar = null;
        try {
            try {
                b bVar2 = new b(bArr);
                try {
                    long length = bVar2.readInt();
                    byte[] bArr2 = new byte[4];
                    bVar2.readFully(bArr2);
                    if (!Arrays.equals(bArr2, f27328D)) {
                        bVar2.close();
                        return 0;
                    }
                    if (length == 1) {
                        length = bVar2.readLong();
                        j10 = 16;
                        if (length < 16) {
                            bVar2.close();
                            return 0;
                        }
                    } else {
                        j10 = 8;
                    }
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    long j11 = length - j10;
                    if (j11 < 8) {
                        bVar2.close();
                        return 0;
                    }
                    byte[] bArr3 = new byte[4];
                    boolean z10 = false;
                    boolean z11 = false;
                    boolean z12 = false;
                    for (long j12 = 0; j12 < j11 / 4; j12++) {
                        try {
                            bVar2.readFully(bArr3);
                            if (j12 != 1) {
                                if (Arrays.equals(bArr3, f27329E)) {
                                    z10 = true;
                                } else if (Arrays.equals(bArr3, f27330F)) {
                                    z11 = true;
                                } else if (Arrays.equals(bArr3, f27331G) || Arrays.equals(bArr3, f27332H)) {
                                    z12 = true;
                                }
                                if (!z10) {
                                    continue;
                                } else {
                                    if (z11) {
                                        bVar2.close();
                                        return 12;
                                    }
                                    if (z12) {
                                        bVar2.close();
                                        return 15;
                                    }
                                }
                            }
                        } catch (EOFException unused) {
                            bVar2.close();
                            return 0;
                        }
                    }
                    bVar2.close();
                } catch (Exception e10) {
                    e = e10;
                    bVar = bVar2;
                    if (f27373w) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar != null) {
                        bVar.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    bVar = bVar2;
                    if (bVar != null) {
                        bVar.close();
                    }
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
            return 0;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean D(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f27327C;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean E(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderQ = Q(bVar2);
                this.f27385h = byteOrderQ;
                bVar2.j(byteOrderQ);
                short s10 = bVar2.readShort();
                boolean z10 = s10 == 20306 || s10 == 21330;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean F(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f27335K;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean G(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    private boolean H(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderQ = Q(bVar2);
                this.f27385h = byteOrderQ;
                bVar2.j(byteOrderQ);
                boolean z10 = bVar2.readShort() == 85;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean I(FileDescriptor fileDescriptor) {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f27373w) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    private boolean J(HashMap map) {
        d dVar;
        int iM;
        d dVar2 = (d) map.get("BitsPerSample");
        if (dVar2 != null) {
            int[] iArr = (int[]) dVar2.o(this.f27385h);
            int[] iArr2 = f27377z;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f27381d == 3 && (dVar = (d) map.get("PhotometricInterpretation")) != null && (((iM = dVar.m(this.f27385h)) == 1 && Arrays.equals(iArr, f27326B)) || (iM == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f27373w) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    private static boolean K(int i10) {
        return i10 == 4 || i10 == 13 || i10 == 14;
    }

    private boolean L(HashMap map) {
        d dVar = (d) map.get("ImageLength");
        d dVar2 = (d) map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.m(this.f27385h) <= 512 && dVar2.m(this.f27385h) <= 512;
    }

    private boolean M(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f27337M;
            if (i10 >= bArr2.length) {
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = f27338N;
                    if (i11 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f27337M.length + i11 + 4] != bArr3[i11]) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00af A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #2 {all -> 0x0013, blocks: (B:3:0x0002, B:5:0x0007, B:12:0x001c, B:14:0x0020, B:15:0x002e, B:17:0x0036, B:19:0x003f, B:38:0x0071, B:25:0x0050, B:32:0x005e, B:35:0x0066, B:36:0x006a, B:37:0x006e, B:39:0x007b, B:41:0x0085, B:44:0x008d, B:47:0x0095, B:50:0x009d, B:55:0x00ab, B:57:0x00af), top: B:66:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    private void N(InputStream inputStream) {
        boolean z10;
        for (int i10 = 0; i10 < f27361k0.length; i10++) {
            try {
                try {
                    this.f27383f[i10] = new HashMap();
                } catch (Throwable th) {
                    e();
                    if (f27373w) {
                        P();
                    }
                    throw th;
                }
            } catch (IOException e10) {
                e = e10;
                z10 = f27373w;
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                e();
                if (z10) {
                    P();
                    return;
                }
                return;
            } catch (UnsupportedOperationException e11) {
                e = e11;
                z10 = f27373w;
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                e();
                if (z10) {
                    P();
                    return;
                }
                return;
            }
        }
        if (!this.f27382e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f27381d = m(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (c0(this.f27381d)) {
            g gVar = new g(inputStream);
            if (!this.f27382e) {
                int i11 = this.f27381d;
                if (i11 == 12 || i11 == 15) {
                    k(gVar, i11);
                } else if (i11 == 7) {
                    n(gVar);
                } else if (i11 == 10) {
                    s(gVar);
                } else {
                    q(gVar);
                }
            } else if (!t(gVar)) {
                e();
                if (f27373w) {
                    P();
                    return;
                }
                return;
            }
            gVar.o(this.f27393p);
            b0(gVar);
        } else {
            b bVar = new b(inputStream);
            int i12 = this.f27381d;
            if (i12 == 4) {
                l(bVar, 0, 0);
            } else if (i12 == 13) {
                o(bVar);
            } else if (i12 == 9) {
                p(bVar);
            } else if (i12 == 14) {
                w(bVar);
            }
        }
        e();
        if (f27373w) {
            P();
        }
    }

    private void O(b bVar) throws IOException {
        ByteOrder byteOrderQ = Q(bVar);
        this.f27385h = byteOrderQ;
        bVar.j(byteOrderQ);
        int unsignedShort = bVar.readUnsignedShort();
        int i10 = this.f27381d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = bVar.readInt();
        if (i11 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i11);
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            bVar.k(i12);
        }
    }

    private void P() {
        for (int i10 = 0; i10 < this.f27383f.length; i10++) {
            Log.d("ExifInterface", "The size of tag group[" + i10 + "]: " + this.f27383f[i10].size());
            for (Map.Entry entry : this.f27383f[i10].entrySet()) {
                d dVar = (d) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + dVar.toString() + ", tagValue: '" + dVar.n(this.f27385h) + "'");
            }
        }
    }

    private ByteOrder Q(b bVar) throws IOException {
        short s10 = bVar.readShort();
        if (s10 == 18761) {
            if (f27373w) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            if (f27373w) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    private void R(byte[] bArr, int i10) throws IOException {
        g gVar = new g(bArr);
        O(gVar);
        S(gVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:109:0x0300  */
    /* JADX WARN: Code duplicated, block: B:111:0x030a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0336  */
    /* JADX WARN: Code duplicated, block: B:147:0x0339 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0133  */
    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:49:0x013e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0144  */
    /* JADX WARN: Code duplicated, block: B:54:0x015d  */
    /* JADX WARN: Code duplicated, block: B:56:0x016b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0172  */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:71:0x01fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0200  */
    /* JADX WARN: Code duplicated, block: B:74:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0206  */
    /* JADX WARN: Code duplicated, block: B:77:0x020a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0217  */
    /* JADX WARN: Code duplicated, block: B:83:0x021c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0221  */
    /* JADX WARN: Code duplicated, block: B:86:0x0228  */
    /* JADX WARN: Code duplicated, block: B:89:0x0242  */
    /* JADX WARN: Code duplicated, block: B:98:0x028b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x028d  */
    /* JADX WARN: Instruction removed from duplicated block: B:101:0x02a4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0144, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01dd, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:99:0x028d, please report this as an issue */
    private void S(g gVar, int i10) throws IOException {
        int i11;
        e eVar;
        long j10;
        boolean z10;
        boolean z11;
        e eVar2;
        Integer num;
        int unsignedShort;
        long jI;
        String str;
        int i12;
        this.f27384g.add(Integer.valueOf(gVar.b()));
        short s10 = gVar.readShort();
        if (f27373w) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s10));
        }
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (s11 < s10) {
            int unsignedShort2 = gVar.readUnsignedShort();
            int unsignedShort3 = gVar.readUnsignedShort();
            int i13 = gVar.readInt();
            long jB = ((long) gVar.b()) + 4;
            e eVar3 = (e) f27363m0[i10].get(Integer.valueOf(unsignedShort2));
            boolean z12 = f27373w;
            if (z12) {
                i11 = 4;
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), eVar3 != null ? eVar3.f27415b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i13)));
            } else {
                i11 = 4;
            }
            if (eVar3 != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f27349Y;
                    if (unsignedShort3 < iArr.length) {
                        if (eVar3.a(unsignedShort3)) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = eVar3.f27416c;
                            }
                            eVar = eVar3;
                            j10 = ((long) i13) * ((long) iArr[unsignedShort3]);
                            if (j10 < 0 || j10 > 2147483647L) {
                                if (z12) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i13);
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        } else if (z12) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f27348X[unsignedShort3] + ") is unexpected for tag: " + eVar3.f27415b);
                        }
                    }
                    if (z10) {
                        if (j10 > 4) {
                            i12 = gVar.readInt();
                            if (z12) {
                                Log.d("ExifInterface", "seek to data offset: " + i12);
                            }
                            if (this.f27381d == 7) {
                                eVar2 = eVar;
                                z11 = z12;
                                if ("MakerNote".equals(eVar2.f27415b)) {
                                    this.f27394q = i12;
                                } else if (i10 != 6 && "ThumbnailImage".equals(eVar2.f27415b)) {
                                    this.f27395r = i12;
                                    this.f27396s = i13;
                                    d dVarJ = d.j(6, this.f27385h);
                                    d dVarF = d.f(this.f27395r, this.f27385h);
                                    d dVarF2 = d.f(this.f27396s, this.f27385h);
                                    this.f27383f[i11].put("Compression", dVarJ);
                                    this.f27383f[i11].put("JPEGInterchangeFormat", dVarF);
                                    this.f27383f[i11].put("JPEGInterchangeFormatLength", dVarF2);
                                }
                            } else {
                                z11 = z12;
                                eVar2 = eVar;
                            }
                            gVar.o(i12);
                        } else {
                            z11 = z12;
                            unsignedShort2 = unsignedShort2;
                            i13 = i13;
                            eVar2 = eVar;
                        }
                        num = (Integer) f27366p0.get(Integer.valueOf(unsignedShort2));
                        if (z11) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == i11) {
                                    jI = gVar.i();
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = gVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = gVar.readInt();
                                } else {
                                    jI = -1;
                                }
                                if (z11) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jI), eVar2.f27415b));
                                }
                                if (jI > 0 || (gVar.a() != -1 && jI >= gVar.a())) {
                                    if (z11) {
                                        str = "Skip jump into the IFD since its offset is invalid: " + jI;
                                        if (gVar.a() != -1) {
                                            str = str + " (total length: " + gVar.a() + ")";
                                        }
                                        Log.d("ExifInterface", str);
                                    }
                                } else if (!this.f27384g.contains(Integer.valueOf((int) jI))) {
                                    gVar.o(jI);
                                    S(gVar, num.intValue());
                                } else if (z11) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jI + ")");
                                }
                                gVar.o(jB);
                            } else {
                                unsignedShort = gVar.readUnsignedShort();
                            }
                            jI = unsignedShort;
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jI), eVar2.f27415b));
                            }
                            if (jI > 0) {
                                if (z11) {
                                    str = "Skip jump into the IFD since its offset is invalid: " + jI;
                                    if (gVar.a() != -1) {
                                        str = str + " (total length: " + gVar.a() + ")";
                                    }
                                    Log.d("ExifInterface", str);
                                }
                            } else if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jI;
                                if (gVar.a() != -1) {
                                    str = str + " (total length: " + gVar.a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                            gVar.o(jB);
                        } else {
                            int iB = gVar.b() + this.f27393p;
                            byte[] bArr = new byte[(int) j10];
                            gVar.readFully(bArr);
                            d dVar = new d(unsignedShort3, i13, iB, bArr);
                            this.f27383f[i10].put(eVar2.f27415b, dVar);
                            if ("DNGVersion".equals(eVar2.f27415b)) {
                                this.f27381d = 3;
                            }
                            if (((!"Make".equals(eVar2.f27415b) || "Model".equals(eVar2.f27415b)) && dVar.n(this.f27385h).contains("PENTAX")) || ("Compression".equals(eVar2.f27415b) && dVar.m(this.f27385h) == 65535)) {
                                this.f27381d = 8;
                            }
                            if (gVar.b() != jB) {
                                gVar.o(jB);
                            }
                        }
                    } else {
                        gVar.o(jB);
                    }
                    s11 = (short) (s11 + 1);
                    s10 = s10;
                }
                eVar = eVar3;
                if (z12) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j10 = 0;
                z10 = false;
                if (z10) {
                    gVar.o(jB);
                } else {
                    if (j10 > 4) {
                        i12 = gVar.readInt();
                        if (z12) {
                            Log.d("ExifInterface", "seek to data offset: " + i12);
                        }
                        if (this.f27381d == 7) {
                            eVar2 = eVar;
                            z11 = z12;
                            if ("MakerNote".equals(eVar2.f27415b)) {
                                this.f27394q = i12;
                            } else if (i10 != 6) {
                            }
                        } else {
                            z11 = z12;
                            eVar2 = eVar;
                        }
                        gVar.o(i12);
                    } else {
                        z11 = z12;
                        unsignedShort2 = unsignedShort2;
                        i13 = i13;
                        eVar2 = eVar;
                    }
                    num = (Integer) f27366p0.get(Integer.valueOf(unsignedShort2));
                    if (z11) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == i11) {
                                jI = gVar.i();
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = gVar.readInt();
                            } else {
                                unsignedShort = gVar.readShort();
                            }
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jI), eVar2.f27415b));
                            }
                            if (jI > 0) {
                                if (z11) {
                                    str = "Skip jump into the IFD since its offset is invalid: " + jI;
                                    if (gVar.a() != -1) {
                                        str = str + " (total length: " + gVar.a() + ")";
                                    }
                                    Log.d("ExifInterface", str);
                                }
                            } else if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jI;
                                if (gVar.a() != -1) {
                                    str = str + " (total length: " + gVar.a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                            gVar.o(jB);
                        } else {
                            unsignedShort = gVar.readUnsignedShort();
                        }
                        jI = unsignedShort;
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jI), eVar2.f27415b));
                        }
                        if (jI > 0) {
                            if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jI;
                                if (gVar.a() != -1) {
                                    str = str + " (total length: " + gVar.a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                        } else if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jI;
                            if (gVar.a() != -1) {
                                str = str + " (total length: " + gVar.a() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                        gVar.o(jB);
                    } else {
                        int iB2 = gVar.b() + this.f27393p;
                        byte[] bArr2 = new byte[(int) j10];
                        gVar.readFully(bArr2);
                        d dVar2 = new d(unsignedShort3, i13, iB2, bArr2);
                        this.f27383f[i10].put(eVar2.f27415b, dVar2);
                        if ("DNGVersion".equals(eVar2.f27415b)) {
                            this.f27381d = 3;
                        }
                        if (!"Make".equals(eVar2.f27415b)) {
                        }
                        this.f27381d = 8;
                        if (gVar.b() != jB) {
                            gVar.o(jB);
                        }
                    }
                }
                s11 = (short) (s11 + 1);
                s10 = s10;
            } else if (z12) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            eVar = eVar3;
            j10 = 0;
            z10 = false;
            if (z10) {
                gVar.o(jB);
            } else {
                if (j10 > 4) {
                    i12 = gVar.readInt();
                    if (z12) {
                        Log.d("ExifInterface", "seek to data offset: " + i12);
                    }
                    if (this.f27381d == 7) {
                        eVar2 = eVar;
                        z11 = z12;
                        if ("MakerNote".equals(eVar2.f27415b)) {
                            this.f27394q = i12;
                        } else if (i10 != 6) {
                        }
                    } else {
                        z11 = z12;
                        eVar2 = eVar;
                    }
                    gVar.o(i12);
                } else {
                    z11 = z12;
                    unsignedShort2 = unsignedShort2;
                    i13 = i13;
                    eVar2 = eVar;
                }
                num = (Integer) f27366p0.get(Integer.valueOf(unsignedShort2));
                if (z11) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i11) {
                            jI = gVar.i();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = gVar.readInt();
                        } else {
                            unsignedShort = gVar.readShort();
                        }
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jI), eVar2.f27415b));
                        }
                        if (jI > 0) {
                            if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jI;
                                if (gVar.a() != -1) {
                                    str = str + " (total length: " + gVar.a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                        } else if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jI;
                            if (gVar.a() != -1) {
                                str = str + " (total length: " + gVar.a() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                        gVar.o(jB);
                    } else {
                        unsignedShort = gVar.readUnsignedShort();
                    }
                    jI = unsignedShort;
                    if (z11) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jI), eVar2.f27415b));
                    }
                    if (jI > 0) {
                        if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jI;
                            if (gVar.a() != -1) {
                                str = str + " (total length: " + gVar.a() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                    } else if (z11) {
                        str = "Skip jump into the IFD since its offset is invalid: " + jI;
                        if (gVar.a() != -1) {
                            str = str + " (total length: " + gVar.a() + ")";
                        }
                        Log.d("ExifInterface", str);
                    }
                    gVar.o(jB);
                } else {
                    int iB3 = gVar.b() + this.f27393p;
                    byte[] bArr3 = new byte[(int) j10];
                    gVar.readFully(bArr3);
                    d dVar3 = new d(unsignedShort3, i13, iB3, bArr3);
                    this.f27383f[i10].put(eVar2.f27415b, dVar3);
                    if ("DNGVersion".equals(eVar2.f27415b)) {
                        this.f27381d = 3;
                    }
                    if (!"Make".equals(eVar2.f27415b)) {
                    }
                    this.f27381d = 8;
                    if (gVar.b() != jB) {
                        gVar.o(jB);
                    }
                }
            }
            s11 = (short) (s11 + 1);
            s10 = s10;
        }
        int i14 = gVar.readInt();
        boolean z13 = f27373w;
        if (z13) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i14)));
        }
        long j11 = i14;
        if (j11 <= 0) {
            if (z13) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        if (this.f27384g.contains(Integer.valueOf(i14))) {
            if (z13) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        gVar.o(j11);
        if (this.f27383f[4].isEmpty()) {
            S(gVar, 4);
        } else if (this.f27383f[5].isEmpty()) {
            S(gVar, 5);
        }
    }

    private void T(String str) {
        for (int i10 = 0; i10 < f27361k0.length; i10++) {
            this.f27383f[i10].remove(str);
        }
    }

    private void U(int i10, String str, String str2) {
        if (this.f27383f[i10].isEmpty() || this.f27383f[i10].get(str) == null) {
            return;
        }
        HashMap map = this.f27383f[i10];
        map.put(str2, (d) map.get(str));
        this.f27383f[i10].remove(str);
    }

    private void V(g gVar, int i10) throws Throwable {
        d dVar = (d) this.f27383f[i10].get("ImageLength");
        d dVar2 = (d) this.f27383f[i10].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            d dVar3 = (d) this.f27383f[i10].get("JPEGInterchangeFormat");
            d dVar4 = (d) this.f27383f[i10].get("JPEGInterchangeFormatLength");
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int iM = dVar3.m(this.f27385h);
            int iM2 = dVar3.m(this.f27385h);
            gVar.o(iM);
            byte[] bArr = new byte[iM2];
            gVar.readFully(bArr);
            l(new b(bArr), iM, i10);
        }
    }

    private void X(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr;
        if (f27373w) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        b bVar = new b(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.b(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.b(-40);
        cVar.b(-1);
        cVar.b(-31);
        this.f27393p = h0(cVar);
        if (this.f27398u != null) {
            cVar.write(-1);
            cVar.b(-31);
            byte[] bArr2 = f27369s0;
            cVar.k(bArr2.length + 2 + this.f27398u.f27413d.length);
            cVar.write(bArr2);
            cVar.write(this.f27398u.f27413d);
            this.f27399v = true;
        }
        byte[] bArr3 = new byte[4096];
        while (bVar.readByte() == -1) {
            byte b10 = bVar.readByte();
            if (b10 == -39 || b10 == -38) {
                cVar.b(-1);
                cVar.b(b10);
                p043d0.b.d(bVar, cVar);
                return;
            }
            if (b10 != -31) {
                cVar.b(-1);
                cVar.b(b10);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.k(unsignedShort);
                int i10 = unsignedShort - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i10 > 0) {
                    int i11 = bVar.read(bArr3, 0, Math.min(i10, 4096));
                    if (i11 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i11);
                    i10 -= i11;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int length = unsignedShort2 - 2;
                if (length < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr4 = f27369s0;
                if (length >= bArr4.length) {
                    bArr = new byte[bArr4.length];
                } else {
                    byte[] bArr5 = f27368r0;
                    bArr = length >= bArr5.length ? new byte[bArr5.length] : null;
                }
                if (bArr != null) {
                    bVar.readFully(bArr);
                    if (p043d0.b.f(bArr, f27368r0) || p043d0.b.f(bArr, bArr4)) {
                        bVar.k(length - bArr.length);
                    }
                }
                cVar.b(-1);
                cVar.b(b10);
                cVar.k(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    cVar.write(bArr);
                }
                while (length > 0) {
                    int i12 = bVar.read(bArr3, 0, Math.min(length, 4096));
                    if (i12 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i12);
                    length -= i12;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0046 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x008b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0044 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0078 -> B:10:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0044
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void Y(java.io.InputStream r9, java.io.OutputStream r10) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p043d0.a.Y(java.io.InputStream, java.io.OutputStream):void");
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0213 A[Catch: all -> 0x007e, Exception -> 0x0082, TryCatch #5 {Exception -> 0x0082, all -> 0x007e, blocks: (B:7:0x004f, B:9:0x005b, B:11:0x006f, B:12:0x0071, B:80:0x01f7, B:82:0x0213, B:83:0x021c, B:19:0x0086, B:21:0x0095, B:23:0x009d, B:25:0x00a1, B:28:0x00b1, B:30:0x00bc, B:31:0x00c1, B:32:0x00c3, B:36:0x00d1, B:37:0x00d6, B:38:0x00da, B:39:0x00e6, B:41:0x00ee, B:45:0x00fc, B:47:0x0104, B:50:0x010b, B:52:0x011a, B:54:0x012a, B:69:0x0186, B:71:0x0192, B:72:0x0199, B:74:0x01d3, B:79:0x01f0, B:76:0x01e1, B:78:0x01e9, B:55:0x013e, B:56:0x0145, B:57:0x0146, B:59:0x0150, B:61:0x0156, B:65:0x016f, B:66:0x0177, B:67:0x017e), top: B:97:0x004f }] */
    private void Z(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iH0;
        boolean z10;
        if (f27373w) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = f27337M;
        p043d0.b.e(bVar, cVar, bArr.length);
        int i15 = bVar.readInt();
        byte[] bArr2 = f27338N;
        bVar.k(bArr2.length);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                    int i16 = this.f27393p;
                    if (i16 == 0) {
                        byte[] bArr3 = new byte[4];
                        bVar.readFully(bArr3);
                        byte[] bArr4 = f27341Q;
                        boolean z11 = true;
                        if (Arrays.equals(bArr3, bArr4)) {
                            int i17 = bVar.readInt();
                            byte[] bArr5 = new byte[i17 % 2 == 1 ? i17 + 1 : i17];
                            bVar.readFully(bArr5);
                            byte b10 = (byte) (bArr5[0] | 8);
                            bArr5[0] = b10;
                            boolean z12 = ((b10 >> 1) & 1) == 1;
                            cVar2.write(bArr4);
                            cVar2.d(i17);
                            cVar2.write(bArr5);
                            if (z12) {
                                f(bVar, cVar2, f27344T, null);
                                while (true) {
                                    byte[] bArr6 = new byte[4];
                                    try {
                                        bVar.readFully(bArr6);
                                        z10 = !Arrays.equals(bArr6, f27345U);
                                    } catch (EOFException unused) {
                                        z10 = true;
                                    }
                                    if (z10) {
                                        break;
                                    } else {
                                        g(bVar, cVar2, bArr6);
                                    }
                                }
                                iH0 = h0(cVar2);
                            } else {
                                f(bVar, cVar2, f27343S, f27342R);
                                iH0 = h0(cVar2);
                            }
                        } else {
                            byte[] bArr7 = f27343S;
                            if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, f27342R)) {
                                int i18 = bVar.readInt();
                                int i19 = i18 % 2 == 1 ? i18 + 1 : i18;
                                byte[] bArr8 = new byte[3];
                                if (Arrays.equals(bArr3, bArr7)) {
                                    bVar.readFully(bArr8);
                                    byte[] bArr9 = new byte[3];
                                    bVar.readFully(bArr9);
                                    if (!Arrays.equals(f27340P, bArr9)) {
                                        throw new IOException("Error checking VP8 signature");
                                    }
                                    i13 = bVar.readInt();
                                    i10 = -1;
                                    i12 = (i13 >> 16) & 16383;
                                    i11 = i19 - 10;
                                    i14 = i13 & 16383;
                                    z11 = false;
                                } else {
                                    i10 = -1;
                                    if (!Arrays.equals(bArr3, f27342R)) {
                                        i11 = i19;
                                        i12 = 0;
                                        i13 = 0;
                                        z11 = false;
                                        i14 = 0;
                                    } else {
                                        if (bVar.readByte() != 47) {
                                            throw new IOException("Error checking VP8L signature");
                                        }
                                        i13 = bVar.readInt();
                                        int i20 = (i13 & 16383) + 1;
                                        int i21 = ((i13 & 268419072) >>> 14) + 1;
                                        if ((i13 & 268435456) == 0) {
                                            z11 = false;
                                        }
                                        i11 = i19 - 5;
                                        i14 = i20;
                                        i12 = i21;
                                    }
                                }
                                cVar2.write(bArr4);
                                cVar2.d(10);
                                byte[] bArr10 = new byte[10];
                                if (z11) {
                                    bArr10[0] = (byte) (bArr10[0] | 16);
                                }
                                bArr10[0] = (byte) (bArr10[0] | 8);
                                int i22 = i14 - 1;
                                int i23 = i12 - 1;
                                bArr10[4] = (byte) i22;
                                bArr10[5] = (byte) (i22 >> 8);
                                bArr10[6] = (byte) (i22 >> 16);
                                bArr10[7] = (byte) i23;
                                bArr10[8] = (byte) (i23 >> 8);
                                bArr10[9] = (byte) (i23 >> 16);
                                cVar2.write(bArr10);
                                cVar2.write(bArr3);
                                cVar2.d(i18);
                                if (Arrays.equals(bArr3, bArr7)) {
                                    cVar2.write(bArr8);
                                    cVar2.write(f27340P);
                                    cVar2.d(i13);
                                } else if (Arrays.equals(bArr3, f27342R)) {
                                    cVar2.write(47);
                                    cVar2.d(i13);
                                }
                                p043d0.b.e(bVar, cVar2, i11);
                                iH0 = h0(cVar2);
                            } else {
                                iH0 = -1;
                                i10 = -1;
                            }
                        }
                        p043d0.b.e(bVar, cVar2, (i15 + 8) - bVar.b());
                        int size = byteArrayOutputStream2.size();
                        byte[] bArr11 = f27338N;
                        cVar.d(size + bArr11.length);
                        cVar.write(bArr11);
                        if (iH0 != i10) {
                            this.f27393p = cVar.f27408a.size() + iH0;
                        }
                        byteArrayOutputStream2.writeTo(cVar);
                        p043d0.b.d(bVar, cVar);
                        p043d0.b.b(byteArrayOutputStream2);
                    }
                    p043d0.b.e(bVar, cVar2, (i16 - ((bArr.length + 4) + bArr2.length)) - 8);
                    bVar.k(4);
                    int i24 = bVar.readInt();
                    if (i24 % 2 != 0) {
                        i24++;
                    }
                    bVar.k(i24);
                    iH0 = h0(cVar2);
                    i10 = -1;
                    p043d0.b.e(bVar, cVar2, (i15 + 8) - bVar.b());
                    int size2 = byteArrayOutputStream2.size();
                    byte[] bArr12 = f27338N;
                    cVar.d(size2 + bArr12.length);
                    cVar.write(bArr12);
                    if (iH0 != i10) {
                        this.f27393p = cVar.f27408a.size() + iH0;
                    }
                    byteArrayOutputStream2.writeTo(cVar);
                    p043d0.b.d(bVar, cVar);
                    p043d0.b.b(byteArrayOutputStream2);
                } catch (Exception e10) {
                    e = e10;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    p043d0.b.b(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    private void b0(b bVar) throws Throwable {
        HashMap map = this.f27383f[4];
        d dVar = (d) map.get("Compression");
        if (dVar == null) {
            this.f27392o = 6;
            z(bVar, map);
            return;
        }
        int iM = dVar.m(this.f27385h);
        this.f27392o = iM;
        if (iM != 1) {
            if (iM == 6) {
                z(bVar, map);
                return;
            } else if (iM != 7) {
                return;
            }
        }
        if (J(map)) {
            A(bVar, map);
        }
    }

    private static boolean c0(int i10) {
        return (i10 == 4 || i10 == 9 || i10 == 13 || i10 == 14) ? false : true;
    }

    private void d0(int i10, int i11) throws Throwable {
        if (this.f27383f[i10].isEmpty() || this.f27383f[i11].isEmpty()) {
            if (f27373w) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = (d) this.f27383f[i10].get("ImageLength");
        d dVar2 = (d) this.f27383f[i10].get("ImageWidth");
        d dVar3 = (d) this.f27383f[i11].get("ImageLength");
        d dVar4 = (d) this.f27383f[i11].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            if (f27373w) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (dVar3 == null || dVar4 == null) {
            if (f27373w) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM = dVar.m(this.f27385h);
        int iM2 = dVar2.m(this.f27385h);
        int iM3 = dVar3.m(this.f27385h);
        int iM4 = dVar4.m(this.f27385h);
        if (iM >= iM3 || iM2 >= iM4) {
            return;
        }
        HashMap[] mapArr = this.f27383f;
        HashMap map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    private void e() {
        String strH = h("DateTimeOriginal");
        if (strH != null && h("DateTime") == null) {
            this.f27383f[0].put("DateTime", d.e(strH));
        }
        if (h("ImageWidth") == null) {
            this.f27383f[0].put("ImageWidth", d.f(0L, this.f27385h));
        }
        if (h("ImageLength") == null) {
            this.f27383f[0].put("ImageLength", d.f(0L, this.f27385h));
        }
        if (h("Orientation") == null) {
            this.f27383f[0].put("Orientation", d.f(0L, this.f27385h));
        }
        if (h("LightSource") == null) {
            this.f27383f[1].put("LightSource", d.f(0L, this.f27385h));
        }
    }

    private static void e0(CRC32 crc32, int i10) {
        crc32.update(i10 >>> 24);
        crc32.update(i10 >>> 16);
        crc32.update(i10 >>> 8);
        crc32.update(i10);
    }

    private void f(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            bVar.readFully(bArr3);
            g(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    private void f0(g gVar, int i10) throws Throwable {
        d dVarJ;
        d dVarJ2;
        d dVar = (d) this.f27383f[i10].get("DefaultCropSize");
        d dVar2 = (d) this.f27383f[i10].get("SensorTopBorder");
        d dVar3 = (d) this.f27383f[i10].get("SensorLeftBorder");
        d dVar4 = (d) this.f27383f[i10].get("SensorBottomBorder");
        d dVar5 = (d) this.f27383f[i10].get("SensorRightBorder");
        if (dVar == null) {
            if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
                V(gVar, i10);
                return;
            }
            int iM = dVar2.m(this.f27385h);
            int iM2 = dVar4.m(this.f27385h);
            int iM3 = dVar5.m(this.f27385h);
            int iM4 = dVar3.m(this.f27385h);
            if (iM2 <= iM || iM3 <= iM4) {
                return;
            }
            d dVarJ3 = d.j(iM2 - iM, this.f27385h);
            d dVarJ4 = d.j(iM3 - iM4, this.f27385h);
            this.f27383f[i10].put("ImageLength", dVarJ3);
            this.f27383f[i10].put("ImageWidth", dVarJ4);
            return;
        }
        if (dVar.f27410a == 5) {
            f[] fVarArr = (f[]) dVar.o(this.f27385h);
            if (fVarArr == null || fVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                return;
            }
            dVarJ = d.h(fVarArr[0], this.f27385h);
            dVarJ2 = d.h(fVarArr[1], this.f27385h);
        } else {
            int[] iArr = (int[]) dVar.o(this.f27385h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            dVarJ = d.j(iArr[0], this.f27385h);
            dVarJ2 = d.j(iArr[1], this.f27385h);
        }
        this.f27383f[i10].put("ImageWidth", dVarJ);
        this.f27383f[i10].put("ImageLength", dVarJ2);
    }

    private void g(b bVar, c cVar, byte[] bArr) throws IOException {
        int i10 = bVar.readInt();
        cVar.write(bArr);
        cVar.d(i10);
        if (i10 % 2 == 1) {
            i10++;
        }
        p043d0.b.e(bVar, cVar, i10);
    }

    private void g0() throws Throwable {
        d0(0, 5);
        d0(0, 4);
        d0(5, 4);
        d dVar = (d) this.f27383f[1].get("PixelXDimension");
        d dVar2 = (d) this.f27383f[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            this.f27383f[0].put("ImageWidth", dVar);
            this.f27383f[0].put("ImageLength", dVar2);
        }
        if (this.f27383f[4].isEmpty() && L(this.f27383f[5])) {
            HashMap[] mapArr = this.f27383f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!L(this.f27383f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        U(0, "ThumbnailOrientation", "Orientation");
        U(0, "ThumbnailImageLength", "ImageLength");
        U(0, "ThumbnailImageWidth", "ImageWidth");
        U(5, "ThumbnailOrientation", "Orientation");
        U(5, "ThumbnailImageLength", "ImageLength");
        U(5, "ThumbnailImageWidth", "ImageWidth");
        U(4, "Orientation", "ThumbnailOrientation");
        U(4, "ImageLength", "ThumbnailImageLength");
        U(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private int h0(c cVar) throws IOException {
        long j10;
        e[][] eVarArr = f27361k0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : f27362l0) {
            T(eVar.f27415b);
        }
        if (this.f27386i) {
            if (this.f27387j) {
                T("StripOffsets");
                T("StripByteCounts");
            } else {
                T("JPEGInterchangeFormat");
                T("JPEGInterchangeFormatLength");
            }
        }
        for (int i10 = 0; i10 < f27361k0.length; i10++) {
            Iterator it = this.f27383f[i10].entrySet().iterator();
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    it.remove();
                }
            }
        }
        long j11 = 0;
        if (!this.f27383f[1].isEmpty()) {
            this.f27383f[0].put(f27362l0[1].f27415b, d.f(0L, this.f27385h));
        }
        if (!this.f27383f[2].isEmpty()) {
            this.f27383f[0].put(f27362l0[2].f27415b, d.f(0L, this.f27385h));
        }
        if (!this.f27383f[3].isEmpty()) {
            this.f27383f[1].put(f27362l0[3].f27415b, d.f(0L, this.f27385h));
        }
        if (this.f27386i) {
            if (this.f27387j) {
                this.f27383f[4].put("StripOffsets", d.j(0, this.f27385h));
                this.f27383f[4].put("StripByteCounts", d.j(this.f27390m, this.f27385h));
            } else {
                this.f27383f[4].put("JPEGInterchangeFormat", d.f(0L, this.f27385h));
                this.f27383f[4].put("JPEGInterchangeFormatLength", d.f(this.f27390m, this.f27385h));
            }
        }
        for (int i11 = 0; i11 < f27361k0.length; i11++) {
            Iterator it2 = this.f27383f[i11].entrySet().iterator();
            int i12 = 0;
            while (it2.hasNext()) {
                int iP = ((d) ((Map.Entry) it2.next()).getValue()).p();
                if (iP > 4) {
                    i12 += iP;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        for (int i13 = 0; i13 < f27361k0.length; i13++) {
            if (!this.f27383f[i13].isEmpty()) {
                iArr[i13] = size;
                size += (this.f27383f[i13].size() * 12) + 6 + iArr2[i13];
            }
        }
        if (this.f27386i) {
            if (this.f27387j) {
                this.f27383f[4].put("StripOffsets", d.j(size, this.f27385h));
            } else {
                this.f27383f[4].put("JPEGInterchangeFormat", d.f(size, this.f27385h));
            }
            this.f27389l = size;
            size += this.f27390m;
        }
        if (this.f27381d == 4) {
            size += 8;
        }
        if (f27373w) {
            for (int i14 = 0; i14 < f27361k0.length; i14++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i14), Integer.valueOf(iArr[i14]), Integer.valueOf(this.f27383f[i14].size()), Integer.valueOf(iArr2[i14]), Integer.valueOf(size)));
            }
        }
        if (!this.f27383f[1].isEmpty()) {
            this.f27383f[0].put(f27362l0[1].f27415b, d.f(iArr[1], this.f27385h));
        }
        if (!this.f27383f[r13].isEmpty()) {
            this.f27383f[0].put(f27362l0[r13].f27415b, d.f(iArr[2], this.f27385h));
        }
        if (!this.f27383f[r14].isEmpty()) {
            this.f27383f[1].put(f27362l0[r14].f27415b, d.f(iArr[3], this.f27385h));
        }
        int i15 = this.f27381d;
        if (i15 == 4) {
            if (size > 65535) {
                throw new IllegalStateException("Size of exif data (" + size + " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)");
            }
            cVar.k(size);
            cVar.write(f27368r0);
        } else if (i15 == 13) {
            cVar.d(size);
            cVar.d(1700284774);
        } else if (i15 == 14) {
            cVar.write(f27339O);
            cVar.d(size);
        }
        int size2 = cVar.f27408a.size();
        cVar.i(this.f27385h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.a(this.f27385h);
        cVar.k(42);
        cVar.j(8L);
        int i16 = 0;
        while (i16 < f27361k0.length) {
            if (this.f27383f[i16].isEmpty()) {
                j10 = j11;
            } else {
                cVar.k(this.f27383f[i16].size());
                int size3 = iArr[i16] + 2 + (this.f27383f[i16].size() * 12) + 4;
                for (Map.Entry entry : this.f27383f[i16].entrySet()) {
                    int i17 = ((e) f27364n0[i16].get(entry.getKey())).f27414a;
                    d dVar = (d) entry.getValue();
                    int iP2 = dVar.p();
                    cVar.k(i17);
                    cVar.k(dVar.f27410a);
                    cVar.d(dVar.f27411b);
                    if (iP2 > 4) {
                        cVar.j(size3);
                        size3 += iP2;
                    } else {
                        cVar.write(dVar.f27413d);
                        if (iP2 < 4) {
                            while (iP2 < 4) {
                                cVar.b(0);
                                iP2++;
                            }
                        }
                    }
                }
                if (i16 != 0 || this.f27383f[4].isEmpty()) {
                    j10 = 0;
                    cVar.j(0L);
                } else {
                    cVar.j(iArr[4]);
                    j10 = 0;
                }
                Iterator it3 = this.f27383f[i16].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = ((d) ((Map.Entry) it3.next()).getValue()).f27413d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
            i16++;
            j11 = j10;
        }
        if (this.f27386i) {
            cVar.write(v());
        }
        if (this.f27381d == 14 && size % 2 == 1) {
            cVar.b(0);
        }
        cVar.a(ByteOrder.BIG_ENDIAN);
        return size2;
    }

    private void i0(c cVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f27393p = cVar.f27408a.size() + h0(new c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        cVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        cVar.d((int) crc32.getValue());
    }

    private d j(String str) {
        d dVar;
        d dVar2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f27373w) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && x(this.f27381d) == 2 && (dVar2 = this.f27398u) != null) {
            return dVar2;
        }
        for (int i10 = 0; i10 < f27361k0.length; i10++) {
            d dVar3 = (d) this.f27383f[i10].get(str);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        if (!"Xmp".equals(str) || (dVar = this.f27398u) == null) {
            return null;
        }
        return dVar;
    }

    private void j0(c cVar) throws IOException {
        cVar.d(this.f27398u.f27413d.length + 22);
        CRC32 crc32 = new CRC32();
        cVar.d(1767135348);
        e0(crc32, 1767135348);
        byte[] bArr = f27336L;
        cVar.write(bArr);
        crc32.update(bArr);
        cVar.write(this.f27398u.f27413d);
        crc32.update(this.f27398u.f27413d);
        cVar.d((int) crc32.getValue());
        this.f27399v = true;
    }

    private void k(g gVar, int i10) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i11;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i10 == 15 && i12 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                d0.b.a.a(mediaMetadataRetriever, new C0520a(gVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f27383f[0].put("ImageWidth", d.j(Integer.parseInt(strExtractMetadata), this.f27385h));
                }
                if (strExtractMetadata3 != null) {
                    this.f27383f[0].put("ImageLength", d.j(Integer.parseInt(strExtractMetadata3), this.f27385h));
                }
                if (strExtractMetadata2 != null) {
                    int i13 = Integer.parseInt(strExtractMetadata2);
                    if (i13 == 90) {
                        i11 = 6;
                    } else if (i13 != 180) {
                        i11 = i13 != 270 ? 1 : 8;
                    } else {
                        i11 = 3;
                    }
                    this.f27383f[0].put("Orientation", d.j(i11, this.f27385h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i14 = Integer.parseInt(strExtractMetadata4);
                    int i15 = Integer.parseInt(strExtractMetadata5);
                    if (i15 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.o(i14);
                    byte[] bArr = new byte[6];
                    gVar.readFully(bArr);
                    int i16 = i14 + 6;
                    int i17 = i15 - 6;
                    if (!Arrays.equals(bArr, f27368r0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i17];
                    gVar.readFully(bArr2);
                    this.f27393p = i16;
                    R(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i18 = Integer.parseInt(strExtractMetadata8);
                    int i19 = Integer.parseInt(strExtractMetadata9);
                    long j10 = i18;
                    gVar.o(j10);
                    byte[] bArr3 = new byte[i19];
                    gVar.readFully(bArr3);
                    this.f27398u = new d(1, i19, j10, bArr3);
                    this.f27399v = true;
                }
                if (f27373w) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                    throw th;
                } catch (IOException unused2) {
                    throw th;
                }
            }
        } catch (RuntimeException e10) {
            throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /* JADX WARN: Code duplicated, block: B:55:0x0159 A[LOOP:0: B:10:0x0037->B:55:0x0159, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x015f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00a7. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00aa. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00ad. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1067)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private void l(d0.a.b r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p043d0.a.l(d0.a$b, int, int):void");
    }

    private int m(BufferedInputStream bufferedInputStream) throws Throwable {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (D(bArr)) {
            return 4;
        }
        if (G(bArr)) {
            return 9;
        }
        int iC = C(bArr);
        if (iC != 0) {
            return iC;
        }
        if (E(bArr)) {
            return 7;
        }
        if (H(bArr)) {
            return 10;
        }
        if (F(bArr)) {
            return 13;
        }
        return M(bArr) ? 14 : 0;
    }

    private void n(g gVar) throws Throwable {
        int i10;
        int i11;
        q(gVar);
        d dVar = (d) this.f27383f[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f27413d);
            gVar2.j(this.f27385h);
            byte[] bArr = f27333I;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.o(0L);
            byte[] bArr3 = f27334J;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.o(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.o(12L);
            }
            S(gVar2, 6);
            d dVar2 = (d) this.f27383f[7].get("PreviewImageStart");
            d dVar3 = (d) this.f27383f[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                this.f27383f[5].put("JPEGInterchangeFormat", dVar2);
                this.f27383f[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = (d) this.f27383f[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.o(this.f27385h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                d dVarJ = d.j(i14, this.f27385h);
                d dVarJ2 = d.j(i15, this.f27385h);
                this.f27383f[0].put("ImageWidth", dVarJ);
                this.f27383f[0].put("ImageLength", dVarJ2);
            }
        }
    }

    private void o(b bVar) throws Throwable {
        if (f27373w) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.j(ByteOrder.BIG_ENDIAN);
        int iB = bVar.b();
        bVar.k(f27335K.length);
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            if (z10 && z11) {
                break;
            }
            try {
                int i10 = bVar.readInt();
                int i11 = bVar.readInt();
                int iB2 = bVar.b() + i10 + 4;
                if (bVar.b() - iB == 16 && i11 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i11 == 1229278788) {
                    break;
                }
                if (i11 == 1700284774 && !z10) {
                    this.f27393p = bVar.b() - iB;
                    byte[] bArr = new byte[i10];
                    bVar.readFully(bArr);
                    int i12 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    e0(crc32, i11);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i12) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                    }
                    R(bArr, 0);
                    g0();
                    b0(new b(bArr));
                    z10 = true;
                } else if (i11 == 1767135348 && !z11) {
                    byte[] bArr2 = f27336L;
                    if (i10 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int iB3 = bVar.b() - iB;
                            int i13 = i10 - length;
                            byte[] bArr4 = new byte[i13];
                            bVar.readFully(bArr4);
                            this.f27398u = new d(1, i13, iB3, bArr4);
                            z11 = true;
                        }
                    }
                }
                bVar.k(iB2 - bVar.b());
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt PNG file.", e10);
            }
        }
        this.f27399v = z11;
    }

    private void p(b bVar) throws Throwable {
        boolean z10 = f27373w;
        if (z10) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.k(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.k(i10 - bVar.b());
        bVar.readFully(bArr4);
        l(new b(bArr4), i10, 5);
        bVar.k(i12 - bVar.b());
        bVar.j(ByteOrder.BIG_ENDIAN);
        int i13 = bVar.readInt();
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i13);
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f27356f0.f27414a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                d dVarJ = d.j(s10, this.f27385h);
                d dVarJ2 = d.j(s11, this.f27385h);
                this.f27383f[0].put("ImageLength", dVarJ);
                this.f27383f[0].put("ImageWidth", dVarJ2);
                if (f27373w) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s10) + ", width: " + ((int) s11));
                    return;
                }
                return;
            }
            bVar.k(unsignedShort2);
        }
    }

    private void q(g gVar) throws Throwable {
        d dVar;
        O(gVar);
        S(gVar, 0);
        f0(gVar, 0);
        f0(gVar, 5);
        f0(gVar, 4);
        g0();
        if (this.f27381d != 8 || (dVar = (d) this.f27383f[1].get("MakerNote")) == null) {
            return;
        }
        g gVar2 = new g(dVar.f27413d);
        gVar2.j(this.f27385h);
        gVar2.k(6);
        S(gVar2, 9);
        d dVar2 = (d) this.f27383f[9].get("ColorSpace");
        if (dVar2 != null) {
            this.f27383f[1].put("ColorSpace", dVar2);
        }
    }

    private void s(g gVar) throws Throwable {
        if (f27373w) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + gVar);
        }
        q(gVar);
        d dVar = (d) this.f27383f[0].get("JpgFromRaw");
        if (dVar != null) {
            l(new b(dVar.f27413d), (int) dVar.f27412c, 5);
        }
        d dVar2 = (d) this.f27383f[0].get("ISO");
        d dVar3 = (d) this.f27383f[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f27383f[1].put("PhotographicSensitivity", dVar2);
    }

    private boolean t(g gVar) throws IOException {
        byte[] bArr = f27368r0;
        byte[] bArr2 = new byte[bArr.length];
        gVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrD = gVar.d();
        this.f27393p = bArr.length;
        R(bArrD, 0);
        return true;
    }

    private void w(b bVar) throws Throwable {
        if (f27373w) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.j(ByteOrder.LITTLE_ENDIAN);
        bVar.k(f27337M.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = f27338N;
        bVar.k(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(f27339O, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i11];
                    bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f27368r0;
                    if (p043d0.b.f(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i11);
                    }
                    this.f27393p = i12;
                    R(bArrCopyOfRange, 0);
                    b0(new b(bArrCopyOfRange));
                    return;
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.k(i11);
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt WebP file.", e10);
            }
        }
    }

    private static int x(int i10) {
        if (i10 != 4) {
            return (i10 == 9 || i10 == 15 || i10 == 12 || i10 == 13) ? 2 : 1;
        }
        return 3;
    }

    private static Pair y(String str) {
        if (str.contains(com.amazon.a.a.o.b.f.f17904a)) {
            String[] strArrSplit = str.split(com.amazon.a.a.o.b.f.f17904a, -1);
            Pair pairY = y(strArrSplit[0]);
            if (((Integer) pairY.first).intValue() == 2) {
                return pairY;
            }
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                Pair pairY2 = y(strArrSplit[i10]);
                int iIntValue = (((Integer) pairY2.first).equals(pairY.first) || ((Integer) pairY2.second).equals(pairY.first)) ? ((Integer) pairY.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairY.second).intValue() == -1 || !(((Integer) pairY2.first).equals(pairY.second) || ((Integer) pairY2.second).equals(pairY.second))) ? -1 : ((Integer) pairY.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairY = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairY = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairY;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j10 = Long.parseLong(str);
                    if (j10 < 0 || j10 > 65535) {
                        return j10 < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j11 >= 0 && j12 >= 0) {
                    if (j11 <= 2147483647L && j12 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    private void z(b bVar, HashMap map) throws Throwable {
        d dVar = (d) map.get("JPEGInterchangeFormat");
        d dVar2 = (d) map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iM = dVar.m(this.f27385h);
        int iM2 = dVar2.m(this.f27385h);
        if (this.f27381d == 7) {
            iM += this.f27394q;
        }
        if (iM > 0 && iM2 > 0) {
            this.f27386i = true;
            if (this.f27378a == null && this.f27380c == null && this.f27379b == null) {
                byte[] bArr = new byte[iM2];
                bVar.k(iM);
                bVar.readFully(bArr);
                this.f27391n = bArr;
            }
            this.f27389l = iM;
            this.f27390m = iM2;
        }
        if (f27373w) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM + ", length: " + iM2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[Catch: all -> 0x00fa, Exception -> 0x00fd, TryCatch #17 {Exception -> 0x00fd, all -> 0x00fa, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x00ff), top: B:125:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff A[Catch: all -> 0x00fa, Exception -> 0x00fd, TryCatch #17 {Exception -> 0x00fd, all -> 0x00fa, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x00ff), top: B:125:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0152  */
    public void W() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        Exception exc;
        FileOutputStream fileOutputStream3;
        InputStream fileInputStream2;
        Exception e10;
        FileOutputStream fileOutputStream4;
        if (!K(this.f27381d)) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (this.f27379b == null && this.f27378a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.f27386i && this.f27387j && !this.f27388k) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        this.f27397t = true;
        this.f27391n = u();
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.f27378a != null) {
                fileInputStream = new FileInputStream(this.f27378a);
            } else {
                Os.lseek(this.f27379b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.f27379b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    p043d0.b.d(fileInputStream, fileOutputStream);
                    p043d0.b.b(fileInputStream);
                    p043d0.b.b(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.f27378a != null) {
                                        fileOutputStream3 = new FileOutputStream(this.f27378a);
                                    } else {
                                        Os.lseek(this.f27379b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(this.f27379b);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream3);
                                            try {
                                                int i10 = this.f27381d;
                                                if (i10 == 4) {
                                                    X(bufferedInputStream, bufferedOutputStream);
                                                } else if (i10 == 13) {
                                                    Y(bufferedInputStream, bufferedOutputStream);
                                                } else if (i10 == 14) {
                                                    Z(bufferedInputStream, bufferedOutputStream);
                                                }
                                                p043d0.b.b(bufferedInputStream);
                                                p043d0.b.b(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.f27391n = null;
                                            } catch (Exception e11) {
                                                exc = e11;
                                                inputStream = fileInputStream3;
                                                try {
                                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                    try {
                                                        if (this.f27378a != null) {
                                                            fileOutputStream4 = new FileOutputStream(this.f27378a);
                                                        } else {
                                                            Os.lseek(this.f27379b, 0L, OsConstants.SEEK_SET);
                                                            fileOutputStream4 = new FileOutputStream(this.f27379b);
                                                        }
                                                        fileOutputStream3 = fileOutputStream4;
                                                        p043d0.b.d(fileInputStream2, fileOutputStream3);
                                                        p043d0.b.b(fileInputStream2);
                                                        p043d0.b.b(fileOutputStream3);
                                                        throw new IOException("Failed to save new file", exc);
                                                    } catch (Exception e12) {
                                                        e10 = e12;
                                                        try {
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e10);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            inputStream = fileInputStream2;
                                                            p043d0.b.b(inputStream);
                                                            p043d0.b.b(fileOutputStream3);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        inputStream = fileInputStream2;
                                                        p043d0.b.b(inputStream);
                                                        p043d0.b.b(fileOutputStream3);
                                                        throw th;
                                                    }
                                                } catch (Exception e13) {
                                                    fileInputStream2 = inputStream;
                                                    e10 = e13;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    p043d0.b.b(inputStream);
                                                    p043d0.b.b(fileOutputStream3);
                                                    throw th;
                                                }
                                            }
                                        } catch (Exception e14) {
                                            inputStream = fileInputStream3;
                                            exc = e14;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            inputStream = bufferedInputStream;
                                            p043d0.b.b(inputStream);
                                            p043d0.b.b(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e15) {
                                        inputStream = fileInputStream3;
                                        exc = e15;
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    fileOutputStream2 = null;
                                    inputStream = fileInputStream3;
                                    exc = e;
                                    fileOutputStream3 = fileOutputStream2;
                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                    if (this.f27378a != null) {
                                        fileOutputStream4 = new FileOutputStream(this.f27378a);
                                    } else {
                                        Os.lseek(this.f27379b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream4 = new FileOutputStream(this.f27379b);
                                    }
                                    fileOutputStream3 = fileOutputStream4;
                                    p043d0.b.d(fileInputStream2, fileOutputStream3);
                                    p043d0.b.b(fileInputStream2);
                                    p043d0.b.b(fileOutputStream3);
                                    throw new IOException("Failed to save new file", exc);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                p043d0.b.b(inputStream);
                                p043d0.b.b(0);
                                if (0 == 0) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e17) {
                            e = e17;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Exception e18) {
                    e = e18;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th7) {
                        th = th7;
                        p043d0.b.b(inputStream);
                        p043d0.b.b(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    inputStream = fileInputStream;
                    p043d0.b.b(inputStream);
                    p043d0.b.b(fileOutputStream);
                    throw th;
                }
            } catch (Exception e19) {
                e = e19;
                fileOutputStream = null;
            } catch (Throwable th9) {
                th = th9;
                fileOutputStream = null;
            }
        } catch (Exception e20) {
            e = e20;
            fileOutputStream = null;
        } catch (Throwable th10) {
            th = th10;
            fileOutputStream = null;
        }
    }

    public void a0(String str, String str2) {
        e eVar;
        int i10;
        String str3;
        int i11;
        int i12;
        String str4 = str;
        String strReplaceAll = str2;
        if (str4 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str4)) {
            if (f27373w) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str4 = "PhotographicSensitivity";
        }
        int i13 = 2;
        String str5 = "/";
        int i14 = 1;
        if (strReplaceAll != null) {
            if (f27365o0.contains(str4) && !strReplaceAll.contains("/")) {
                try {
                    strReplaceAll = f.b(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
            } else if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = f27371u0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) {
                boolean zFind = f27372v0.matcher(strReplaceAll).find();
                boolean zFind2 = f27374w0.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
                }
            }
        }
        int i15 = 0;
        if ("Xmp".equals(str4)) {
            boolean z10 = this.f27383f[0].containsKey("Xmp") || this.f27383f[5].containsKey("Xmp");
            int iX = x(this.f27381d);
            if ((iX == 2 && (this.f27398u != null || !z10)) || (iX == 3 && !z10)) {
                this.f27398u = strReplaceAll != null ? d.a(strReplaceAll) : null;
                return;
            }
        }
        int i16 = 0;
        while (i16 < f27361k0.length) {
            if ((i16 != 4 || this.f27386i) && (eVar = (e) f27364n0[i16].get(str4)) != null) {
                if (strReplaceAll != null) {
                    Pair pairY = y(strReplaceAll);
                    if (eVar.f27416c == ((Integer) pairY.first).intValue() || eVar.f27416c == ((Integer) pairY.second).intValue()) {
                        i10 = eVar.f27416c;
                    } else {
                        int i17 = eVar.f27417d;
                        if (i17 == -1 || !(i17 == ((Integer) pairY.first).intValue() || eVar.f27417d == ((Integer) pairY.second).intValue())) {
                            int i18 = eVar.f27416c;
                            if (i18 == i14 || i18 == 7 || i18 == i13) {
                                i10 = i18;
                            } else if (f27373w) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Given tag (");
                                sb2.append(str4);
                                sb2.append(") value didn't match with one of expected formats: ");
                                String[] strArr = f27348X;
                                sb2.append(strArr[eVar.f27416c]);
                                sb2.append(eVar.f27417d == -1 ? "" : ", " + strArr[eVar.f27417d]);
                                sb2.append(" (guess: ");
                                sb2.append(strArr[((Integer) pairY.first).intValue()]);
                                sb2.append(((Integer) pairY.second).intValue() != -1 ? ", " + strArr[((Integer) pairY.second).intValue()] : "");
                                sb2.append(")");
                                Log.d("ExifInterface", sb2.toString());
                            }
                        } else {
                            i10 = eVar.f27417d;
                        }
                    }
                    switch (i10) {
                        case 1:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            this.f27383f[i16].put(str4, d.a(strReplaceAll));
                            break;
                        case 2:
                        case 7:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            this.f27383f[i16].put(str4, d.e(strReplaceAll));
                            break;
                        case 3:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit = strReplaceAll.split(com.amazon.a.a.o.b.f.f17904a, -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i19 = i12; i19 < strArrSplit.length; i19++) {
                                iArr[i19] = Integer.parseInt(strArrSplit[i19]);
                            }
                            this.f27383f[i16].put(str4, d.k(iArr, this.f27385h));
                            break;
                        case 4:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit2 = strReplaceAll.split(com.amazon.a.a.o.b.f.f17904a, -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i20 = i12; i20 < strArrSplit2.length; i20++) {
                                jArr[i20] = Long.parseLong(strArrSplit2[i20]);
                            }
                            this.f27383f[i16].put(str4, d.g(jArr, this.f27385h));
                            break;
                        case 5:
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit3 = strReplaceAll.split(com.amazon.a.a.o.b.f.f17904a, -1);
                            f[] fVarArr = new f[strArrSplit3.length];
                            int i21 = i12;
                            while (i21 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i21].split(str5, -1);
                                fVarArr[i21] = new f((long) Double.parseDouble(strArrSplit4[i12]), (long) Double.parseDouble(strArrSplit4[i11]), null);
                                i21++;
                                str5 = str5;
                            }
                            str3 = str5;
                            this.f27383f[i16].put(str4, d.i(fVarArr, this.f27385h));
                            break;
                        case 6:
                        case 8:
                        case Spacing.BLOCK_START /* 11 */:
                        default:
                            if (f27373w) {
                                Log.d("ExifInterface", "Data format isn't one of expected formats: " + i10);
                            }
                            break;
                        case Spacing.BLOCK /* 9 */:
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit5 = strReplaceAll.split(com.amazon.a.a.o.b.f.f17904a, -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i22 = i12; i22 < strArrSplit5.length; i22++) {
                                iArr2[i22] = Integer.parseInt(strArrSplit5[i22]);
                            }
                            this.f27383f[i16].put(str4, d.c(iArr2, this.f27385h));
                            str3 = str5;
                            break;
                        case Spacing.BLOCK_END /* 10 */:
                            String[] strArrSplit6 = strReplaceAll.split(com.amazon.a.a.o.b.f.f17904a, -1);
                            f[] fVarArr2 = new f[strArrSplit6.length];
                            int i23 = i15;
                            while (i23 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i23].split(str5, -1);
                                int i24 = i14;
                                int i25 = i23;
                                fVarArr2[i25] = new f((long) Double.parseDouble(strArrSplit7[i15]), (long) Double.parseDouble(strArrSplit7[i24]), null);
                                i23 = i25 + 1;
                                i14 = i24;
                                strArrSplit6 = strArrSplit6;
                                i15 = i15;
                            }
                            i11 = i14;
                            i12 = i15;
                            this.f27383f[i16].put(str4, d.d(fVarArr2, this.f27385h));
                            str3 = str5;
                            break;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(com.amazon.a.a.o.b.f.f17904a, -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i26 = i15; i26 < strArrSplit8.length; i26++) {
                                dArr[i26] = Double.parseDouble(strArrSplit8[i26]);
                            }
                            this.f27383f[i16].put(str4, d.b(dArr, this.f27385h));
                            break;
                    }
                } else {
                    this.f27383f[i16].remove(str4);
                }
                str3 = str5;
                i11 = i14;
                i12 = i15;
            } else {
                str3 = str5;
                i11 = i14;
                i12 = i15;
            }
            i16++;
            i14 = i11;
            i15 = i12;
            str5 = str3;
            i13 = 2;
        }
    }

    public String h(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarJ = j(str);
        if (dVarJ == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            if (!f27365o0.contains(str)) {
                return dVarJ.n(this.f27385h);
            }
            try {
                return Double.toString(dVarJ.l(this.f27385h));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i10 = dVarJ.f27410a;
        if (i10 != 5 && i10 != 10) {
            Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + dVarJ.f27410a);
            return null;
        }
        f[] fVarArr = (f[]) dVarJ.o(this.f27385h);
        if (fVarArr == null || fVarArr.length != 3) {
            Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
            return null;
        }
        f fVar = fVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (fVar.f27418a / fVar.f27419b));
        f fVar2 = fVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (fVar2.f27418a / fVar2.f27419b));
        f fVar3 = fVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.f27418a / fVar3.f27419b)));
    }

    public int i(String str, int i10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarJ = j(str);
        if (dVarJ != null) {
            try {
                return dVarJ.m(this.f27385h);
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public int r() {
        switch (i("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public byte[] u() {
        int i10 = this.f27392o;
        if (i10 == 6 || i10 == 7) {
            return v();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    public byte[] v() throws Throwable {
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Exception e10;
        InputStream inputStream = null;
        if (!this.f27386i) {
            return null;
        }
        byte[] bArr = this.f27391n;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.f27380c;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                        p043d0.b.b(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception e11) {
                    e10 = e11;
                    fileDescriptor = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    p043d0.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        p043d0.b.a(fileDescriptor);
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileDescriptor = null;
                    inputStream = fileInputStream;
                    p043d0.b.b(inputStream);
                    if (fileDescriptor != null) {
                        p043d0.b.a(fileDescriptor);
                    }
                    throw th;
                }
            } else if (this.f27378a != null) {
                fileInputStream = new FileInputStream(this.f27378a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorDup = Os.dup(this.f27379b);
                try {
                    Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = new FileInputStream(fileDescriptorDup);
                } catch (Exception e12) {
                    e10 = e12;
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    p043d0.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        p043d0.b.a(fileDescriptor);
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileDescriptor = fileDescriptorDup;
                    p043d0.b.b(inputStream);
                    if (fileDescriptor != null) {
                        p043d0.b.a(fileDescriptor);
                    }
                    throw th;
                }
            }
            try {
                try {
                    b bVar = new b(fileInputStream);
                    bVar.k(this.f27389l + this.f27393p);
                    byte[] bArr2 = new byte[this.f27390m];
                    bVar.readFully(bArr2);
                    this.f27391n = bArr2;
                    p043d0.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        p043d0.b.a(fileDescriptor);
                    }
                    return bArr2;
                } catch (Exception e13) {
                    e10 = e13;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    p043d0.b.b(fileInputStream);
                    if (fileDescriptor != null) {
                        p043d0.b.a(fileDescriptor);
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = fileInputStream;
                p043d0.b.b(inputStream);
                if (fileDescriptor != null) {
                    p043d0.b.a(fileDescriptor);
                }
                throw th;
            }
        } catch (Exception e14) {
            fileInputStream = null;
            e10 = e14;
            fileDescriptor = null;
        } catch (Throwable th4) {
            th = th4;
            fileDescriptor = null;
        }
    }

    private static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final DataInputStream f27403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f27404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ByteOrder f27405c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f27406d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f27407e;

        b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f27407e = bArr.length;
        }

        public int a() {
            return this.f27407e;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f27403a.available();
        }

        public int b() {
            return this.f27404b;
        }

        public byte[] d() throws IOException {
            byte[] bArrCopyOf = new byte[1024];
            int i10 = 0;
            while (true) {
                if (i10 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                }
                int i11 = this.f27403a.read(bArrCopyOf, i10, bArrCopyOf.length - i10);
                if (i11 == -1) {
                    return Arrays.copyOf(bArrCopyOf, i10);
                }
                i10 += i11;
                this.f27404b += i11;
            }
        }

        public long i() {
            return ((long) readInt()) & 4294967295L;
        }

        public void j(ByteOrder byteOrder) {
            this.f27405c = byteOrder;
        }

        public void k(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                int iSkip = (int) this.f27403a.skip(i12);
                if (iSkip <= 0) {
                    if (this.f27406d == null) {
                        this.f27406d = new byte[8192];
                    }
                    iSkip = this.f27403a.read(this.f27406d, 0, Math.min(8192, i12));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i10 + " bytes.");
                    }
                }
                i11 += iSkip;
            }
            this.f27404b += i11;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() {
            this.f27404b++;
            return this.f27403a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f27404b++;
            return this.f27403a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f27404b++;
            int i10 = this.f27403a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f27404b += 2;
            return this.f27403a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f27404b += i11;
            this.f27403a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f27404b += 4;
            int i10 = this.f27403a.read();
            int i11 = this.f27403a.read();
            int i12 = this.f27403a.read();
            int i13 = this.f27403a.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f27405c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f27405c);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f27404b += 8;
            int i10 = this.f27403a.read();
            int i11 = this.f27403a.read();
            int i12 = this.f27403a.read();
            int i13 = this.f27403a.read();
            int i14 = this.f27403a.read();
            int i15 = this.f27403a.read();
            int i16 = this.f27403a.read();
            int i17 = this.f27403a.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f27405c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f27405c);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f27404b += 2;
            int i10 = this.f27403a.read();
            int i11 = this.f27403a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f27405c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i11 << 8) + i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i10 << 8) + i11);
            }
            throw new IOException("Invalid byte order: " + this.f27405c);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f27404b += 2;
            return this.f27403a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f27404b++;
            return this.f27403a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f27404b += 2;
            int i10 = this.f27403a.read();
            int i11 = this.f27403a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f27405c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f27405c);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f27403a.read(bArr, i10, i11);
            this.f27404b += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f27404b += bArr.length;
            this.f27403a.readFully(bArr);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f27403a = dataInputStream;
            dataInputStream.mark(0);
            this.f27404b = 0;
            this.f27405c = byteOrder;
            this.f27407e = inputStream instanceof b ? ((b) inputStream).a() : -1;
        }
    }

    private static class g extends b {
        g(byte[] bArr) {
            super(bArr);
            this.f27403a.mark(ViewDefaults.NUMBER_OF_LINES);
        }

        public void o(long j10) throws IOException {
            int i10 = this.f27404b;
            if (i10 > j10) {
                this.f27404b = 0;
                this.f27403a.reset();
            } else {
                j10 -= (long) i10;
            }
            k((int) j10);
        }

        g(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f27403a.mark(ViewDefaults.NUMBER_OF_LINES);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f27415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27416c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f27417d;

        e(String str, int i10, int i11) {
            this.f27415b = str;
            this.f27414a = i10;
            this.f27416c = i11;
            this.f27417d = -1;
        }

        boolean a(int i10) {
            int i11;
            int i12 = this.f27416c;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f27417d) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            return (i12 == 12 || i11 == 12) && i10 == 11;
        }

        e(String str, int i10, int i11, int i12) {
            this.f27415b = str;
            this.f27414a = i10;
            this.f27416c = i11;
            this.f27417d = i12;
        }
    }

    public a(InputStream inputStream) {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public a(InputStream inputStream, int i10) {
        e[][] eVarArr = f27361k0;
        this.f27383f = new HashMap[eVarArr.length];
        this.f27384g = new HashSet(eVarArr.length);
        this.f27385h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f27378a = null;
            boolean z10 = i10 == 1;
            this.f27382e = z10;
            if (z10) {
                this.f27380c = null;
                this.f27379b = null;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f27380c = (AssetManager.AssetInputStream) inputStream;
                this.f27379b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (I(fileInputStream.getFD())) {
                    this.f27380c = null;
                    this.f27379b = fileInputStream.getFD();
                } else {
                    this.f27380c = null;
                    this.f27379b = null;
                }
            } else {
                this.f27380c = null;
                this.f27379b = null;
            }
            N(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }

    /* JADX INFO: renamed from: d0.a$a, reason: collision with other inner class name */
    class C0520a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f27400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f27401b;

        C0520a(g gVar) {
            this.f27401b = gVar;
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j10, byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f27400a;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.f27401b.available())) {
                        return -1;
                    }
                    this.f27401b.o(j10);
                    this.f27400a = j10;
                }
                if (i11 > this.f27401b.available()) {
                    i11 = this.f27401b.available();
                }
                int i12 = this.f27401b.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f27400a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f27400a = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
