package p205p1;

import java.nio.ByteBuffer;
import p191o0.AbstractC2240a;
import p269u0.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends h implements l {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f33589o;

    class a extends q {
        a() {
        }

        @Override // p269u0.g
        public void q() {
            j.this.t(this);
        }
    }

    protected j(String str) {
        super(new p[2], new q[2]);
        this.f33589o = str;
        w(1024);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p269u0.h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final m k(Throwable th) {
        return new m("Unexpected decode error", th);
    }

    protected abstract k B(byte[] bArr, int i10, boolean z10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p269u0.h
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final m l(p pVar, q qVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC2240a.e(pVar.f36089d);
            qVar.r(pVar.f36091f, B(byteBuffer.array(), byteBuffer.limit(), z10), pVar.f33605j);
            qVar.f36099d = false;
            return null;
        } catch (m e10) {
            return e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p269u0.h
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final p i() {
        return new p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p269u0.h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final q j() {
        return new a();
    }

    @Override // p205p1.l
    public void b(long j10) {
    }
}
