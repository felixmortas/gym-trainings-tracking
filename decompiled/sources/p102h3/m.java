package p102h3;

import android.os.AsyncTask;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class m extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f29350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f29351c;

    public interface a {
        void a(File file);
    }

    public m(String uriStr, File destFile, a onSuccess) {
        q.g(uriStr, "uriStr");
        q.g(destFile, "destFile");
        q.g(onSuccess, "onSuccess");
        this.f29349a = uriStr;
        this.f29350b = destFile;
        this.f29351c = onSuccess;
    }

    public Boolean a(String... args) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                q.g(args, "args");
                try {
                    URL url = new URL(this.f29349a);
                    int contentLength = url.openConnection().getContentLength();
                    DataInputStream dataInputStream = new DataInputStream(url.openStream());
                    byte[] bArr = new byte[contentLength];
                    dataInputStream.readFully(bArr);
                    dataInputStream.close();
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.f29350b));
                    dataOutputStream.write(bArr);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    return Boolean.TRUE;
                } catch (Exception unused) {
                    return Boolean.FALSE;
                }
            } catch (Throwable th) {
                A4.a.b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            A4.a.b(th2, this);
            return null;
        }
    }

    protected void b(boolean z10) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (!A4.a.c(this) && z10) {
                try {
                    this.f29351c.a(this.f29350b);
                } catch (Throwable th) {
                    A4.a.b(th, this);
                }
            }
        } catch (Throwable th2) {
            A4.a.b(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                return a((String[]) objArr);
            } catch (Throwable th) {
                A4.a.b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            A4.a.b(th2, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (A4.a.c(this)) {
                return;
            }
            try {
                b(((Boolean) obj).booleanValue());
            } catch (Throwable th) {
                A4.a.b(th, this);
            }
        } catch (Throwable th2) {
            A4.a.b(th2, this);
        }
    }
}
