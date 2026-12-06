package com.brentvatne.exoplayer;

import A0.C0676h;
import java.util.UUID;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1358f implements InterfaceC1359g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p230r0.r f18903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18904b;

    public C1358f(p230r0.r dataSourceFactory) {
        kotlin.jvm.internal.q.g(dataSourceFactory, "dataSourceFactory");
        this.f18903a = dataSourceFactory;
    }

    private final A0.u c(UUID uuid, p193o2.f fVar, int i10) throws A0.N {
        if (p191o0.N.f33109a < 18) {
            return null;
        }
        try {
            A0.J j10 = new A0.J(fVar.b(), this.f18903a);
            String[] strArrA = fVar.a();
            int i11 = 0;
            int iC = Db.c.c(0, strArrA.length - 1, 2);
            if (iC >= 0) {
                while (true) {
                    j10.e(strArrA[i11], strArrA[i11 + 1]);
                    if (i11 == iC) {
                        break;
                    }
                    i11 += 2;
                }
            }
            final A0.I iB = A0.I.B(uuid);
            kotlin.jvm.internal.q.f(iB, "newInstance(...)");
            if (this.f18904b) {
                iB.C("securityLevel", "L3");
            }
            return new C0676h.b().g(uuid, new A0.A.c() { // from class: com.brentvatne.exoplayer.e
                @Override // A0.A.c
                public final A0.A a(UUID uuid2) {
                    return C1358f.d(iB, uuid2);
                }
            }).b(null).d(fVar.d()).a(j10);
        } catch (A0.N e10) {
            this.f18904b = true;
            throw e10;
        } catch (Exception e11) {
            if (i10 >= 3) {
                throw new A0.N(1, e11);
            }
            this.f18904b = true;
            return c(uuid, fVar, i10 + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A0.A d(A0.I i10, UUID it) {
        kotlin.jvm.internal.q.g(it, "it");
        return i10;
    }

    @Override // com.brentvatne.exoplayer.InterfaceC1359g
    public A0.u a(UUID uuid, p193o2.f drmProps) {
        kotlin.jvm.internal.q.g(uuid, "uuid");
        kotlin.jvm.internal.q.g(drmProps, "drmProps");
        return c(uuid, drmProps, 0);
    }
}
