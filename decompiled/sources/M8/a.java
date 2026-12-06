package M8;

import Ab.d;
import com.onesignal.user.internal.subscriptions.f;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: M8.a$a, reason: collision with other inner class name */
    public static final class C0101a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f4787b;

        public C0101a(String str, f status) {
            q.g(status, "status");
            this.f4786a = str;
            this.f4787b = status;
        }

        public final String a() {
            return this.f4786a;
        }

        public final f b() {
            return this.f4787b;
        }
    }

    Object b(d dVar);
}
