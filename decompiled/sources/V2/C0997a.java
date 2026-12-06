package V2;

import com.facebook.C1378a;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: V2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0997a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0175a f8648c = new C0175a(null);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8650b;

    /* JADX INFO: renamed from: V2.a$a, reason: collision with other inner class name */
    public static final class C0175a {
        public /* synthetic */ C0175a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0175a() {
        }
    }

    /* JADX INFO: renamed from: V2.a$b */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0176a f8651c = new C0176a(null);
        private static final long serialVersionUID = -2488473066578201069L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f8653b;

        /* JADX INFO: renamed from: V2.a$b$a, reason: collision with other inner class name */
        public static final class C0176a {
            public /* synthetic */ C0176a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0176a() {
            }
        }

        public b(String str, String appId) {
            kotlin.jvm.internal.q.g(appId, "appId");
            this.f8652a = str;
            this.f8653b = appId;
        }

        private final Object readResolve() {
            return new C0997a(this.f8652a, this.f8653b);
        }
    }

    public C0997a(String str, String applicationId) {
        kotlin.jvm.internal.q.g(applicationId, "applicationId");
        this.f8649a = applicationId;
        this.f8650b = p286v4.Y.e0(str) ? null : str;
    }

    private final Object writeReplace() {
        return new b(null, this.f8649a);
    }

    public final String a() {
        return this.f8650b;
    }

    public final String b() {
        return this.f8649a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0997a)) {
            return false;
        }
        C0997a c0997a = (C0997a) obj;
        return p286v4.Y.e(c0997a.f8650b, this.f8650b) && p286v4.Y.e(c0997a.f8649a, this.f8649a);
    }

    public int hashCode() {
        String str = this.f8650b;
        return (str != null ? str.hashCode() : 0) ^ this.f8649a.hashCode();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0997a(C1378a accessToken) {
        this(accessToken.E(), com.facebook.M.n());
        kotlin.jvm.internal.q.g(accessToken, "accessToken");
    }
}
