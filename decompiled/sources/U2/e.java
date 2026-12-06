package U2;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f7931c = new e(null, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f7932d = new e(a.none, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f7933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f7934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f7935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f7936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f7937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f7938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f7939k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f7940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f7941b;

    public enum a {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    public enum b {
        meet,
        slice
    }

    static {
        a aVar = a.xMidYMid;
        b bVar = b.meet;
        f7933e = new e(aVar, bVar);
        a aVar2 = a.xMinYMin;
        f7934f = new e(aVar2, bVar);
        f7935g = new e(a.xMaxYMax, bVar);
        f7936h = new e(a.xMidYMin, bVar);
        f7937i = new e(a.xMidYMax, bVar);
        b bVar2 = b.slice;
        f7938j = new e(aVar, bVar2);
        f7939k = new e(aVar2, bVar2);
    }

    e(a aVar, b bVar) {
        this.f7940a = aVar;
        this.f7941b = bVar;
    }

    public a a() {
        return this.f7940a;
    }

    public b b() {
        return this.f7941b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f7940a == eVar.f7940a && this.f7941b == eVar.f7941b;
    }

    public String toString() {
        return this.f7940a + " " + this.f7941b;
    }
}
