package com.google.firebase.messaging;

import S5.AbstractC0905q;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p197o6.AbstractC2263i;

/* JADX INFO: loaded from: classes2.dex */
public class F implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f23412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Future f23413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AbstractC2263i f23414c;

    private F(URL url) {
        this.f23412a = url;
    }

    public static /* synthetic */ void a(F f10, p197o6.j jVar) {
        f10.getClass();
        try {
            jVar.c(f10.b());
        } catch (Exception e10) {
            jVar.b(e10);
        }
    }

    private byte[] d() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.f23412a.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrD = AbstractC1772b.d(AbstractC1772b.b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + bArrD.length + " bytes from " + this.f23412a);
            }
            if (bArrD.length <= 1048576) {
                return bArrD;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static F i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new F(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    public Bitmap b() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.f23412a);
        }
        byte[] bArrD = d();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrD, 0, bArrD.length);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.f23412a);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.f23412a);
        }
        return bitmapDecodeByteArray;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f23413b.cancel(true);
    }

    public AbstractC2263i j() {
        return (AbstractC2263i) AbstractC0905q.l(this.f23414c);
    }

    public void k(ExecutorService executorService) {
        final p197o6.j jVar = new p197o6.j();
        this.f23413b = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.E
            @Override // java.lang.Runnable
            public final void run() {
                F.a(this.f23410a, jVar);
            }
        });
        this.f23414c = jVar.a();
    }
}
