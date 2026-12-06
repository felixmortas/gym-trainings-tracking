package V2;

import android.content.Context;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: V2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1003g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1003g f8673a = new C1003g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8674b = C1003g.class.getName();

    /* JADX INFO: renamed from: V2.g$a */
    private static final class a extends ObjectInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0177a f8675a = new C0177a(null);

        /* JADX INFO: renamed from: V2.g$a$a, reason: collision with other inner class name */
        public static final class C0177a {
            public /* synthetic */ C0177a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0177a() {
            }
        }

        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        protected ObjectStreamClass readClassDescriptor() throws ClassNotFoundException, IOException {
            ObjectStreamClass resultClassDescriptor = super.readClassDescriptor();
            if (kotlin.jvm.internal.q.b(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1")) {
                resultClassDescriptor = ObjectStreamClass.lookup(C0997a.b.class);
            } else if (kotlin.jvm.internal.q.b(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2")) {
                resultClassDescriptor = ObjectStreamClass.lookup(C1001e.b.class);
            }
            kotlin.jvm.internal.q.f(resultClassDescriptor, "resultClassDescriptor");
            return resultClassDescriptor;
        }
    }

    private C1003g() {
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x004e: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:79), block:B:24:0x004e */
    public static final synchronized U a() {
        U u10;
        String str;
        String str2;
        U u11;
        Throwable th;
        p102h3.h.b();
        Context contextM = com.facebook.M.m();
        U u12 = null;
        try {
            try {
                try {
                    FileInputStream fileInputStreamOpenFileInput = contextM.openFileInput("AppEventsLogger.persistedevents");
                    kotlin.jvm.internal.q.f(fileInputStreamOpenFileInput, "context.openFileInput(PERSISTED_EVENTS_FILENAME)");
                    a aVar = new a(new BufferedInputStream(fileInputStreamOpenFileInput));
                    try {
                        Object object = aVar.readObject();
                        kotlin.jvm.internal.q.e(object, "null cannot be cast to non-null type com.facebook.appevents.PersistedEvents");
                        u11 = (U) object;
                        try {
                            p293vb.H h10 = p293vb.H.f36859a;
                            Gb.c.a(aVar, null);
                            try {
                                contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                            } catch (Exception e10) {
                                e = e10;
                                str = f8674b;
                                str2 = "Got unexpected exception when removing events file: ";
                                Log.w(str, str2, e);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                Gb.c.a(aVar, th);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    try {
                        contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e11) {
                        Log.w(f8674b, "Got unexpected exception when removing events file: ", e11);
                    }
                    throw th5;
                }
            } catch (FileNotFoundException unused) {
                try {
                    contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e12) {
                    Log.w(f8674b, "Got unexpected exception when removing events file: ", e12);
                }
                u11 = u12;
            } catch (IOException e13) {
                u11 = null;
                e = e13;
                Log.w(f8674b, "Got unexpected exception while reading events: ", e);
                try {
                    contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e14) {
                    e = e14;
                    str = f8674b;
                    str2 = "Got unexpected exception when removing events file: ";
                    Log.w(str, str2, e);
                }
            } catch (ClassNotFoundException e15) {
                u11 = null;
                e = e15;
                Log.w(f8674b, "Got unexpected exception while reading events: ", e);
                try {
                    contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e16) {
                    e = e16;
                    str = f8674b;
                    str2 = "Got unexpected exception when removing events file: ";
                    Log.w(str, str2, e);
                }
            }
        } catch (FileNotFoundException unused2) {
            u12 = u10;
            contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            u11 = u12;
        } catch (IOException e17) {
            e = e17;
            Log.w(f8674b, "Got unexpected exception while reading events: ", e);
            contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
        } catch (ClassNotFoundException e18) {
            e = e18;
            Log.w(f8674b, "Got unexpected exception while reading events: ", e);
            contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
        }
        if (u11 == null) {
            u11 = new U();
        }
        return u11;
    }

    public static final void b(U u10) {
        Context contextM = com.facebook.M.m();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(contextM.openFileOutput("AppEventsLogger.persistedevents", 0)));
            try {
                objectOutputStream.writeObject(u10);
                p293vb.H h10 = p293vb.H.f36859a;
                Gb.c.a(objectOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e10) {
            Log.w(f8674b, "Got unexpected exception while persisting events: ", e10);
            try {
                contextM.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            } catch (Exception unused) {
            }
        }
    }
}
