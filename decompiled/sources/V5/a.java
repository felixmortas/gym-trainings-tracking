package V5;

import S5.C0898j;
import android.util.Log;
import com.amazon.a.a.o.b.f;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0898j f8740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8741d;

    public a(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(f.f17904a);
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            string = sb2.toString();
        }
        this.f8739b = string;
        this.f8738a = str;
        this.f8740c = new C0898j(str);
        int i10 = 2;
        while (i10 <= 7 && !Log.isLoggable(this.f8738a, i10)) {
            i10++;
        }
        this.f8741d = i10;
    }

    public void a(String str, Object... objArr) {
        if (d(3)) {
            Log.d(this.f8738a, c(str, objArr));
        }
    }

    public void b(String str, Object... objArr) {
        Log.e(this.f8738a, c(str, objArr));
    }

    protected String c(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f8739b.concat(str);
    }

    public boolean d(int i10) {
        return this.f8741d <= i10;
    }

    public void e(String str, Object... objArr) {
        Log.w(this.f8738a, c(str, objArr));
    }
}
