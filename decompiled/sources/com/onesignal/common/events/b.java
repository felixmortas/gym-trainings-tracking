package com.onesignal.common.events;

import Ab.d;
import Tb.AbstractC0928g;
import Tb.J;
import Tb.Y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f23669a;

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23670a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1 f23672c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, d dVar) {
            super(1, dVar);
            this.f23672c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return b.this.new a(this.f23672c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listF0;
            Bb.b.e();
            if (this.f23670a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            List list = b.this.f23669a;
            b bVar = b.this;
            synchronized (list) {
                listF0 = AbstractC2399p.F0(bVar.f23669a);
            }
            Iterator it = listF0.iterator();
            while (it.hasNext()) {
                this.f23672c.invoke(it.next());
            }
            return H.f36859a;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.common.events.b$b, reason: collision with other inner class name */
    static final class C0394b extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f23674b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2 f23676d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0394b(Function2 function2, d dVar) {
            super(2, dVar);
            this.f23676d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(Object obj, d dVar) {
            return b.this.new C0394b(this.f23676d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, d dVar) {
            return ((C0394b) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listF0;
            Iterator it;
            Object objE = Bb.b.e();
            int i10 = this.f23674b;
            if (i10 == 0) {
                s.b(obj);
                List list = b.this.f23669a;
                b bVar = b.this;
                synchronized (list) {
                    listF0 = AbstractC2399p.F0(bVar.f23669a);
                }
                it = listF0.iterator();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.f23673a;
                s.b(obj);
            }
            while (it.hasNext()) {
                Object next = it.next();
                Function2 function2 = this.f23676d;
                this.f23673a = it;
                this.f23674b = 1;
                if (function2.invoke(next, this) == objE) {
                    return objE;
                }
            }
            return H.f36859a;
        }
    }

    public b() {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        q.f(listSynchronizedList, "synchronizedList(...)");
        this.f23669a = listSynchronizedList;
    }

    @Override // com.onesignal.common.events.c
    public void B(Object obj) {
        synchronized (this.f23669a) {
            this.f23669a.add(obj);
        }
    }

    public final void d(Function1 callback) {
        List listF0;
        q.g(callback, "callback");
        synchronized (this.f23669a) {
            listF0 = AbstractC2399p.F0(this.f23669a);
        }
        Iterator it = listF0.iterator();
        while (it.hasNext()) {
            callback.invoke(it.next());
        }
    }

    public final void h(Function1 callback) {
        q.g(callback, "callback");
        com.onesignal.common.threading.c.e(new a(callback, null));
    }

    public boolean i() {
        return AbstractC2399p.S(this.f23669a);
    }

    public final void j(b from) {
        q.g(from, "from");
        synchronized (this.f23669a) {
            try {
                Iterator it = from.f23669a.iterator();
                while (it.hasNext()) {
                    B(it.next());
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.onesignal.common.events.c
    public void k(Object obj) {
        synchronized (this.f23669a) {
            this.f23669a.remove(obj);
        }
    }

    public final Object s(Function2 function2, d dVar) {
        Object objG = AbstractC0928g.g(Y.c(), new C0394b(function2, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }
}
