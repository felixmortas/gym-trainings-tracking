package p123ia;

import java.lang.ref.Reference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
final class k implements e, AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f29626c = Logger.getLogger(k.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f29627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f29628b = b.q();

    static class a extends Throwable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f29629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f29630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final p123ia.c f29631c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f29632d;

        a(p123ia.c cVar) {
            super("Thread [" + Thread.currentThread().getName() + "] opened scope for " + cVar + " here:");
            this.f29629a = Thread.currentThread().getName();
            this.f29630b = Thread.currentThread().getId();
            this.f29631c = cVar;
        }
    }

    static class b extends p136ja.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ConcurrentHashMap f29633f;

        b(ConcurrentHashMap concurrentHashMap) {
            super(false, false, concurrentHashMap);
            this.f29633f = concurrentHashMap;
            Thread thread = new Thread(this);
            thread.setName("weak-ref-cleaner-strictcontextstorage");
            thread.setPriority(1);
            thread.setDaemon(true);
            thread.setContextClassLoader(null);
            thread.start();
        }

        public static /* synthetic */ boolean p(a aVar) {
            return !aVar.f29632d;
        }

        static b q() {
            return new b(new ConcurrentHashMap());
        }

        List r() {
            List list = (List) this.f29633f.values().stream().filter(new Predicate() { // from class: ia.l
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return k.b.p((k.a) obj);
                }
            }).collect(Collectors.toList());
            this.f29633f.clear();
            return list;
        }

        @Override // p136ja.b, p136ja.a, java.lang.Runnable
        public void run() {
            while (!Thread.interrupted()) {
                try {
                    Reference referenceRemove = remove();
                    a aVar = referenceRemove != null ? (a) this.f29633f.remove(referenceRemove) : null;
                    if (aVar != null && !aVar.f29632d) {
                        k.f29626c.log(Level.SEVERE, "Scope garbage collected before being closed.", (Throwable) k.o(aVar));
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }

    final class c implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j f29634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a f29635b;

        c(j jVar, a aVar) {
            this.f29634a = jVar;
            this.f29635b = aVar;
            k.this.f29628b.g(this, aVar);
        }

        @Override // p123ia.j, java.lang.AutoCloseable
        public void close() {
            this.f29635b.f29632d = true;
            k.this.f29628b.h(this);
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            for (int i10 = 0; i10 < stackTrace.length; i10++) {
                StackTraceElement stackTraceElement = stackTrace[i10];
                if (stackTraceElement.getClassName().equals(c.class.getName()) && stackTraceElement.getMethodName().equals("close")) {
                    int i11 = i10 + 2;
                    int i12 = i10 + 1;
                    if (i12 < stackTrace.length) {
                        StackTraceElement stackTraceElement2 = stackTrace[i12];
                        if (stackTraceElement2.getClassName().equals("kotlin.jdk7.AutoCloseableKt") && stackTraceElement2.getMethodName().equals("closeFinally") && i11 < stackTrace.length) {
                            i11 = i10 + 3;
                        }
                    }
                    if (stackTrace[i11].getMethodName().equals("invokeSuspend")) {
                        i11++;
                    }
                    if (i11 < stackTrace.length) {
                        StackTraceElement stackTraceElement3 = stackTrace[i11];
                        if (stackTraceElement3.getClassName().equals("kotlin.coroutines.jvm.internal.BaseContinuationImpl") && stackTraceElement3.getMethodName().equals("resumeWith")) {
                            throw new AssertionError("Attempting to close a Scope created by Context.makeCurrent from inside a Kotlin coroutine. This is not allowed. Use Context.asContextElement provided by opentelemetry-extension-kotlin instead of makeCurrent.");
                        }
                    } else {
                        continue;
                    }
                }
            }
            if (Thread.currentThread().getId() != this.f29635b.f29630b) {
                throw new IllegalStateException(String.format("Thread [%s] opened scope, but thread [%s] closed it", this.f29635b.f29629a, Thread.currentThread().getName()), this.f29635b);
            }
            this.f29634a.close();
        }

        public String toString() {
            String message = this.f29635b.getMessage();
            return message != null ? message : super.toString();
        }
    }

    private k(e eVar) {
        this.f29627a = eVar;
    }

    static AssertionError o(a aVar) {
        AssertionError assertionError = new AssertionError("Thread [" + aVar.f29629a + "] opened a scope of " + aVar.f29631c + " here:");
        assertionError.setStackTrace(aVar.getStackTrace());
        return assertionError;
    }

    static k v(e eVar) {
        return new k(eVar);
    }

    @Override // p123ia.e
    public p123ia.c a() {
        return this.f29627a.a();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f29628b.c();
        List listR = this.f29628b.r();
        if (listR.isEmpty()) {
            return;
        }
        if (listR.size() > 1) {
            f29626c.log(Level.SEVERE, "Multiple scopes leaked - first will be thrown as an error.");
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                f29626c.log(Level.SEVERE, "Scope leaked", (Throwable) o((a) it.next()));
            }
        }
        throw o((a) listR.get(0));
    }

    @Override // p123ia.e
    public j k(p123ia.c cVar) {
        int i10;
        j jVarK = this.f29627a.k(cVar);
        a aVar = new a(cVar);
        StackTraceElement[] stackTrace = aVar.getStackTrace();
        for (int i11 = 0; i11 < stackTrace.length; i11++) {
            StackTraceElement stackTraceElement = stackTrace[i11];
            if (stackTraceElement.getClassName().equals(p123ia.c.class.getName()) && stackTraceElement.getMethodName().equals("makeCurrent") && (i10 = i11 + 2) < stackTrace.length) {
                StackTraceElement stackTraceElement2 = stackTrace[i10];
                if (stackTraceElement2.getClassName().equals("kotlin.coroutines.jvm.internal.BaseContinuationImpl") && stackTraceElement2.getMethodName().equals("resumeWith")) {
                    throw new AssertionError("Attempting to call Context.makeCurrent from inside a Kotlin coroutine. This is not allowed. Use Context.asContextElement provided by opentelemetry-extension-kotlin instead of makeCurrent.");
                }
            }
        }
        int i12 = 1;
        while (i12 < stackTrace.length) {
            String className = stackTrace[i12].getClassName();
            if (!className.startsWith("io.opentelemetry.api.") && !className.startsWith("io.opentelemetry.sdk.testing.context.SettableContextStorageProvider") && !className.startsWith("io.opentelemetry.context.")) {
                break;
            }
            i12++;
        }
        aVar.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i12, stackTrace.length));
        return new c(jVarK, aVar);
    }
}
