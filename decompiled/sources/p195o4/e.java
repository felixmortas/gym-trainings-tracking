package p195o4;

import L.f;
import android.os.Build;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.q;
import p182n4.E;
import p182n4.i;
import p324y3.b;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f33357a = new e();

    private e() {
    }

    public static final d a(E poolFactory, boolean z10, boolean z11, f platformDecoderOptions) {
        q.g(poolFactory, "poolFactory");
        q.g(platformDecoderOptions, "platformDecoderOptions");
        if (Build.VERSION.SDK_INT >= 26) {
            i iVarB = poolFactory.b();
            q.f(iVarB, "getBitmapPool(...)");
            return new c(iVarB, b(poolFactory, z11), platformDecoderOptions);
        }
        i iVarB2 = poolFactory.b();
        q.f(iVarB2, "getBitmapPool(...)");
        return new a(iVarB2, b(poolFactory, z11), platformDecoderOptions);
    }

    public static final L.e b(E poolFactory, boolean z10) {
        q.g(poolFactory, "poolFactory");
        if (z10) {
            b INSTANCE = b.f38862a;
            q.f(INSTANCE, "INSTANCE");
            return INSTANCE;
        }
        int iD = poolFactory.d();
        f fVar = new f(iD);
        for (int i10 = 0; i10 < iD; i10++) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(b.c());
            q.f(byteBufferAllocate, "allocate(...)");
            fVar.release(byteBufferAllocate);
        }
        return fVar;
    }
}
