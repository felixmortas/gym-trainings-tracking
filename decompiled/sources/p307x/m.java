package p307x;

import java.util.ArrayList;
import p294w.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends e {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ArrayList f37732w0 = new ArrayList();

    public abstract void K0();

    public void L0(e eVar) {
        this.f37732w0.remove(eVar);
        eVar.w0(null);
    }

    public void M0() {
        this.f37732w0.clear();
    }

    @Override // p307x.e
    public void Y() {
        this.f37732w0.clear();
        super.Y();
    }

    @Override // p307x.e
    public void a0(c cVar) {
        super.a0(cVar);
        int size = this.f37732w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) this.f37732w0.get(i10)).a0(cVar);
        }
    }

    public void b(e eVar) {
        this.f37732w0.add(eVar);
        if (eVar.G() != null) {
            ((m) eVar.G()).L0(eVar);
        }
        eVar.w0(this);
    }
}
