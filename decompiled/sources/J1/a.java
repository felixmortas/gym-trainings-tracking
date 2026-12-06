package J1;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0085a f4120c = new C0085a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f4122b;

    /* JADX INFO: renamed from: J1.a$a, reason: collision with other inner class name */
    public static final class C0085a {
        public /* synthetic */ C0085a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(i iVar, int i10, Object obj) {
            if (obj == null) {
                iVar.Z0(i10);
                return;
            }
            if (obj instanceof byte[]) {
                iVar.M0(i10, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                iVar.C(i10, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                iVar.C(i10, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                iVar.K0(i10, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                iVar.K0(i10, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                iVar.K0(i10, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                iVar.K0(i10, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                iVar.w0(i10, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                iVar.K0(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        public final void b(i statement, Object[] objArr) {
            q.g(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                a(statement, i10, obj);
            }
        }

        private C0085a() {
        }
    }

    public a(String query, Object[] objArr) {
        q.g(query, "query");
        this.f4121a = query;
        this.f4122b = objArr;
    }

    @Override // J1.j
    public String a() {
        return this.f4121a;
    }

    @Override // J1.j
    public void b(i statement) {
        q.g(statement, "statement");
        f4120c.b(statement, this.f4122b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String query) {
        this(query, null);
        q.g(query, "query");
    }
}
