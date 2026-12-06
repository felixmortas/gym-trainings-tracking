package Y1;

import android.net.Uri;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f9666a = new B();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f9668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f9669c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f9670d;

        static {
            int[] iArr = new int[T1.u.values().length];
            try {
                iArr[T1.u.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T1.u.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[T1.u.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[T1.u.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[T1.u.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[T1.u.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f9667a = iArr;
            int[] iArr2 = new int[T1.a.values().length];
            try {
                iArr2[T1.a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[T1.a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f9668b = iArr2;
            int[] iArr3 = new int[T1.l.values().length];
            try {
                iArr3[T1.l.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[T1.l.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[T1.l.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[T1.l.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[T1.l.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f9669c = iArr3;
            int[] iArr4 = new int[T1.o.values().length];
            try {
                iArr4[T1.o.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[T1.o.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f9670d = iArr4;
        }
    }

    private B() {
    }

    public static final int a(T1.a backoffPolicy) {
        kotlin.jvm.internal.q.g(backoffPolicy, "backoffPolicy");
        int i10 = a.f9668b[backoffPolicy.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new p293vb.o();
    }

    public static final Set b(byte[] bytes) throws IOException {
        kotlin.jvm.internal.q.g(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i10 = objectInputStream.readInt();
                    for (int i11 = 0; i11 < i10; i11++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z10 = objectInputStream.readBoolean();
                        kotlin.jvm.internal.q.f(uri, "uri");
                        linkedHashSet.add(new T1.b.c(uri, z10));
                    }
                    H h10 = H.f36859a;
                    Gb.c.a(objectInputStream, null);
                    H h11 = H.f36859a;
                    Gb.c.a(byteArrayInputStream, null);
                    return linkedHashSet;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Gb.c.a(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Gb.c.a(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static final T1.a c(int i10) {
        if (i10 == 0) {
            return T1.a.EXPONENTIAL;
        }
        if (i10 == 1) {
            return T1.a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to BackoffPolicy");
    }

    public static final T1.l d(int i10) {
        if (i10 == 0) {
            return T1.l.NOT_REQUIRED;
        }
        if (i10 == 1) {
            return T1.l.CONNECTED;
        }
        if (i10 == 2) {
            return T1.l.UNMETERED;
        }
        if (i10 == 3) {
            return T1.l.NOT_ROAMING;
        }
        if (i10 == 4) {
            return T1.l.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i10 == 5) {
            return T1.l.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to NetworkType");
    }

    public static final T1.o e(int i10) {
        if (i10 == 0) {
            return T1.o.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i10 == 1) {
            return T1.o.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to OutOfQuotaPolicy");
    }

    public static final T1.u f(int i10) {
        if (i10 == 0) {
            return T1.u.ENQUEUED;
        }
        if (i10 == 1) {
            return T1.u.RUNNING;
        }
        if (i10 == 2) {
            return T1.u.SUCCEEDED;
        }
        if (i10 == 3) {
            return T1.u.FAILED;
        }
        if (i10 == 4) {
            return T1.u.BLOCKED;
        }
        if (i10 == 5) {
            return T1.u.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to State");
    }

    public static final int g(T1.l networkType) {
        kotlin.jvm.internal.q.g(networkType, "networkType");
        int i10 = a.f9669c[networkType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && networkType == T1.l.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
    }

    public static final int h(T1.o policy) {
        kotlin.jvm.internal.q.g(policy, "policy");
        int i10 = a.f9670d[policy.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new p293vb.o();
    }

    public static final byte[] i(Set triggers) throws IOException {
        kotlin.jvm.internal.q.g(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                Iterator it = triggers.iterator();
                while (it.hasNext()) {
                    T1.b.c cVar = (T1.b.c) it.next();
                    objectOutputStream.writeUTF(cVar.a().toString());
                    objectOutputStream.writeBoolean(cVar.b());
                }
                H h10 = H.f36859a;
                Gb.c.a(objectOutputStream, null);
                Gb.c.a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.q.f(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Gb.c.a(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    public static final int j(T1.u state) {
        kotlin.jvm.internal.q.g(state, "state");
        switch (a.f9667a[state.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new p293vb.o();
        }
    }
}
