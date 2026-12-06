package F4;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public enum H {
    FACEBOOK("facebook"),
    INSTAGRAM("instagram");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2340b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2344a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final H a(String str) {
            for (H h10 : H.values()) {
                if (kotlin.jvm.internal.q.b(h10.toString(), str)) {
                    return h10;
                }
            }
            return H.FACEBOOK;
        }

        private a() {
        }
    }

    H(String str) {
        this.f2344a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f2344a;
    }
}
