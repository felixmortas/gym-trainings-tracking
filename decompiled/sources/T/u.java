package T;

import Wb.AbstractC1026f;
import Wb.InterfaceC1024d;
import Wb.InterfaceC1025e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class u implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p041cc.a f7510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0914a f7511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC1024d f7512d;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f7514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f7515c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7517e;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7515c = obj;
            this.f7517e |= androidx.customview.widget.a.INVALID_ID;
            return u.this.e(null, this);
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f7519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f7520c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7522e;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7520c = obj;
            this.f7522e |= androidx.customview.widget.a.INVALID_ID;
            return u.this.b(null, this);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7523a;

        c(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
            return ((c) create(interfaceC1025e, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new c(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f7523a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            return H.f36859a;
        }
    }

    public u(String filePath) {
        kotlin.jvm.internal.q.g(filePath, "filePath");
        this.f7509a = filePath;
        this.f7510b = p041cc.c.b(false, 1, null);
        this.f7511c = new C0914a(0);
        this.f7512d = AbstractC1026f.o(new c(null));
    }

    @Override // T.n
    public Object a(Ab.d dVar) {
        return kotlin.coroutines.jvm.internal.b.c(this.f7511c.d());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // T.n
    public Object b(Function2 function2, Ab.d dVar) throws Throwable {
        b bVar;
        p041cc.a aVar;
        Throwable th;
        boolean z10;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f7522e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f7522e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.f7520c;
        Object objE = Bb.b.e();
        int i11 = bVar.f7522e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = bVar.f7519b;
            aVar = (p041cc.a) bVar.f7518a;
            try {
                p293vb.s.b(obj);
                if (z10) {
                    aVar.c(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z10) {
                    aVar.c(null);
                }
                throw th;
            }
        }
        p293vb.s.b(obj);
        p041cc.a aVar2 = this.f7510b;
        boolean zB = aVar2.b(null);
        try {
            Object objA = kotlin.coroutines.jvm.internal.b.a(zB);
            bVar.f7518a = aVar2;
            bVar.f7519b = zB;
            bVar.f7522e = 1;
            Object objInvoke = function2.invoke(objA, bVar);
            if (objInvoke == objE) {
                return objE;
            }
            aVar = aVar2;
            obj = objInvoke;
            z10 = zB;
            if (z10) {
                aVar.c(null);
            }
            return obj;
        } catch (Throwable th3) {
            aVar = aVar2;
            th = th3;
            z10 = zB;
            if (z10) {
                aVar.c(null);
            }
            throw th;
        }
    }

    @Override // T.n
    public InterfaceC1024d c() {
        return this.f7512d;
    }

    @Override // T.n
    public Object d(Ab.d dVar) {
        return kotlin.coroutines.jvm.internal.b.c(this.f7511c.b());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // T.n
    public Object e(Function1 function1, Ab.d dVar) throws Throwable {
        a aVar;
        p041cc.a aVar2;
        Throwable th;
        p041cc.a aVar3;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f7517e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f7517e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f7515c;
        Object objE = Bb.b.e();
        int i11 = aVar.f7517e;
        try {
            if (i11 == 0) {
                p293vb.s.b(obj);
                aVar2 = this.f7510b;
                aVar.f7513a = function1;
                aVar.f7514b = aVar2;
                aVar.f7517e = 1;
                if (aVar2.a(null, aVar) != objE) {
                }
                return objE;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar3 = (p041cc.a) aVar.f7513a;
                try {
                    p293vb.s.b(obj);
                    aVar3.c(null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    aVar3.c(null);
                    throw th;
                }
            }
            p041cc.a aVar4 = (p041cc.a) aVar.f7514b;
            Function1 function2 = (Function1) aVar.f7513a;
            p293vb.s.b(obj);
            aVar2 = aVar4;
            function1 = function2;
            aVar.f7513a = aVar2;
            aVar.f7514b = null;
            aVar.f7517e = 2;
            Object objInvoke = function1.invoke(aVar);
            if (objInvoke != objE) {
                p041cc.a aVar5 = aVar2;
                obj = objInvoke;
                aVar3 = aVar5;
                aVar3.c(null);
                return obj;
            }
            return objE;
        } catch (Throwable th3) {
            p041cc.a aVar6 = aVar2;
            th = th3;
            aVar3 = aVar6;
            aVar3.c(null);
            throw th;
        }
    }
}
