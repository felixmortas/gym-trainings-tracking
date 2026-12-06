package p241rb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p254sb.b;

/* JADX INFO: loaded from: classes2.dex */
final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f35330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f35331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f35332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f35333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f35334e = new AtomicBoolean(false);

    private e(List list) {
        this.f35333d = list;
        this.f35330a = new ArrayList(list.size());
        this.f35332c = new ArrayList(list.size());
        this.f35331b = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            if (pVar.w()) {
                this.f35330a.add(pVar);
            }
            if (pVar instanceof b) {
                b bVar = (b) pVar;
                if (bVar.P()) {
                    this.f35331b.add(bVar);
                }
            }
            if (pVar.h1()) {
                this.f35332c.add(pVar);
            }
        }
    }

    static p a(List list) {
        Objects.requireNonNull(list, "spanProcessorList");
        return new e(new ArrayList(list));
    }

    @Override // p254sb.b
    public boolean P() {
        return !this.f35331b.isEmpty();
    }

    @Override // p241rb.p
    public Ya.e h() {
        ArrayList arrayList = new ArrayList(this.f35333d.size());
        Iterator it = this.f35333d.iterator();
        while (it.hasNext()) {
            arrayList.add(((p) it.next()).h());
        }
        return Ya.e.i(arrayList);
    }

    @Override // p241rb.p
    public boolean h1() {
        return !this.f35332c.isEmpty();
    }

    @Override // p241rb.p
    public Ya.e shutdown() {
        if (this.f35334e.getAndSet(true)) {
            return Ya.e.l();
        }
        ArrayList arrayList = new ArrayList(this.f35333d.size());
        Iterator it = this.f35333d.iterator();
        while (it.hasNext()) {
            arrayList.add(((p) it.next()).shutdown());
        }
        return Ya.e.i(arrayList);
    }

    public String toString() {
        return "MultiSpanProcessor{spanProcessorsStart=" + this.f35330a + ", spanProcessorsEnding=" + this.f35331b + ", spanProcessorsEnd=" + this.f35332c + ", spanProcessorsAll=" + this.f35333d + '}';
    }

    @Override // p241rb.p
    public boolean w() {
        return !this.f35330a.isEmpty();
    }
}
