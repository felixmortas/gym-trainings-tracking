package io.sentry.android.core;

import io.sentry.JsonObjectReader;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryEnvelopeItemHeader;
import io.sentry.SentryEvent;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.cache.EnvelopeCache;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class NativeEventCollector {
    private static final String NATIVE_PLATFORM = "native";
    private static final long TIMESTAMP_TOLERANCE_MS = 5000;
    private final SentryAndroidOptions options;
    private final List<NativeEnvelopeMetadata> nativeEnvelopes = new ArrayList();
    private boolean collected = false;

    private static final class ItemHeaderInfo {
        final int length;
        final String type;

        ItemHeaderInfo(String str, int i10) {
            this.type = str;
            this.length = i10;
        }
    }

    static final class NativeEnvelopeMetadata {
        private final File file;
        private final long timestampMs;

        NativeEnvelopeMetadata(File file, long j10) {
            this.file = file;
            this.timestampMs = j10;
        }

        File getFile() {
            return this.file;
        }

        long getTimestampMs() {
            return this.timestampMs;
        }
    }

    public static final class NativeEventData {
        private final SentryEnvelope envelope;
        private final SentryEvent event;
        private final File file;

        NativeEventData(SentryEvent sentryEvent, File file, SentryEnvelope sentryEnvelope) {
            this.event = sentryEvent;
            this.file = file;
            this.envelope = sentryEnvelope;
        }

        public SentryEnvelope getEnvelope() {
            return this.envelope;
        }

        public SentryEvent getEvent() {
            return this.event;
        }

        public File getFile() {
            return this.file;
        }
    }

    public NativeEventCollector(SentryAndroidOptions sentryAndroidOptions) {
        this.options = sentryAndroidOptions;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    private NativeEnvelopeMetadata extractMetadataFromEventPayload(InputStream inputStream, int i10, File file) {
        byte b10;
        NativeEnvelopeMetadata nativeEnvelopeMetadata = null;
        try {
            BoundedInputStream boundedInputStream = new BoundedInputStream(inputStream, i10);
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(boundedInputStream, StandardCharsets.UTF_8);
                try {
                    JsonObjectReader jsonObjectReader = new JsonObjectReader(inputStreamReader);
                    jsonObjectReader.beginObject();
                    String strNextStringOrNull = null;
                    Date dateNextDateOrNull = null;
                    while (jsonObjectReader.peek() == JsonToken.NAME) {
                        String strNextName = jsonObjectReader.nextName();
                        int iHashCode = strNextName.hashCode();
                        if (iHashCode != 55126294) {
                            if (iHashCode == 1874684019 && strNextName.equals("platform")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                        } else if (strNextName.equals("timestamp")) {
                            b10 = 1;
                        } else {
                            b10 = -1;
                        }
                        if (b10 == 0) {
                            strNextStringOrNull = jsonObjectReader.nextStringOrNull();
                        } else if (b10 != 1) {
                            jsonObjectReader.skipValue();
                        } else {
                            dateNextDateOrNull = jsonObjectReader.nextDateOrNull(this.options.getLogger());
                        }
                        if (strNextStringOrNull != null && dateNextDateOrNull != null) {
                            break;
                        }
                    }
                    if ("native".equals(strNextStringOrNull) && dateNextDateOrNull != null) {
                        nativeEnvelopeMetadata = new NativeEnvelopeMetadata(file, dateNextDateOrNull.getTime());
                    }
                    inputStreamReader.close();
                    boundedInputStream.close();
                    return nativeEnvelopeMetadata;
                } catch (Throwable th) {
                    try {
                        inputStreamReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    boundedInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            this.options.getLogger().log(SentryLevel.DEBUG, th5, "Error parsing event JSON from: %s", file.getName());
            return null;
        }
    }

    private NativeEnvelopeMetadata extractNativeEnvelopeMetadata(File file) {
        String line;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                int iSkipLine = skipLine(bufferedInputStream);
                if (iSkipLine < 0) {
                    bufferedInputStream.close();
                    return null;
                }
                long j10 = iSkipLine;
                while (j10 < 209715200 && (line = readLine(bufferedInputStream)) != null && !line.isEmpty()) {
                    long length = j10 + ((long) (line.length() + 1));
                    ItemHeaderInfo itemHeader = parseItemHeader(line);
                    if (itemHeader == null) {
                        break;
                    }
                    if ("event".equals(itemHeader.type)) {
                        NativeEnvelopeMetadata nativeEnvelopeMetadataExtractMetadataFromEventPayload = extractMetadataFromEventPayload(bufferedInputStream, itemHeader.length, file);
                        if (nativeEnvelopeMetadataExtractMetadataFromEventPayload != null) {
                            bufferedInputStream.close();
                            return nativeEnvelopeMetadataExtractMetadataFromEventPayload;
                        }
                    } else {
                        skipBytes(bufferedInputStream, itemHeader.length);
                    }
                    long j11 = length + ((long) itemHeader.length);
                    int i10 = bufferedInputStream.read();
                    if (i10 == -1) {
                        break;
                    }
                    j10 = j11 + 1;
                    if (i10 != 10) {
                        break;
                    }
                }
                bufferedInputStream.close();
                return null;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.options.getLogger().log(SentryLevel.DEBUG, th3, "Error extracting metadata from envelope file: %s", file.getAbsolutePath());
        }
        this.options.getLogger().log(SentryLevel.DEBUG, th3, "Error extracting metadata from envelope file: %s", file.getAbsolutePath());
        return null;
    }

    private boolean isRelevantFileName(String str) {
        return (str == null || str.startsWith(EnvelopeCache.PREFIX_CURRENT_SESSION_FILE) || str.startsWith(EnvelopeCache.PREFIX_PREVIOUS_SESSION_FILE) || str.startsWith(EnvelopeCache.STARTUP_CRASH_MARKER_FILE)) ? false : true;
    }

    private NativeEventData loadFullNativeEventData(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                SentryEnvelope sentryEnvelope = this.options.getEnvelopeReader().read(bufferedInputStream);
                if (sentryEnvelope == null) {
                    bufferedInputStream.close();
                    return null;
                }
                for (SentryEnvelopeItem sentryEnvelopeItem : sentryEnvelope.getItems()) {
                    if (SentryItemType.Event.equals(sentryEnvelopeItem.getHeader().getType())) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(sentryEnvelopeItem.getData()), StandardCharsets.UTF_8));
                        try {
                            SentryEvent sentryEvent = (SentryEvent) this.options.getSerializer().deserialize(bufferedReader, SentryEvent.class);
                            if (sentryEvent != null && "native".equals(sentryEvent.getPlatform())) {
                                NativeEventData nativeEventData = new NativeEventData(sentryEvent, file, sentryEnvelope);
                                bufferedReader.close();
                                bufferedInputStream.close();
                                return nativeEventData;
                            }
                            bufferedReader.close();
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th;
                    }
                }
                bufferedInputStream.close();
                return null;
            } catch (Throwable th4) {
                bufferedInputStream.close();
                throw th4;
            }
        } catch (Throwable th5) {
            this.options.getLogger().log(SentryLevel.DEBUG, th5, "Error loading envelope file: %s", file.getAbsolutePath());
        }
        this.options.getLogger().log(SentryLevel.DEBUG, th5, "Error loading envelope file: %s", file.getAbsolutePath());
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    private ItemHeaderInfo parseItemHeader(String str) {
        byte b10;
        try {
            Charset charset = StandardCharsets.UTF_8;
            InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(str.getBytes(charset)), charset);
            try {
                JsonObjectReader jsonObjectReader = new JsonObjectReader(inputStreamReader);
                jsonObjectReader.beginObject();
                String strNextStringOrNull = null;
                int iNextInt = -1;
                while (jsonObjectReader.peek() == JsonToken.NAME) {
                    String strNextName = jsonObjectReader.nextName();
                    int iHashCode = strNextName.hashCode();
                    if (iHashCode != -1106363674) {
                        if (iHashCode == 3575610 && strNextName.equals("type")) {
                            b10 = 0;
                        } else {
                            b10 = -1;
                        }
                    } else if (strNextName.equals(SentryEnvelopeItemHeader.JsonKeys.LENGTH)) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                    if (b10 == 0) {
                        strNextStringOrNull = jsonObjectReader.nextStringOrNull();
                    } else if (b10 != 1) {
                        jsonObjectReader.skipValue();
                    } else {
                        iNextInt = jsonObjectReader.nextInt();
                    }
                    if (strNextStringOrNull != null && iNextInt >= 0) {
                        break;
                    }
                }
                if (iNextInt < 0) {
                    inputStreamReader.close();
                    return null;
                }
                ItemHeaderInfo itemHeaderInfo = new ItemHeaderInfo(strNextStringOrNull, iNextInt);
                inputStreamReader.close();
                return itemHeaderInfo;
            } catch (Throwable th) {
                try {
                    inputStreamReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.options.getLogger().log(SentryLevel.DEBUG, th3, "Error parsing item header", new Object[0]);
        }
        this.options.getLogger().log(SentryLevel.DEBUG, th3, "Error parsing item header", new Object[0]);
        return null;
    }

    private String readLine(InputStream inputStream) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i10 = inputStream.read();
            if (i10 == -1) {
                if (sb2.length() > 0) {
                    return sb2.toString();
                }
                return null;
            }
            if (i10 == 10) {
                return sb2.toString();
            }
            sb2.append((char) i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void skipBytes(InputStream inputStream, long j10) throws IOException {
        while (j10 > 0) {
            long jSkip = inputStream.skip(j10);
            if (jSkip != 0) {
                j10 -= jSkip;
            } else {
                if (inputStream.read() == -1) {
                    throw new EOFException("Unexpected end of stream while skipping bytes");
                }
                j10--;
            }
        }
    }

    private int skipLine(InputStream inputStream) throws IOException {
        int i10;
        int i11 = 0;
        do {
            i10 = inputStream.read();
            if (i10 == -1) {
                if (i11 > 0) {
                    return i11;
                }
                return -1;
            }
            i11++;
        } while (i10 != 10);
        return i11;
    }

    public void collect() {
        NativeEnvelopeMetadata nativeEnvelopeMetadataExtractNativeEnvelopeMetadata;
        if (this.collected) {
            return;
        }
        this.collected = true;
        String outboxPath = this.options.getOutboxPath();
        if (outboxPath == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Outbox path is null, skipping native event collection.", new Object[0]);
            return;
        }
        File[] fileArrListFiles = new File(outboxPath).listFiles();
        if (fileArrListFiles == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Outbox path is not a directory or an I/O error occurred: %s", outboxPath);
            return;
        }
        if (fileArrListFiles.length == 0) {
            this.options.getLogger().log(SentryLevel.DEBUG, "No envelope files found in outbox.", new Object[0]);
            return;
        }
        this.options.getLogger().log(SentryLevel.DEBUG, "Scanning %d files in outbox for native events.", Integer.valueOf(fileArrListFiles.length));
        for (File file : fileArrListFiles) {
            if (file.isFile() && isRelevantFileName(file.getName()) && (nativeEnvelopeMetadataExtractNativeEnvelopeMetadata = extractNativeEnvelopeMetadata(file)) != null) {
                this.nativeEnvelopes.add(nativeEnvelopeMetadataExtractNativeEnvelopeMetadata);
                this.options.getLogger().log(SentryLevel.DEBUG, "Found native event in outbox: %s (timestamp: %d)", file.getName(), Long.valueOf(nativeEnvelopeMetadataExtractNativeEnvelopeMetadata.getTimestampMs()));
            }
        }
        this.options.getLogger().log(SentryLevel.DEBUG, "Collected %d native events from outbox.", Integer.valueOf(this.nativeEnvelopes.size()));
    }

    public boolean deleteNativeEventFile(NativeEventData nativeEventData) {
        File file = nativeEventData.getFile();
        try {
            if (file.delete()) {
                this.options.getLogger().log(SentryLevel.DEBUG, "Deleted native event file from outbox: %s", file.getName());
                return true;
            }
            this.options.getLogger().log(SentryLevel.WARNING, "Failed to delete native event file: %s", file.getAbsolutePath());
            return false;
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Error deleting native event file: %s", file.getAbsolutePath());
            return false;
        }
    }

    public NativeEventData findAndRemoveMatchingNativeEvent(long j10) {
        collect();
        for (NativeEnvelopeMetadata nativeEnvelopeMetadata : this.nativeEnvelopes) {
            long jAbs = Math.abs(j10 - nativeEnvelopeMetadata.getTimestampMs());
            if (jAbs <= 5000) {
                this.options.getLogger().log(SentryLevel.DEBUG, "Matched native event by timestamp (diff: %d ms)", Long.valueOf(jAbs));
                this.nativeEnvelopes.remove(nativeEnvelopeMetadata);
                return loadFullNativeEventData(nativeEnvelopeMetadata.getFile());
            }
        }
        return null;
    }

    private static final class BoundedInputStream extends InputStream {
        private final InputStream inner;
        private long remaining;

        BoundedInputStream(InputStream inputStream, int i10) {
            this.inner = inputStream;
            this.remaining = i10;
        }

        @Override // java.io.InputStream
        public int available() {
            return Math.min(this.inner.available(), (int) this.remaining);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            NativeEventCollector.skipBytes(this.inner, this.remaining);
            this.remaining = 0L;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.remaining <= 0) {
                return -1;
            }
            int i10 = this.inner.read();
            if (i10 != -1) {
                this.remaining--;
            }
            return i10;
        }

        @Override // java.io.InputStream
        public long skip(long j10) throws IOException {
            long jSkip = this.inner.skip(Math.min(j10, this.remaining));
            this.remaining -= jSkip;
            return jSkip;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            long j10 = this.remaining;
            if (j10 <= 0) {
                return -1;
            }
            int i12 = this.inner.read(bArr, i10, Math.min(i11, (int) j10));
            if (i12 > 0) {
                this.remaining -= (long) i12;
            }
            return i12;
        }
    }
}
