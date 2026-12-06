package p279ua;

import java.io.Closeable;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import p266ta.b;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f36247b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Logger f36246a = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f36248c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f36249d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReference f36250e = new AtomicReference();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference f36251f = new AtomicReference();

    class a implements p331ya.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Collection f36252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f36253b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicBoolean f36254c = new AtomicBoolean(false);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicReference f36255d;

        a(Collection collection, p292va.a aVar) {
            AtomicReference atomicReference = new AtomicReference();
            this.f36255d = atomicReference;
            this.f36252a = collection;
            atomicReference.set(aVar);
        }

        @Override // p331ya.a
        public Collection S0() {
            return this.f36252a;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f36254c.compareAndSet(false, true)) {
                c.this.f36249d.set(false);
                this.f36255d.set(null);
            }
        }

        @Override // p331ya.a
        public void p() throws IOException {
            if (!this.f36254c.get() && this.f36253b.compareAndSet(false, true)) {
                try {
                    p292va.a aVar = (p292va.a) this.f36255d.get();
                    Objects.requireNonNull(aVar);
                    aVar.i();
                } catch (IOException e10) {
                    this.f36253b.set(false);
                    throw e10;
                }
            }
        }
    }

    public c(b bVar) {
        this.f36247b = bVar;
    }

    private p331ya.a b(p201oa.c cVar, int i10) {
        if (this.f36248c.get()) {
            this.f36246a.fine("Refusing to read from storage after being closed.");
            return null;
        }
        if (i10 > 3) {
            this.f36246a.log(Level.WARNING, "Maximum number of attempts to read buffered data exceeded.");
            return null;
        }
        p292va.a aVarK = (p292va.a) this.f36251f.get();
        if (aVarK == null) {
            this.f36246a.finer("Obtaining a new readableFile from the folderManager.");
            aVarK = this.f36247b.k();
            this.f36251f.set(aVarK);
            if (aVarK == null) {
                this.f36246a.fine("Unable to get or create readable file.");
                return null;
            }
        }
        this.f36246a.finer("Attempting to read data from " + aVarK);
        byte[] bArrJ1 = aVarK.j1();
        if (bArrJ1 != null) {
            try {
                List listB = cVar.b(bArrJ1);
                this.f36249d.set(true);
                return new a(listB, aVarK);
            } catch (p201oa.a unused) {
                aVarK.a();
            }
        }
        this.f36251f.set(null);
        return b(cVar, i10 + 1);
    }

    private boolean j(b bVar, int i10) {
        if (this.f36248c.get()) {
            this.f36246a.fine("Refusing to write to storage after being closed.");
            return false;
        }
        if (i10 > 3) {
            this.f36246a.log(Level.WARNING, "Max number of attempts to write buffered data exceeded.");
            return false;
        }
        p292va.b bVarD = (p292va.b) this.f36250e.get();
        if (bVarD == null) {
            bVarD = this.f36247b.d();
            this.f36250e.set(bVarD);
            this.f36246a.finer("Created new writableFile: " + bVarD);
        }
        if (bVarD.a(bVar) == p331ya.b.SUCCEEDED) {
            return true;
        }
        this.f36250e.set(null);
        return j(bVar, i10 + 1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f36246a.fine("Closing disk buffering storage.");
        if (this.f36248c.compareAndSet(false, true)) {
            this.f36247b.close();
            this.f36250e.set(null);
            this.f36251f.set(null);
        }
    }

    public p331ya.a d(p201oa.c cVar) {
        if (this.f36249d.get()) {
            throw new IllegalStateException("You must close any previous ReadableResult before requesting a new one");
        }
        return b(cVar, 1);
    }

    public boolean i(b bVar) {
        return j(bVar, 1);
    }

    public boolean isClosed() {
        return this.f36248c.get();
    }
}
