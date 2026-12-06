package Ob;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends h implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5611e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j f5612f = new j(1, 0);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            return j.f5612f;
        }

        private a() {
        }
    }

    public j(long j10, long j11) {
        super(j10, j11, 1L);
    }

    @Override // Ob.h
    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (isEmpty() && ((j) obj).isEmpty()) {
            return true;
        }
        j jVar = (j) obj;
        return e() == jVar.e() && f() == jVar.f();
    }

    @Override // Ob.h
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (e() ^ (e() >>> 32))) + (f() ^ (f() >>> 32)));
    }

    @Override // Ob.h, Ob.d
    public boolean isEmpty() {
        return e() > f();
    }

    @Override // Ob.d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Long c() {
        return Long.valueOf(f());
    }

    @Override // Ob.d
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Long b() {
        return Long.valueOf(e());
    }

    @Override // Ob.h
    public String toString() {
        return e() + ".." + f();
    }
}
