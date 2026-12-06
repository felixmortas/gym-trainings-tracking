package com.facebook.react.packagerconnection;

import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import p298w3.a;

/* JADX INFO: loaded from: classes.dex */
public class FileIoHandler implements Runnable {
    private static final long FILE_TTL = 30000;
    private static final String TAG = JSPackagerClient.class.getSimpleName();
    private final Map<String, RequestHandler> mRequestHandlers;
    private int mNextHandle = 1;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Map<Integer, TtlFileInputStream> mOpenFiles = new HashMap();

    private static class TtlFileInputStream {
        private final FileInputStream mStream;
        private long mTtl = System.currentTimeMillis() + 30000;

        public TtlFileInputStream(String str) {
            this.mStream = new FileInputStream(str);
        }

        private void extendTtl() {
            this.mTtl = System.currentTimeMillis() + 30000;
        }

        public void close() throws IOException {
            this.mStream.close();
        }

        public boolean expiredTtl() {
            return System.currentTimeMillis() >= this.mTtl;
        }

        public String read(int i10) {
            extendTtl();
            byte[] bArr = new byte[i10];
            return Base64.encodeToString(bArr, 0, this.mStream.read(bArr), 0);
        }
    }

    public FileIoHandler() {
        HashMap map = new HashMap();
        this.mRequestHandlers = map;
        map.put("fopen", new RequestOnlyHandler() { // from class: com.facebook.react.packagerconnection.FileIoHandler.1
            @Override // com.facebook.react.packagerconnection.RequestOnlyHandler, com.facebook.react.packagerconnection.RequestHandler
            public void onRequest(Object obj, Responder responder) {
                synchronized (FileIoHandler.this.mOpenFiles) {
                    try {
                        try {
                            JSONObject jSONObject = (JSONObject) obj;
                            if (jSONObject == null) {
                                throw new Exception("params must be an object { mode: string, filename: string }");
                            }
                            String strOptString = jSONObject.optString("mode");
                            if (strOptString == null) {
                                throw new Exception("missing params.mode");
                            }
                            String strOptString2 = jSONObject.optString("filename");
                            if (strOptString2 == null) {
                                throw new Exception("missing params.filename");
                            }
                            if (!strOptString.equals("r")) {
                                throw new IllegalArgumentException("unsupported mode: " + strOptString);
                            }
                            responder.respond(Integer.valueOf(FileIoHandler.this.addOpenFile(strOptString2)));
                        } catch (Exception e10) {
                            responder.error(e10.toString());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
        map.put("fclose", new RequestOnlyHandler() { // from class: com.facebook.react.packagerconnection.FileIoHandler.2
            @Override // com.facebook.react.packagerconnection.RequestOnlyHandler, com.facebook.react.packagerconnection.RequestHandler
            public void onRequest(Object obj, Responder responder) {
                synchronized (FileIoHandler.this.mOpenFiles) {
                    try {
                        try {
                            if (!(obj instanceof Number)) {
                                throw new Exception("params must be a file handle");
                            }
                            TtlFileInputStream ttlFileInputStream = (TtlFileInputStream) FileIoHandler.this.mOpenFiles.get(obj);
                            if (ttlFileInputStream == null) {
                                throw new Exception("invalid file handle, it might have timed out");
                            }
                            FileIoHandler.this.mOpenFiles.remove(obj);
                            ttlFileInputStream.close();
                            responder.respond("");
                        } catch (Exception e10) {
                            responder.error(e10.toString());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
        map.put("fread", new RequestOnlyHandler() { // from class: com.facebook.react.packagerconnection.FileIoHandler.3
            @Override // com.facebook.react.packagerconnection.RequestOnlyHandler, com.facebook.react.packagerconnection.RequestHandler
            public void onRequest(Object obj, Responder responder) {
                synchronized (FileIoHandler.this.mOpenFiles) {
                    try {
                        try {
                            JSONObject jSONObject = (JSONObject) obj;
                            if (jSONObject == null) {
                                throw new Exception("params must be an object { file: handle, size: number }");
                            }
                            int iOptInt = jSONObject.optInt("file");
                            if (iOptInt == 0) {
                                throw new Exception("invalid or missing file handle");
                            }
                            int iOptInt2 = jSONObject.optInt(RRWebVideoEvent.JsonKeys.SIZE);
                            if (iOptInt2 == 0) {
                                throw new Exception("invalid or missing read size");
                            }
                            TtlFileInputStream ttlFileInputStream = (TtlFileInputStream) FileIoHandler.this.mOpenFiles.get(Integer.valueOf(iOptInt));
                            if (ttlFileInputStream == null) {
                                throw new Exception("invalid file handle, it might have timed out");
                            }
                            responder.respond(ttlFileInputStream.read(iOptInt2));
                        } catch (Exception e10) {
                            responder.error(e10.toString());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int addOpenFile(String str) {
        int i10 = this.mNextHandle;
        this.mNextHandle = i10 + 1;
        this.mOpenFiles.put(Integer.valueOf(i10), new TtlFileInputStream(str));
        if (this.mOpenFiles.size() == 1) {
            this.mHandler.postDelayed(this, 30000L);
        }
        return i10;
    }

    public Map<String, RequestHandler> handlers() {
        return this.mRequestHandlers;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.mOpenFiles) {
            Iterator<TtlFileInputStream> it = this.mOpenFiles.values().iterator();
            while (it.hasNext()) {
                TtlFileInputStream next = it.next();
                if (next.expiredTtl()) {
                    it.remove();
                    try {
                        next.close();
                    } catch (IOException e10) {
                        a.m(TAG, "closing expired file failed: " + e10.toString());
                    }
                }
            }
            if (!this.mOpenFiles.isEmpty()) {
                this.mHandler.postDelayed(this, 30000L);
            }
        }
    }
}
