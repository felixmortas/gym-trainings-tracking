package p103h4;

import com.facebook.imagepipeline.producers.AbstractC1395c;
import com.facebook.imagepipeline.producers.InterfaceC1406n;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.l0;
import java.util.Map;
import kotlin.jvm.internal.q;
import p169m4.d;
import p221q4.b;
import p285v3.k;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends F3.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l0 f29365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d f29366i;

    /* JADX INFO: renamed from: h4.a$a, reason: collision with other inner class name */
    public static final class C0552a extends AbstractC1395c {
        C0552a() {
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        protected void f() {
            a.this.B();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        protected void g(Throwable throwable) {
            q.g(throwable, "throwable");
            a.this.C(throwable);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        protected void h(Object obj, int i10) {
            a aVar = a.this;
            aVar.D(obj, i10, aVar.A());
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        protected void i(float f10) {
            a.this.q(f10);
        }
    }

    protected a(d0 producer, l0 settableProducerContext, d requestListener) {
        q.g(producer, "producer");
        q.g(settableProducerContext, "settableProducerContext");
        q.g(requestListener, "requestListener");
        this.f29365h = settableProducerContext;
        this.f29366i = requestListener;
        if (!b.d()) {
            m(settableProducerContext.getExtras());
            if (b.d()) {
                b.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    requestListener.a(settableProducerContext);
                    H h10 = H.f36859a;
                    b.b();
                } catch (Throwable th) {
                    b.b();
                    throw th;
                }
            } else {
                requestListener.a(settableProducerContext);
            }
            if (!b.d()) {
                producer.a(y(), settableProducerContext);
                return;
            }
            b.a("AbstractProducerToDataSourceAdapter()->produceResult");
            try {
                producer.a(y(), settableProducerContext);
                H h11 = H.f36859a;
                return;
            } finally {
                b.b();
            }
        }
        b.a("AbstractProducerToDataSourceAdapter()");
        try {
            m(settableProducerContext.getExtras());
            if (b.d()) {
                b.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    requestListener.a(settableProducerContext);
                    H h12 = H.f36859a;
                    b.b();
                } catch (Throwable th2) {
                    b.b();
                    throw th2;
                }
            } else {
                requestListener.a(settableProducerContext);
            }
            if (b.d()) {
                b.a("AbstractProducerToDataSourceAdapter()->produceResult");
                try {
                    producer.a(y(), settableProducerContext);
                    H h13 = H.f36859a;
                    b.b();
                } finally {
                    b.b();
                }
            } else {
                producer.a(y(), settableProducerContext);
            }
            H h14 = H.f36859a;
        } catch (Throwable th3) {
            b.b();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void B() {
        k.i(i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(Throwable th) {
        if (super.o(th, z(this.f29365h))) {
            this.f29366i.i(this.f29365h, th);
        }
    }

    private final InterfaceC1406n y() {
        return new C0552a();
    }

    public final l0 A() {
        return this.f29365h;
    }

    protected void D(Object obj, int i10, e0 producerContext) {
        q.g(producerContext, "producerContext");
        boolean zD = AbstractC1395c.d(i10);
        if (super.s(obj, zD, z(producerContext)) && zD) {
            this.f29366i.e(this.f29365h);
        }
    }

    @Override // F3.a, F3.c
    public boolean close() {
        if (!super.close()) {
            return false;
        }
        if (super.isFinished()) {
            return true;
        }
        this.f29366i.g(this.f29365h);
        this.f29365h.h();
        return true;
    }

    protected final Map z(e0 producerContext) {
        q.g(producerContext, "producerContext");
        return producerContext.getExtras();
    }
}
