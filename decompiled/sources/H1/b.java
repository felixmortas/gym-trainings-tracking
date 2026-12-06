package H1;

import F1.u;
import J1.g;
import J1.j;
import Rb.m;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import kotlin.jvm.internal.q;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final void a(g db2) throws IOException {
        q.g(db2, "db");
        List listC = AbstractC2399p.c();
        Cursor cursorP0 = db2.P0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorP0.moveToNext()) {
            try {
                listC.add(cursorP0.getString(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(cursorP0, th);
                    throw th2;
                }
            }
        }
        H h10 = H.f36859a;
        Gb.c.a(cursorP0, null);
        for (String triggerName : AbstractC2399p.a(listC)) {
            q.f(triggerName, "triggerName");
            if (m.I(triggerName, "room_fts_content_sync_", false, 2, null)) {
                db2.u("DROP TRIGGER IF EXISTS " + triggerName);
            }
        }
    }

    public static final Cursor b(u db2, j sqLiteQuery, boolean z10, CancellationSignal cancellationSignal) {
        q.g(db2, "db");
        q.g(sqLiteQuery, "sqLiteQuery");
        Cursor cursorX = db2.x(sqLiteQuery, cancellationSignal);
        if (!z10 || !(cursorX instanceof AbstractWindowedCursor)) {
            return cursorX;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorX;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? a.a(cursorX) : cursorX;
    }

    public static final int c(File databaseFile) throws IOException {
        q.g(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i10 = byteBufferAllocate.getInt();
            Gb.c.a(channel, null);
            return i10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Gb.c.a(channel, th);
                throw th2;
            }
        }
    }
}
