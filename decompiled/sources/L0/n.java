package L0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f4417a = new a();

    class a implements n {
        a() {
        }

        @Override // L0.n
        public long a() {
            throw new NoSuchElementException();
        }

        @Override // L0.n
        public long b() {
            throw new NoSuchElementException();
        }

        @Override // L0.n
        public boolean next() {
            return false;
        }
    }

    long a();

    long b();

    boolean next();
}
