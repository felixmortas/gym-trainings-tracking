package A2;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class n implements p323y2.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p323y2.f f406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p323y2.i f408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f409j;

    n(Object obj, p323y2.f fVar, int i10, int i11, Map map, Class cls, Class cls2, p323y2.i iVar) {
        this.f401b = S2.k.d(obj);
        this.f406g = (p323y2.f) S2.k.e(fVar, "Signature must not be null");
        this.f402c = i10;
        this.f403d = i11;
        this.f407h = (Map) S2.k.d(map);
        this.f404e = (Class) S2.k.e(cls, "Resource class must not be null");
        this.f405f = (Class) S2.k.e(cls2, "Transcode class must not be null");
        this.f408i = (p323y2.i) S2.k.d(iVar);
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f401b.equals(nVar.f401b) && this.f406g.equals(nVar.f406g) && this.f403d == nVar.f403d && this.f402c == nVar.f402c && this.f407h.equals(nVar.f407h) && this.f404e.equals(nVar.f404e) && this.f405f.equals(nVar.f405f) && this.f408i.equals(nVar.f408i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p323y2.f
    public int hashCode() {
        if (this.f409j == 0) {
            int iHashCode = this.f401b.hashCode();
            this.f409j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f406g.hashCode()) * 31) + this.f402c) * 31) + this.f403d;
            this.f409j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f407h.hashCode();
            this.f409j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f404e.hashCode();
            this.f409j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f405f.hashCode();
            this.f409j = iHashCode5;
            this.f409j = (iHashCode5 * 31) + this.f408i.hashCode();
        }
        return this.f409j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f401b + ", width=" + this.f402c + ", height=" + this.f403d + ", resourceClass=" + this.f404e + ", transcodeClass=" + this.f405f + ", signature=" + this.f406g + ", hashCode=" + this.f409j + ", transformations=" + this.f407h + ", options=" + this.f408i + '}';
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
