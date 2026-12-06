package p193o2;

import android.net.Uri;
import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p219q2.b;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f33259e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f33260f = "language";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f33261g = "title";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f33262h = "uri";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f33263i = "type";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f33264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f33265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f33266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f33267d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return g.f33260f;
        }

        public final String b() {
            return g.f33261g;
        }

        public final String c() {
            return g.f33263i;
        }

        public final String d() {
            return g.f33262h;
        }

        public final g e(ReadableMap readableMap) {
            g gVar = new g();
            if (readableMap == null) {
                return gVar;
            }
            gVar.i(b.g(readableMap, a()));
            gVar.j(b.h(readableMap, b(), ""));
            gVar.l(Uri.parse(b.h(readableMap, d(), "")));
            gVar.k(b.h(readableMap, c(), ""));
            return gVar;
        }

        private a() {
        }
    }

    public g() {
        Uri EMPTY = Uri.EMPTY;
        q.f(EMPTY, "EMPTY");
        this.f33266c = EMPTY;
    }

    public final String e() {
        return this.f33264a;
    }

    public final String f() {
        return this.f33265b;
    }

    public final String g() {
        return this.f33267d;
    }

    public final Uri h() {
        return this.f33266c;
    }

    public final void i(String str) {
        this.f33264a = str;
    }

    public final void j(String str) {
        this.f33265b = str;
    }

    public final void k(String str) {
        this.f33267d = str;
    }

    public final void l(Uri uri) {
        q.g(uri, "<set-?>");
        this.f33266c = uri;
    }
}
