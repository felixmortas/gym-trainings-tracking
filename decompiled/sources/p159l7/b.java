package p159l7;

import com.google.firebase.messaging.K;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f31881b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p159l7.a f31882a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p159l7.a f31883a = null;

        a() {
        }

        public b a() {
            return new b(this.f31883a);
        }

        public a b(p159l7.a aVar) {
            this.f31883a = aVar;
            return this;
        }
    }

    b(p159l7.a aVar) {
        this.f31882a = aVar;
    }

    public static a b() {
        return new a();
    }

    public p159l7.a a() {
        return this.f31882a;
    }

    public byte[] c() {
        return K.a(this);
    }
}
