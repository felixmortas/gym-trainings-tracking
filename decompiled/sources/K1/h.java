package K1;

import J1.k;
import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteStatement f4233b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(SQLiteStatement delegate) {
        super(delegate);
        q.g(delegate, "delegate");
        this.f4233b = delegate;
    }

    @Override // J1.k
    public long n0() {
        return this.f4233b.executeInsert();
    }

    @Override // J1.k
    public int x() {
        return this.f4233b.executeUpdateDelete();
    }
}
