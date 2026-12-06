package androidx.datastore.preferences.protobuf;

import com.facebook.react.uimanager.ViewDefaults;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1165t extends AbstractC1147a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC1165t> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected g0 unknownFields = g0.c();

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$a */
    public static abstract class a extends AbstractC1147a.AbstractC0246a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC1165t f13475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected AbstractC1165t f13476b;

        protected a(AbstractC1165t abstractC1165t) {
            this.f13475a = abstractC1165t;
            if (abstractC1165t.B()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f13476b = q();
        }

        private static void p(Object obj, Object obj2) {
            U.a().d(obj).a(obj, obj2);
        }

        private AbstractC1165t q() {
            return this.f13475a.H();
        }

        public final AbstractC1165t j() {
            AbstractC1165t abstractC1165tV = V();
            if (abstractC1165tV.z()) {
                return abstractC1165tV;
            }
            throw AbstractC1147a.AbstractC0246a.h(abstractC1165tV);
        }

        @Override // androidx.datastore.preferences.protobuf.J.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public AbstractC1165t V() {
            if (!this.f13476b.B()) {
                return this.f13476b;
            }
            this.f13476b.C();
            return this.f13476b;
        }

        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVarB = c().b();
            aVarB.f13476b = V();
            return aVarB;
        }

        protected final void m() {
            if (this.f13476b.B()) {
                return;
            }
            n();
        }

        protected void n() {
            AbstractC1165t abstractC1165tQ = q();
            p(abstractC1165tQ, this.f13476b);
            this.f13476b = abstractC1165tQ;
        }

        @Override // androidx.datastore.preferences.protobuf.K
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public AbstractC1165t c() {
            return this.f13475a;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$b */
    protected static class b extends AbstractC1148b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AbstractC1165t f13477b;

        public b(AbstractC1165t abstractC1165t) {
            this.f13477b = abstractC1165t;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$c */
    public static class c extends AbstractC1157k {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$d */
    public enum d {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static final boolean A(AbstractC1165t abstractC1165t, boolean z10) {
        byte bByteValue = ((Byte) abstractC1165t.p(d.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = U.a().d(abstractC1165t).d(abstractC1165t);
        if (z10) {
            abstractC1165t.q(d.SET_MEMOIZED_IS_INITIALIZED, zD ? abstractC1165t : null);
        }
        return zD;
    }

    protected static AbstractC1166u.b E(AbstractC1166u.b bVar) {
        int size = bVar.size();
        return bVar.b0(size == 0 ? 10 : size * 2);
    }

    protected static Object G(J j10, String str, Object[] objArr) {
        return new W(j10, str, objArr);
    }

    protected static AbstractC1165t I(AbstractC1165t abstractC1165t, InputStream inputStream) {
        return j(J(abstractC1165t, AbstractC1153g.f(inputStream), C1159m.b()));
    }

    static AbstractC1165t J(AbstractC1165t abstractC1165t, AbstractC1153g abstractC1153g, C1159m c1159m) throws C1167v {
        AbstractC1165t abstractC1165tH = abstractC1165t.H();
        try {
            Y yD = U.a().d(abstractC1165tH);
            yD.b(abstractC1165tH, C1154h.O(abstractC1153g), c1159m);
            yD.c(abstractC1165tH);
            return abstractC1165tH;
        } catch (e0 e10) {
            throw e10.a().k(abstractC1165tH);
        } catch (C1167v e11) {
            e = e11;
            if (e.a()) {
                e = new C1167v(e);
            }
            throw e.k(abstractC1165tH);
        } catch (IOException e12) {
            if (e12.getCause() instanceof C1167v) {
                throw ((C1167v) e12.getCause());
            }
            throw new C1167v(e12).k(abstractC1165tH);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C1167v) {
                throw ((C1167v) e13.getCause());
            }
            throw e13;
        }
    }

    protected static void K(Class cls, AbstractC1165t abstractC1165t) {
        abstractC1165t.D();
        defaultInstanceMap.put(cls, abstractC1165t);
    }

    private static AbstractC1165t j(AbstractC1165t abstractC1165t) throws C1167v {
        if (abstractC1165t == null || abstractC1165t.z()) {
            return abstractC1165t;
        }
        throw abstractC1165t.g().a().k(abstractC1165t);
    }

    private int n(Y y10) {
        return y10 == null ? U.a().d(this).e(this) : y10.e(this);
    }

    protected static AbstractC1166u.b s() {
        return V.e();
    }

    static AbstractC1165t t(Class cls) {
        AbstractC1165t abstractC1165t = defaultInstanceMap.get(cls);
        if (abstractC1165t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1165t = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC1165t != null) {
            return abstractC1165t;
        }
        AbstractC1165t abstractC1165tC = ((AbstractC1165t) j0.k(cls)).c();
        if (abstractC1165tC == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC1165tC);
        return abstractC1165tC;
    }

    static Object y(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    boolean B() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    protected void C() {
        U.a().d(this).c(this);
        D();
    }

    void D() {
        this.memoizedSerializedSize &= ViewDefaults.NUMBER_OF_LINES;
    }

    @Override // androidx.datastore.preferences.protobuf.J
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final a b() {
        return (a) p(d.NEW_BUILDER);
    }

    AbstractC1165t H() {
        return (AbstractC1165t) p(d.NEW_MUTABLE_INSTANCE);
    }

    void L(int i10) {
        this.memoizedHashCode = i10;
    }

    void M(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & ViewDefaults.NUMBER_OF_LINES) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.J
    public int a() {
        return f(null);
    }

    @Override // androidx.datastore.preferences.protobuf.J
    public void e(AbstractC1155i abstractC1155i) {
        U.a().d(this).h(this, C1156j.P(abstractC1155i));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return U.a().d(this).i(this, (AbstractC1165t) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1147a
    int f(Y y10) {
        if (!B()) {
            if (w() != Integer.MAX_VALUE) {
                return w();
            }
            int iN = n(y10);
            M(iN);
            return iN;
        }
        int iN2 = n(y10);
        if (iN2 >= 0) {
            return iN2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iN2);
    }

    public int hashCode() {
        if (B()) {
            return m();
        }
        if (x()) {
            L(m());
        }
        return v();
    }

    Object i() {
        return p(d.BUILD_MESSAGE_INFO);
    }

    void k() {
        this.memoizedHashCode = 0;
    }

    void l() {
        M(ViewDefaults.NUMBER_OF_LINES);
    }

    int m() {
        return U.a().d(this).g(this);
    }

    protected final a o() {
        return (a) p(d.NEW_BUILDER);
    }

    protected Object p(d dVar) {
        return r(dVar, null, null);
    }

    protected Object q(d dVar, Object obj) {
        return r(dVar, obj, null);
    }

    protected abstract Object r(d dVar, Object obj, Object obj2);

    public String toString() {
        return L.f(this, super.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.K
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final AbstractC1165t c() {
        return (AbstractC1165t) p(d.GET_DEFAULT_INSTANCE);
    }

    int v() {
        return this.memoizedHashCode;
    }

    int w() {
        return this.memoizedSerializedSize & ViewDefaults.NUMBER_OF_LINES;
    }

    boolean x() {
        return v() == 0;
    }

    public final boolean z() {
        return A(this, true);
    }
}
