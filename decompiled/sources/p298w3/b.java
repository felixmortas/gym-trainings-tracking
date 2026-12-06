package p298w3;

import android.util.Log;
import com.revenuecat.purchases.common.Constants;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f37441c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f37442a = "unknown";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37443b = 5;

    private b() {
    }

    public static b h() {
        return f37441c;
    }

    private static String j(Throwable th) {
        return th == null ? "" : Log.getStackTraceString(th);
    }

    private String k(String str) {
        if (this.f37442a == null) {
            return str;
        }
        return this.f37442a + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + str;
    }

    private void l(int i10, String str, String str2) {
        Log.println(i10, k(str), str2);
    }

    private void m(int i10, String str, String str2, Throwable th) {
        Log.println(i10, k(str), i(str2, th));
    }

    @Override // p298w3.c
    public void a(String str, String str2, Throwable th) {
        m(3, str, str2, th);
    }

    @Override // p298w3.c
    public void b(String str, String str2, Throwable th) {
        m(5, str, str2, th);
    }

    @Override // p298w3.c
    public void c(String str, String str2) {
        l(6, str, str2);
    }

    @Override // p298w3.c
    public void d(String str, String str2) {
        l(3, str, str2);
    }

    @Override // p298w3.c
    public void e(String str, String str2, Throwable th) {
        m(6, str, str2, th);
    }

    @Override // p298w3.c
    public void f(String str, String str2, Throwable th) {
        m(6, str, str2, th);
    }

    @Override // p298w3.c
    public boolean g(int i10) {
        return this.f37443b <= i10;
    }

    @Override // p298w3.c
    public void i(String str, String str2) {
        l(4, str, str2);
    }

    @Override // p298w3.c
    public void v(String str, String str2) {
        l(2, str, str2);
    }

    @Override // p298w3.c
    public void w(String str, String str2) {
        l(5, str, str2);
    }

    private static String i(String str, Throwable th) {
        return str + '\n' + j(th);
    }

    @Override // p298w3.c
    public void e(String str, String str2) {
        l(6, str, str2);
    }
}
