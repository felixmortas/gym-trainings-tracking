package p294w;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f37161o = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f37163b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f37167f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f37171j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37164c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f37165d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37166e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37168g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f37169h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f37170i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f37172k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f37173l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f37174m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    HashSet f37175n = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f37171j = aVar;
    }

    static void b() {
        f37161o++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f37173l;
            if (i10 >= i11) {
                b[] bVarArr = this.f37172k;
                if (i11 >= bVarArr.length) {
                    this.f37172k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f37172k;
                int i12 = this.f37173l;
                bVarArr2[i12] = bVar;
                this.f37173l = i12 + 1;
                return;
            }
            if (this.f37172k[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void c(b bVar) {
        int i10 = this.f37173l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f37172k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f37172k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f37173l--;
                return;
            }
            i11++;
        }
    }

    public void d() {
        this.f37163b = null;
        this.f37171j = a.UNKNOWN;
        this.f37166e = 0;
        this.f37164c = -1;
        this.f37165d = -1;
        this.f37167f = 0.0f;
        this.f37168g = false;
        int i10 = this.f37173l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f37172k[i11] = null;
        }
        this.f37173l = 0;
        this.f37174m = 0;
        this.f37162a = false;
        Arrays.fill(this.f37170i, 0.0f);
    }

    public void e(d dVar, float f10) {
        this.f37167f = f10;
        this.f37168g = true;
        int i10 = this.f37173l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f37172k[i11].B(dVar, this, false);
        }
        this.f37173l = 0;
    }

    public void f(a aVar, String str) {
        this.f37171j = aVar;
    }

    public final void g(b bVar) {
        int i10 = this.f37173l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f37172k[i11].C(bVar, false);
        }
        this.f37173l = 0;
    }

    public String toString() {
        if (this.f37163b != null) {
            return "" + this.f37163b;
        }
        return "" + this.f37164c;
    }
}
