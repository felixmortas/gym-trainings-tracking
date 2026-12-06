package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import kotlin.jvm.internal.q;
import p293vb.r;
import p293vb.s;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements Ab.d, e, Serializable {
    private final Ab.d completion;

    public a(Ab.d dVar) {
        this.completion = dVar;
    }

    public Ab.d create(Ab.d completion) {
        q.g(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public e getCallerFrame() {
        Ab.d dVar = this.completion;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    public final Ab.d getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return g.d(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    protected void releaseIntercepted() {
    }

    @Override // Ab.d
    public final void resumeWith(Object obj) {
        Ab.d dVar = this;
        while (true) {
            h.b(dVar);
            a aVar = (a) dVar;
            Ab.d dVar2 = aVar.completion;
            q.d(dVar2);
            try {
                Object objInvokeSuspend = aVar.invokeSuspend(obj);
                if (objInvokeSuspend == Bb.b.e()) {
                    return;
                } else {
                    obj = r.b(objInvokeSuspend);
                }
            } catch (Throwable th) {
                r.a aVar2 = r.f36884b;
                obj = r.b(s.a(th));
            }
            aVar.releaseIntercepted();
            if (!(dVar2 instanceof a)) {
                dVar2.resumeWith(obj);
                return;
            }
            dVar = dVar2;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb2.append(stackTraceElement);
        return sb2.toString();
    }

    public Ab.d create(Object obj, Ab.d completion) {
        q.g(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
