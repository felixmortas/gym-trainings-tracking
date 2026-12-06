package p202ob;

import java.util.List;
import java.util.function.Function;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import p012ab.C;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f33483f = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f33484a = new C(f33483f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f33485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f33486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f33487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f33488e;

    private e(List list, Runnable runnable) {
        this.f33485b = list;
        this.f33486c = runnable;
        List list2 = (List) list.stream().map(new Function() { // from class: ob.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((k) obj).c();
            }
        }).collect(Collectors.toList());
        this.f33487d = list2;
        if (list2.size() == 0) {
            throw new IllegalStateException("Callback with no instruments is not allowed");
        }
        this.f33488e = list.stream().flatMap(new Function() { // from class: ob.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((k) obj).d().stream();
            }
        }).findAny().isPresent();
    }

    public static e b(List list, Runnable runnable) {
        return new e(list, runnable);
    }

    public String toString() {
        return "CallbackRegistration{instrumentDescriptors=" + this.f33487d + "}";
    }
}
