package kc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p293vb.AbstractC2324b;
import p293vb.AbstractC2325c;
import p293vb.C2323a;
import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC2154a f30902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f30903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f30904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30905d;

    static final class a extends kotlin.coroutines.jvm.internal.k implements Jb.n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f30906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f30907c;

        a(Ab.d dVar) {
            super(3, dVar);
        }

        @Override // Jb.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC2325c abstractC2325c, p293vb.H h10, Ab.d dVar) {
            a aVar = T.this.new a(dVar);
            aVar.f30907c = abstractC2325c;
            return aVar.invokeSuspend(p293vb.H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f30906b;
            if (i10 == 0) {
                p293vb.s.b(obj);
                AbstractC2325c abstractC2325c = (AbstractC2325c) this.f30907c;
                byte bF = T.this.f30902a.F();
                if (bF == 1) {
                    return T.this.j(true);
                }
                if (bF == 0) {
                    return T.this.j(false);
                }
                if (bF != 6) {
                    if (bF == 8) {
                        return T.this.f();
                    }
                    AbstractC2154a.x(T.this.f30902a, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    throw new C2330h();
                }
                T t10 = T.this;
                this.f30906b = 1;
                obj = t10.h(abstractC2325c, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
            }
            return (jc.i) obj;
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f30909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f30910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f30911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f30912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f30913e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f30915g;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f30913e = obj;
            this.f30915g |= androidx.customview.widget.a.INVALID_ID;
            return T.this.h(null, this);
        }
    }

    public T(jc.g configuration, AbstractC2154a lexer) {
        kotlin.jvm.internal.q.g(configuration, "configuration");
        kotlin.jvm.internal.q.g(lexer, "lexer");
        this.f30902a = lexer;
        this.f30903b = configuration.p();
        this.f30904c = configuration.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final jc.i f() {
        byte bJ = this.f30902a.j();
        if (this.f30902a.F() == 4) {
            AbstractC2154a.x(this.f30902a, "Unexpected leading comma", 0, null, 6, null);
            throw new C2330h();
        }
        ArrayList arrayList = new ArrayList();
        while (this.f30902a.e()) {
            arrayList.add(e());
            bJ = this.f30902a.j();
            if (bJ != 4) {
                AbstractC2154a abstractC2154a = this.f30902a;
                boolean z10 = bJ == 9;
                int i10 = abstractC2154a.f30940a;
                if (!z10) {
                    AbstractC2154a.x(abstractC2154a, "Expected end of the array or comma", i10, null, 4, null);
                    throw new C2330h();
                }
            }
        }
        if (bJ == 8) {
            this.f30902a.k((byte) 9);
        } else if (bJ == 4) {
            if (!this.f30904c) {
                F.h(this.f30902a, "array");
                throw new C2330h();
            }
            this.f30902a.k((byte) 9);
        }
        return new jc.c(arrayList);
    }

    private final jc.i g() {
        return (jc.i) AbstractC2324b.b(new C2323a(new a(null)), p293vb.H.f36859a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(p293vb.AbstractC2325c r20, Ab.d r21) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.T.h(vb.c, Ab.d):java.lang.Object");
    }

    private final jc.i i() {
        byte bK = this.f30902a.k((byte) 6);
        if (this.f30902a.F() == 4) {
            AbstractC2154a.x(this.f30902a, "Unexpected leading comma", 0, null, 6, null);
            throw new C2330h();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (this.f30902a.e()) {
            String strQ = this.f30903b ? this.f30902a.q() : this.f30902a.o();
            this.f30902a.k((byte) 5);
            linkedHashMap.put(strQ, e());
            bK = this.f30902a.j();
            if (bK != 4) {
                if (bK == 7) {
                    break;
                }
                AbstractC2154a.x(this.f30902a, "Expected end of the object or comma", 0, null, 6, null);
                throw new C2330h();
            }
        }
        if (bK == 6) {
            this.f30902a.k((byte) 7);
        } else if (bK == 4) {
            if (!this.f30904c) {
                F.i(this.f30902a, null, 1, null);
                throw new C2330h();
            }
            this.f30902a.k((byte) 7);
        }
        return new jc.v(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final jc.y j(boolean z10) {
        String strQ = (this.f30903b || !z10) ? this.f30902a.q() : this.f30902a.o();
        return (z10 || !kotlin.jvm.internal.q.b(strQ, "null")) ? new jc.p(strQ, z10, null, 4, null) : jc.t.INSTANCE;
    }

    public final jc.i e() {
        byte bF = this.f30902a.F();
        if (bF == 1) {
            return j(true);
        }
        if (bF == 0) {
            return j(false);
        }
        if (bF == 6) {
            int i10 = this.f30905d + 1;
            this.f30905d = i10;
            jc.i iVarG = i10 == 200 ? g() : i();
            this.f30905d--;
            return iVarG;
        }
        if (bF == 8) {
            return f();
        }
        AbstractC2154a.x(this.f30902a, "Cannot read Json element because of unexpected " + AbstractC2155b.c(bF), 0, null, 6, null);
        throw new C2330h();
    }
}
