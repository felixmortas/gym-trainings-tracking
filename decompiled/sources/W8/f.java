package W8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f9052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Double f9056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Double f9057f;

    public f() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final String a() {
        return this.f9055d;
    }

    public final boolean b() {
        return (this.f9052a == null && this.f9053b == null && this.f9054c == null && this.f9055d == null && this.f9056e == null && this.f9057f == null) ? false : true;
    }

    public final String c() {
        return this.f9053b;
    }

    public final Double d() {
        return this.f9056e;
    }

    public final Double e() {
        return this.f9057f;
    }

    public final Map f() {
        return this.f9052a;
    }

    public final String g() {
        return this.f9054c;
    }

    public f(Map<String, String> map, String str, String str2, String str3, Double d10, Double d11) {
        this.f9052a = map;
        this.f9053b = str;
        this.f9054c = str2;
        this.f9055d = str3;
        this.f9056e = d10;
        this.f9057f = d11;
    }

    public /* synthetic */ f(Map map, String str, String str2, String str3, Double d10, Double d11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : d10, (i10 & 32) != 0 ? null : d11);
    }
}
