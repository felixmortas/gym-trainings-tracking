package J;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f3673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3674e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f3675f;

    public e(String str, String str2, String str3, List list) {
        this.f3670a = (String) L.g.g(str);
        this.f3671b = (String) L.g.g(str2);
        this.f3672c = (String) L.g.g(str3);
        this.f3673d = (List) L.g.g(list);
        this.f3675f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f3673d;
    }

    public int c() {
        return this.f3674e;
    }

    String d() {
        return this.f3675f;
    }

    public String e() {
        return this.f3670a;
    }

    public String f() {
        return this.f3671b;
    }

    public String g() {
        return this.f3672c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f3670a + ", mProviderPackage: " + this.f3671b + ", mQuery: " + this.f3672c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f3673d.size(); i10++) {
            sb2.append(" [");
            List list = (List) this.f3673d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f3674e);
        return sb2.toString();
    }
}
