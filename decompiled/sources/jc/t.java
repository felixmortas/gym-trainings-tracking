package jc;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends y {
    public static final t INSTANCE = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f30619a = "null";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ Lazy f30620b = p293vb.k.b(p293vb.n.PUBLICATION, a.f30621a);

    static final class a extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30621a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final p069ec.b invoke() {
            return u.f30622a;
        }
    }

    private t() {
        super(null);
    }

    private final /* synthetic */ p069ec.b e() {
        return (p069ec.b) f30620b.getValue();
    }

    @Override // jc.y
    public String b() {
        return f30619a;
    }

    @Override // jc.y
    public boolean c() {
        return false;
    }

    public final p069ec.b serializer() {
        return e();
    }
}
