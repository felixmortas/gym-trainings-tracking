package com.revenuecat.purchases.utils;

import Qb.g;
import Qb.j;
import Rb.m;
import com.revenuecat.purchases.DebugEvent;
import com.revenuecat.purchases.DebugEventName;
import com.revenuecat.purchases.LogHandler;
import com.revenuecat.purchases.LogLevel;
import com.revenuecat.purchases.common.Config;
import com.revenuecat.purchases.common.FileHelper;
import com.revenuecat.purchases.common.LogWrapperKt;
import com.revenuecat.purchases.utils.Event;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONObject;
import p293vb.H;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public class EventsFileHelper<T extends Event> {
    public static final Companion Companion = new Companion(null);
    public static final int MAX_EVENT_PROPERTY_SIZE = 80;
    private Function1 debugEventCallback;
    private final Function1 eventDeserializer;
    private final Function1 eventSerializer;
    private final FileHelper fileHelper;
    private final String filePath;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.utils.EventsFileHelper$clear$1, reason: invalid class name */
    static final class AnonymousClass1 extends r implements Function1 {
        final /* synthetic */ EventsFileHelper<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(EventsFileHelper<T> eventsFileHelper) {
            super(1);
            this.this$0 = eventsFileHelper;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return H.f36859a;
        }

        public final void invoke(Throwable e10) {
            q.g(e10, "e");
            Function1 debugEventCallback = this.this$0.getDebugEventCallback();
            if (debugEventCallback != null) {
                DebugEventName debugEventName = DebugEventName.REMOVE_LINES_EXCEPTION;
                Map mapC = L.c();
                String strD = K.b(e10.getClass()).d();
                if (strD == null) {
                    strD = "Unknown";
                }
                mapC.put("exceptionType", strD);
                String message = e10.getMessage();
                if (message != null) {
                    mapC.put("message", m.a1(message, 80));
                }
                H h10 = H.f36859a;
                debugEventCallback.invoke(new DebugEvent(debugEventName, L.b(mapC)));
            }
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.utils.EventsFileHelper$readFile$1, reason: invalid class name and case insensitive filesystem */
    static final class C19421 extends r implements Function1 {
        final /* synthetic */ Function1 $block;
        final /* synthetic */ EventsFileHelper<T> this$0;

        /* JADX INFO: renamed from: com.revenuecat.purchases.utils.EventsFileHelper$readFile$1$1, reason: invalid class name and collision with other inner class name */
        static final class C05051 extends r implements Function1 {
            final /* synthetic */ EventsFileHelper<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C05051(EventsFileHelper<T> eventsFileHelper) {
                super(1);
                this.this$0 = eventsFileHelper;
            }

            @Override // kotlin.jvm.functions.Function1
            public final T invoke(String line) {
                q.g(line, "line");
                return (T) this.this$0.mapToEvent(line);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19421(Function1 function1, EventsFileHelper<T> eventsFileHelper) {
            super(1);
            this.$block = function1;
            this.this$0 = eventsFileHelper;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((g) obj);
            return H.f36859a;
        }

        public final void invoke(g sequence) {
            q.g(sequence, "sequence");
            this.$block.invoke(j.r(sequence, new C05051(this.this$0)));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.utils.EventsFileHelper$readFileAsJson$1, reason: invalid class name and case insensitive filesystem */
    static final class C19431 extends r implements Function1 {
        final /* synthetic */ Function1 $block;

        /* JADX INFO: renamed from: com.revenuecat.purchases.utils.EventsFileHelper$readFileAsJson$1$1, reason: invalid class name and collision with other inner class name */
        static final class C05061 extends r implements Function1 {
            public static final C05061 INSTANCE = new C05061();

            C05061() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final JSONObject invoke(String it) {
                q.g(it, "it");
                return new JSONObject(it);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19431(Function1 function1) {
            super(1);
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((g) obj);
            return H.f36859a;
        }

        public final void invoke(g sequence) {
            q.g(sequence, "sequence");
            this.$block.invoke(j.r(sequence, C05061.INSTANCE));
        }
    }

    public EventsFileHelper(FileHelper fileHelper, String filePath, Function1 function1, Function1 function2) {
        q.g(fileHelper, "fileHelper");
        q.g(filePath, "filePath");
        this.fileHelper = fileHelper;
        this.filePath = filePath;
        this.eventSerializer = function1;
        this.eventDeserializer = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T mapToEvent(String str) {
        Function1 function1 = this.eventDeserializer;
        if (function1 == null) {
            Function1 function2 = this.debugEventCallback;
            if (function2 != null) {
                function2.invoke(new DebugEvent(DebugEventName.DESERIALIZATION_ERROR, L.h()));
            }
            return null;
        }
        try {
            return (T) function1.invoke(str);
        } catch (SerializationException e10) {
            Function1 function3 = this.debugEventCallback;
            if (function3 != null) {
                DebugEventName debugEventName = DebugEventName.DESERIALIZATION_ERROR;
                Map mapC = L.c();
                mapC.put("exceptionType", "SerializationException");
                String message = e10.getMessage();
                if (message != null) {
                    mapC.put("message", m.a1(message, 80));
                }
                H h10 = H.f36859a;
                function3.invoke(new DebugEvent(debugEventName, L.b(mapC)));
            }
            LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error parsing event from file: " + str, e10);
            return null;
        } catch (IllegalArgumentException e11) {
            Function1 function4 = this.debugEventCallback;
            if (function4 != null) {
                DebugEventName debugEventName2 = DebugEventName.DESERIALIZATION_ERROR;
                Map mapC2 = L.c();
                mapC2.put("exceptionType", "IllegalArgumentException");
                String message2 = e11.getMessage();
                if (message2 != null) {
                    mapC2.put("message", m.a1(message2, 80));
                }
                H h11 = H.f36859a;
                function4.invoke(new DebugEvent(debugEventName2, L.b(mapC2)));
            }
            LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error parsing event from file: " + str, e11);
            return null;
        }
    }

    public final synchronized void appendEvent(T event) {
        String string;
        try {
            q.g(event, "event");
            try {
                FileHelper fileHelper = this.fileHelper;
                String str = this.filePath;
                StringBuilder sb2 = new StringBuilder();
                Function1 function1 = this.eventSerializer;
                if (function1 == null || (string = (String) function1.invoke(event)) == null) {
                    string = event.toString();
                }
                sb2.append(string);
                sb2.append('\n');
                fileHelper.appendToFile(str, sb2.toString());
            } catch (Exception e10) {
                Function1 function2 = this.debugEventCallback;
                if (function2 != null) {
                    DebugEventName debugEventName = DebugEventName.APPEND_EVENT_EXCEPTION;
                    Map mapC = L.c();
                    String strD = K.b(e10.getClass()).d();
                    if (strD == null) {
                        strD = "Unknown";
                    }
                    mapC.put("exceptionType", strD);
                    String message = e10.getMessage();
                    if (message != null) {
                        mapC.put("message", m.a1(message, 80));
                    }
                    H h10 = H.f36859a;
                    function2.invoke(new DebugEvent(debugEventName, L.b(mapC)));
                }
                throw e10;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void clear(int i10) {
        this.fileHelper.removeFirstLinesFromFile(this.filePath, i10, new AnonymousClass1(this));
    }

    public final synchronized void deleteFile() {
        if (!this.fileHelper.deleteFile(this.filePath)) {
            LogLevel logLevel = LogLevel.VERBOSE;
            LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
            if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                currentLogHandler.v("[Purchases] - " + logLevel.name(), "Failed to delete events file in " + this.filePath + com.amazon.a.a.o.c.a.b.f17916a);
            }
        }
    }

    public final synchronized double fileSizeInKB() {
        return this.fileHelper.fileSizeInKB(this.filePath);
    }

    public final Function1 getDebugEventCallback() {
        return this.debugEventCallback;
    }

    public final synchronized void readFile(Function1 block) {
        try {
            q.g(block, "block");
            if (this.eventDeserializer == null || this.fileHelper.fileIsEmpty(this.filePath)) {
                block.invoke(j.e());
            } else {
                this.fileHelper.readFilePerLines(this.filePath, new C19421(block, this));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void readFileAsJson(Function1 block) {
        try {
            q.g(block, "block");
            if (this.fileHelper.fileIsEmpty(this.filePath)) {
                block.invoke(j.e());
            } else {
                this.fileHelper.readFilePerLines(this.filePath, new C19431(block));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void setDebugEventCallback(Function1 function1) {
        this.debugEventCallback = function1;
    }

    public /* synthetic */ EventsFileHelper(FileHelper fileHelper, String str, Function1 function1, Function1 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fileHelper, str, (i10 & 4) != 0 ? null : function1, (i10 & 8) != 0 ? null : function2);
    }
}
