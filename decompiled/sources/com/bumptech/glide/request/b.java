package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f19129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f19130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile d f19131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile d f19132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e.a f19133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e.a f19134f;

    public b(Object obj, e eVar) {
        e.a aVar = e.a.CLEARED;
        this.f19133e = aVar;
        this.f19134f = aVar;
        this.f19129a = obj;
        this.f19130b = eVar;
    }

    private boolean l(d dVar) {
        e.a aVar = this.f19133e;
        e.a aVar2 = e.a.FAILED;
        if (aVar != aVar2) {
            return dVar.equals(this.f19131c);
        }
        if (!dVar.equals(this.f19132d)) {
            return false;
        }
        e.a aVar3 = this.f19134f;
        return aVar3 == e.a.SUCCESS || aVar3 == aVar2;
    }

    private boolean m() {
        e eVar = this.f19130b;
        return eVar == null || eVar.k(this);
    }

    private boolean n() {
        e eVar = this.f19130b;
        return eVar == null || eVar.c(this);
    }

    private boolean o() {
        e eVar = this.f19130b;
        return eVar == null || eVar.d(this);
    }

    @Override // com.bumptech.glide.request.e
    public e a() {
        e eVarA;
        synchronized (this.f19129a) {
            try {
                e eVar = this.f19130b;
                eVarA = eVar != null ? eVar.a() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVarA;
    }

    @Override // com.bumptech.glide.request.e, com.bumptech.glide.request.d
    public boolean b() {
        boolean z10;
        synchronized (this.f19129a) {
            try {
                z10 = this.f19131c.b() || this.f19132d.b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean c(d dVar) {
        boolean z10;
        synchronized (this.f19129a) {
            try {
                z10 = n() && l(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f19129a) {
            try {
                e.a aVar = e.a.CLEARED;
                this.f19133e = aVar;
                this.f19131c.clear();
                if (this.f19134f != aVar) {
                    this.f19134f = aVar;
                    this.f19132d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean d(d dVar) {
        boolean zO;
        synchronized (this.f19129a) {
            zO = o();
        }
        return zO;
    }

    @Override // com.bumptech.glide.request.d
    public boolean e() {
        boolean z10;
        synchronized (this.f19129a) {
            try {
                e.a aVar = this.f19133e;
                e.a aVar2 = e.a.CLEARED;
                z10 = aVar == aVar2 && this.f19134f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void f(d dVar) {
        synchronized (this.f19129a) {
            try {
                if (dVar.equals(this.f19132d)) {
                    this.f19134f = e.a.FAILED;
                    e eVar = this.f19130b;
                    if (eVar != null) {
                        eVar.f(this);
                    }
                    return;
                }
                this.f19133e = e.a.FAILED;
                e.a aVar = this.f19134f;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f19134f = aVar2;
                    this.f19132d.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean g() {
        boolean z10;
        synchronized (this.f19129a) {
            try {
                e.a aVar = this.f19133e;
                e.a aVar2 = e.a.SUCCESS;
                z10 = aVar == aVar2 || this.f19134f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean h(d dVar) {
        if (dVar instanceof b) {
            b bVar = (b) dVar;
            if (this.f19131c.h(bVar.f19131c) && this.f19132d.h(bVar.f19132d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.f19129a) {
            try {
                e.a aVar = this.f19133e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f19133e = aVar2;
                    this.f19131c.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f19129a) {
            try {
                e.a aVar = this.f19133e;
                e.a aVar2 = e.a.RUNNING;
                z10 = aVar == aVar2 || this.f19134f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void j(d dVar) {
        synchronized (this.f19129a) {
            try {
                if (dVar.equals(this.f19131c)) {
                    this.f19133e = e.a.SUCCESS;
                } else if (dVar.equals(this.f19132d)) {
                    this.f19134f = e.a.SUCCESS;
                }
                e eVar = this.f19130b;
                if (eVar != null) {
                    eVar.j(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean k(d dVar) {
        boolean z10;
        synchronized (this.f19129a) {
            try {
                z10 = m() && dVar.equals(this.f19131c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void p(d dVar, d dVar2) {
        this.f19131c = dVar;
        this.f19132d = dVar2;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.f19129a) {
            try {
                e.a aVar = this.f19133e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar == aVar2) {
                    this.f19133e = e.a.PAUSED;
                    this.f19131c.pause();
                }
                if (this.f19134f == aVar2) {
                    this.f19134f = e.a.PAUSED;
                    this.f19132d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
