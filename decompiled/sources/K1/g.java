package K1;

import J1.i;
import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteProgram f4232a;

    public g(SQLiteProgram delegate) {
        q.g(delegate, "delegate");
        this.f4232a = delegate;
    }

    @Override // J1.i
    public void C(int i10, double d10) {
        this.f4232a.bindDouble(i10, d10);
    }

    @Override // J1.i
    public void K0(int i10, long j10) {
        this.f4232a.bindLong(i10, j10);
    }

    @Override // J1.i
    public void M0(int i10, byte[] value) {
        q.g(value, "value");
        this.f4232a.bindBlob(i10, value);
    }

    @Override // J1.i
    public void Z0(int i10) {
        this.f4232a.bindNull(i10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4232a.close();
    }

    @Override // J1.i
    public void w0(int i10, String value) {
        q.g(value, "value");
        this.f4232a.bindString(i10, value);
    }
}
