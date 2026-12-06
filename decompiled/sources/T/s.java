package T;

import Tb.AbstractC0961x;
import Tb.InterfaceC0957v;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p041cc.a f7492a = p041cc.c.b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0957v f7493b = AbstractC0961x.b(null, 1, null);

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f7495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f7496c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7498e;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7496c = obj;
            this.f7498e |= androidx.customview.widget.a.INVALID_ID;
            return s.this.c(this);
        }
    }

    public final Object a(Ab.d dVar) {
        Object objV = this.f7493b.v(dVar);
        return objV == Bb.b.e() ? objV : H.f36859a;
    }

    protected abstract Object b(Ab.d dVar);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Ab.d dVar) throws Throwable {
        a aVar;
        p041cc.a aVar2;
        s sVar;
        p041cc.a aVar3;
        Throwable th;
        s sVar2;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f7498e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f7498e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f7496c;
        Object objE = Bb.b.e();
        int i11 = aVar.f7498e;
        try {
            if (i11 == 0) {
                p293vb.s.b(obj);
                if (this.f7493b.isCompleted()) {
                    return H.f36859a;
                }
                aVar2 = this.f7492a;
                aVar.f7494a = this;
                aVar.f7495b = aVar2;
                aVar.f7498e = 1;
                if (aVar2.a(null, aVar) != objE) {
                    sVar = this;
                }
                return objE;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar3 = (p041cc.a) aVar.f7495b;
                sVar2 = (s) aVar.f7494a;
                try {
                    p293vb.s.b(obj);
                    InterfaceC0957v interfaceC0957v = sVar2.f7493b;
                    H h10 = H.f36859a;
                    interfaceC0957v.b0(h10);
                    aVar3.c(null);
                    return h10;
                } catch (Throwable th2) {
                    th = th2;
                    aVar3.c(null);
                    throw th;
                }
            }
            p041cc.a aVar4 = (p041cc.a) aVar.f7495b;
            sVar = (s) aVar.f7494a;
            p293vb.s.b(obj);
            aVar2 = aVar4;
            if (sVar.f7493b.isCompleted()) {
                H h11 = H.f36859a;
                aVar2.c(null);
                return h11;
            }
            aVar.f7494a = sVar;
            aVar.f7495b = aVar2;
            aVar.f7498e = 2;
            if (sVar.b(aVar) != objE) {
                aVar3 = aVar2;
                sVar2 = sVar;
                InterfaceC0957v interfaceC0957v2 = sVar2.f7493b;
                H h12 = H.f36859a;
                interfaceC0957v2.b0(h12);
                aVar3.c(null);
                return h12;
            }
            return objE;
        } catch (Throwable th3) {
            aVar3 = aVar2;
            th = th3;
            aVar3.c(null);
            throw th;
        }
    }
}
