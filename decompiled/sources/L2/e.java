package L2;

import A2.r;

/* JADX INFO: loaded from: classes.dex */
public class e extends J2.j implements r {
    public e(c cVar) {
        super(cVar);
    }

    @Override // A2.v
    public int a() {
        return ((c) this.f4147a).i();
    }

    @Override // A2.v
    public Class c() {
        return c.class;
    }

    @Override // J2.j, A2.r
    public void initialize() {
        ((c) this.f4147a).e().prepareToDraw();
    }

    @Override // A2.v
    public void recycle() {
        ((c) this.f4147a).stop();
        ((c) this.f4147a).k();
    }
}
