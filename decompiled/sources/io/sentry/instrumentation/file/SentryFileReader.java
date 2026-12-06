package io.sentry.instrumentation.file;

import io.sentry.IScopes;
import java.io.File;
import java.io.FileDescriptor;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes3.dex */
public final class SentryFileReader extends InputStreamReader {
    public SentryFileReader(String str) {
        super(new SentryFileInputStream(str));
    }

    public SentryFileReader(File file) {
        super(new SentryFileInputStream(file));
    }

    public SentryFileReader(FileDescriptor fileDescriptor) {
        super(new SentryFileInputStream(fileDescriptor));
    }

    SentryFileReader(File file, IScopes iScopes) {
        super(new SentryFileInputStream(file, iScopes));
    }
}
