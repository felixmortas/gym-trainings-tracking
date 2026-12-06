package vc;

import Cc.C0717h;
import com.revenuecat.purchases.common.Constants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f36922d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0717h f36923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0717h f36924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0717h f36925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0717h f36926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0717h f36927i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0717h f36928j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0717h f36929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0717h f36930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36931c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        C0717h.a aVar = C0717h.f1452d;
        f36923e = aVar.d(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
        f36924f = aVar.d(":status");
        f36925g = aVar.d(":method");
        f36926h = aVar.d(":path");
        f36927i = aVar.d(":scheme");
        f36928j = aVar.d(":authority");
    }

    public c(C0717h name, C0717h value) {
        q.g(name, "name");
        q.g(value, "value");
        this.f36929a = name;
        this.f36930b = value;
        this.f36931c = name.H() + 32 + value.H();
    }

    public final C0717h a() {
        return this.f36929a;
    }

    public final C0717h b() {
        return this.f36930b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return q.b(this.f36929a, cVar.f36929a) && q.b(this.f36930b, cVar.f36930b);
    }

    public int hashCode() {
        return (this.f36929a.hashCode() * 31) + this.f36930b.hashCode();
    }

    public String toString() {
        return this.f36929a.N() + ": " + this.f36930b.N();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(String name, String value) {
        q.g(name, "name");
        q.g(value, "value");
        C0717h.a aVar = C0717h.f1452d;
        this(aVar.d(name), aVar.d(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(C0717h name, String value) {
        this(name, C0717h.f1452d.d(value));
        q.g(name, "name");
        q.g(value, "value");
    }
}
