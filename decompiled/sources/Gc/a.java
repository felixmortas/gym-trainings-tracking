package Gc;

import Fc.g;
import Fc.h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f3317c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f3318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f3319b;

    static {
        f3317c = b.c() ? b.b() : null;
    }

    public a(g gVar, h hVar) {
        this.f3318a = gVar;
        this.f3319b = hVar;
    }

    public static boolean a() {
        return f3317c != null;
    }

    public static a b() {
        return f3317c;
    }
}
