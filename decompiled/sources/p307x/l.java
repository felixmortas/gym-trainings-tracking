package p307x;

import p320y.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends j {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f37730y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f37731z0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f37719A0 = 0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private int f37720B0 = 0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private int f37721C0 = 0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private int f37722D0 = 0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f37723E0 = 0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private int f37724F0 = 0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f37725G0 = false;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private int f37726H0 = 0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f37727I0 = 0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    protected b.a f37728J0 = new b.a();

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    b.InterfaceC0663b f37729K0 = null;

    public void K0(boolean z10) {
        int i10 = this.f37721C0;
        if (i10 > 0 || this.f37722D0 > 0) {
            if (z10) {
                this.f37723E0 = this.f37722D0;
                this.f37724F0 = i10;
            } else {
                this.f37723E0 = i10;
                this.f37724F0 = this.f37722D0;
            }
        }
    }

    public void L0() {
        for (int i10 = 0; i10 < this.f37717x0; i10++) {
            e eVar = this.f37716w0[i10];
            if (eVar != null) {
                eVar.q0(true);
            }
        }
    }

    public int M0() {
        return this.f37727I0;
    }

    public int N0() {
        return this.f37726H0;
    }

    public int O0() {
        return this.f37731z0;
    }

    public int P0() {
        return this.f37723E0;
    }

    public int Q0() {
        return this.f37724F0;
    }

    public int R0() {
        return this.f37730y0;
    }

    public abstract void S0(int i10, int i11, int i12, int i13);

    protected void T0(e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        while (this.f37729K0 == null && G() != null) {
            this.f37729K0 = ((f) G()).U0();
        }
        b.a aVar = this.f37728J0;
        aVar.f38352a = bVar;
        aVar.f38353b = bVar2;
        aVar.f38354c = i10;
        aVar.f38355d = i11;
        this.f37729K0.b(eVar, aVar);
        eVar.E0(this.f37728J0.f38356e);
        eVar.h0(this.f37728J0.f38357f);
        eVar.g0(this.f37728J0.f38359h);
        eVar.b0(this.f37728J0.f38358g);
    }

    protected boolean U0() {
        e eVar = this.f37576N;
        b.InterfaceC0663b interfaceC0663bU0 = eVar != null ? ((f) eVar).U0() : null;
        if (interfaceC0663bU0 == null) {
            return false;
        }
        for (int i10 = 0; i10 < this.f37717x0; i10++) {
            e eVar2 = this.f37716w0[i10];
            if (eVar2 != null && !(eVar2 instanceof h)) {
                e.b bVarS = eVar2.s(0);
                e.b bVarS2 = eVar2.s(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar || eVar2.f37611l == 1 || bVarS2 != bVar || eVar2.f37613m == 1) {
                    if (bVarS == bVar) {
                        bVarS = e.b.WRAP_CONTENT;
                    }
                    if (bVarS2 == bVar) {
                        bVarS2 = e.b.WRAP_CONTENT;
                    }
                    b.a aVar = this.f37728J0;
                    aVar.f38352a = bVarS;
                    aVar.f38353b = bVarS2;
                    aVar.f38354c = eVar2.P();
                    this.f37728J0.f38355d = eVar2.v();
                    interfaceC0663bU0.b(eVar2, this.f37728J0);
                    eVar2.E0(this.f37728J0.f38356e);
                    eVar2.h0(this.f37728J0.f38357f);
                    eVar2.b0(this.f37728J0.f38358g);
                }
            }
        }
        return true;
    }

    public boolean V0() {
        return this.f37725G0;
    }

    protected void W0(boolean z10) {
        this.f37725G0 = z10;
    }

    public void X0(int i10, int i11) {
        this.f37726H0 = i10;
        this.f37727I0 = i11;
    }

    public void Y0(int i10) {
        this.f37719A0 = i10;
        this.f37730y0 = i10;
        this.f37720B0 = i10;
        this.f37731z0 = i10;
        this.f37721C0 = i10;
        this.f37722D0 = i10;
    }

    public void Z0(int i10) {
        this.f37731z0 = i10;
    }

    @Override // p307x.j, p307x.i
    public void a(f fVar) {
        L0();
    }

    public void a1(int i10) {
        this.f37722D0 = i10;
    }

    public void b1(int i10) {
        this.f37719A0 = i10;
        this.f37723E0 = i10;
    }

    public void c1(int i10) {
        this.f37720B0 = i10;
        this.f37724F0 = i10;
    }

    public void d1(int i10) {
        this.f37721C0 = i10;
        this.f37723E0 = i10;
        this.f37724F0 = i10;
    }

    public void e1(int i10) {
        this.f37730y0 = i10;
    }
}
