package com.facebook;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public class U extends AsyncTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f19311d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f19312e = U.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f19313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V f19314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Exception f19315c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public U(HttpURLConnection httpURLConnection, V requests) {
        kotlin.jvm.internal.q.g(requests, "requests");
        this.f19313a = httpURLConnection;
        this.f19314b = requests;
    }

    public List a(Void... params) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                kotlin.jvm.internal.q.g(params, "params");
                try {
                    HttpURLConnection httpURLConnection = this.f19313a;
                    return httpURLConnection == null ? this.f19314b.g() : Q.f19280n.o(httpURLConnection, this.f19314b);
                } catch (Exception e10) {
                    this.f19315c = e10;
                    return null;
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

    protected void b(List result) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (A4.a.c(this)) {
                return;
            }
            try {
                kotlin.jvm.internal.q.g(result, "result");
                super.onPostExecute(result);
                Exception exc = this.f19315c;
                if (exc != null) {
                    String str = f19312e;
                    kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                    String str2 = String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                    kotlin.jvm.internal.q.f(str2, "format(format, *args)");
                    p286v4.Y.l0(str, str2);
                    return;
                }
                return;
            } catch (Throwable th) {
                A4.a.b(th, this);
                return;
            }
            A4.a.b(th, this);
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
                return a((Void[]) objArr);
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
                b((List) obj);
            } catch (Throwable th) {
                A4.a.b(th, this);
            }
        } catch (Throwable th2) {
            A4.a.b(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (A4.a.c(this)) {
                return;
            }
            try {
                super.onPreExecute();
                if (M.G()) {
                    String str = f19312e;
                    kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                    String str2 = String.format("execute async task: %s", Arrays.copyOf(new Object[]{this}, 1));
                    kotlin.jvm.internal.q.f(str2, "format(format, *args)");
                    p286v4.Y.l0(str, str2);
                }
                if (this.f19314b.p() == null) {
                    this.f19314b.C(Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper()));
                    return;
                }
                return;
            } catch (Throwable th) {
                A4.a.b(th, this);
                return;
            }
            A4.a.b(th, this);
        } catch (Throwable th2) {
            A4.a.b(th2, this);
        }
    }

    public String toString() {
        String str = "{RequestAsyncTask:  connection: " + this.f19313a + ", requests: " + this.f19314b + "}";
        kotlin.jvm.internal.q.f(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public U(V requests) {
        this(null, requests);
        kotlin.jvm.internal.q.g(requests, "requests");
    }
}
