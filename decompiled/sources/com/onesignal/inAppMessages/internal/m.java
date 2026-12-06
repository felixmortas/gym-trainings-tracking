package com.onesignal.inAppMessages.internal;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f24719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f24721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f24722e;

    public enum a {
        TIME_SINCE_LAST_IN_APP("min_time_since"),
        SESSION_TIME("session_time"),
        CUSTOM("custom"),
        UNKNOWN("unknown");

        private final String value;
        private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
        public static final C0429a Companion = new C0429a(null);

        /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.m$a$a, reason: collision with other inner class name */
        public static final class C0429a {
            public /* synthetic */ C0429a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(String str) {
                for (a aVar : a.values()) {
                    if (Rb.m.x(aVar.value, str, true)) {
                        return aVar;
                    }
                }
                return a.UNKNOWN;
            }

            private C0429a() {
            }
        }

        a(String str) {
            this.value = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    public enum b {
        GREATER_THAN("greater"),
        LESS_THAN("less"),
        EQUAL_TO("equal"),
        NOT_EQUAL_TO("not_equal"),
        LESS_THAN_OR_EQUAL_TO("less_or_equal"),
        GREATER_THAN_OR_EQUAL_TO("greater_or_equal"),
        EXISTS("exists"),
        NOT_EXISTS("not_exists"),
        CONTAINS("in");

        private final String text;
        private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
        public static final a Companion = new a(null);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(String str) {
                for (b bVar : b.values()) {
                    if (Rb.m.x(bVar.text, str, true)) {
                        return bVar;
                    }
                }
                return b.EQUAL_TO;
            }

            private a() {
            }
        }

        b(String str) {
            this.text = str;
        }

        public final boolean c() {
            return this == EQUAL_TO || this == NOT_EQUAL_TO;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.text;
        }
    }

    public m(JSONObject json) throws JSONException {
        q.g(json, "json");
        String string = json.getString("id");
        q.f(string, "getString(...)");
        this.f24718a = string;
        this.f24719b = a.Companion.a(json.getString("kind"));
        this.f24720c = json.optString("property", null);
        this.f24721d = b.Companion.a(json.getString("operator"));
        this.f24722e = json.opt("value");
    }

    public final a a() {
        return this.f24719b;
    }

    public final b b() {
        return this.f24721d;
    }

    public final String c() {
        return this.f24720c;
    }

    public final String d() {
        return this.f24718a;
    }

    public final Object e() {
        return this.f24722e;
    }

    public String toString() {
        return "Trigger{triggerId='" + this.f24718a + "', kind=" + this.f24719b + ", property='" + this.f24720c + "', operatorType=" + this.f24721d + ", value=" + this.f24722e + '}';
    }
}
