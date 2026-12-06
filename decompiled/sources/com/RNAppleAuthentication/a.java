package com.RNAppleAuthentication;

import io.sentry.protocol.SentryThread;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f17276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f17277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f17278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f17279g;

    /* JADX INFO: renamed from: com.RNAppleAuthentication.a$a, reason: collision with other inner class name */
    public static final class C0319a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f17280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f17282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f17283d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f17284e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f17285f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f17286g;

        public final a a() {
            String str = this.f17280a;
            String str2 = null;
            if (str == null) {
                q.v("clientId");
                str = null;
            }
            String str3 = this.f17281b;
            if (str3 == null) {
                q.v("redirectUri");
                str3 = null;
            }
            String str4 = this.f17282c;
            if (str4 == null) {
                q.v("scope");
                str4 = null;
            }
            String str5 = this.f17283d;
            if (str5 == null) {
                q.v("responseType");
                str5 = null;
            }
            String str6 = this.f17284e;
            if (str6 == null) {
                q.v(SentryThread.JsonKeys.STATE);
                str6 = null;
            }
            String str7 = this.f17285f;
            if (str7 == null) {
                q.v("rawNonce");
                str7 = null;
            }
            String str8 = this.f17286g;
            if (str8 == null) {
                q.v("nonce");
            } else {
                str2 = str8;
            }
            return new a(str, str3, str4, str5, str6, str7, str2, null);
        }

        public final C0319a b(String clientId) {
            q.g(clientId, "clientId");
            this.f17280a = clientId;
            return this;
        }

        public final C0319a c(String nonce) {
            q.g(nonce, "nonce");
            this.f17286g = nonce;
            return this;
        }

        public final C0319a d(String rawNonce) {
            q.g(rawNonce, "rawNonce");
            this.f17285f = rawNonce;
            return this;
        }

        public final C0319a e(String redirectUri) {
            q.g(redirectUri, "redirectUri");
            this.f17281b = redirectUri;
            return this;
        }

        public final C0319a f(b type) {
            q.g(type, "type");
            this.f17283d = type.b();
            return this;
        }

        public final C0319a g(c scope) {
            q.g(scope, "scope");
            this.f17282c = scope.b();
            return this;
        }

        public final C0319a h(String state) {
            q.g(state, "state");
            this.f17284e = state;
            return this;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f17287a = new C0321b("CODE", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f17288b = new c("ID_TOKEN", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f17289c = new C0320a("ALL", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ b[] f17290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f17291e;

        /* JADX INFO: renamed from: com.RNAppleAuthentication.a$b$a, reason: collision with other inner class name */
        static final class C0320a extends b {
            C0320a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.RNAppleAuthentication.a.b
            public String b() {
                return "code id_token";
            }
        }

        /* JADX INFO: renamed from: com.RNAppleAuthentication.a$b$b, reason: collision with other inner class name */
        static final class C0321b extends b {
            C0321b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.RNAppleAuthentication.a.b
            public String b() {
                return "code";
            }
        }

        static final class c extends b {
            c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.RNAppleAuthentication.a.b
            public String b() {
                return "id_token";
            }
        }

        static {
            b[] bVarArrA = a();
            f17290d = bVarArrA;
            f17291e = Cb.a.a(bVarArrA);
        }

        public /* synthetic */ b(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f17287a, f17288b, f17289c};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f17290d.clone();
        }

        public abstract String b();

        private b(String str, int i10) {
            super(str, i10);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f17292a = new C0323c("NAME", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f17293b = new b("EMAIL", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f17294c = new C0322a("ALL", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ c[] f17295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f17296e;

        /* JADX INFO: renamed from: com.RNAppleAuthentication.a$c$a, reason: collision with other inner class name */
        static final class C0322a extends c {
            C0322a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.RNAppleAuthentication.a.c
            public String b() {
                return "name email";
            }
        }

        static final class b extends c {
            b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.RNAppleAuthentication.a.c
            public String b() {
                return "email";
            }
        }

        /* JADX INFO: renamed from: com.RNAppleAuthentication.a$c$c, reason: collision with other inner class name */
        static final class C0323c extends c {
            C0323c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.RNAppleAuthentication.a.c
            public String b() {
                return "name";
            }
        }

        static {
            c[] cVarArrA = a();
            f17295d = cVarArrA;
            f17296e = Cb.a.a(cVarArrA);
        }

        public /* synthetic */ c(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{f17292a, f17293b, f17294c};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f17295d.clone();
        }

        public abstract String b();

        private c(String str, int i10) {
            super(str, i10);
        }
    }

    public /* synthetic */ a(String str, String str2, String str3, String str4, String str5, String str6, String str7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7);
    }

    public final String a() {
        return this.f17273a;
    }

    public final String b() {
        return this.f17279g;
    }

    public final String c() {
        return this.f17278f;
    }

    public final String d() {
        return this.f17274b;
    }

    public final String e() {
        return this.f17276d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return q.b(this.f17273a, aVar.f17273a) && q.b(this.f17274b, aVar.f17274b) && q.b(this.f17275c, aVar.f17275c) && q.b(this.f17276d, aVar.f17276d) && q.b(this.f17277e, aVar.f17277e) && q.b(this.f17278f, aVar.f17278f) && q.b(this.f17279g, aVar.f17279g);
    }

    public final String f() {
        return this.f17275c;
    }

    public final String g() {
        return this.f17277e;
    }

    public int hashCode() {
        return (((((((((((this.f17273a.hashCode() * 31) + this.f17274b.hashCode()) * 31) + this.f17275c.hashCode()) * 31) + this.f17276d.hashCode()) * 31) + this.f17277e.hashCode()) * 31) + this.f17278f.hashCode()) * 31) + this.f17279g.hashCode();
    }

    public String toString() {
        return "SignInWithAppleConfiguration(clientId=" + this.f17273a + ", redirectUri=" + this.f17274b + ", scope=" + this.f17275c + ", responseType=" + this.f17276d + ", state=" + this.f17277e + ", rawNonce=" + this.f17278f + ", nonce=" + this.f17279g + ")";
    }

    private a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f17273a = str;
        this.f17274b = str2;
        this.f17275c = str3;
        this.f17276d = str4;
        this.f17277e = str5;
        this.f17278f = str6;
        this.f17279g = str7;
    }
}
