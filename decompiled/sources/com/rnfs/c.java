package com.rnfs;

import android.os.AsyncTask;
import android.util.Log;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class c extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.rnfs.a f26508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f26509b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f26510c;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                c cVar = c.this;
                cVar.d(cVar.f26508a, c.this.f26510c);
                c.this.f26508a.f26502h.a(c.this.f26510c);
            } catch (Exception e10) {
                c cVar2 = c.this;
                cVar2.f26510c.f26507c = e10;
                cVar2.f26508a.f26502h.a(c.this.f26510c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:86:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e5  */
    public void d(com.rnfs.a aVar, b bVar) throws Throwable {
        HttpURLConnection httpURLConnection;
        BufferedInputStream bufferedInputStream;
        int i10;
        int i11 = 0;
        FileOutputStream fileOutputStream = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) aVar.f26495a.openConnection();
            try {
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = aVar.f26497c.keySetIterator();
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    httpURLConnection2.setRequestProperty(strNextKey, aVar.f26497c.getString(strNextKey));
                }
                httpURLConnection2.setConnectTimeout(aVar.f26501g);
                httpURLConnection2.setReadTimeout(aVar.f26500f);
                httpURLConnection2.connect();
                int responseCode = httpURLConnection2.getResponseCode();
                long jE = e(httpURLConnection2);
                if (responseCode == 200 || !(responseCode == 301 || responseCode == 302 || responseCode == 307 || responseCode == 308)) {
                    if (responseCode >= 200 || responseCode >= 300) {
                        httpURLConnection = httpURLConnection2;
                        i10 = responseCode;
                        bufferedInputStream = null;
                    } else {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection2.getHeaderFields();
                            HashMap map = new HashMap();
                            for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                                String key = entry.getKey();
                                String str = entry.getValue().get(0);
                                if (key != null && str != null) {
                                    map.put(key, str);
                                }
                            }
                            com.rnfs.a.InterfaceC0507a interfaceC0507a = this.f26508a.f26503i;
                            if (interfaceC0507a != null) {
                                interfaceC0507a.a(responseCode, jE, map);
                            }
                            bufferedInputStream = new BufferedInputStream(httpURLConnection2.getInputStream(), 8192);
                            try {
                                FileOutputStream fileOutputStream2 = new FileOutputStream(aVar.f26496b);
                                try {
                                    byte[] bArr = new byte[8192];
                                    boolean z10 = this.f26508a.f26504j != null;
                                    long j10 = 0;
                                    long j11 = 0;
                                    double d10 = 0.0d;
                                    while (true) {
                                        int i12 = bufferedInputStream.read(bArr);
                                        int i13 = i11;
                                        if (i12 == -1) {
                                            httpURLConnection = httpURLConnection2;
                                            i10 = responseCode;
                                            fileOutputStream2.flush();
                                            bVar.f26506b = j11;
                                            fileOutputStream = fileOutputStream2;
                                            break;
                                        }
                                        if (this.f26509b.get()) {
                                            throw new Exception("Download has been aborted");
                                        }
                                        httpURLConnection = httpURLConnection2;
                                        int i14 = responseCode;
                                        j11 += (long) i12;
                                        if (z10) {
                                            try {
                                                if (aVar.f26498d > 0) {
                                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                                    if (jCurrentTimeMillis - j10 > aVar.f26498d) {
                                                        long[] jArr = new long[2];
                                                        jArr[i13] = jE;
                                                        jArr[1] = j11;
                                                        publishProgress(jArr);
                                                        j10 = jCurrentTimeMillis;
                                                    }
                                                } else if (aVar.f26499e <= 0.0f) {
                                                    long[] jArr2 = new long[2];
                                                    jArr2[i13] = jE;
                                                    jArr2[1] = j11;
                                                    publishProgress(jArr2);
                                                } else {
                                                    double dRound = Math.round((j11 * 100.0d) / jE);
                                                    if (dRound % ((double) aVar.f26499e) == 0.0d && (dRound != d10 || j11 == jE)) {
                                                        Log.d("Downloader", "EMIT: " + String.valueOf(dRound) + ", TOTAL:" + String.valueOf(j11));
                                                        long[] jArr3 = new long[2];
                                                        jArr3[i13] = jE;
                                                        jArr3[1] = j11;
                                                        publishProgress(jArr3);
                                                        d10 = dRound;
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        }
                                        fileOutputStream2.write(bArr, i13, i12);
                                        httpURLConnection2 = httpURLConnection;
                                        i11 = i13;
                                        responseCode = i14;
                                        fileOutputStream = fileOutputStream2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    httpURLConnection = httpURLConnection2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                httpURLConnection = httpURLConnection2;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            httpURLConnection = httpURLConnection2;
                            bufferedInputStream = null;
                        }
                    }
                    try {
                        bVar.f26505a = i10;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        httpURLConnection.disconnect();
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } else {
                    String headerField = httpURLConnection2.getHeaderField("Location");
                    httpURLConnection2.disconnect();
                    HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(headerField).openConnection();
                    try {
                        httpURLConnection3.setConnectTimeout(5000);
                        httpURLConnection3.connect();
                        int responseCode2 = httpURLConnection3.getResponseCode();
                        jE = e(httpURLConnection3);
                        responseCode = responseCode2;
                        httpURLConnection2 = httpURLConnection3;
                        if (responseCode >= 200) {
                            httpURLConnection = httpURLConnection2;
                            i10 = responseCode;
                            bufferedInputStream = null;
                            bVar.f26505a = i10;
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            httpURLConnection.disconnect();
                            return;
                        }
                        httpURLConnection = httpURLConnection2;
                        i10 = responseCode;
                        bufferedInputStream = null;
                        bVar.f26505a = i10;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        httpURLConnection.disconnect();
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedInputStream = null;
                        httpURLConnection = httpURLConnection3;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedInputStream = null;
            }
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            bufferedInputStream = null;
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        throw th;
    }

    private long e(HttpURLConnection httpURLConnection) {
        return httpURLConnection.getContentLengthLong();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b doInBackground(com.rnfs.a... aVarArr) {
        this.f26508a = aVarArr[0];
        this.f26510c = new b();
        new Thread(new a()).start();
        return this.f26510c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(long[]... jArr) {
        super.onProgressUpdate(jArr);
        com.rnfs.a.b bVar = this.f26508a.f26504j;
        if (bVar != null) {
            long[] jArr2 = jArr[0];
            bVar.a(jArr2[0], jArr2[1]);
        }
    }

    protected void g() {
        this.f26509b.set(true);
    }
}
