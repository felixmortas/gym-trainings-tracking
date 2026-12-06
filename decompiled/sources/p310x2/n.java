package p310x2;

import A2.r;
import J2.j;

/* JADX INFO: loaded from: classes.dex */
public class n extends j implements r {
    public n(l lVar) {
        super(lVar);
    }

    @Override // A2.v
    public int a() {
        return ((l) this.f4147a).i();
    }

    @Override // A2.v
    public Class c() {
        return l.class;
    }

    @Override // J2.j, A2.r
    public void initialize() {
        ((l) this.f4147a).e().prepareToDraw();
    }

    @Override // A2.v
    public void recycle() {
        ((l) this.f4147a).stop();
        ((l) this.f4147a).l();
    }
}
