package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;

/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final p242s.k f15992a = new p242s.k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p242s.h f15993b = new p242s.h();

    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static L.e f15994d = new Pools$SimplePool(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.m.b f15996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.m.b f15997c;

        private a() {
        }

        static void a() {
            while (f15994d.acquire() != null) {
            }
        }

        static a b() {
            a aVar = (a) f15994d.acquire();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.f15995a = 0;
            aVar.f15996b = null;
            aVar.f15997c = null;
            f15994d.release(aVar);
        }
    }

    interface b {
        void a(RecyclerView.F f10, RecyclerView.m.b bVar, RecyclerView.m.b bVar2);

        void b(RecyclerView.F f10);

        void c(RecyclerView.F f10, RecyclerView.m.b bVar, RecyclerView.m.b bVar2);

        void d(RecyclerView.F f10, RecyclerView.m.b bVar, RecyclerView.m.b bVar2);
    }

    p() {
    }

    private RecyclerView.m.b l(RecyclerView.F f10, int i10) {
        a aVar;
        RecyclerView.m.b bVar;
        int iD = this.f15992a.d(f10);
        if (iD >= 0 && (aVar = (a) this.f15992a.j(iD)) != null) {
            int i11 = aVar.f15995a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVar.f15995a = i12;
                if (i10 == 4) {
                    bVar = aVar.f15996b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVar.f15997c;
                }
                if ((i12 & 12) == 0) {
                    this.f15992a.h(iD);
                    a.c(aVar);
                }
                return bVar;
            }
        }
        return null;
    }

    void a(RecyclerView.F f10, RecyclerView.m.b bVar) {
        a aVarB = (a) this.f15992a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f15992a.put(f10, aVarB);
        }
        aVarB.f15995a |= 2;
        aVarB.f15996b = bVar;
    }

    void b(RecyclerView.F f10) {
        a aVarB = (a) this.f15992a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f15992a.put(f10, aVarB);
        }
        aVarB.f15995a |= 1;
    }

    void c(long j10, RecyclerView.F f10) {
        this.f15993b.h(j10, f10);
    }

    void d(RecyclerView.F f10, RecyclerView.m.b bVar) {
        a aVarB = (a) this.f15992a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f15992a.put(f10, aVarB);
        }
        aVarB.f15997c = bVar;
        aVarB.f15995a |= 8;
    }

    void e(RecyclerView.F f10, RecyclerView.m.b bVar) {
        a aVarB = (a) this.f15992a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f15992a.put(f10, aVarB);
        }
        aVarB.f15996b = bVar;
        aVarB.f15995a |= 4;
    }

    void f() {
        this.f15992a.clear();
        this.f15993b.a();
    }

    RecyclerView.F g(long j10) {
        return (RecyclerView.F) this.f15993b.e(j10);
    }

    boolean h(RecyclerView.F f10) {
        a aVar = (a) this.f15992a.get(f10);
        return (aVar == null || (aVar.f15995a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.F f10) {
        a aVar = (a) this.f15992a.get(f10);
        return (aVar == null || (aVar.f15995a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.F f10) {
        p(f10);
    }

    RecyclerView.m.b m(RecyclerView.F f10) {
        return l(f10, 8);
    }

    RecyclerView.m.b n(RecyclerView.F f10) {
        return l(f10, 4);
    }

    void o(b bVar) {
        for (int size = this.f15992a.size() - 1; size >= 0; size--) {
            RecyclerView.F f10 = (RecyclerView.F) this.f15992a.f(size);
            a aVar = (a) this.f15992a.h(size);
            int i10 = aVar.f15995a;
            if ((i10 & 3) == 3) {
                bVar.b(f10);
            } else if ((i10 & 1) != 0) {
                RecyclerView.m.b bVar2 = aVar.f15996b;
                if (bVar2 == null) {
                    bVar.b(f10);
                } else {
                    bVar.c(f10, bVar2, aVar.f15997c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.a(f10, aVar.f15996b, aVar.f15997c);
            } else if ((i10 & 12) == 12) {
                bVar.d(f10, aVar.f15996b, aVar.f15997c);
            } else if ((i10 & 4) != 0) {
                bVar.c(f10, aVar.f15996b, null);
            } else if ((i10 & 8) != 0) {
                bVar.a(f10, aVar.f15996b, aVar.f15997c);
            }
            a.c(aVar);
        }
    }

    void p(RecyclerView.F f10) {
        a aVar = (a) this.f15992a.get(f10);
        if (aVar == null) {
            return;
        }
        aVar.f15995a &= -2;
    }

    void q(RecyclerView.F f10) {
        for (int iL = this.f15993b.l() - 1; iL >= 0; iL--) {
            if (f10 == this.f15993b.m(iL)) {
                this.f15993b.k(iL);
                break;
            }
        }
        a aVar = (a) this.f15992a.remove(f10);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
