package J1;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface g extends Closeable {
    Cursor A(j jVar, CancellationSignal cancellationSignal);

    k A0(String str);

    void J();

    void K(String str, Object[] objArr);

    void L();

    int L0(String str, int i10, ContentValues contentValues, String str2, Object[] objArr);

    Cursor P0(String str);

    void Q();

    boolean b1();

    boolean f1();

    String getPath();

    boolean isOpen();

    void q();

    List s();

    void u(String str);

    Cursor u0(j jVar);
}
