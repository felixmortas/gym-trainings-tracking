package Cb;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f1372b = new a(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f1373a;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(Enum[] entries) {
        q.g(entries, "entries");
        Class<?> componentType = entries.getClass().getComponentType();
        q.d(componentType);
        this.f1373a = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.f1373a.getEnumConstants();
        q.f(enumConstants, "getEnumConstants(...)");
        return Cb.a.a((Enum[]) enumConstants);
    }
}
