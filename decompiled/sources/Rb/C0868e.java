package Rb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Rb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0868e implements Qb.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f6532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function2 f6535d;

    /* JADX INFO: renamed from: Rb.e$a */
    public static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6536a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Ob.g f6539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6540e;

        a() {
            int iJ = Ob.k.j(C0868e.this.f6533b, 0, C0868e.this.f6532a.length());
            this.f6537b = iJ;
            this.f6538c = iJ;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:12:0x0030 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0097  */
        private final void b() {
            p293vb.q qVar;
            if (this.f6538c < 0) {
                this.f6536a = 0;
                this.f6539d = null;
                return;
            }
            if (C0868e.this.f6534c > 0) {
                int i10 = this.f6540e + 1;
                this.f6540e = i10;
                if (i10 >= C0868e.this.f6534c) {
                    this.f6539d = new Ob.g(this.f6537b, w.T(C0868e.this.f6532a));
                    this.f6538c = -1;
                } else if (this.f6538c > C0868e.this.f6532a.length() && (qVar = (p293vb.q) C0868e.this.f6535d.invoke(C0868e.this.f6532a, Integer.valueOf(this.f6538c))) != null) {
                    int iIntValue = ((Number) qVar.a()).intValue();
                    int iIntValue2 = ((Number) qVar.b()).intValue();
                    this.f6539d = Ob.k.q(this.f6537b, iIntValue);
                    int i11 = iIntValue + iIntValue2;
                    this.f6537b = i11;
                    this.f6538c = i11 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f6539d = new Ob.g(this.f6537b, w.T(C0868e.this.f6532a));
                    this.f6538c = -1;
                }
            } else if (this.f6538c > C0868e.this.f6532a.length()) {
                this.f6539d = new Ob.g(this.f6537b, w.T(C0868e.this.f6532a));
                this.f6538c = -1;
            } else {
                int iIntValue3 = ((Number) qVar.a()).intValue();
                int iIntValue4 = ((Number) qVar.b()).intValue();
                this.f6539d = Ob.k.q(this.f6537b, iIntValue3);
                int i12 = iIntValue3 + iIntValue4;
                this.f6537b = i12;
                this.f6538c = i12 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f6536a = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Ob.g next() {
            if (this.f6536a == -1) {
                b();
            }
            if (this.f6536a == 0) {
                throw new NoSuchElementException();
            }
            Ob.g gVar = this.f6539d;
            kotlin.jvm.internal.q.e(gVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f6539d = null;
            this.f6536a = -1;
            return gVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f6536a == -1) {
                b();
            }
            return this.f6536a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0868e(CharSequence input, int i10, int i11, Function2 getNextMatch) {
        kotlin.jvm.internal.q.g(input, "input");
        kotlin.jvm.internal.q.g(getNextMatch, "getNextMatch");
        this.f6532a = input;
        this.f6533b = i10;
        this.f6534c = i11;
        this.f6535d = getNextMatch;
    }

    @Override // Qb.g
    public Iterator iterator() {
        return new a();
    }
}
