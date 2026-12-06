package Ob;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends e implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5601e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g f5602f = new g(1, 0);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return g.f5602f;
        }

        private a() {
        }
    }

    public g(int i10, int i11) {
        super(i10, i11, 1);
    }

    public boolean contains(int i10) {
        return e() <= i10 && i10 <= f();
    }

    @Override // Ob.e
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        if (isEmpty() && ((g) obj).isEmpty()) {
            return true;
        }
        g gVar = (g) obj;
        return e() == gVar.e() && f() == gVar.f();
    }

    @Override // Ob.e
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (e() * 31) + f();
    }

    @Override // Ob.e, Ob.d
    public boolean isEmpty() {
        return e() > f();
    }

    @Override // Ob.d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Integer c() {
        return Integer.valueOf(f());
    }

    @Override // Ob.d
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Integer b() {
        return Integer.valueOf(e());
    }

    @Override // Ob.e
    public String toString() {
        return e() + ".." + f();
    }
}
