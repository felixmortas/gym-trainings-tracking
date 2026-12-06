package T;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.J;
import p293vb.AbstractC2327e;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7320a = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: T.g$a$a, reason: collision with other inner class name */
        static final class C0154a extends kotlin.coroutines.jvm.internal.l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7321a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f7322b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f7323c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0154a(List list, Ab.d dVar) {
                super(2, dVar);
                this.f7323c = list;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(m mVar, Ab.d dVar) {
                return ((C0154a) create(mVar, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                C0154a c0154a = new C0154a(this.f7323c, dVar);
                c0154a.f7322b = obj;
                return c0154a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Bb.b.e();
                int i10 = this.f7321a;
                if (i10 == 0) {
                    p293vb.s.b(obj);
                    m mVar = (m) this.f7322b;
                    a aVar = g.f7320a;
                    List list = this.f7323c;
                    this.f7321a = 1;
                    if (aVar.c(list, mVar, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p293vb.s.b(obj);
                }
                return H.f36859a;
            }
        }

        static final class b extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f7324a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f7325b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f7326c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f7328e;

            b(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f7326c = obj;
                this.f7328e |= androidx.customview.widget.a.INVALID_ID;
                return a.this.c(null, null, this);
            }
        }

        static final class c extends kotlin.coroutines.jvm.internal.l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f7329a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f7330b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f7331c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f7332d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f7333e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ List f7334f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ List f7335g;

            /* JADX INFO: renamed from: T.g$a$c$a, reason: collision with other inner class name */
            static final class C0155a extends kotlin.coroutines.jvm.internal.l implements Function1 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f7336a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ f f7337b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0155a(f fVar, Ab.d dVar) {
                    super(1, dVar);
                    this.f7337b = fVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Ab.d create(Ab.d dVar) {
                    return new C0155a(this.f7337b, dVar);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Ab.d dVar) {
                    return ((C0155a) create(dVar)).invokeSuspend(H.f36859a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objE = Bb.b.e();
                    int i10 = this.f7336a;
                    if (i10 == 0) {
                        p293vb.s.b(obj);
                        f fVar = this.f7337b;
                        this.f7336a = 1;
                        if (fVar.c(this) == objE) {
                            return objE;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p293vb.s.b(obj);
                    }
                    return H.f36859a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(List list, List list2, Ab.d dVar) {
                super(2, dVar);
                this.f7334f = list;
                this.f7335g = list2;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Object obj, Ab.d dVar) {
                return ((c) create(obj, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                c cVar = new c(this.f7334f, this.f7335g, dVar);
                cVar.f7333e = obj;
                return cVar;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x004a  */
            /* JADX WARN: Code duplicated, block: B:16:0x0061  */
            /* JADX WARN: Code duplicated, block: B:19:0x006e  */
            /* JADX WARN: Code duplicated, block: B:22:0x0088  */
            /* JADX WARN: Code duplicated, block: B:23:0x008a  */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = Bb.b.e()
                    int r1 = r9.f7332d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.f7329a
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.f7333e
                    java.util.List r4 = (java.util.List) r4
                    p293vb.s.b(r10)
                    goto L44
                L1a:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r0)
                    throw r10
                L22:
                    java.lang.Object r1 = r9.f7331c
                    java.lang.Object r4 = r9.f7330b
                    T.f r4 = (T.f) r4
                    java.lang.Object r5 = r9.f7329a
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.f7333e
                    java.util.List r6 = (java.util.List) r6
                    p293vb.s.b(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L66
                L37:
                    p293vb.s.b(r10)
                    java.lang.Object r10 = r9.f7333e
                    java.util.List r1 = r9.f7334f
                    java.util.List r4 = r9.f7335g
                    java.util.Iterator r1 = r1.iterator()
                L44:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8c
                    java.lang.Object r5 = r1.next()
                    T.f r5 = (T.f) r5
                    r9.f7333e = r4
                    r9.f7329a = r1
                    r9.f7330b = r5
                    r9.f7331c = r10
                    r9.f7332d = r3
                    java.lang.Object r6 = r5.b(r10, r9)
                    if (r6 != r0) goto L61
                    goto L87
                L61:
                    r8 = r1
                    r1 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r8
                L66:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L8a
                    T.g$a$c$a r10 = new T.g$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.f7333e = r4
                    r9.f7329a = r5
                    r9.f7330b = r7
                    r9.f7331c = r7
                    r9.f7332d = r2
                    java.lang.Object r10 = r6.a(r1, r9)
                    if (r10 != r0) goto L88
                L87:
                    return r0
                L88:
                    r1 = r5
                    goto L44
                L8a:
                    r10 = r1
                    goto L88
                L8c:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: T.g.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x006f  */
        /* JADX WARN: Code duplicated, block: B:37:0x0098  */
        /* JADX WARN: Code duplicated, block: B:39:0x009b  */
        /* JADX WARN: Code duplicated, block: B:43:0x0081 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0069->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0089 -> B:25:0x0069). Please report as a decompilation issue!!! */
        public final Object c(List list, m mVar, Ab.d dVar) throws Throwable {
            b bVar;
            List list2;
            J j10;
            Iterator it;
            Throwable th;
            Function1 function1;
            if (dVar instanceof b) {
                bVar = (b) dVar;
                int i10 = bVar.f7328e;
                if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    bVar.f7328e = i10 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    bVar = new b(dVar);
                }
            } else {
                bVar = new b(dVar);
            }
            Object obj = bVar.f7326c;
            Object objE = Bb.b.e();
            int i11 = bVar.f7328e;
            if (i11 == 0) {
                p293vb.s.b(obj);
                ArrayList arrayList = new ArrayList();
                Function2 cVar = new c(list, arrayList, null);
                bVar.f7324a = arrayList;
                bVar.f7328e = 1;
                if (mVar.a(cVar, bVar) != objE) {
                    list2 = arrayList;
                }
                return objE;
            }
            if (i11 == 1) {
                list2 = (List) bVar.f7324a;
                p293vb.s.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) bVar.f7325b;
                j10 = (J) bVar.f7324a;
                try {
                    p293vb.s.b(obj);
                } catch (Throwable th2) {
                    Object obj2 = j10.f30994a;
                    if (obj2 == null) {
                        j10.f30994a = th2;
                    } else {
                        kotlin.jvm.internal.q.d(obj2);
                        AbstractC2327e.a((Throwable) obj2, th2);
                    }
                }
            }
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                bVar.f7324a = j10;
                bVar.f7325b = it;
                bVar.f7328e = 2;
                if (function1.invoke(bVar) == objE) {
                    return objE;
                }
            }
            th = (Throwable) j10.f30994a;
            if (th == null) {
                return H.f36859a;
            }
            throw th;
            j10 = new J();
            it = list2.iterator();
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                bVar.f7324a = j10;
                bVar.f7325b = it;
                bVar.f7328e = 2;
                if (function1.invoke(bVar) == objE) {
                    return objE;
                }
            }
            th = (Throwable) j10.f30994a;
            if (th == null) {
                return H.f36859a;
            }
            throw th;
        }

        public final Function2 b(List migrations) {
            kotlin.jvm.internal.q.g(migrations, "migrations");
            return new C0154a(migrations, null);
        }

        private a() {
        }
    }
}
