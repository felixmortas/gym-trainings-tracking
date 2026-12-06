package T;

import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    static final class a extends kotlin.coroutines.jvm.internal.l implements Jb.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7526b;

        a(Ab.d dVar) {
            super(3, dVar);
        }

        public final Object a(r rVar, boolean z10, Ab.d dVar) {
            a aVar = new a(dVar);
            aVar.f7526b = rVar;
            return aVar.invokeSuspend(H.f36859a);
        }

        @Override // Jb.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((r) obj, ((Boolean) obj2).booleanValue(), (Ab.d) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f7525a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
                return obj;
            }
            p293vb.s.b(obj);
            r rVar = (r) this.f7526b;
            this.f7525a = 1;
            Object objC = rVar.c(this);
            return objC == objE ? objE : objC;
        }
    }

    public static final Object a(x xVar, Ab.d dVar) {
        return xVar.b(new a(null), dVar);
    }
}
