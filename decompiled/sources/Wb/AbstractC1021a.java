package Wb;

/* JADX INFO: renamed from: Wb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1021a implements InterfaceC1024d {

    /* JADX INFO: renamed from: Wb.a$a, reason: collision with other inner class name */
    static final class C0188a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9123b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9125d;

        C0188a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9123b = obj;
            this.f9125d |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC1021a.this.a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Wb.InterfaceC1024d
    public final Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) throws Throwable {
        C0188a c0188a;
        Throwable th;
        Xb.q qVar;
        if (dVar instanceof C0188a) {
            c0188a = (C0188a) dVar;
            int i10 = c0188a.f9125d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0188a.f9125d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0188a = new C0188a(dVar);
            }
        } else {
            c0188a = new C0188a(dVar);
        }
        Object obj = c0188a.f9123b;
        Object objE = Bb.b.e();
        int i11 = c0188a.f9125d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = (Xb.q) c0188a.f9122a;
            try {
                p293vb.s.b(obj);
                qVar.releaseIntercepted();
                return p293vb.H.f36859a;
            } catch (Throwable th2) {
                th = th2;
                qVar.releaseIntercepted();
                throw th;
            }
        }
        p293vb.s.b(obj);
        Xb.q qVar2 = new Xb.q(interfaceC1025e, c0188a.getContext());
        try {
            c0188a.f9122a = qVar2;
            c0188a.f9125d = 1;
            if (e(qVar2, c0188a) == objE) {
                return objE;
            }
            qVar = qVar2;
            qVar.releaseIntercepted();
            return p293vb.H.f36859a;
        } catch (Throwable th3) {
            th = th3;
            qVar = qVar2;
            qVar.releaseIntercepted();
            throw th;
        }
    }

    public abstract Object e(InterfaceC1025e interfaceC1025e, Ab.d dVar);
}
