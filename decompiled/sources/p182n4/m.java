package p182n4;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class m implements w, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f32527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f32529c = System.identityHashCode(this);

    public m(int i10) {
        this.f32527a = ByteBuffer.allocateDirect(i10);
        this.f32528b = i10;
    }

    private void b(int i10, w wVar, int i11, int i12) {
        if (!(wVar instanceof m)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        k.i(!isClosed());
        k.i(!wVar.isClosed());
        k.g(this.f32527a);
        x.b(i10, wVar.a(), i11, i12, this.f32528b);
        this.f32527a.position(i10);
        ByteBuffer byteBuffer = (ByteBuffer) k.g(wVar.M());
        byteBuffer.position(i11);
        byte[] bArr = new byte[i12];
        this.f32527a.get(bArr, 0, i12);
        byteBuffer.put(bArr, 0, i12);
    }

    @Override // p182n4.w
    public synchronized ByteBuffer M() {
        return this.f32527a;
    }

    @Override // p182n4.w
    public void V(int i10, w wVar, int i11, int i12) {
        k.g(wVar);
        if (wVar.o() == o()) {
            Log.w("BufferMemoryChunk", "Copying from BufferMemoryChunk " + Long.toHexString(o()) + " to BufferMemoryChunk " + Long.toHexString(wVar.o()) + " which are the same ");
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
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }

    @Override // p182n4.w
    public int a() {
        return this.f32528b;
    }

    @Override // p182n4.w
    public synchronized int c(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.i(!isClosed());
        k.g(this.f32527a);
        iA = x.a(i10, i12, this.f32528b);
        x.b(i10, bArr.length, i11, iA, this.f32528b);
        this.f32527a.position(i10);
        this.f32527a.get(bArr, i11, iA);
        return iA;
    }

    @Override // p182n4.w, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f32527a = null;
    }

    @Override // p182n4.w
    public synchronized boolean isClosed() {
        return this.f32527a == null;
    }

    @Override // p182n4.w
    public synchronized byte l(int i10) {
        k.i(!isClosed());
        k.b(Boolean.valueOf(i10 >= 0));
        k.b(Boolean.valueOf(i10 < this.f32528b));
        k.g(this.f32527a);
        return this.f32527a.get(i10);
    }

    @Override // p182n4.w
    public long o() {
        return this.f32529c;
    }

    @Override // p182n4.w
    public synchronized int v(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.i(!isClosed());
        k.g(this.f32527a);
        iA = x.a(i10, i12, this.f32528b);
        x.b(i10, bArr.length, i11, iA, this.f32528b);
        this.f32527a.position(i10);
        this.f32527a.put(bArr, i11, iA);
        return iA;
    }
}
