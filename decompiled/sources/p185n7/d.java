package p185n7;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d f32617b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f32618a = new HashSet();

    d() {
    }

    public static d a() {
        d dVar;
        d dVar2 = f32617b;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (d.class) {
            try {
                dVar = f32617b;
                if (dVar == null) {
                    dVar = new d();
                    f32617b = dVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    Set b() {
        Set setUnmodifiableSet;
        synchronized (this.f32618a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f32618a);
        }
        return setUnmodifiableSet;
    }
}
