package W4;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f9034a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f9035b;

    public static abstract class a {
        public abstract a a(String str, int i10);

        public abstract a b(String str, Object obj);

        public abstract void c();
    }

    /* JADX INFO: renamed from: W4.b$b, reason: collision with other inner class name */
    private static final class C0183b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f9036a;

        public C0183b(long j10) {
            this.f9036a = j10;
        }

        @Override // W4.b.a
        public a a(String key, int i10) {
            q.g(key, "key");
            return this;
        }

        @Override // W4.b.a
        public a b(String key, Object value) {
            q.g(key, "key");
            q.g(value, "value");
            return this;
        }

        @Override // W4.b.a
        public void c() {
            W4.a.i(this.f9036a);
        }
    }

    private static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f9037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f9038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f9039c;

        public c(long j10, String sectionName) {
            q.g(sectionName, "sectionName");
            this.f9037a = j10;
            this.f9038b = sectionName;
            this.f9039c = new ArrayList();
        }

        private final void d(String str, String str2) {
            this.f9039c.add(str + ": " + str2);
        }

        @Override // W4.b.a
        public a a(String key, int i10) {
            q.g(key, "key");
            d(key, String.valueOf(i10));
            return this;
        }

        @Override // W4.b.a
        public a b(String key, Object value) {
            q.g(key, "key");
            q.g(value, "value");
            d(key, value.toString());
            return this;
        }

        @Override // W4.b.a
        public void c() {
            String str;
            long j10 = this.f9037a;
            String str2 = this.f9038b;
            if (!b.f9035b || this.f9039c.isEmpty()) {
                str = "";
            } else {
                str = " (" + W4.c.a(", ", this.f9039c) + ")";
            }
            W4.a.c(j10, str2 + str);
        }
    }

    private b() {
    }

    public static final a a(long j10, String sectionName) {
        q.g(sectionName, "sectionName");
        return new c(j10, sectionName);
    }

    public static final a b(long j10) {
        return new C0183b(j10);
    }
}
