package p182n4;

import com.facebook.imagepipeline.memory.e;
import com.facebook.imagepipeline.memory.f;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.q;
import p285v3.p;
import p324y3.i;
import p324y3.l;

/* JADX INFO: loaded from: classes.dex */
public final class z implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f32547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f32548b;

    public z(e pool, l pooledByteStreams) {
        q.g(pool, "pool");
        q.g(pooledByteStreams, "pooledByteStreams");
        this.f32547a = pool;
        this.f32548b = pooledByteStreams;
    }

    public final y f(InputStream inputStream, f outputStream) {
        q.g(inputStream, "inputStream");
        q.g(outputStream, "outputStream");
        this.f32548b.a(inputStream, outputStream);
        return outputStream.a();
    }

    @Override // p324y3.i
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public y a(InputStream inputStream) throws Throwable {
        q.g(inputStream, "inputStream");
        f fVar = new f(this.f32547a, 0, 2, null);
        try {
            return f(inputStream, fVar);
        } finally {
            fVar.close();
        }
    }

    @Override // p324y3.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public y b(InputStream inputStream, int i10) throws Throwable {
        q.g(inputStream, "inputStream");
        f fVar = new f(this.f32547a, i10);
        try {
            return f(inputStream, fVar);
        } finally {
            fVar.close();
        }
    }

    @Override // p324y3.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public y d(byte[] bytes) throws Throwable {
        q.g(bytes, "bytes");
        f fVar = new f(this.f32547a, bytes.length);
        try {
            try {
                fVar.write(bytes, 0, bytes.length);
                y yVarA = fVar.a();
                fVar.close();
                return yVarA;
            } catch (IOException e10) {
                throw p.a(e10);
            }
        } catch (Throwable th) {
            fVar.close();
            throw th;
        }
    }

    @Override // p324y3.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public f c() {
        return new f(this.f32547a, 0, 2, null);
    }

    @Override // p324y3.i
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public f e(int i10) {
        return new f(this.f32547a, i10);
    }
}
