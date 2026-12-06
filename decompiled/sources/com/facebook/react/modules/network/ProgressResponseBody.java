package com.facebook.react.modules.network;

import Cc.AbstractC0723n;
import Cc.C0714e;
import Cc.H;
import Cc.InterfaceC0716g;
import Cc.X;
import nc.E;
import nc.x;

/* JADX INFO: loaded from: classes.dex */
public class ProgressResponseBody extends E {
    private InterfaceC0716g mBufferedSource;
    private final ProgressListener mProgressListener;
    private final E mResponseBody;
    private long mTotalBytesRead = 0;

    public ProgressResponseBody(E e10, ProgressListener progressListener) {
        this.mResponseBody = e10;
        this.mProgressListener = progressListener;
    }

    @Override // nc.E
    public long contentLength() {
        return this.mResponseBody.contentLength();
    }

    @Override // nc.E
    public x contentType() {
        return this.mResponseBody.contentType();
    }

    @Override // nc.E
    public InterfaceC0716g source() {
        if (this.mBufferedSource == null) {
            this.mBufferedSource = H.d(source(this.mResponseBody.source()));
        }
        return this.mBufferedSource;
    }

    public long totalBytesRead() {
        return this.mTotalBytesRead;
    }

    private X source(X x10) {
        return new AbstractC0723n(x10) { // from class: com.facebook.react.modules.network.ProgressResponseBody.1
            @Override // Cc.AbstractC0723n, Cc.X
            public long read(C0714e c0714e, long j10) {
                long j11 = super.read(c0714e, j10);
                ProgressResponseBody.this.mTotalBytesRead += j11 != -1 ? j11 : 0L;
                ProgressResponseBody.this.mProgressListener.onProgress(ProgressResponseBody.this.mTotalBytesRead, ProgressResponseBody.this.mResponseBody.contentLength(), j11 == -1);
                return j11;
            }
        };
    }
}
