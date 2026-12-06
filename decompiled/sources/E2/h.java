package E2;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h implements p323y2.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f1901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f1902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f1905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f1906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1907h;

    public h(URL url) {
        this(url, i.f1909b);
    }

    private byte[] b() {
        if (this.f1906g == null) {
            this.f1906g = a().getBytes(p323y2.f.f38851a);
        }
        return this.f1906g;
    }

    private String d() {
        if (TextUtils.isEmpty(this.f1904e)) {
            String string = this.f1903d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) S2.k.d(this.f1902c)).toString();
            }
            this.f1904e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f1904e;
    }

    private URL e() {
        if (this.f1905f == null) {
            this.f1905f = new URL(d());
        }
        return this.f1905f;
    }

    public String a() {
        String str = this.f1903d;
        return str != null ? str : ((URL) S2.k.d(this.f1902c)).toString();
    }

    public Map c() {
        return this.f1901b.a();
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (a().equals(hVar.a()) && this.f1901b.equals(hVar.f1901b)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return d();
    }

    public URL g() {
        return e();
    }

    @Override // p323y2.f
    public int hashCode() {
        if (this.f1907h == 0) {
            int iHashCode = a().hashCode();
            this.f1907h = iHashCode;
            this.f1907h = (iHashCode * 31) + this.f1901b.hashCode();
        }
        return this.f1907h;
    }

    public String toString() {
        return a();
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(b());
    }

    public h(String str) {
        this(str, i.f1909b);
    }

    public h(URL url, i iVar) {
        this.f1902c = (URL) S2.k.d(url);
        this.f1903d = null;
        this.f1901b = (i) S2.k.d(iVar);
    }

    public h(String str, i iVar) {
        this.f1902c = null;
        this.f1903d = S2.k.b(str);
        this.f1901b = (i) S2.k.d(iVar);
    }
}
