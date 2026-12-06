package com.facebook.react.modules.network;

import Cc.H;
import Cc.InterfaceC0715f;
import Cc.V;
import java.io.IOException;
import nc.C;
import nc.x;

/* JADX INFO: loaded from: classes.dex */
class ProgressRequestBody extends C {
    private long mContentLength = 0;
    private final ProgressListener mProgressListener;
    private final C mRequestBody;

    public ProgressRequestBody(C c10, ProgressListener progressListener) {
        this.mRequestBody = c10;
        this.mProgressListener = progressListener;
    }

    private V outputStreamSink(InterfaceC0715f interfaceC0715f) {
        return H.h(new CountingOutputStream(interfaceC0715f.k1()) { // from class: com.facebook.react.modules.network.ProgressRequestBody.1
            private void sendProgressUpdate() {
                long count = getCount();
                long jContentLength = ProgressRequestBody.this.contentLength();
                ProgressRequestBody.this.mProgressListener.onProgress(count, jContentLength, count == jContentLength);
            }

            @Override // com.facebook.react.modules.network.CountingOutputStream, java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i10, int i11) throws IOException {
                super.write(bArr, i10, i11);
                sendProgressUpdate();
            }

            @Override // com.facebook.react.modules.network.CountingOutputStream, java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i10) throws IOException {
                super.write(i10);
                sendProgressUpdate();
            }
        });
    }

    @Override // nc.C
    public long contentLength() {
        if (this.mContentLength == 0) {
            this.mContentLength = this.mRequestBody.contentLength();
        }
        return this.mContentLength;
    }

    @Override // nc.C
    public x contentType() {
        return this.mRequestBody.contentType();
    }

    @Override // nc.C
    public void writeTo(InterfaceC0715f interfaceC0715f) {
        InterfaceC0715f interfaceC0715fC = H.c(outputStreamSink(interfaceC0715f));
        contentLength();
        this.mRequestBody.writeTo(interfaceC0715fC);
        interfaceC0715fC.flush();
    }
}
