package io.sentry.android.core.anr;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.cache.tape.ObjectQueue;
import io.sentry.cache.tape.QueueFile;
import io.sentry.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class AnrProfileManager implements AutoCloseable {
    private static final int MAX_NUM_STACKTRACES = 120;
    private final ObjectQueue<AnrStackTrace> queue;

    public AnrProfileManager(SentryOptions sentryOptions) {
        this(sentryOptions, new File((String) Objects.requireNonNull(sentryOptions.getCacheDirPath(), "cacheDirPath is required"), "anr_profile"));
    }

    public void add(AnrStackTrace anrStackTrace) {
        this.queue.add(anrStackTrace);
    }

    public void clear() {
        this.queue.clear();
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        this.queue.close();
    }

    public AnrProfile load() {
        return new AnrProfile(this.queue.asList());
    }

    public AnrProfileManager(SentryOptions sentryOptions, File file) {
        QueueFile queueFileBuild;
        ILogger logger = sentryOptions.getLogger();
        try {
            try {
                queueFileBuild = new QueueFile.Builder(file).size(MAX_NUM_STACKTRACES).build();
            } catch (IOException unused) {
                if (file.delete()) {
                    queueFileBuild = new QueueFile.Builder(file).size(MAX_NUM_STACKTRACES).build();
                } else {
                    throw new IOException("Could not delete file");
                }
            }
        } catch (IOException e10) {
            logger.log(SentryLevel.ERROR, "Failed to create stacktrace queue", e10);
            queueFileBuild = null;
        }
        if (queueFileBuild == null) {
            this.queue = ObjectQueue.createEmpty();
        } else {
            this.queue = ObjectQueue.create(queueFileBuild, new ObjectQueue.Converter<AnrStackTrace>() { // from class: io.sentry.android.core.anr.AnrProfileManager.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // io.sentry.cache.tape.ObjectQueue.Converter
                public AnrStackTrace from(byte[] bArr) {
                    return AnrStackTrace.deserialize(new DataInputStream(new ByteArrayInputStream(bArr)));
                }

                @Override // io.sentry.cache.tape.ObjectQueue.Converter
                public void toStream(AnrStackTrace anrStackTrace, OutputStream outputStream) throws IOException {
                    DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
                    try {
                        anrStackTrace.serialize(dataOutputStream);
                        dataOutputStream.flush();
                        outputStream.flush();
                        dataOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            dataOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
        }
    }
}
