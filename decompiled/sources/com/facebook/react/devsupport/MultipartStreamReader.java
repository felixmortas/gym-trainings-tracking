package com.facebook.react.devsupport;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0716g;
import com.revenuecat.purchases.common.Constants;
import java.io.EOFException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class MultipartStreamReader {
    private static final String CRLF = "\r\n";
    private final String mBoundary;
    private long mLastProgressEvent;
    private final InterfaceC0716g mSource;

    public interface ChunkListener {
        void onChunkComplete(Map<String, String> map, C0714e c0714e, boolean z10);

        void onChunkProgress(Map<String, String> map, long j10, long j11);
    }

    public MultipartStreamReader(InterfaceC0716g interfaceC0716g, String str) {
        this.mSource = interfaceC0716g;
        this.mBoundary = str;
    }

    private void emitChunk(C0714e c0714e, boolean z10, ChunkListener chunkListener) throws EOFException {
        C0717h c0717hG = C0717h.g("\r\n\r\n");
        long jU = c0714e.U(c0717hG);
        if (jU == -1) {
            chunkListener.onChunkComplete(null, c0714e, z10);
            return;
        }
        C0714e c0714e2 = new C0714e();
        C0714e c0714e3 = new C0714e();
        c0714e.read(c0714e2, jU);
        c0714e.skip(c0717hG.H());
        c0714e.W(c0714e3);
        chunkListener.onChunkComplete(parseHeaders(c0714e2), c0714e3, z10);
    }

    private void emitProgress(Map<String, String> map, long j10, boolean z10, ChunkListener chunkListener) {
        if (map == null || chunkListener == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastProgressEvent > 16 || z10) {
            this.mLastProgressEvent = jCurrentTimeMillis;
            chunkListener.onChunkProgress(map, j10, map.get("Content-Length") != null ? Long.parseLong(map.get("Content-Length")) : 0L);
        }
    }

    private Map<String, String> parseHeaders(C0714e c0714e) {
        HashMap map = new HashMap();
        for (String str : c0714e.c1().split(CRLF)) {
            int iIndexOf = str.indexOf(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
            if (iIndexOf != -1) {
                map.put(str.substring(0, iIndexOf).trim(), str.substring(iIndexOf + 1).trim());
            }
        }
        return map;
    }

    public boolean readAllParts(ChunkListener chunkListener) throws EOFException {
        boolean z10;
        C0717h c0717hG = C0717h.g("\r\n--" + this.mBoundary + CRLF);
        C0717h c0717hG2 = C0717h.g("\r\n--" + this.mBoundary + "--" + CRLF);
        C0717h c0717hG3 = C0717h.g("\r\n\r\n");
        C0714e c0714e = new C0714e();
        long j10 = 0L;
        long jH = 0L;
        long j11 = 0L;
        Map<String, String> headers = null;
        while (true) {
            long jMax = Math.max(j10 - ((long) c0717hG2.H()), jH);
            long jD0 = c0714e.d0(c0717hG, jMax);
            if (jD0 == -1) {
                jD0 = c0714e.d0(c0717hG2, jMax);
                z10 = true;
            } else {
                z10 = false;
            }
            if (jD0 == -1) {
                long jW0 = c0714e.W0();
                if (headers == null) {
                    long jD1 = c0714e.d0(c0717hG3, jMax);
                    if (jD1 >= 0) {
                        this.mSource.read(c0714e, jD1);
                        C0714e c0714e2 = new C0714e();
                        c0714e.o(c0714e2, jMax, jD1 - jMax);
                        long jW1 = c0714e2.W0() + ((long) c0717hG3.H());
                        headers = parseHeaders(c0714e2);
                        j11 = jW1;
                    }
                } else {
                    Map<String, String> map = headers;
                    emitProgress(map, c0714e.W0() - j11, false, chunkListener);
                    headers = map;
                }
                if (this.mSource.read(c0714e, 4096) <= 0) {
                    return false;
                }
                jH = jH;
                j10 = jW0;
            } else {
                long j12 = jH;
                Map<String, String> map2 = headers;
                long j13 = jD0 - j12;
                if (j12 > 0) {
                    C0714e c0714e3 = new C0714e();
                    c0714e.skip(j12);
                    c0714e.read(c0714e3, j13);
                    emitProgress(map2, c0714e3.W0() - j11, true, chunkListener);
                    emitChunk(c0714e3, z10, chunkListener);
                    j11 = 0;
                    map2 = null;
                } else {
                    c0714e.skip(jD0);
                }
                if (z10) {
                    return true;
                }
                jH = c0717hG.H();
                headers = map2;
                j10 = jH;
            }
        }
    }
}
