package F1;

import android.database.Cursor;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public class w extends J1.h.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f2212g = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f2213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f2214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f2216f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(J1.g db2) throws IOException {
            kotlin.jvm.internal.q.g(db2, "db");
            Cursor cursorP0 = db2.P0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z10 = false;
                if (cursorP0.moveToFirst() && cursorP0.getInt(0) == 0) {
                    z10 = true;
                }
                Gb.c.a(cursorP0, null);
                return z10;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(cursorP0, th);
                    throw th2;
                }
            }
        }

        public final boolean b(J1.g db2) throws IOException {
            kotlin.jvm.internal.q.g(db2, "db");
            Cursor cursorP0 = db2.P0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z10 = false;
                if (cursorP0.moveToFirst() && cursorP0.getInt(0) != 0) {
                    z10 = true;
                }
                Gb.c.a(cursorP0, null);
                return z10;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(cursorP0, th);
                    throw th2;
                }
            }
        }

        private a() {
        }
    }

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2217a;

        public b(int i10) {
            this.f2217a = i10;
        }

        public abstract void a(J1.g gVar);

        public abstract void b(J1.g gVar);

        public abstract void c(J1.g gVar);

        public abstract void d(J1.g gVar);

        public abstract void e(J1.g gVar);

        public abstract void f(J1.g gVar);

        public abstract c g(J1.g gVar);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f2218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2219b;

        public c(boolean z10, String str) {
            this.f2218a = z10;
            this.f2219b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(f configuration, b delegate, String identityHash, String legacyHash) {
        super(delegate.f2217a);
        kotlin.jvm.internal.q.g(configuration, "configuration");
        kotlin.jvm.internal.q.g(delegate, "delegate");
        kotlin.jvm.internal.q.g(identityHash, "identityHash");
        kotlin.jvm.internal.q.g(legacyHash, "legacyHash");
        this.f2213c = configuration;
        this.f2214d = delegate;
        this.f2215e = identityHash;
        this.f2216f = legacyHash;
    }

    private final void h(J1.g gVar) throws IOException {
        if (!f2212g.b(gVar)) {
            c cVarG = this.f2214d.g(gVar);
            if (cVarG.f2218a) {
                this.f2214d.e(gVar);
                j(gVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarG.f2219b);
            }
        }
        Cursor cursorU0 = gVar.u0(new J1.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorU0.moveToFirst() ? cursorU0.getString(0) : null;
            Gb.c.a(cursorU0, null);
            if (kotlin.jvm.internal.q.b(this.f2215e, string) || kotlin.jvm.internal.q.b(this.f2216f, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.f2215e + ", found: " + string);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(cursorU0, th);
                throw th2;
            }
        }
    }

    private final void i(J1.g gVar) {
        gVar.u("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void j(J1.g gVar) {
        i(gVar);
        gVar.u(v.a(this.f2215e));
    }

    @Override // J1.h.a
    public void b(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        super.b(db2);
    }

    @Override // J1.h.a
    public void d(J1.g db2) throws IOException {
        kotlin.jvm.internal.q.g(db2, "db");
        boolean zA = f2212g.a(db2);
        this.f2214d.a(db2);
        if (!zA) {
            c cVarG = this.f2214d.g(db2);
            if (!cVarG.f2218a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarG.f2219b);
            }
        }
        j(db2);
        this.f2214d.c(db2);
    }

    @Override // J1.h.a
    public void e(J1.g db2, int i10, int i11) {
        kotlin.jvm.internal.q.g(db2, "db");
        g(db2, i10, i11);
    }

    @Override // J1.h.a
    public void f(J1.g db2) throws IOException {
        kotlin.jvm.internal.q.g(db2, "db");
        super.f(db2);
        h(db2);
        this.f2214d.d(db2);
        this.f2213c = null;
    }

    @Override // J1.h.a
    public void g(J1.g db2, int i10, int i11) {
        List listD;
        kotlin.jvm.internal.q.g(db2, "db");
        f fVar = this.f2213c;
        if (fVar == null || (listD = fVar.f2094d.d(i10, i11)) == null) {
            f fVar2 = this.f2213c;
            if (fVar2 != null && !fVar2.a(i10, i11)) {
                this.f2214d.b(db2);
                this.f2214d.a(db2);
                return;
            }
            throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.f2214d.f(db2);
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            ((G1.b) it.next()).a(db2);
        }
        c cVarG = this.f2214d.g(db2);
        if (cVarG.f2218a) {
            this.f2214d.e(db2);
            j(db2);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + cVarG.f2219b);
        }
    }
}
