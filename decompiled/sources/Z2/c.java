package Z2;

import io.sentry.SentryLockReason;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f10058i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f10064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f10065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f10066h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public enum b {
        ID(1),
        TEXT(2),
        TAG(4),
        DESCRIPTION(8),
        HINT(16);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10073a;

        b(int i10) {
            this.f10073a = i10;
        }

        public final int b() {
            return this.f10073a;
        }
    }

    public c(JSONObject component) throws JSONException {
        q.g(component, "component");
        String string = component.getString(SentryLockReason.JsonKeys.CLASS_NAME);
        q.f(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.f10059a = string;
        this.f10060b = component.optInt("index", -1);
        this.f10061c = component.optInt("id");
        String strOptString = component.optString("text");
        q.f(strOptString, "component.optString(PATH_TEXT_KEY)");
        this.f10062d = strOptString;
        String strOptString2 = component.optString("tag");
        q.f(strOptString2, "component.optString(PATH_TAG_KEY)");
        this.f10063e = strOptString2;
        String strOptString3 = component.optString("description");
        q.f(strOptString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.f10064f = strOptString3;
        String strOptString4 = component.optString("hint");
        q.f(strOptString4, "component.optString(PATH_HINT_KEY)");
        this.f10065g = strOptString4;
        this.f10066h = component.optInt("match_bitmask");
    }

    public final String a() {
        return this.f10059a;
    }

    public final String b() {
        return this.f10064f;
    }

    public final String c() {
        return this.f10065g;
    }

    public final int d() {
        return this.f10061c;
    }

    public final int e() {
        return this.f10060b;
    }

    public final int f() {
        return this.f10066h;
    }

    public final String g() {
        return this.f10063e;
    }

    public final String h() {
        return this.f10062d;
    }
}
