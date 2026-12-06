package J0;

import S0.C0877i;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import android.net.Uri;
import com.google.common.collect.AbstractC1768x;
import java.io.EOFException;
import java.util.Map;
import p152l0.InterfaceC2204k;
import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: J0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0787d implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S0.u f3935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC0884p f3936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0885q f3937c;

    public C0787d(S0.u uVar) {
        this.f3935a = uVar;
    }

    @Override // J0.P
    public void a(long j10, long j11) {
        ((InterfaceC0884p) AbstractC2240a.e(this.f3936b)).a(j10, j11);
    }

    @Override // J0.P
    public void b() {
        InterfaceC0884p interfaceC0884p = this.f3936b;
        if (interfaceC0884p == null) {
            return;
        }
        InterfaceC0884p interfaceC0884pF = interfaceC0884p.f();
        if (interfaceC0884pF instanceof p153l1.f) {
            ((p153l1.f) interfaceC0884pF).l();
        }
    }

    @Override // J0.P
    public int c(S0.I i10) {
        return ((InterfaceC0884p) AbstractC2240a.e(this.f3936b)).d((InterfaceC0885q) AbstractC2240a.e(this.f3937c), i10);
    }

    @Override // J0.P
    public long d() {
        InterfaceC0885q interfaceC0885q = this.f3937c;
        if (interfaceC0885q != null) {
            return interfaceC0885q.getPosition();
        }
        return -1L;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // J0.P
    public void e(InterfaceC2204k interfaceC2204k, Uri uri, Map map, long j10, long j11, S0.r rVar) throws m0 {
        C0877i c0877i = new C0877i(interfaceC2204k, j10, j11);
        this.f3937c = c0877i;
        if (this.f3936b != null) {
            return;
        }
        InterfaceC0884p[] interfaceC0884pArrC = this.f3935a.c(uri, map);
        AbstractC1768x.a aVarP = AbstractC1768x.p(interfaceC0884pArrC.length);
        if (interfaceC0884pArrC.length == 1) {
            this.f3936b = interfaceC0884pArrC[0];
        } else {
            for (InterfaceC0884p interfaceC0884p : interfaceC0884pArrC) {
                try {
                    if (interfaceC0884p.i(c0877i)) {
                        this.f3936b = interfaceC0884p;
                        AbstractC2240a.g(true);
                        c0877i.e();
                        break;
                    } else {
                        aVarP.j(interfaceC0884p.j());
                        boolean z10 = this.f3936b != null || c0877i.getPosition() == j10;
                        AbstractC2240a.g(z10);
                        c0877i.e();
                    }
                } catch (EOFException unused) {
                    if (this.f3936b != null || c0877i.getPosition() == j10) {
                    }
                } catch (Throwable th) {
                    AbstractC2240a.g(this.f3936b != null || c0877i.getPosition() == j10);
                    c0877i.e();
                    throw th;
                }
                AbstractC2240a.g(z10);
                c0877i.e();
            }
            if (this.f3936b == null) {
                throw new m0("None of the available extractors (" + K6.g.g(", ").d(com.google.common.collect.F.k(AbstractC1768x.s(interfaceC0884pArrC), new K6.f() { // from class: J0.c
                    @Override // K6.f
                    public final Object apply(Object obj) {
                        return ((InterfaceC0884p) obj).f().getClass().getSimpleName();
                    }
                })) + ") could read the stream.", (Uri) AbstractC2240a.e(uri), aVarP.k());
            }
        }
        this.f3936b.b(rVar);
    }

    @Override // J0.P
    public void release() {
        InterfaceC0884p interfaceC0884p = this.f3936b;
        if (interfaceC0884p != null) {
            interfaceC0884p.release();
            this.f3936b = null;
        }
        this.f3937c = null;
    }
}
