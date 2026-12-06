package p162la;

import Ya.e;
import java.time.Duration;
import java.util.Collection;
import p068eb.f;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p175ma.a f31900c = new p175ma.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Duration f31901d = Duration.ofSeconds(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p188na.b f31902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p175ma.a f31903b;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Ba.a.InterfaceC0016a f31904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p175ma.a f31905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Duration f31906c;

        public a a() {
            return new a(new p188na.b(this.f31904a, this.f31905b, this.f31906c), this.f31905b);
        }

        private b(Ba.a.InterfaceC0016a interfaceC0016a) {
            this.f31905b = a.f31900c;
            this.f31906c = a.f31901d;
            this.f31904a = interfaceC0016a;
        }
    }

    public static b d(Ba.a.InterfaceC0016a interfaceC0016a) {
        return new b(interfaceC0016a);
    }

    @Override // p068eb.f
    public e D(Collection collection) {
        return this.f31902a.a(collection);
    }

    @Override // p068eb.f
    public e shutdown() {
        this.f31903b.a();
        return e.l();
    }

    private a(p188na.b bVar, p175ma.a aVar) {
        this.f31902a = bVar;
        this.f31903b = aVar;
    }
}
