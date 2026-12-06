package io.sentry.android.core.internal.tombstone;

import W4.c;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryStackTraceFactory;
import io.sentry.android.core.internal.util.NativeEventUtils;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.Message;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import p128j2.l;
import p128j2.m;
import p128j2.n;
import p128j2.q;
import p128j2.r;
import p154l2.a;

/* JADX INFO: loaded from: classes3.dex */
public class TombstoneParser implements Closeable {
    private final Map<String, String> excTypeValueMap;
    private final List<String> inAppExcludes;
    private final List<String> inAppIncludes;
    private final String nativeLibraryDir;
    private final InputStream tombstoneStream;

    private static class ModuleAccumulator {
        long beginAddress;
        String buildId;
        long endAddress;
        String mappingName;

        ModuleAccumulator(l lVar) {
            this.mappingName = lVar.f30438g;
            this.buildId = lVar.f30439h;
            this.beginAddress = lVar.f30432a;
            this.endAddress = lVar.f30433b;
        }

        void extendTo(long j10) {
            this.endAddress = j10;
        }

        DebugImage toDebugImage() {
            if (this.buildId.isEmpty()) {
                return null;
            }
            DebugImage debugImage = new DebugImage();
            debugImage.setCodeId(this.buildId);
            debugImage.setCodeFile(this.mappingName);
            String strBuildIdToDebugId = NativeEventUtils.buildIdToDebugId(this.buildId);
            if (strBuildIdToDebugId == null) {
                strBuildIdToDebugId = this.buildId;
            }
            debugImage.setDebugId(strBuildIdToDebugId);
            debugImage.setImageAddr(TombstoneParser.formatHex(this.beginAddress));
            debugImage.setImageSize(this.endAddress - this.beginAddress);
            debugImage.setType("elf");
            return debugImage;
        }
    }

    public TombstoneParser(List<String> list, List<String> list2, String str) {
        this(null, list, list2, str);
    }

    private Message constructMessage(q qVar) {
        String str;
        Message message = new Message();
        n nVar = qVar.f30469l;
        String strA = c.a(" ", qVar.f30467j);
        if (!qVar.a()) {
            message.setFormatted(String.format(Locale.ROOT, "Fatal exit pid = %d (%s)", Integer.valueOf(qVar.f30463f), strA));
            return message;
        }
        String str2 = qVar.f30470m;
        Locale locale = Locale.ROOT;
        if (str2.isEmpty()) {
            str = "";
        } else {
            str = str2 + ": ";
        }
        message.setFormatted(String.format(locale, "%sFatal signal %s (%d), %s (%d), pid = %d (%s)", str, nVar.f30444b, Integer.valueOf(nVar.f30443a), nVar.f30446d, Integer.valueOf(nVar.f30445c), Integer.valueOf(qVar.f30463f), strA));
        return message;
    }

    private DebugMeta createDebugMeta(q qVar) {
        DebugImage debugImage;
        DebugImage debugImage2;
        ArrayList arrayList = new ArrayList();
        ModuleAccumulator moduleAccumulator = null;
        for (l lVar : qVar.f30475r) {
            if (lVar.f30435d) {
                String str = lVar.f30438g;
                if (!str.isEmpty() && !str.startsWith("/dev/")) {
                    boolean zIsEmpty = lVar.f30439h.isEmpty();
                    boolean z10 = lVar.f30434c == 0;
                    if (zIsEmpty || !z10) {
                        if (moduleAccumulator != null && str.equals(moduleAccumulator.mappingName)) {
                            moduleAccumulator.extendTo(lVar.f30433b);
                        }
                    } else if (moduleAccumulator == null || !str.equals(moduleAccumulator.mappingName)) {
                        if (moduleAccumulator != null && (debugImage2 = moduleAccumulator.toDebugImage()) != null) {
                            arrayList.add(debugImage2);
                        }
                        moduleAccumulator = new ModuleAccumulator(lVar);
                    } else {
                        moduleAccumulator.extendTo(lVar.f30433b);
                    }
                }
            }
        }
        if (moduleAccumulator != null && (debugImage = moduleAccumulator.toDebugImage()) != null) {
            arrayList.add(debugImage);
        }
        DebugMeta debugMeta = new DebugMeta();
        debugMeta.setImages(arrayList);
        return debugMeta;
    }

    private List<SentryException> createException(q qVar) {
        SentryException sentryException = new SentryException();
        if (qVar.a()) {
            n nVar = qVar.f30469l;
            sentryException.setType(nVar.f30444b);
            sentryException.setValue(this.excTypeValueMap.get(nVar.f30444b));
            sentryException.setMechanism(createMechanismFromSignalInfo(nVar));
        }
        sentryException.setThreadId(Long.valueOf(qVar.f30464g));
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(sentryException);
        return arrayList;
    }

