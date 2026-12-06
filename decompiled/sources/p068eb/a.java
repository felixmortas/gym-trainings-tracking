package p068eb;

import X9.e;
import X9.g;
import androidx.lifecycle.AbstractC1208l;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.logging.Logger;
import p026bb.k;
import p026bb.o;
import p081fa.A;
import p081fa.r;
import p081fa.t;
import p123ia.c;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f27707c = a.class.getSimpleName() + "_WorkerThread";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e f27708d = e.b("processorType");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f27709e = e.d("dropped");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f27710f = a.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f27711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f27712b = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements Runnable {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final Logger f27713o = Logger.getLogger(b.class.getName());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p081fa.k f27714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f27715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f27716c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final f f27717d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f27718e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f27719f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f27720g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f27721h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Queue f27722i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final AtomicInteger f27723j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final BlockingQueue f27724k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final AtomicReference f27725l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private volatile boolean f27726m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final ArrayList f27727n;

        public static /* synthetic */ void b(b bVar, final Ya.e eVar, final Ya.e eVar2) {
            bVar.f27726m = false;
            final Ya.e eVarShutdown = bVar.f27717d.shutdown();
            eVarShutdown.n(new Runnable() { // from class: eb.d
                @Override // java.lang.Runnable
                public final void run() {
                    a.b.c(eVar, eVarShutdown, eVar2);
                }
            });
        }

        public static /* synthetic */ void c(Ya.e eVar, Ya.e eVar2, Ya.e eVar3) {
            if (eVar.g() && eVar2.g()) {
                eVar3.m();
            } else {
                eVar3.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(o oVar) {
            if (!this.f27722i.offer(oVar)) {
                this.f27714a.a(1L, this.f27715b);
            } else if (this.f27722i.size() >= this.f27723j.get()) {
                this.f27724k.offer(Boolean.TRUE);
            }
        }

        private void l() {
            try {
                if (this.f27727n.isEmpty()) {
                    return;
                }
                Ya.e eVarD = this.f27717d.D(Collections.unmodifiableList(this.f27727n));
                eVarD.h(this.f27720g, TimeUnit.NANOSECONDS);
                if (eVarD.g()) {
                    this.f27714a.a(this.f27727n.size(), this.f27716c);
                } else {
                    f27713o.log(Level.FINE, "Exporter failed");
                }
            } catch (RuntimeException e10) {
                f27713o.log(Level.WARNING, "Exporter threw an Exception", (Throwable) e10);
            } finally {
                this.f27727n.clear();
            }
        }

        private void m() {
            int size = this.f27722i.size();
            while (size > 0) {
                this.f27727n.add(((o) this.f27722i.poll()).a());
                size--;
                if (this.f27727n.size() >= this.f27719f) {
                    l();
                }
            }
            l();
            Ya.e eVar = (Ya.e) this.f27725l.get();
            if (eVar != null) {
                eVar.m();
                this.f27725l.set(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Ya.e n() {
            if (AbstractC1208l.a(this.f27725l, null, new Ya.e())) {
                this.f27724k.offer(Boolean.TRUE);
            }
            Ya.e eVar = (Ya.e) this.f27725l.get();
            return eVar == null ? Ya.e.l() : eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Ya.e o() {
            final Ya.e eVar = new Ya.e();
            final Ya.e eVarN = n();
            eVarN.n(new Runnable() { // from class: eb.c
                @Override // java.lang.Runnable
                public final void run() {
                    a.b.b(this.f27729a, eVarN, eVar);
                }
            });
            return eVar;
        }

        private void p() {
            this.f27721h = System.nanoTime() + this.f27718e;
        }

        @Override // java.lang.Runnable
        public void run() {
            p();
            while (this.f27726m) {
                if (this.f27725l.get() != null) {
                    m();
                }
                while (!this.f27722i.isEmpty() && this.f27727n.size() < this.f27719f) {
                    this.f27727n.add(((o) this.f27722i.poll()).a());
                }
                if (this.f27727n.size() >= this.f27719f || System.nanoTime() >= this.f27721h) {
                    l();
                    p();
                }
                if (this.f27722i.isEmpty()) {
                    try {
                        long jNanoTime = this.f27721h - System.nanoTime();
                        if (jNanoTime > 0) {
                            this.f27723j.set(this.f27719f - this.f27727n.size());
                            this.f27724k.poll(jNanoTime, TimeUnit.NANOSECONDS);
                            this.f27723j.set(ViewDefaults.NUMBER_OF_LINES);
                        } else {
                            continue;
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
        }

        private b(f fVar, t tVar, long j10, int i10, long j11, final Queue queue) {
            this.f27723j = new AtomicInteger(ViewDefaults.NUMBER_OF_LINES);
            this.f27725l = new AtomicReference();
            this.f27726m = true;
            this.f27717d = fVar;
            this.f27718e = j10;
            this.f27719f = i10;
            this.f27720g = j11;
            this.f27722i = queue;
            this.f27724k = new ArrayBlockingQueue(1);
            r rVarA = tVar.d("io.opentelemetry.sdk.logs").a();
            rVarA.c("queueSize").a().setDescription("The number of items queued").b("1").a(new Consumer() { // from class: eb.b
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((A) obj).a(queue.size(), g.g(a.f27708d, a.f27710f));
                }
            });
            this.f27714a = rVarA.b("processedLogs").b("1").setDescription("The number of logs processed by the BatchLogRecordProcessor. [dropped=true if they were dropped due to high throughput]").a();
            this.f27715b = g.e(a.f27708d, a.f27710f, a.f27709e, Boolean.TRUE);
            this.f27716c = g.e(a.f27708d, a.f27710f, a.f27709e, Boolean.FALSE);
            this.f27727n = new ArrayList(i10);
        }
    }

    a(f fVar, t tVar, long j10, int i10, int i11, long j11) {
        b bVar = new b(fVar, tVar, j10, i11, j11, new ArrayBlockingQueue(i10));
        this.f27711a = bVar;
        new p012ab.o(f27707c).newThread(bVar).start();
    }

    public static e i(f fVar) {
        return new e(fVar);
    }

    @Override // p026bb.k
    public void V0(c cVar, o oVar) {
        if (oVar == null) {
            return;
        }
        this.f27711a.k(oVar);
    }

    @Override // p026bb.k
    public Ya.e h() {
        return this.f27711a.n();
    }

    @Override // p026bb.k
    public Ya.e shutdown() {
        return this.f27712b.getAndSet(true) ? Ya.e.l() : this.f27711a.o();
    }

    public String toString() {
        return "BatchLogRecordProcessor{logRecordExporter=" + this.f27711a.f27717d + ", scheduleDelayNanos=" + this.f27711a.f27718e + ", maxExportBatchSize=" + this.f27711a.f27719f + ", exporterTimeoutNanos=" + this.f27711a.f27720g + '}';
    }
}
