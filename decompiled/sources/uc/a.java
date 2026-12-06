package uc;

import Cc.InterfaceC0716g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.t;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0637a f36264c = new C0637a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0716g f36265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f36266b;

    /* JADX INFO: renamed from: uc.a$a, reason: collision with other inner class name */
    public static final class C0637a {
        public /* synthetic */ C0637a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0637a() {
        }
    }

    public a(InterfaceC0716g source) {
        q.g(source, "source");
        this.f36265a = source;
        this.f36266b = 262144L;
    }

    public final t a() {
        t.a aVar = new t.a();
        while (true) {
            String strB = b();
            if (strB.length() == 0) {
                return aVar.e();
            }
            aVar.b(strB);
        }
    }

    public final String b() {
        String strG = this.f36265a.G(this.f36266b);
        this.f36266b -= (long) strG.length();
        return strG;
    }
}
