package com.google.android.gms.internal.auth;

import R5.AbstractC0862o;
import R5.InterfaceC0858k;
import S5.AbstractC0905q;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC1518f;
import p197o6.AbstractC2263i;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1541b extends Q5.e implements InterfaceC1546c1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Q5.a.g f21183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Q5.a.AbstractC0132a f21184m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Q5.a f21185n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final V5.a f21186o;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Context f21187k;

    static {
        Q5.a.g gVar = new Q5.a.g();
        f21183l = gVar;
        R1 r10 = new R1();
        f21184m = r10;
        f21185n = new Q5.a("GoogleAuthService.API", r10, gVar);
        f21186o = G5.d.a("GoogleAuthServiceClient");
    }

    C1541b(Context context) {
        super(context, f21185n, Q5.a.d.f6156K, Q5.e.a.f6168c);
        this.f21187k = context;
    }

    static /* bridge */ /* synthetic */ void y(Status status, Object obj, p197o6.j jVar) {
        if (AbstractC0862o.b(status, obj, jVar)) {
            return;
        }
        f21186o.e("The task is already complete.", new Object[0]);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1546c1
    public final AbstractC2263i d(final C1556g c1556g) {
        return m(AbstractC1518f.a().d(G5.e.f3040j).b(new InterfaceC0858k() { // from class: com.google.android.gms.internal.auth.Q1
            @Override // R5.InterfaceC0858k
            public final void accept(Object obj, Object obj2) {
                C1541b c1541b = this.f21163a;
                ((O1) ((L1) obj).F()).n0(new T1(c1541b, (p197o6.j) obj2), c1556g);
            }
        }).e(1513).a());
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1546c1
    public final AbstractC2263i f(final Account account, final String str, final Bundle bundle) {
        AbstractC0905q.m(account, "Account name cannot be null!");
        AbstractC0905q.g(str, "Scope cannot be null!");
        return m(AbstractC1518f.a().d(G5.e.f3040j).b(new InterfaceC0858k() { // from class: com.google.android.gms.internal.auth.P1
            @Override // R5.InterfaceC0858k
            public final void accept(Object obj, Object obj2) {
                C1541b c1541b = this.f21158a;
                ((O1) ((L1) obj).F()).o0(new S1(c1541b, (p197o6.j) obj2), account, str, bundle);
            }
        }).e(1512).a());
    }
}
