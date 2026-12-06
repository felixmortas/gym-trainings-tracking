package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes.dex */
public class k implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f19191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f19192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile d f19193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile d f19194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e.a f19195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e.a f19196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19197g;

    public k(Object obj, e eVar) {
        e.a aVar = e.a.CLEARED;
        this.f19195e = aVar;
        this.f19196f = aVar;
        this.f19192b = obj;
        this.f19191a = eVar;
    }

    private boolean l() {
        e eVar = this.f19191a;
        return eVar == null || eVar.k(this);
    }

    private boolean m() {
        e eVar = this.f19191a;
        return eVar == null || eVar.c(this);
    }

    private boolean n() {
        e eVar = this.f19191a;
        return eVar == null || eVar.d(this);
    }

    @Override // com.bumptech.glide.request.e
    public e a() {
        e eVarA;
        synchronized (this.f19192b) {
            try {
                e eVar = this.f19191a;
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
        synchronized (this.f19192b) {
            try {
                z10 = this.f19194d.b() || this.f19193c.b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean c(d dVar) {
        boolean z10;
        synchronized (this.f19192b) {
            try {
                z10 = m() && dVar.equals(this.f19193c) && !b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f19192b) {
            this.f19197g = false;
            e.a aVar = e.a.CLEARED;
            this.f19195e = aVar;
            this.f19196f = aVar;
            this.f19194d.clear();
            this.f19193c.clear();
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean d(d dVar) {
        boolean z10;
        synchronized (this.f19192b) {
            try {
                z10 = n() && (dVar.equals(this.f19193c) || this.f19195e != e.a.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean e() {
        boolean z10;
        synchronized (this.f19192b) {
            z10 = this.f19195e == e.a.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void f(d dVar) {
        synchronized (this.f19192b) {
            try {
                if (!dVar.equals(this.f19193c)) {
                    this.f19196f = e.a.FAILED;
                    return;
                }
                this.f19195e = e.a.FAILED;
                e eVar = this.f19191a;
                if (eVar != null) {
                    eVar.f(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean g() {
        boolean z10;
        synchronized (this.f19192b) {
            z10 = this.f19195e == e.a.SUCCESS;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean h(d dVar) {
        if (dVar instanceof k) {
            k kVar = (k) dVar;
            if (this.f19193c != null ? this.f19193c.h(kVar.f19193c) : kVar.f19193c == null) {
                if (this.f19194d == null) {
                    if (kVar.f19194d == null) {
                        return true;
                    }
                } else if (this.f19194d.h(kVar.f19194d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.f19192b) {
            try {
                this.f19197g = true;
                try {
                    if (this.f19195e != e.a.SUCCESS) {
                        e.a aVar = this.f19196f;
                        e.a aVar2 = e.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f19196f = aVar2;
                            this.f19194d.i();
                        }
                    }
                    if (this.f19197g) {
                        e.a aVar3 = this.f19195e;
                        e.a aVar4 = e.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f19195e = aVar4;
                            this.f19193c.i();
                        }
                    }
                    this.f19197g = false;
                } catch (Throwable th) {
                    this.f19197g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f19192b) {
            z10 = this.f19195e == e.a.RUNNING;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void j(d dVar) {
        synchronized (this.f19192b) {
            try {
                if (dVar.equals(this.f19194d)) {
                    this.f19196f = e.a.SUCCESS;
                    return;
                }
                this.f19195e = e.a.SUCCESS;
                e eVar = this.f19191a;
                if (eVar != null) {
                    eVar.j(this);
                }
                if (!this.f19196f.b()) {
                    this.f19194d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean k(d dVar) {
        boolean z10;
        synchronized (this.f19192b) {
            try {
                z10 = l() && dVar.equals(this.f19193c) && this.f19195e != e.a.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void o(d dVar, d dVar2) {
        this.f19193c = dVar;
        this.f19194d = dVar2;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.f19192b) {
            try {
                if (!this.f19196f.b()) {
                    this.f19196f = e.a.PAUSED;
                    this.f19194d.pause();
                }
                if (!this.f19195e.b()) {
                    this.f19195e = e.a.PAUSED;
                    this.f19193c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
