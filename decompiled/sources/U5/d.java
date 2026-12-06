package U5;

import R5.InterfaceC0858k;
import S5.C0908u;
import S5.C0911x;
import S5.InterfaceC0910w;
import android.content.Context;
import com.google.android.gms.common.api.internal.AbstractC1518f;
import p197o6.AbstractC2263i;
import p197o6.j;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends Q5.e implements InterfaceC0910w {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Q5.a.g f8394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Q5.a.AbstractC0132a f8395l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Q5.a f8396m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f8397n = 0;

    static {
        Q5.a.g gVar = new Q5.a.g();
        f8394k = gVar;
        c cVar = new c();
        f8395l = cVar;
        f8396m = new Q5.a("ClientTelemetry.API", cVar, gVar);
    }

    public d(Context context, C0911x c0911x) {
        super(context, f8396m, c0911x, Q5.e.a.f6168c);
    }

    @Override // S5.InterfaceC0910w
    public final AbstractC2263i e(final C0908u c0908u) {
        AbstractC1518f.a aVarA = AbstractC1518f.a();
        aVarA.d(p063e6.d.f27666a);
        aVarA.c(false);
        aVarA.b(new InterfaceC0858k() { // from class: U5.b
            @Override // R5.InterfaceC0858k
            public final void accept(Object obj, Object obj2) {
                int i10 = d.f8397n;
                ((a) ((e) obj).F()).o0(c0908u);
                ((j) obj2).c(null);
            }
        });
        return i(aVarA.a());
    }
}
