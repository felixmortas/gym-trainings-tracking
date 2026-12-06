package p191o0;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: o0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2250k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a[] f33151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f33152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f33153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f33154e;

    /* JADX INFO: renamed from: o0.k$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f33155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f33156b;

        private a(String str, int i10) {
            this.f33155a = str;
            this.f33156b = i10;
        }

        public static a a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35722, iArr, 0);
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i10, i11, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, C2250k.h(bArr));
            return new a(str, C2250k.f(i10, str));
        }
    }

    /* JADX INFO: renamed from: o0.k$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f33157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f33158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f33159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f33160d = new float[16];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f33161e = new int[4];

        private b(String str, int i10, int i11) {
            this.f33157a = str;
            this.f33158b = i10;
            this.f33159c = i11;
        }

        public static b a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveUniform(i10, i11, i12, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, C2250k.h(bArr));
            return new b(str, C2250k.i(i10, str), iArr2[0]);
        }
    }

    public C2250k(String str, String str2) throws AbstractC2251l.a {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f33150a = iGlCreateProgram;
        AbstractC2251l.b();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        AbstractC2251l.c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f33153d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f33151b = new a[iArr2[0]];
        for (int i10 = 0; i10 < iArr2[0]; i10++) {
            a aVarA = a.a(this.f33150a, i10);
            this.f33151b[i10] = aVarA;
            this.f33153d.put(aVarA.f33155a, aVarA);
        }
        this.f33154e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f33150a, 35718, iArr3, 0);
        this.f33152c = new b[iArr3[0]];
        for (int i11 = 0; i11 < iArr3[0]; i11++) {
            b bVarA = b.a(this.f33150a, i11);
            this.f33152c[i11] = bVarA;
            this.f33154e.put(bVarA.f33157a, bVarA);
        }
        AbstractC2251l.b();
    }

    private static void d(int i10, int i11, String str) throws AbstractC2251l.a {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        AbstractC2251l.c(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        AbstractC2251l.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    private int g(String str) {
        return f(this.f33150a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == 0) {
                return i10;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    public int e(String str) throws AbstractC2251l.a {
        int iG = g(str);
        GLES20.glEnableVertexAttribArray(iG);
        AbstractC2251l.b();
        return iG;
    }

    public int j(String str) {
        return i(this.f33150a, str);
    }
}
