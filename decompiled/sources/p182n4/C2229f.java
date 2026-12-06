package p182n4;

import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p285v3.k;

/* JADX INFO: renamed from: n4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2229f implements w, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedMemory f32506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f32507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f32508c;

    public C2229f(int i10) {
        k.b(Boolean.valueOf(i10 > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i10);
            this.f32506a = sharedMemoryCreate;
            this.f32507b = sharedMemoryCreate.mapReadWrite();
            this.f32508c = System.identityHashCode(this);
        } catch (ErrnoException e10) {
            throw new RuntimeException("Fail to create AshmemMemory", e10);
        }
    }

    private void b(int i10, w wVar, int i11, int i12) {
        if (!(wVar instanceof C2229f)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        k.i(!isClosed());
        k.i(!wVar.isClosed());
        k.g(this.f32507b);
        k.g(wVar.M());
        x.b(i10, wVar.a(), i11, i12, a());
        this.f32507b.position(i10);
        wVar.M().position(i11);
        byte[] bArr = new byte[i12];
        this.f32507b.get(bArr, 0, i12);
        wVar.M().put(bArr, 0, i12);
    }

    @Override // p182n4.w
    public ByteBuffer M() {
        return this.f32507b;
    }

    @Override // p182n4.w
    public void V(int i10, w wVar, int i11, int i12) {
        k.g(wVar);
        if (wVar.o() == o()) {
            Log.w("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(o()) + " to AshmemMemoryChunk " + Long.toHexString(wVar.o()) + " which are the same ");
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
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }

    @Override // p182n4.w
    public int a() {
        k.g(this.f32506a);
        return this.f32506a.getSize();
    }

    @Override // p182n4.w
    public synchronized int c(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.g(this.f32507b);
        iA = x.a(i10, i12, a());
        x.b(i10, bArr.length, i11, iA, a());
        this.f32507b.position(i10);
        this.f32507b.get(bArr, i11, iA);
        return iA;
    }

    @Override // p182n4.w, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.f32506a;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.f32507b;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.f32507b = null;
                this.f32506a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p182n4.w
    public synchronized boolean isClosed() {
        return this.f32507b == null || this.f32506a == null;
    }

    @Override // p182n4.w
    public synchronized byte l(int i10) {
        k.i(!isClosed());
        k.b(Boolean.valueOf(i10 >= 0));
        k.b(Boolean.valueOf(i10 < a()));
        k.g(this.f32507b);
        return this.f32507b.get(i10);
    }

    @Override // p182n4.w
    public long o() {
        return this.f32508c;
    }

    @Override // p182n4.w
    public synchronized int v(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.g(this.f32507b);
        iA = x.a(i10, i12, a());
        x.b(i10, bArr.length, i11, iA, a());
        this.f32507b.position(i10);
        this.f32507b.put(bArr, i11, iA);
        return iA;
    }
}
