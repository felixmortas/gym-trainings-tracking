package p012ab;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    static class b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Map f10363c = new ConcurrentHashMap();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile String f10365b;

        b(String str) {
            super();
            this.f10365b = null;
            this.f10364a = str;
        }

        public static /* synthetic */ AtomicInteger d(String str) {
            return new AtomicInteger(0);
        }

        @Override // p012ab.d
        public String b() {
            if (this.f10365b == null) {
                synchronized (this) {
                    try {
                        if (this.f10365b == null) {
                            this.f10365b = this.f10364a + "/" + ((AtomicInteger) f10363c.computeIfAbsent(this.f10364a, new Function() { // from class: ab.e
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return d.b.d((String) obj);
                                }
                            })).getAndIncrement();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f10365b;
        }

        @Override // p012ab.d
        public String c() {
            return this.f10364a;
        }
    }

    public static B a(B.a aVar) {
        return new B(aVar);
    }

    public abstract String b();

    public abstract String c();

    private d() {
    }
}
