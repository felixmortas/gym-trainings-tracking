package F1;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class y implements J1.h, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f2232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Callable f2233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final J1.h f2235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f2236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2237h;

    public y(Context context, String str, File file, Callable callable, int i10, J1.h delegate) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(delegate, "delegate");
        this.f2230a = context;
        this.f2231b = str;
        this.f2232c = file;
        this.f2233d = callable;
        this.f2234e = i10;
        this.f2235f = delegate;
    }

    private final void a(File file, boolean z10) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.f2231b != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.f2230a.getAssets().open(this.f2231b));
            kotlin.jvm.internal.q.f(readableByteChannelNewChannel, "newChannel(context.assets.open(copyFromAssetPath))");
        } else if (this.f2232c != null) {
            readableByteChannelNewChannel = new FileInputStream(this.f2232c).getChannel();
            kotlin.jvm.internal.q.f(readableByteChannelNewChannel, "FileInputStream(copyFromFile).channel");
        } else {
            Callable callable = this.f2233d;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel((InputStream) callable.call());
                kotlin.jvm.internal.q.f(readableByteChannelNewChannel, "newChannel(inputStream)");
            } catch (Exception e10) {
                throw new IOException("inputStreamCallable exception on call", e10);
            }
        }
        File intermediateFile = File.createTempFile("room-copy-helper", ".tmp", this.f2230a.getCacheDir());
        intermediateFile.deleteOnExit();
        FileChannel output = new FileOutputStream(intermediateFile).getChannel();
        kotlin.jvm.internal.q.f(output, "output");
        H1.c.a(readableByteChannelNewChannel, output);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        kotlin.jvm.internal.q.f(intermediateFile, "intermediateFile");
        b(intermediateFile, z10);
        if (intermediateFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + intermediateFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final void b(File file, boolean z10) {
        f fVar = this.f2236g;
        if (fVar == null) {
            kotlin.jvm.internal.q.v("databaseConfiguration");
            fVar = null;
        }
        fVar.getClass();
    }

    private final void i(boolean z10) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databaseFile = this.f2230a.getDatabasePath(databaseName);
        f fVar = this.f2236g;
        f fVar2 = null;
        if (fVar == null) {
            kotlin.jvm.internal.q.v("databaseConfiguration");
            fVar = null;
        }
        boolean z11 = fVar.f2109s;
        File filesDir = this.f2230a.getFilesDir();
        kotlin.jvm.internal.q.f(filesDir, "context.filesDir");
        L1.a aVar = new L1.a(databaseName, filesDir, z11);
        try {
            L1.a.c(aVar, false, 1, null);
            if (!databaseFile.exists()) {
                try {
                    kotlin.jvm.internal.q.f(databaseFile, "databaseFile");
                    a(databaseFile, z10);
                    aVar.d();
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            try {
                kotlin.jvm.internal.q.f(databaseFile, "databaseFile");
                int iC = H1.b.c(databaseFile);
                if (iC == this.f2234e) {
                    aVar.d();
                    return;
                }
                f fVar3 = this.f2236g;
                if (fVar3 == null) {
                    kotlin.jvm.internal.q.v("databaseConfiguration");
                } else {
                    fVar2 = fVar3;
                }
                if (fVar2.a(iC, this.f2234e)) {
                    aVar.d();
                    return;
                }
                if (this.f2230a.deleteDatabase(databaseName)) {
                    try {
                        a(databaseFile, z10);
                    } catch (IOException e11) {
                        Log.w("ROOM", "Unable to copy database file.", e11);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar.d();
                return;
            } catch (IOException e12) {
                Log.w("ROOM", "Unable to read database version.", e12);
                aVar.d();
                return;
            }
        } catch (Throwable th) {
            aVar.d();
            throw th;
        }
        aVar.d();
        throw th;
    }

    @Override // J1.h, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        getDelegate().close();
        this.f2237h = false;
    }

    public final void d(f databaseConfiguration) {
        kotlin.jvm.internal.q.g(databaseConfiguration, "databaseConfiguration");
        this.f2236g = databaseConfiguration;
    }

    @Override // J1.h
    public String getDatabaseName() {
        return getDelegate().getDatabaseName();
    }

    @Override // F1.g
    public J1.h getDelegate() {
        return this.f2235f;
    }

    @Override // J1.h
    public J1.g getWritableDatabase() {
        if (!this.f2237h) {
            i(true);
            this.f2237h = true;
        }
        return getDelegate().getWritableDatabase();
    }

    @Override // J1.h
    public void setWriteAheadLoggingEnabled(boolean z10) {
        getDelegate().setWriteAheadLoggingEnabled(z10);
    }
}
