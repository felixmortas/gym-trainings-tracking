package nc;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public enum A {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f32627b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32635a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final A a(String protocol) throws IOException {
            kotlin.jvm.internal.q.g(protocol, "protocol");
            A a10 = A.HTTP_1_0;
            if (kotlin.jvm.internal.q.b(protocol, a10.f32635a)) {
                return a10;
            }
            A a11 = A.HTTP_1_1;
            if (kotlin.jvm.internal.q.b(protocol, a11.f32635a)) {
                return a11;
            }
            A a12 = A.H2_PRIOR_KNOWLEDGE;
            if (kotlin.jvm.internal.q.b(protocol, a12.f32635a)) {
                return a12;
            }
            A a13 = A.HTTP_2;
            if (kotlin.jvm.internal.q.b(protocol, a13.f32635a)) {
                return a13;
            }
            A a14 = A.SPDY_3;
            if (kotlin.jvm.internal.q.b(protocol, a14.f32635a)) {
                return a14;
            }
            A a15 = A.QUIC;
            if (kotlin.jvm.internal.q.b(protocol, a15.f32635a)) {
                return a15;
            }
            throw new IOException("Unexpected protocol: " + protocol);
        }

        private a() {
        }
    }

    A(String str) {
        this.f32635a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f32635a;
    }
}
