package p012ab;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u {
    public static Supplier a() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? EnumC1053a.INSTANCE : new Supplier() { // from class: ab.t
            @Override // java.util.function.Supplier
            public final Object get() {
                return ThreadLocalRandom.current();
            }
        };
    }
}
