package p076f5;

import com.github.penfeizhou.animation.io.Reader;
import com.github.penfeizhou.animation.io.c;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f28070a;

    public a(Reader reader) {
        super(reader);
        this.f28070a = null;
    }

    public ByteBuffer a() {
        if (this.f28070a == null) {
            int iAvailable = available();
            byte[] bArr = new byte[iAvailable];
            read(bArr, 0, iAvailable);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iAvailable);
            this.f28070a = byteBufferAllocateDirect;
            byteBufferAllocateDirect.put(bArr);
        }
        this.f28070a.flip();
        return this.f28070a;
    }
}
