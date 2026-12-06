package V;

import Cc.AbstractC0721l;
import Cc.N;
import T.InterfaceC0915b;
import T.n;
import T.x;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import p293vb.AbstractC2327e;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes.dex */
public final class e implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0721l f8560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N f8561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f8562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f8563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function0 f8564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final V.a f8565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p041cc.a f8566g;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f8570d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8572f;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8570d = obj;
            this.f8572f |= androidx.customview.widget.a.INVALID_ID;
            return e.this.b(null, this);
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f8575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f8576d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f8577e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f8579g;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8577e = obj;
            this.f8579g |= androidx.customview.widget.a.INVALID_ID;
            return e.this.a(null, this);
        }
    }

    public e(AbstractC0721l fileSystem, N path, c serializer, n coordinator, Function0 onClose) {
        q.g(fileSystem, "fileSystem");
        q.g(path, "path");
        q.g(serializer, "serializer");
        q.g(coordinator, "coordinator");
        q.g(onClose, "onClose");
        this.f8560a = fileSystem;
        this.f8561b = path;
        this.f8562c = serializer;
        this.f8563d = coordinator;
        this.f8564e = onClose;
        this.f8565f = new V.a(false);
        this.f8566g = p041cc.c.b(false, 1, null);
    }

    private final void f() {
        if (this.f8565f.a()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00cf A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TryCatch #2 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ef, B:55:0x00fe, B:54:0x00fb), top: B:72:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7 A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_LEAVE, TryCatch #2 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ef, B:55:0x00fe, B:54:0x00fb), top: B:72:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ef, B:55:0x00fe, B:54:0x00fb), top: B:72:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3, types: [Cc.l] */
    /* JADX WARN: Type inference failed for: r0v5, types: [Cc.l] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [V.e] */
    /* JADX WARN: Type inference failed for: r10v19, types: [Cc.l] */
    /* JADX WARN: Type inference failed for: r10v23, types: [Cc.l] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [cc.a] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [Cc.N] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [Cc.N] */
    /* JADX WARN: Type inference failed for: r2v5, types: [Cc.N, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [cc.a] */
    /* JADX WARN: Type inference failed for: r5v4, types: [Cc.l] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [V.e] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [V.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // T.x
    public Object a(Function2 function2, Ab.d dVar) throws Throwable {
        b bVar;
        ?? r11;
        ?? r10;
        ?? N10;
        N nK;
        g gVar;
        Throwable th;
        InterfaceC0915b interfaceC0915b;
        ?? r12;
        ?? r13;
        ?? r14;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f8579g;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f8579g = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.f8577e;
        Object objE = Bb.b.e();
        ?? r15 = bVar.f8579g;
        try {
            try {
                try {
                    try {
                        try {
                            if (r15 == 0) {
                                s.b(obj);
                                f();
                                nK = this.f8561b.k();
                                if (nK == null) {
                                    throw new IllegalStateException("must have a parent path");
                                }
                                this.f8560a.b(nK, false);
                                p041cc.a aVar = this.f8566g;
                                bVar.f8573a = this;
                                bVar.f8574b = function2;
                                bVar.f8575c = nK;
                                bVar.f8576d = aVar;
                                bVar.f8579g = 1;
                                if (aVar.a(null, bVar) != objE) {
                                    r10 = this;
                                    r11 = aVar;
                                }
                                return objE;
                            }
                            if (r15 != 1) {
                                if (r15 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC0915b = (InterfaceC0915b) bVar.f8576d;
                                N n10 = (N) bVar.f8575c;
                                p041cc.a aVar2 = (p041cc.a) bVar.f8574b;
                                e eVar = (e) bVar.f8573a;
                                try {
                                    s.b(obj);
                                    r13 = eVar;
                                    r12 = n10;
                                    r14 = aVar2;
                                    H h10 = H.f36859a;
                                    try {
                                        interfaceC0915b.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r13.f8560a.g(r12)) {
                                        r13.f8560a.a(r12, r13.f8561b);
                                    }
                                    H h11 = H.f36859a;
                                    r14.c(null);
                                    return H.f36859a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        interfaceC0915b.close();
                                    } catch (Throwable th4) {
                                        AbstractC2327e.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            p041cc.a aVar3 = (p041cc.a) bVar.f8576d;
                            nK = (N) bVar.f8575c;
                            Function2 function3 = (Function2) bVar.f8574b;
                            e eVar2 = (e) bVar.f8573a;
                            s.b(obj);
                            r11 = aVar3;
                            function2 = function3;
                            r10 = eVar2;
                            bVar.f8573a = r10;
                            bVar.f8574b = r11;
                            bVar.f8575c = N10;
                            bVar.f8576d = gVar;
                            bVar.f8579g = 2;
                            if (function2.invoke(gVar, bVar) != objE) {
                                r12 = N10;
                                interfaceC0915b = gVar;
                                r13 = r10;
                                r14 = r11;
                                H h12 = H.f36859a;
                                interfaceC0915b.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (r13.f8560a.g(r12)) {
                                    r13.f8560a.a(r12, r13.f8561b);
                                }
                                H h13 = H.f36859a;
                                r14.c(null);
                                return H.f36859a;
                            }
                            return objE;
                        } catch (Throwable th5) {
                            th = th5;
                            interfaceC0915b = gVar;
                            interfaceC0915b.close();
                            throw th;
                        }
                        r10.f8560a.f(N10, false);
                        gVar = new g(r10.f8560a, N10, r10.f8562c);
                    } catch (IOException e10) {
                        e = e10;
                        if (r10.f8560a.g(N10)) {
                            try {
                                r10.f8560a.e(N10);
                            } catch (IOException unused) {
                            }
                        }
                        throw e;
                    }
                    N10 = nK.n(r10.f8561b.g() + ".tmp");
                } catch (Throwable th6) {
                    th = th6;
                    r11.c(null);
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
                r10 = bVar;
                r11 = r15;
                N10 = objE;
            }
        } catch (Throwable th7) {
            th = th7;
            r11 = r15;
            r11.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: all -> 0x007e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x007e, blocks: (B:31:0x007d, B:40:0x008e, B:39:0x008b, B:36:0x0086), top: B:54:0x0022, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [V.e] */
    /* JADX WARN: Type inference failed for: r0v14, types: [V.e] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [V.e$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [V.e] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [Jb.n] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // T.x
    public Object b(Jb.n nVar, Ab.d dVar) throws Throwable {
        ?? aVar;
        Throwable th;
        InterfaceC0915b interfaceC0915b;
        ?? r10;
        ?? r11;
        if (dVar instanceof a) {
            a aVar2 = (a) dVar;
            int i10 = aVar2.f8572f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar2.f8572f = i10 - androidx.customview.widget.a.INVALID_ID;
                aVar = aVar2;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f8570d;
        Object objE = Bb.b.e();
        int i11 = aVar.f8572f;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                nVar = aVar.f8569c;
                interfaceC0915b = (InterfaceC0915b) aVar.f8568b;
                aVar = (e) aVar.f8567a;
                try {
                    s.b(obj);
                    r11 = aVar;
                    r10 = nVar;
                    try {
                        interfaceC0915b.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        p041cc.a.C0314a.b(r11.f8566g, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        interfaceC0915b.close();
                    } catch (Throwable th4) {
                        AbstractC2327e.a(th, th4);
                    }
                    throw th;
                }
            }
            s.b(obj);
            f();
            boolean zA = p041cc.a.C0314a.a(this.f8566g, null, 1, null);
            try {
                V.b bVar = new V.b(this.f8560a, this.f8561b, this.f8562c);
                try {
                    Boolean boolA = kotlin.coroutines.jvm.internal.b.a(zA);
                    aVar.f8567a = this;
                    aVar.f8568b = bVar;
                    aVar.f8569c = zA;
                    aVar.f8572f = 1;
                    Object objInvoke = nVar.invoke(bVar, boolA, aVar);
                    if (objInvoke == objE) {
                        return objE;
                    }
                    obj = objInvoke;
                    r10 = zA;
                    r11 = this;
                    interfaceC0915b = bVar;
                    interfaceC0915b.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        p041cc.a.C0314a.b(r11.f8566g, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    nVar = zA;
                    aVar = this;
                    interfaceC0915b = bVar;
                    interfaceC0915b.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                nVar = zA;
                aVar = this;
                if (nVar != 0) {
                    p041cc.a.C0314a.b(aVar.f8566g, null, 1, null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (nVar != 0) {
                p041cc.a.C0314a.b(aVar.f8566g, null, 1, null);
            }
            throw th;
        }
    }

    @Override // T.InterfaceC0915b
    public void close() {
        this.f8565f.b(true);
        this.f8564e.invoke();
    }

    @Override // T.x
    public n d() {
        return this.f8563d;
    }
}