    private static Mechanism createMechanismFromSignalInfo(n nVar) {
        Mechanism mechanism = new Mechanism();
        mechanism.setType(NativeExceptionMechanism.TOMBSTONE.getValue());
        mechanism.setHandled(Boolean.FALSE);
        mechanism.setSynthetic(Boolean.TRUE);
        HashMap map = new HashMap();
        map.put("number", Integer.valueOf(nVar.f30443a));
        map.put("name", nVar.f30444b);
        map.put("code", Integer.valueOf(nVar.f30445c));
        map.put("code_name", nVar.f30446d);
        mechanism.setMeta(map);
        return mechanism;
    }

    private SentryStackTrace createStackTrace(r rVar) {
        ArrayList arrayList = new ArrayList();
        for (p128j2.c cVar : rVar.f30486f) {
            if (!cVar.f30387f.endsWith("libart.so") && (!cVar.f30387f.startsWith("<anonymous") || !cVar.f30385d.isEmpty())) {
                SentryStackFrame sentryStackFrame = new SentryStackFrame();
                sentryStackFrame.setPackage(cVar.f30387f);
                sentryStackFrame.setFunction(cVar.f30385d);
                sentryStackFrame.setInstructionAddr(formatHex(cVar.f30383b));
                String str = cVar.f30385d;
                Boolean boolIsInApp = str.isEmpty() ? Boolean.FALSE : SentryStackTraceFactory.isInApp(str, this.inAppIncludes, this.inAppExcludes);
                String str2 = this.nativeLibraryDir;
                boolean z10 = true;
                boolean z11 = str2 != null && cVar.f30387f.startsWith(str2);
                if ((boolIsInApp == null || !boolIsInApp.booleanValue()) && !z11) {
                    z10 = false;
                }
                sentryStackFrame.setInApp(Boolean.valueOf(z10));
                arrayList.add(0, sentryStackFrame);
            }
        }
        SentryStackTrace sentryStackTrace = new SentryStackTrace();
        sentryStackTrace.setFrames(arrayList);
        sentryStackTrace.setInstructionAddressAdjustment(SentryStackTrace.InstructionAddressAdjustment.NONE);
        HashMap map = new HashMap();
        for (m mVar : rVar.f30483c) {
            map.put(mVar.f30441a, formatHex(mVar.f30442b));
        }
        sentryStackTrace.setRegisters(map);
        return sentryStackTrace;
    }

    private List<SentryThread> createThreads(q qVar, SentryException sentryException) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : qVar.f30473p.entrySet()) {
            r rVar = (r) entry.getValue();
            SentryThread sentryThread = new SentryThread();
            sentryThread.setId(Long.valueOf(((Integer) entry.getKey()).intValue()));
            sentryThread.setName(rVar.f30482b);
            SentryStackTrace sentryStackTraceCreateStackTrace = createStackTrace(rVar);
            sentryThread.setStacktrace(sentryStackTraceCreateStackTrace);
            if (qVar.f30464g == rVar.f30481a) {
                sentryThread.setCrashed(Boolean.TRUE);
                sentryException.setStacktrace(sentryStackTraceCreateStackTrace);
            }
            arrayList.add(sentryThread);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatHex(long j10) {
        return String.format("0x%x", Long.valueOf(j10));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.tombstoneStream;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public SentryEvent parse() throws IOException {
        InputStream inputStream = this.tombstoneStream;
        if (inputStream != null) {
            return parse(a.a(inputStream));
        }
        throw new IOException("No InputStream provided; use parse(Tombstone) instead.");
    }

    public TombstoneParser(InputStream inputStream, List<String> list, List<String> list2, String str) {
        HashMap map = new HashMap();
        this.excTypeValueMap = map;
        this.tombstoneStream = inputStream;
        this.inAppIncludes = list;
        this.inAppExcludes = list2;
        this.nativeLibraryDir = str;
        map.put("SIGILL", "IllegalInstruction");
        map.put("SIGTRAP", "Trap");
        map.put("SIGABRT", "Abort");
        map.put("SIGBUS", "BusError");
        map.put("SIGFPE", "FloatingPointException");
        map.put("SIGSEGV", "Segfault");
    }

    public SentryEvent parse(q qVar) {
        SentryEvent sentryEvent = new SentryEvent();
        sentryEvent.setLevel(SentryLevel.FATAL);
        sentryEvent.setPlatform(SentryStackFrame.JsonKeys.NATIVE);
        sentryEvent.setMessage(constructMessage(qVar));
        sentryEvent.setDebugMeta(createDebugMeta(qVar));
        sentryEvent.setExceptions(createException(qVar));
        List<SentryException> exceptions = sentryEvent.getExceptions();
        Objects.requireNonNull(exceptions);
        sentryEvent.setThreads(createThreads(qVar, exceptions.get(0)));
        return sentryEvent;
    }
}
