package L5;

import R5.C0861n;
import S5.AbstractC0905q;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final V5.a f4532c = new V5.a("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0861n f4534b = new C0861n(null);

    public f(String str) {
        this.f4533a = AbstractC0905q.f(str);
    }

    public static Q5.h a(String str) {
        if (str == null) {
            return Q5.i.a(new Status(4), null);
        }
        f fVar = new f(str);
        new Thread(fVar).start();
        return fVar.f4534b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Status status = Status.f20847h;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f4533a).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f20845f;
            } else {
                f4532c.b("Unable to revoke access!", new Object[0]);
            }
            f4532c.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e10) {
            f4532c.b("IOException when revoking access: ".concat(String.valueOf(e10.toString())), new Object[0]);
        } catch (Exception e11) {
            f4532c.b("Exception when revoking access: ".concat(String.valueOf(e11.toString())), new Object[0]);
        }
        this.f4534b.i(status);
    }
}
