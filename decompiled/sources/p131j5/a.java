package p131j5;

import com.github.penfeizhou.animation.io.e;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected IntBuffer f30533a;

    public a() {
        c(10240);
    }

    public IntBuffer a() {
        return this.f30533a;
    }

    public int[] b() {
        return this.f30533a.array();
    }

    public void c(int i10) {
        IntBuffer intBuffer = this.f30533a;
        if (intBuffer == null || i10 > intBuffer.capacity()) {
            this.f30533a = IntBuffer.allocate(i10);
        }
        this.f30533a.clear();
        this.f30533a.limit(i10);
        this.f30533a.position(0);
    }

    @Override // com.github.penfeizhou.animation.io.e
    public void close() {
    }
}
