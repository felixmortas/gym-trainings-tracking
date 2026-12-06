package P7;

import android.database.Cursor;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements O7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cursor f5823a;

    public a(Cursor _cursor) {
        q.g(_cursor, "_cursor");
        this.f5823a = _cursor;
    }

    @Override // O7.a
    public String a(String column) {
        q.g(column, "column");
        int columnIndex = this.f5823a.getColumnIndex(column);
        if (this.f5823a.isNull(columnIndex)) {
            return null;
        }
        return this.f5823a.getString(columnIndex);
    }

    @Override // O7.a
    public float b(String column) {
        q.g(column, "column");
        Cursor cursor = this.f5823a;
        return cursor.getFloat(cursor.getColumnIndex(column));
    }

    @Override // O7.a
    public int getCount() {
        return this.f5823a.getCount();
    }

    @Override // O7.a
    public int getInt(String column) {
        q.g(column, "column");
        Cursor cursor = this.f5823a;
        return cursor.getInt(cursor.getColumnIndex(column));
    }

    @Override // O7.a
    public long getLong(String column) {
        q.g(column, "column");
        Cursor cursor = this.f5823a;
        return cursor.getLong(cursor.getColumnIndex(column));
    }

    @Override // O7.a
    public String getString(String column) {
        q.g(column, "column");
        Cursor cursor = this.f5823a;
        String string = cursor.getString(cursor.getColumnIndex(column));
        q.f(string, "getString(...)");
        return string;
    }

    @Override // O7.a
    public boolean moveToFirst() {
        return this.f5823a.moveToFirst();
    }

    @Override // O7.a
    public boolean moveToNext() {
        return this.f5823a.moveToNext();
    }
}
