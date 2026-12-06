package p218q1;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p191o0.AbstractC2240a;
import p191o0.N;
import p205p1.k;
import p205p1.l;
import p205p1.p;
import p205p1.q;
import p269u0.g;

/* JADX INFO: loaded from: classes.dex */
abstract class e implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f34691a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f34692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityQueue f34693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f34694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f34695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f34696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f34697g;

    private static final class b extends p implements Comparable {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f34698k;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (k() != bVar.k()) {
                return k() ? 1 : -1;
            }
            long j10 = this.f36091f - bVar.f36091f;
            if (j10 == 0) {
                j10 = this.f34698k - bVar.f34698k;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private g.a f34699g;

        public c(g.a aVar) {
            this.f34699g = aVar;
        }

        @Override // p269u0.g
        public final void q() {
            this.f34699g.a(this);
        }
    }

    public e() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f34691a.add(new b());
        }
        this.f34692b = new ArrayDeque();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f34692b.add(new c(new g.a() { // from class: q1.d
                @Override // u0.g.a
                public final void a(g gVar) {
                    this.f34690a.p((e.c) gVar);
                }
            }));
        }
        this.f34693c = new PriorityQueue();
        this.f34697g = -9223372036854775807L;
    }

    private void o(b bVar) {
        bVar.g();
        this.f34691a.add(bVar);
    }

    @Override // p205p1.l
    public void b(long j10) {
        this.f34695e = j10;
    }

    @Override // p269u0.d
    public final void e(long j10) {
        this.f34697g = j10;
    }

    @Override // p269u0.d
    public void flush() {
        this.f34696f = 0L;
        this.f34695e = 0L;
        while (!this.f34693c.isEmpty()) {
            o((b) N.i((b) this.f34693c.poll()));
        }
        b bVar = this.f34694d;
        if (bVar != null) {
            o(bVar);
            this.f34694d = null;
        }
    }

    protected abstract k g();

    protected abstract void h(p pVar);

    @Override // p269u0.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public p f() {
        AbstractC2240a.g(this.f34694d == null);
        if (this.f34691a.isEmpty()) {
            return null;
        }
        b bVar = (b) this.f34691a.pollFirst();
        this.f34694d = bVar;
        return bVar;
    }

    @Override // p269u0.d, D0.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public q a() {
        if (this.f34692b.isEmpty()) {
            return null;
        }
        while (!this.f34693c.isEmpty() && ((b) N.i((b) this.f34693c.peek())).f36091f <= this.f34695e) {
            b bVar = (b) N.i((b) this.f34693c.poll());
            if (bVar.k()) {
                q qVar = (q) N.i((q) this.f34692b.pollFirst());
                qVar.f(4);
                o(bVar);
                return qVar;
            }
            h(bVar);
            if (m()) {
                k kVarG = g();
                q qVar2 = (q) N.i((q) this.f34692b.pollFirst());
                qVar2.r(bVar.f36091f, kVarG, Long.MAX_VALUE);
                o(bVar);
                return qVar2;
            }
            o(bVar);
        }
        return null;
    }

    protected final q k() {
        return (q) this.f34692b.pollFirst();
    }

    protected final long l() {
        return this.f34695e;
    }

    protected abstract boolean m();

    @Override // p269u0.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void d(p pVar) {
        AbstractC2240a.a(pVar == this.f34694d);
        b bVar = (b) pVar;
        long j10 = this.f34697g;
        if (j10 == -9223372036854775807L || bVar.f36091f >= j10) {
            long j11 = this.f34696f;
            this.f34696f = 1 + j11;
            bVar.f34698k = j11;
            this.f34693c.add(bVar);
        } else {
            o(bVar);
        }
        this.f34694d = null;
    }

    protected void p(q qVar) {
        qVar.g();
        this.f34692b.add(qVar);
    }

    @Override // p269u0.d
    public void release() {
    }
}
