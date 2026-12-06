package K6;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s {

    static class a implements r, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f4310a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final r f4311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile transient boolean f4312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        transient Object f4313d;

        a(r rVar) {
            this.f4311b = (r) m.j(rVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f4310a = new Object();
        }

        @Override // K6.r
        public Object get() {
            if (!this.f4312c) {
                synchronized (this.f4310a) {
                    try {
                        if (!this.f4312c) {
                            Object obj = this.f4311b.get();
                            this.f4313d = obj;
                            this.f4312c = true;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return i.a(this.f4313d);
        }

        public String toString() {
            Object obj;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (this.f4312c) {
                obj = "<supplier that returned " + this.f4313d + ">";
            } else {
                obj = this.f4311b;
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    static class b implements r {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final r f4314d = new r() { // from class: K6.t
            @Override // K6.r
            public final Object get() {
                return s.b.a();
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f4315a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile r f4316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f4317c;

        b(r rVar) {
            this.f4316b = (r) m.j(rVar);
        }

        public static /* synthetic */ Void a() {
            throw new IllegalStateException();
        }

        @Override // K6.r
        public Object get() {
            r rVar = this.f4316b;
            r rVar2 = f4314d;
            if (rVar != rVar2) {
                synchronized (this.f4315a) {
                    try {
                        if (this.f4316b != rVar2) {
                            Object obj = this.f4316b.get();
                            this.f4317c = obj;
                            this.f4316b = rVar2;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return i.a(this.f4317c);
        }

        public String toString() {
            Object obj = this.f4316b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (obj == f4314d) {
                obj = "<supplier that returned " + this.f4317c + ">";
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static r a(r rVar) {
        if ((rVar instanceof b) || (rVar instanceof a)) {
            return rVar;
        }
        return rVar instanceof Serializable ? new a(rVar) : new b(rVar);
    }
}
