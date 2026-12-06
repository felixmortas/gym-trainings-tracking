package Gb;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class o implements Qb.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BufferedReader f3313a;

    public static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3315b;

        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f3314a;
            this.f3314a = null;
            kotlin.jvm.internal.q.d(str);
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.f3314a == null && !this.f3315b) {
                String line = o.this.f3313a.readLine();
                this.f3314a = line;
                if (line == null) {
                    this.f3315b = true;
                }
            }
            return this.f3314a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public o(BufferedReader reader) {
        kotlin.jvm.internal.q.g(reader, "reader");
        this.f3313a = reader;
    }

    @Override // Qb.g
    public Iterator iterator() {
        return new a();
    }
}
