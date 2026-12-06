package com.brentvatne.exoplayer;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1356d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1356d f18901a = new C1356d();

    private C1356d() {
    }

    public static final p152l0.z a(o2.i.b bVar) {
        if (bVar != null) {
            return new l0.z.b().n0(bVar.e()).m0(bVar.d()).V(bVar.b()).P(bVar.a()).R(bVar.c()).I();
        }
        return null;
    }

    public static final l0.x.g.a b(p193o2.b bufferConfig) {
        kotlin.jvm.internal.q.g(bufferConfig, "bufferConfig");
        l0.x.g.a aVar = new l0.x.g.a();
        p193o2.b.C0601b c0601bH = bufferConfig.h();
        if (bufferConfig.h().a() >= 0) {
            aVar.g(c0601bH.a());
        }
        if (bufferConfig.h().b() >= 0.0f) {
            aVar.h(c0601bH.b());
        }
        if (bufferConfig.h().e() >= 0) {
            aVar.k(c0601bH.e());
        }
        if (bufferConfig.h().c() >= 0) {
            aVar.i(c0601bH.c());
        }
        if (bufferConfig.h().d() >= 0.0f) {
            aVar.j(c0601bH.d());
        }
        return aVar;
    }
}
