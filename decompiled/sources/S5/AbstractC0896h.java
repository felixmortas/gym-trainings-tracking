package S5;

import R5.InterfaceC0851d;
import R5.InterfaceC0856i;
import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: S5.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0896h extends AbstractC0891c implements Q5.a.f, J {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C0893e f7171F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Set f7172G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Account f7173H;

    protected AbstractC0896h(Context context, Looper looper, int i10, C0893e c0893e, Q5.f.b bVar, Q5.f.c cVar) {
        this(context, looper, i10, c0893e, (InterfaceC0851d) bVar, (InterfaceC0856i) cVar);
    }

    private final Set m0(Set set) {
        Set setL0 = l0(set);
        Iterator it = setL0.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setL0;
    }

    @Override // S5.AbstractC0891c
    protected final Set E() {
        return this.f7172G;
    }

    @Override // Q5.a.f
    public Set k() {
        return j() ? this.f7172G : Collections.EMPTY_SET;
    }

    protected final C0893e k0() {
        return this.f7171F;
    }

    @Override // S5.AbstractC0891c
    public final Account w() {
        return this.f7173H;
    }

    @Override // S5.AbstractC0891c
    protected Executor y() {
        return null;
    }

    protected AbstractC0896h(Context context, Looper looper, int i10, C0893e c0893e, InterfaceC0851d interfaceC0851d, InterfaceC0856i interfaceC0856i) {
        this(context, looper, AbstractC0897i.b(context), P5.h.p(), i10, c0893e, (InterfaceC0851d) AbstractC0905q.l(interfaceC0851d), (InterfaceC0856i) AbstractC0905q.l(interfaceC0856i));
    }

    protected AbstractC0896h(Context context, Looper looper, AbstractC0897i abstractC0897i, P5.h hVar, int i10, C0893e c0893e, InterfaceC0851d interfaceC0851d, InterfaceC0856i interfaceC0856i) {
        super(context, looper, abstractC0897i, hVar, i10, interfaceC0851d == null ? null : new H(interfaceC0851d), interfaceC0856i != null ? new I(interfaceC0856i) : null, c0893e.j());
        this.f7171F = c0893e;
        this.f7173H = c0893e.a();
        this.f7172G = m0(c0893e.d());
    }

    protected Set l0(Set set) {
        return set;
    }
}
