package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class B implements Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final I f13182b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f13183a;

    class a implements I {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.I
        public H a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.I
        public boolean b(Class cls) {
            return false;
        }
    }

    private static class b implements I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private I[] f13184a;

        b(I... iArr) {
            this.f13184a = iArr;
        }

        @Override // androidx.datastore.preferences.protobuf.I
        public H a(Class cls) {
            for (I i10 : this.f13184a) {
                if (i10.b(cls)) {
                    return i10.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.I
        public boolean b(Class cls) {
            for (I i10 : this.f13184a) {
                if (i10.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public B() {
        this(b());
    }

    private static I b() {
        return new b(C1164s.c(), c());
    }

    private static I c() {
        try {
            return (I) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f13182b;
        }
    }

    private static boolean d(H h10) {
        return h10.c() == T.PROTO2;
    }

    private static Y e(Class cls, H h10) {
        if (AbstractC1165t.class.isAssignableFrom(cls)) {
            return d(h10) ? M.Q(cls, h10, Q.b(), A.b(), a0.L(), AbstractC1162p.b(), G.b()) : M.Q(cls, h10, Q.b(), A.b(), a0.L(), null, G.b());
        }
        return d(h10) ? M.Q(cls, h10, Q.a(), A.a(), a0.G(), AbstractC1162p.a(), G.a()) : M.Q(cls, h10, Q.a(), A.a(), a0.H(), null, G.a());
    }

    @Override // androidx.datastore.preferences.protobuf.Z
    public Y a(Class cls) {
        a0.I(cls);
        H hA = this.f13183a.a(cls);
        if (hA.a()) {
            return AbstractC1165t.class.isAssignableFrom(cls) ? N.l(a0.L(), AbstractC1162p.b(), hA.b()) : N.l(a0.G(), AbstractC1162p.a(), hA.b());
        }
        return e(cls, hA);
    }

    private B(I i10) {
        this.f13183a = (I) AbstractC1166u.b(i10, "messageInfoFactory");
    }
}
