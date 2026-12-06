package com.rnfs;

import android.os.AsyncTask;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class i extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f26526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f26527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AtomicBoolean f26528c = new AtomicBoolean(false);

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                i iVar = i.this;
                iVar.g(iVar.f26526a, i.this.f26527b);
                i.this.f26526a.f26519g.a(i.this.f26527b);
            } catch (Exception e10) {
                i.this.f26527b.f26524c = e10;
                i.this.f26526a.f26519g.a(i.this.f26527b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x033e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0343  */
    /* JADX WARN: Code duplicated, block: B:105:0x0348  */
    /* JADX WARN: Code duplicated, block: B:107:0x034d  */
    public void g(g gVar, h hVar) throws Throwable {
        DataOutputStream dataOutputStream;
        BufferedInputStream bufferedInputStream;
        BufferedReader bufferedReader;
        HttpURLConnection httpURLConnection;
        long j10;
        HttpURLConnection httpURLConnection2;
        long j11;
        String string;
        String string2;
        String strE;
        String str = "filename";
        String str2 = "name";
        String str3 = "\r\n--*****--\r\n";
        try {
            Object[] array = gVar.f26514b.toArray();
            boolean z10 = gVar.f26515c;
            HttpURLConnection httpURLConnection3 = (HttpURLConnection) gVar.f26513a.openConnection();
            boolean z11 = true;
            try {
                httpURLConnection3.setDoOutput(true);
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = gVar.f26516d.keySetIterator();
                httpURLConnection3.setRequestMethod(gVar.f26518f);
                if (!z10) {
                    httpURLConnection3.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
                }
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    httpURLConnection3.setRequestProperty(strNextKey, gVar.f26516d.getString(strNextKey));
                }
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator2 = gVar.f26517e.keySetIterator();
                String str4 = "";
                while (true) {
                    boolean z12 = z11;
                    ReadableMapKeySetIterator readableMapKeySetIterator = readableMapKeySetIteratorKeySetIterator2;
                    if (!readableMapKeySetIteratorKeySetIterator2.hasNextKey()) {
                        break;
                    }
                    String strNextKey2 = readableMapKeySetIterator.nextKey();
                    boolean z13 = z10;
                    str4 = str4 + "--*****\r\nContent-Disposition: form-data; name=\"" + strNextKey2 + "\"\r\n\r\n" + gVar.f26517e.getString(strNextKey2) + "\r\n";
                    z11 = z12;
                    readableMapKeySetIteratorKeySetIterator2 = readableMapKeySetIterator;
                    z10 = z13;
                    str3 = str3;
                    httpURLConnection = httpURLConnection3;
                    dataOutputStream = null;
                    bufferedInputStream = null;
                    bufferedReader = null;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
                String str5 = str3;
                boolean z14 = z10;
                String[] strArr = new String[array.length];
                Iterator it = gVar.f26514b.iterator();
                String str6 = "" + str4;
                int i10 = 0;
                String str7 = str4;
                long j12 = 0;
                while (true) {
                    j10 = j12;
                    if (!it.hasNext()) {
                        break;
                    }
                    try {
                        ReadableMap readableMap = (ReadableMap) it.next();
                        try {
                            string = readableMap.getString(str2);
                            string2 = readableMap.getString(str);
                            strE = readableMap.getString("filetype");
                        } catch (NoSuchKeyException unused) {
                            string = readableMap.getString(str2);
                            string2 = readableMap.getString(str);
                            strE = e(readableMap.getString("filepath"));
                        }
                        String str8 = string;
                        String str9 = str;
                        String str10 = string2;
                        String str11 = str2;
                        httpURLConnection2 = httpURLConnection3;
                        try {
                            long length = new File(readableMap.getString("filepath")).length();
                            long length2 = j10 + length;
                            if (!z14) {
                                String str12 = "--*****\r\nContent-Disposition: form-data; name=\"" + str8 + "\"; filename=\"" + str10 + "\"\r\nContent-Type: " + strE + "\r\n";
                                if (array.length - 1 == i10) {
                                    length2 += (long) str5.length();
                                }
                                String str13 = "Content-length: " + length + "\r\n";
                                strArr[i10] = str12 + str13 + "\r\n";
                                str6 = str6 + str12 + str13 + "\r\n";
                            }
                            j12 = length2;
                            i10++;
                            str = str9;
                            str2 = str11;
                            httpURLConnection3 = httpURLConnection2;
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection2 = httpURLConnection3;
                    }
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    dataOutputStream = null;
                    bufferedInputStream = null;
                    bufferedReader = null;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
                httpURLConnection2 = httpURLConnection3;
                try {
                    g.a aVar = this.f26526a.f26521i;
                    if (aVar != null) {
                        aVar.a();
                    }
                    if (z14) {
                        httpURLConnection3 = httpURLConnection2;
                    } else {
                        long length3 = j10 + ((long) (str6.length() + (array.length * 2)));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("");
                        int i11 = (int) length3;
                        sb2.append(i11);
                        httpURLConnection3 = httpURLConnection2;
                        httpURLConnection3.setRequestProperty("Content-length", sb2.toString());
                        httpURLConnection3.setFixedLengthStreamingMode(i11);
                    }
                    httpURLConnection3.connect();
                    dataOutputStream = new DataOutputStream(httpURLConnection3.getOutputStream());
                    try {
                        WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(dataOutputStream);
                        if (!z14) {
                            dataOutputStream.writeBytes(str7);
                        }
                        int i12 = 0;
                        int i13 = 0;
                        for (ReadableMap readableMap2 : gVar.f26514b) {
                            if (!z14) {
                                dataOutputStream.writeBytes(strArr[i12]);
                            }
                            File file = new File(readableMap2.getString("filepath"));
                            long length4 = file.length();
                            long jCeil = (long) Math.ceil(length4 / 100.0f);
                            FileInputStream fileInputStream = new FileInputStream(file);
                            FileChannel channel = fileInputStream.getChannel();
                            long j13 = 0;
                            while (j13 < length4) {
                                long j14 = jCeil;
                                long jTransferTo = channel.transferTo(j13, j14, writableByteChannelNewChannel);
                                j13 += jTransferTo;
                                g.c cVar = this.f26526a.f26520h;
                                int i14 = i12;
                                if (cVar != null) {
                                    int i15 = (int) (((long) i13) + jTransferTo);
                                    j11 = j10;
                                    cVar.a((int) j11, i15);
                                    i13 = i15;
                                } else {
                                    j11 = j10;
                                }
                                i12 = i14;
                                j10 = j11;
                                jCeil = j14;
                            }
                            int i16 = i12;
                            long j15 = j10;
                            if (!z14) {
                                dataOutputStream.writeBytes("\r\n");
                            }
                            i12 = i16 + 1;
                            fileInputStream.close();
                            j10 = j15;
                        }
                        if (!z14) {
                            dataOutputStream.writeBytes(str5);
                        }
                        dataOutputStream.flush();
                        dataOutputStream.close();
                        bufferedInputStream = new BufferedInputStream(httpURLConnection3.getInputStream());
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(bufferedInputStream));
                            try {
                                WritableMap writableMapCreateMap = Arguments.createMap();
                                for (Map.Entry<String, List<String>> entry : httpURLConnection3.getHeaderFields().entrySet()) {
                                    writableMapCreateMap.putString(entry.getKey(), entry.getValue().get(0));
                                }
                                StringBuilder sb3 = new StringBuilder();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        String string3 = sb3.toString();
                                        int responseCode = httpURLConnection3.getResponseCode();
                                        h hVar2 = this.f26527b;
                                        hVar2.f26523b = writableMapCreateMap;
                                        hVar2.f26525d = string3;
                                        hVar2.f26522a = responseCode;
                                        httpURLConnection3.disconnect();
                                        dataOutputStream.close();
                                        bufferedInputStream.close();
                                        bufferedReader.close();
                                        return;
                                    }
                                    sb3.append(line);
                                    sb3.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                httpURLConnection = httpURLConnection3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            httpURLConnection = httpURLConnection3;
                            bufferedReader = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        httpURLConnection = httpURLConnection3;
                        bufferedInputStream = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    httpURLConnection3 = httpURLConnection2;
                    httpURLConnection = httpURLConnection3;
                    dataOutputStream = null;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            dataOutputStream = null;
            bufferedInputStream = null;
            bufferedReader = null;
            httpURLConnection = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public h doInBackground(g... gVarArr) {
        this.f26526a = gVarArr[0];
        this.f26527b = new h();
        new Thread(new a()).start();
        return this.f26527b;
    }

    protected String e(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        String mimeTypeFromExtension = fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl.toLowerCase()) : null;
        return mimeTypeFromExtension == null ? "*/*" : mimeTypeFromExtension;
    }

    protected void f() {
        this.f26528c.set(true);
    }
}
