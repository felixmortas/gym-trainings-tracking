package X2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public enum a {
    MOBILE_APP_INSTALL,
    CUSTOM,
    OTHER;


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0194a f9325a = new C0194a(null);

    /* JADX INFO: renamed from: X2.a$a, reason: collision with other inner class name */
    public static final class C0194a {
        public /* synthetic */ C0194a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(String rawValue) {
            q.g(rawValue, "rawValue");
            if (q.b(rawValue, "MOBILE_APP_INSTALL")) {
                return a.MOBILE_APP_INSTALL;
            }
            return q.b(rawValue, "CUSTOM_APP_EVENTS") ? a.CUSTOM : a.OTHER;
        }

        private C0194a() {
        }
    }
}
