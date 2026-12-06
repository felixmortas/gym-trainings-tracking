package S3;

import java.util.Arrays;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f6944a = a.BITMAP_ONLY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6945b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f6946c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6947d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6948e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6949f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6950g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6951h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6952i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6953j = false;

    public enum a {
        OVERLAY_COLOR,
        BITMAP_ONLY
    }

    public static e a(float f10) {
        return new e().p(f10);
    }

    private float[] e() {
        if (this.f6946c == null) {
            this.f6946c = new float[8];
        }
        return this.f6946c;
    }

    public int b() {
        return this.f6949f;
    }

    public float c() {
        return this.f6948e;
    }

    public float[] d() {
        return this.f6946c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f6945b == eVar.f6945b && this.f6947d == eVar.f6947d && Float.compare(eVar.f6948e, this.f6948e) == 0 && this.f6949f == eVar.f6949f && Float.compare(eVar.f6950g, this.f6950g) == 0 && this.f6944a == eVar.f6944a && this.f6951h == eVar.f6951h && this.f6952i == eVar.f6952i) {
            return Arrays.equals(this.f6946c, eVar.f6946c);
        }
        return false;
    }

    public int f() {
        return this.f6947d;
    }

    public float g() {
        return this.f6950g;
    }

    public boolean h() {
        return this.f6952i;
    }

    public int hashCode() {
        a aVar = this.f6944a;
        int iHashCode = (((aVar != null ? aVar.hashCode() : 0) * 31) + (this.f6945b ? 1 : 0)) * 31;
        float[] fArr = this.f6946c;
        int iHashCode2 = (((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.f6947d) * 31;
        float f10 = this.f6948e;
        int iFloatToIntBits = (((iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + this.f6949f) * 31;
        float f11 = this.f6950g;
        return ((((iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + (this.f6951h ? 1 : 0)) * 31) + (this.f6952i ? 1 : 0);
    }

    public boolean i() {
        return this.f6953j;
    }

    public boolean j() {
        return this.f6945b;
    }

    public a k() {
        return this.f6944a;
    }

    public boolean l() {
        return this.f6951h;
    }

    public e m(int i10) {
        this.f6949f = i10;
        return this;
    }

    public e n(float f10) {
        k.c(f10 >= 0.0f, "the border width cannot be < 0");
        this.f6948e = f10;
        return this;
    }

    public e o(float f10, float f11, float f12, float f13) {
        float[] fArrE = e();
        fArrE[1] = f10;
        fArrE[0] = f10;
        fArrE[3] = f11;
        fArrE[2] = f11;
        fArrE[5] = f12;
        fArrE[4] = f12;
        fArrE[7] = f13;
        fArrE[6] = f13;
        return this;
    }

    public e p(float f10) {
        Arrays.fill(e(), f10);
        return this;
    }

    public e q(int i10) {
        this.f6947d = i10;
        this.f6944a = a.OVERLAY_COLOR;
        return this;
    }

    public e r(float f10) {
        k.c(f10 >= 0.0f, "the padding cannot be < 0");
        this.f6950g = f10;
        return this;
    }

    public e s(boolean z10) {
        this.f6952i = z10;
        return this;
    }

    public e t(boolean z10) {
        this.f6945b = z10;
        return this;
    }

    public e u(a aVar) {
        this.f6944a = aVar;
        return this;
    }
}
