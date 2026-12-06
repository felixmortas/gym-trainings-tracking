package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class w extends AbstractC1263k {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    int f16237Y;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    ArrayList f16235W = new ArrayList();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f16236X = true;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    boolean f16238Z = false;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f16239a0 = 0;

    class a extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC1263k f16240a;

        a(AbstractC1263k abstractC1263k) {
            this.f16240a = abstractC1263k;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void j(AbstractC1263k abstractC1263k) {
            this.f16240a.i0();
            abstractC1263k.d0(this);
        }
    }

    class b extends s {
        b() {
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void l(AbstractC1263k abstractC1263k) {
            w.this.f16235W.remove(abstractC1263k);
            if (w.this.L()) {
                return;
            }
            w.this.X(AbstractC1263k.i.f16224c, false);
            w wVar = w.this;
            wVar.f16167B = true;
            wVar.X(AbstractC1263k.i.f16223b, false);
        }
    }

    static class c extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        w f16243a;

        c(w wVar) {
            this.f16243a = wVar;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void f(AbstractC1263k abstractC1263k) {
            w wVar = this.f16243a;
            if (wVar.f16238Z) {
                return;
            }
            wVar.q0();
            this.f16243a.f16238Z = true;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void j(AbstractC1263k abstractC1263k) {
            w wVar = this.f16243a;
            int i10 = wVar.f16237Y - 1;
            wVar.f16237Y = i10;
            if (i10 == 0) {
                wVar.f16238Z = false;
                wVar.t();
            }
            abstractC1263k.d0(this);
        }
    }

    private void F0() {
        c cVar = new c(this);
        Iterator it = this.f16235W.iterator();
        while (it.hasNext()) {
            ((AbstractC1263k) it.next()).c(cVar);
        }
        this.f16237Y = this.f16235W.size();
    }

    private void v0(AbstractC1263k abstractC1263k) {
        this.f16235W.add(abstractC1263k);
        abstractC1263k.f16194r = this;
    }

    private int y0(long j10) {
        for (int i10 = 1; i10 < this.f16235W.size(); i10++) {
            if (((AbstractC1263k) this.f16235W.get(i10)).f16176R > j10) {
                return i10 - 1;
            }
        }
        return this.f16235W.size() - 1;
    }

    @Override // androidx.transition.AbstractC1263k
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public w e0(View view) {
        for (int i10 = 0; i10 < this.f16235W.size(); i10++) {
            ((AbstractC1263k) this.f16235W.get(i10)).e0(view);
        }
        return (w) super.e0(view);
    }

    @Override // androidx.transition.AbstractC1263k
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public w k0(long j10) {
        ArrayList arrayList;
        super.k0(j10);
        if (this.f16179c >= 0 && (arrayList = this.f16235W) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC1263k) this.f16235W.get(i10)).k0(j10);
            }
        }
        return this;
    }

    @Override // androidx.transition.AbstractC1263k
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public w m0(TimeInterpolator timeInterpolator) {
        this.f16239a0 |= 1;
        ArrayList arrayList = this.f16235W;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC1263k) this.f16235W.get(i10)).m0(timeInterpolator);
            }
        }
        return (w) super.m0(timeInterpolator);
    }

    public w D0(int i10) {
        if (i10 == 0) {
            this.f16236X = true;
            return this;
        }
        if (i10 == 1) {
            this.f16236X = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
    }

    @Override // androidx.transition.AbstractC1263k
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public w p0(long j10) {
        return (w) super.p0(j10);
    }

    @Override // androidx.transition.AbstractC1263k
    boolean L() {
        for (int i10 = 0; i10 < this.f16235W.size(); i10++) {
            if (((AbstractC1263k) this.f16235W.get(i10)).L()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.transition.AbstractC1263k
    public boolean M() {
        int size = this.f16235W.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((AbstractC1263k) this.f16235W.get(i10)).M()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.transition.AbstractC1263k
    public void Z(View view) {
        super.Z(view);
        int size = this.f16235W.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1263k) this.f16235W.get(i10)).Z(view);
        }
    }

    @Override // androidx.transition.AbstractC1263k
    void c0() {
        this.f16174I = 0L;
        b bVar = new b();
        for (int i10 = 0; i10 < this.f16235W.size(); i10++) {
            AbstractC1263k abstractC1263k = (AbstractC1263k) this.f16235W.get(i10);
            abstractC1263k.c(bVar);
            abstractC1263k.c0();
            long jI = abstractC1263k.I();
            if (this.f16236X) {
                this.f16174I = Math.max(this.f16174I, jI);
            } else {
                long j10 = this.f16174I;
                abstractC1263k.f16176R = j10;
                this.f16174I = j10 + jI;
            }
        }
    }

    @Override // androidx.transition.AbstractC1263k
    protected void cancel() {
        super.cancel();
        int size = this.f16235W.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1263k) this.f16235W.get(i10)).cancel();
        }
    }

    @Override // androidx.transition.AbstractC1263k
    public void g0(View view) {
        super.g0(view);
        int size = this.f16235W.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1263k) this.f16235W.get(i10)).g0(view);
        }
    }

    @Override // androidx.transition.AbstractC1263k
    protected void i0() {
        if (this.f16235W.isEmpty()) {
            q0();
            t();
            return;
        }
        F0();
        if (this.f16236X) {
            Iterator it = this.f16235W.iterator();
            while (it.hasNext()) {
                ((AbstractC1263k) it.next()).i0();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f16235W.size(); i10++) {
            ((AbstractC1263k) this.f16235W.get(i10 - 1)).c(new a((AbstractC1263k) this.f16235W.get(i10)));
        }
        AbstractC1263k abstractC1263k = (AbstractC1263k) this.f16235W.get(0);
        if (abstractC1263k != null) {
            abstractC1263k.i0();
        }
    }

    @Override // androidx.transition.AbstractC1263k
    public void j(y yVar) {
        if (O(yVar.f16246b)) {
            for (AbstractC1263k abstractC1263k : this.f16235W) {
                if (abstractC1263k.O(yVar.f16246b)) {
                    abstractC1263k.j(yVar);
                    yVar.f16247c.add(abstractC1263k);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // androidx.transition.AbstractC1263k
    void j0(long j10, long j11) {
        long j12;
        long jI = I();
        long j13 = 0;
        if (this.f16194r != null) {
            if (j10 < 0 && j11 < 0) {
                return;
            }
            if (j10 > jI && j11 > jI) {
                return;
            }
        }
        boolean z10 = j10 < j11;
        if ((j10 >= 0 && j11 < 0) || (j10 <= jI && j11 > jI)) {
            this.f16167B = false;
            X(AbstractC1263k.i.f16222a, z10);
        }
        if (!this.f16236X) {
            int iY0 = y0(j11);
            if (j10 >= j11) {
                while (true) {
                    if (iY0 < this.f16235W.size()) {
                        AbstractC1263k abstractC1263k = (AbstractC1263k) this.f16235W.get(iY0);
                        long j14 = abstractC1263k.f16176R;
                        j12 = j13;
                        long j15 = j10 - j14;
                        if (j15 < j12) {
                            break;
                        }
                        abstractC1263k.j0(j15, j11 - j14);
                        iY0++;
                        j13 = j12;
                    }
                }
            } else {
                j12 = 0;
                while (iY0 >= 0) {
                    AbstractC1263k abstractC1263k2 = (AbstractC1263k) this.f16235W.get(iY0);
                    long j16 = abstractC1263k2.f16176R;
                    long j17 = j10 - j16;
                    abstractC1263k2.j0(j17, j11 - j16);
                    if (j17 >= 0) {
                        break;
                    } else {
                        iY0--;
                    }
                }
            }
            if (this.f16194r != null) {
                if ((j10 > jI || j11 > jI) && (j10 >= 0 || j11 < j12)) {
                    return;
                }
                if (j10 > jI) {
                    this.f16167B = true;
                }
                X(AbstractC1263k.i.f16223b, z10);
            }
        }
        for (int i10 = 0; i10 < this.f16235W.size(); i10++) {
            ((AbstractC1263k) this.f16235W.get(i10)).j0(j10, j11);
        }
        j12 = j13;
        if (this.f16194r != null) {
            if (j10 > jI) {
                return;
            } else {
                return;
            }
            if (j10 > jI) {
                this.f16167B = true;
            }
            X(AbstractC1263k.i.f16223b, z10);
        }
    }

    @Override // androidx.transition.AbstractC1263k
    void l(y yVar) {
        super.l(yVar);
        int size = this.f16235W.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1263k) this.f16235W.get(i10)).l(yVar);
        }
    }

    @Override // androidx.transition.AbstractC1263k
    public void l0(AbstractC1263k.e eVar) {
        super.l0(eVar);
        this.f16239a0 |= 8;
        int size = this.f16235W.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1263k) this.f16235W.get(i10)).l0(eVar);
        }
    }

    @Override // androidx.transition.AbstractC1263k
    public void m(y yVar) {
        if (O(yVar.f16246b)) {
            for (AbstractC1263k abstractC1263k : this.f16235W) {
                if (abstractC1263k.O(yVar.f16246b)) {
                    abstractC1263k.m(yVar);
                    yVar.f16247c.add(abstractC1263k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC1263k
    public void n0(AbstractC1259g abstractC1259g) {
        super.n0(abstractC1259g);
        this.f16239a0 |= 4;
        if (this.f16235W != null) {
            for (int i10 = 0; i10 < this.f16235W.size(); i10++) {
                ((AbstractC1263k) this.f16235W.get(i10)).n0(abstractC1259g);
            }
        }
    }

    @Override // androidx.transition.AbstractC1263k
    public void o0(u uVar) {
        super.o0(uVar);
        this.f16239a0 |= 2;
        int size = this.f16235W.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1263k) this.f16235W.get(i10)).o0(uVar);
        }
    }

    @Override // androidx.transition.AbstractC1263k
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC1263k clone() {
        w wVar = (w) super.clone();
        wVar.f16235W = new ArrayList();
        int size = this.f16235W.size();
        for (int i10 = 0; i10 < size; i10++) {
            wVar.v0(((AbstractC1263k) this.f16235W.get(i10)).clone());
        }
        return wVar;
    }

    @Override // androidx.transition.AbstractC1263k
    void r(ViewGroup viewGroup, z zVar, z zVar2, ArrayList arrayList, ArrayList arrayList2) {
        long jD = D();
        int size = this.f16235W.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC1263k abstractC1263k = (AbstractC1263k) this.f16235W.get(i10);
            if (jD > 0 && (this.f16236X || i10 == 0)) {
                long jD2 = abstractC1263k.D();
                if (jD2 > 0) {
                    abstractC1263k.p0(jD2 + jD);
                } else {
                    abstractC1263k.p0(jD);
                }
            }
            abstractC1263k.r(viewGroup, zVar, zVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.AbstractC1263k
    String r0(String str) {
        String strR0 = super.r0(str);
        for (int i10 = 0; i10 < this.f16235W.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strR0);
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb2.append(((AbstractC1263k) this.f16235W.get(i10)).r0(str + "  "));
            strR0 = sb2.toString();
        }
        return strR0;
    }

    @Override // androidx.transition.AbstractC1263k
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public w c(AbstractC1263k.h hVar) {
        return (w) super.c(hVar);
    }

    @Override // androidx.transition.AbstractC1263k
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public w e(View view) {
        for (int i10 = 0; i10 < this.f16235W.size(); i10++) {
            ((AbstractC1263k) this.f16235W.get(i10)).e(view);
        }
        return (w) super.e(view);
    }

    public w u0(AbstractC1263k abstractC1263k) {
        v0(abstractC1263k);
        long j10 = this.f16179c;
        if (j10 >= 0) {
            abstractC1263k.k0(j10);
        }
        if ((this.f16239a0 & 1) != 0) {
            abstractC1263k.m0(w());
        }
        if ((this.f16239a0 & 2) != 0) {
            A();
            abstractC1263k.o0(null);
        }
        if ((this.f16239a0 & 4) != 0) {
            abstractC1263k.n0(z());
        }
        if ((this.f16239a0 & 8) != 0) {
            abstractC1263k.l0(v());
        }
        return this;
    }

    public AbstractC1263k w0(int i10) {
        if (i10 < 0 || i10 >= this.f16235W.size()) {
            return null;
        }
        return (AbstractC1263k) this.f16235W.get(i10);
    }

    public int x0() {
        return this.f16235W.size();
    }

    @Override // androidx.transition.AbstractC1263k
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public w d0(AbstractC1263k.h hVar) {
        return (w) super.d0(hVar);
    }
}
