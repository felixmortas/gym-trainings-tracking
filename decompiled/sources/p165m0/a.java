package p165m0;

import com.google.common.collect.AbstractC1768x;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1768x f31955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f31956b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f31957c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b.a f31958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f31959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f31960f;

    public a(AbstractC1768x abstractC1768x) {
        this.f31955a = abstractC1768x;
        b.a aVar = b.a.f31962e;
        this.f31958d = aVar;
        this.f31959e = aVar;
        this.f31960f = false;
    }

    private int c() {
        return this.f31957c.length - 1;
    }

    private void g(ByteBuffer byteBuffer) {
        boolean z10;
        for (boolean z11 = true; z11; z11 = z10) {
            z10 = false;
            for (int i10 = 0; i10 <= c(); i10++) {
                if (!this.f31957c[i10].hasRemaining()) {
                    b bVar = (b) this.f31956b.get(i10);
                    if (!bVar.c()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f31957c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : b.f31961a;
                        long jRemaining = byteBuffer2.remaining();
                        bVar.e(byteBuffer2);
                        this.f31957c[i10] = bVar.a();
                        z10 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f31957c[i10].hasRemaining();
                    } else if (!this.f31957c[i10].hasRemaining() && i10 < c()) {
                        ((b) this.f31956b.get(i10 + 1)).f();
                    }
                }
            }
        }
    }

    public b.a a(b.a aVar) throws b.C0583b {
        if (aVar.equals(b.a.f31962e)) {
            throw new b.C0583b(aVar);
        }
        for (int i10 = 0; i10 < this.f31955a.size(); i10++) {
            b bVar = (b) this.f31955a.get(i10);
            b.a aVarD = bVar.d(aVar);
            if (bVar.b()) {
                AbstractC2240a.g(!aVarD.equals(b.a.f31962e));
                aVar = aVarD;
            }
        }
        this.f31959e = aVar;
        return aVar;
    }

    public void b() {
        this.f31956b.clear();
        this.f31958d = this.f31959e;
        this.f31960f = false;
        for (int i10 = 0; i10 < this.f31955a.size(); i10++) {
            b bVar = (b) this.f31955a.get(i10);
            bVar.flush();
            if (bVar.b()) {
                this.f31956b.add(bVar);
            }
        }
        this.f31957c = new ByteBuffer[this.f31956b.size()];
        for (int i11 = 0; i11 <= c(); i11++) {
            this.f31957c[i11] = ((b) this.f31956b.get(i11)).a();
        }
    }

    public ByteBuffer d() {
        if (!f()) {
            return b.f31961a;
        }
        ByteBuffer byteBuffer = this.f31957c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(b.f31961a);
        return this.f31957c[c()];
    }

    public boolean e() {
        return this.f31960f && ((b) this.f31956b.get(c())).c() && !this.f31957c[c()].hasRemaining();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f31955a.size() != aVar.f31955a.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f31955a.size(); i10++) {
            if (this.f31955a.get(i10) != aVar.f31955a.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean f() {
        return !this.f31956b.isEmpty();
    }

    public void h() {
        if (!f() || this.f31960f) {
            return;
        }
        this.f31960f = true;
        ((b) this.f31956b.get(0)).f();
    }

    public int hashCode() {
        return this.f31955a.hashCode();
    }

    public void i(ByteBuffer byteBuffer) {
        if (!f() || this.f31960f) {
            return;
        }
        g(byteBuffer);
    }

    public void j() {
        for (int i10 = 0; i10 < this.f31955a.size(); i10++) {
            b bVar = (b) this.f31955a.get(i10);
            bVar.flush();
            bVar.reset();
        }
        this.f31957c = new ByteBuffer[0];
        b.a aVar = b.a.f31962e;
        this.f31958d = aVar;
        this.f31959e = aVar;
        this.f31960f = false;
    }
}
