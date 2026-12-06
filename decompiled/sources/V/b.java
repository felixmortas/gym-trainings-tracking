package V;

import Cc.AbstractC0721l;
import Cc.H;
import Cc.InterfaceC0716g;
import Cc.N;
import T.r;
import java.io.Closeable;
import java.io.FileNotFoundException;
import kotlin.jvm.internal.q;
import p293vb.AbstractC2327e;
import p293vb.s;

/* JADX INFO: loaded from: classes.dex */
public class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0721l f8540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N f8541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f8542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final V.a f8543d;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f8546c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8548e;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8546c = obj;
            this.f8548e |= androidx.customview.widget.a.INVALID_ID;
            return b.j(b.this, this);
        }
    }

    public b(AbstractC0721l fileSystem, N path, c serializer) {
        q.g(fileSystem, "fileSystem");
        q.g(path, "path");
        q.g(serializer, "serializer");
        this.f8540a = fileSystem;
        this.f8541b = path;
        this.f8542c = serializer;
        this.f8543d = new V.a(false);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[Catch: FileNotFoundException -> 0x0086, TRY_ENTER, TryCatch #4 {FileNotFoundException -> 0x0086, blocks: (B:41:0x0082, B:44:0x008a, B:19:0x0042), top: B:58:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x008a A[Catch: FileNotFoundException -> 0x0086, TRY_LEAVE, TryCatch #4 {FileNotFoundException -> 0x0086, blocks: (B:41:0x0082, B:44:0x008a, B:19:0x0042), top: B:58:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object j(b bVar, Ab.d dVar) throws Throwable {
        a aVar;
        b bVar2;
        FileNotFoundException e10;
        Closeable closeable;
        Throwable th;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f8548e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f8548e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = bVar.new a(dVar);
            }
        } else {
            aVar = bVar.new a(dVar);
        }
        Object obj = aVar.f8546c;
        Object objE = Bb.b.e();
        int i11 = aVar.f8548e;
        Throwable th2 = null;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) aVar.f8545b;
            bVar2 = (b) aVar.f8544a;
            try {
                s.b(obj);
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Throwable th5) {
                        try {
                            AbstractC2327e.a(th, th5);
                        } catch (FileNotFoundException e11) {
                            e10 = e11;
                            if (bVar2.f8540a.g(bVar2.f8541b)) {
                                throw e10;
                            }
                            return bVar2.f8542c.a();
                        }
                    }
                }
                th2 = th;
                obj = null;
            }
            if (th2 == null) {
                throw th2;
            }
            q.d(obj);
            return obj;
        }
        s.b(obj);
        bVar.f();
        try {
            InterfaceC0716g interfaceC0716gD = H.d(bVar.f8540a.l(bVar.f8541b));
            try {
                c cVar = bVar.f8542c;
                aVar.f8544a = bVar;
                aVar.f8545b = interfaceC0716gD;
                aVar.f8548e = 1;
                Object objB = cVar.b(interfaceC0716gD, aVar);
                if (objB == objE) {
                    return objE;
                }
                bVar2 = bVar;
                closeable = interfaceC0716gD;
                obj = objB;
                if (closeable != null) {
                    closeable.close();
                }
                if (th2 == null) {
                    throw th2;
                }
                q.d(obj);
                return obj;
            } catch (Throwable th6) {
                bVar2 = bVar;
                closeable = interfaceC0716gD;
                th = th6;
                if (closeable != null) {
                    closeable.close();
                }
                th2 = th;
                obj = null;
            }
        } catch (FileNotFoundException e12) {
            bVar2 = bVar;
            e10 = e12;
            if (bVar2.f8540a.g(bVar2.f8541b)) {
                return bVar2.f8542c.a();
            }
            throw e10;
        }
    }

    @Override // T.r
    public Object c(Ab.d dVar) {
        return j(this, dVar);
    }

    @Override // T.InterfaceC0915b
    public void close() {
        this.f8543d.b(true);
    }

    protected final void f() {
        if (this.f8543d.a()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    protected final AbstractC0721l g() {
        return this.f8540a;
    }

    protected final N h() {
        return this.f8541b;
    }

    protected final c i() {
        return this.f8542c;
    }
}
