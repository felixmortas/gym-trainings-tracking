package p047d4;

import kotlin.jvm.internal.q;
import p089g4.C1997a;
import p182n4.E;
import p182n4.i;
import p195o4.d;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f27455a = new c();

    private c() {
    }

    public static final b a(E poolFactory, d platformDecoder, C1997a closeableReferenceFactory) {
        q.g(poolFactory, "poolFactory");
        q.g(platformDecoder, "platformDecoder");
        q.g(closeableReferenceFactory, "closeableReferenceFactory");
        i iVarB = poolFactory.b();
        q.f(iVarB, "getBitmapPool(...)");
        return new a(iVarB, closeableReferenceFactory);
    }
}
