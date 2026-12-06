package com.facebook.imagepipeline.memory;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p182n4.w;
import p182n4.x;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
@p285v3.d
public class NativeMemoryChunk implements w, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f19626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19628c;

    static {
        T4.a.d("imagepipeline");
    }

    public NativeMemoryChunk(int i10) {
        k.b(Boolean.valueOf(i10 > 0));
        this.f19627b = i10;
        this.f19626a = nativeAllocate(i10);
        this.f19628c = false;
    }

    private void b(int i10, w wVar, int i11, int i12) {
        if (!(wVar instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        k.i(!isClosed());
        k.i(!wVar.isClosed());
        x.b(i10, wVar.a(), i11, i12, this.f19627b);
        nativeMemcpy(wVar.X() + ((long) i11), this.f19626a + ((long) i10), i12);
    }

    @p285v3.d
    private static native long nativeAllocate(int i10);

    @p285v3.d
    private static native void nativeCopyFromByteArray(long j10, byte[] bArr, int i10, int i11);

    @p285v3.d
    private static native void nativeCopyToByteArray(long j10, byte[] bArr, int i10, int i11);

    @p285v3.d
    private static native void nativeFree(long j10);

    @p285v3.d
    private static native void nativeMemcpy(long j10, long j11, int i10);

    @p285v3.d
    private static native byte nativeReadByte(long j10);

    @Override // p182n4.w
    public ByteBuffer M() {
        return null;
    }

    @Override // p182n4.w
    public void V(int i10, w wVar, int i11, int i12) {
        k.g(wVar);
        if (wVar.o() == o()) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(wVar)) + " which share the same address " + Long.toHexString(this.f19626a));
            k.b(Boolean.FALSE);
        }
        if (wVar.o() < o()) {
            synchronized (wVar) {
                synchronized (this) {
                    b(i10, wVar, i11, i12);
                }
            }
        } else {
            synchronized (this) {
                synchronized (wVar) {
                    b(i10, wVar, i11, i12);
                }
            }
        }
    }

    @Override // p182n4.w
    public long X() {
        return this.f19626a;
    }

    @Override // p182n4.w
    public int a() {
        return this.f19627b;
    }

    @Override // p182n4.w
    public synchronized int c(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.i(!isClosed());
        iA = x.a(i10, i12, this.f19627b);
        x.b(i10, bArr.length, i11, iA, this.f19627b);
        nativeCopyToByteArray(this.f19626a + ((long) i10), bArr, i11, iA);
        return iA;
    }

    @Override // p182n4.w, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.f19628c) {
            this.f19628c = true;
            nativeFree(this.f19626a);
        }
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // p182n4.w
    public synchronized boolean isClosed() {
        return this.f19628c;
    }

    @Override // p182n4.w
    public synchronized byte l(int i10) {
        k.i(!isClosed());
        k.b(Boolean.valueOf(i10 >= 0));
        k.b(Boolean.valueOf(i10 < this.f19627b));
        return nativeReadByte(this.f19626a + ((long) i10));
    }

    @Override // p182n4.w
    public long o() {
        return this.f19626a;
    }

    @Override // p182n4.w
    public synchronized int v(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.i(!isClosed());
        iA = x.a(i10, i12, this.f19627b);
        x.b(i10, bArr.length, i11, iA, this.f19627b);
        nativeCopyFromByteArray(this.f19626a + ((long) i10), bArr, i11, iA);
        return iA;
    }

    public NativeMemoryChunk() {
        this.f19627b = 0;
        this.f19626a = 0L;
        this.f19628c = true;
    }
}
