package M7;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4754c;

    public a() {
        this(null, null, null, 7, null);
    }

    public final String a() {
        return this.f4754c;
    }

    public final String b() {
        return this.f4753b;
    }

    public final String c() {
        return this.f4752a;
    }

    public a(String str, String str2, String str3) {
        this.f4752a = str;
        this.f4753b = str2;
        this.f4754c = str3;
    }

    public /* synthetic */ a(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
