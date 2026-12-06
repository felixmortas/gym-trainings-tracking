package P0;

import O0.l;
import android.os.SystemClock;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import io.sentry.metrics.MetricsBatchProcessor;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f5632a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f5633b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f5634c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f5635d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f5636e = "time.android.com";

    /* JADX INFO: renamed from: P0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0118b {
        void a();

        void b(IOException iOException);
    }

    private static void g(byte b10, byte b11, int i10, long j10) throws IOException {
        if (b10 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b11 != 4 && b11 != 5) {
            throw new IOException("SNTP: Untrusted mode: " + ((int) b11));
        }
        if (i10 != 0 && i10 <= 15) {
            if (j10 == 0) {
                throw new IOException("SNTP: Zero transmitTime");
            }
        } else {
            throw new IOException("SNTP: Untrusted stratum: " + i10);
        }
    }

    public static long h() {
        long j10;
        synchronized (f5633b) {
            try {
                j10 = f5634c ? f5635d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j10;
    }

    public static String i() {
        String str;
        synchronized (f5633b) {
            str = f5636e;
        }
        return str;
    }

    public static void j(l lVar, InterfaceC0118b interfaceC0118b) {
        if (k()) {
            if (interfaceC0118b != null) {
                interfaceC0118b.a();
            }
        } else {
            if (lVar == null) {
                lVar = new l("SntpClient");
            }
            lVar.n(new d(), new c(interfaceC0118b), 1);
        }
    }

    public static boolean k() {
        boolean z10;
        synchronized (f5633b) {
            z10 = f5634c;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long l() throws UnknownHostException {
        InetAddress byName = InetAddress.getByName(i());
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(MetricsBatchProcessor.MAX_QUEUE_SIZE);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            o(bArr, 40, jCurrentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j10 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
            byte b10 = bArr[0];
            int i10 = bArr[1] & 255;
            long jN = n(bArr, 24);
            long jN2 = n(bArr, 32);
            long jN3 = n(bArr, 40);
            g((byte) ((b10 >> 6) & 3), (byte) (b10 & 7), i10, jN3);
            long j11 = (j10 + (((jN2 - jN) + (jN3 - j10)) / 2)) - jElapsedRealtime2;
            datagramSocket.close();
            return j11;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static long m(byte[] bArr, int i10) {
        int i11 = bArr[i10];
        int i12 = bArr[i10 + 1];
        int i13 = bArr[i10 + 2];
        int i14 = bArr[i10 + 3];
        if ((i11 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 128) {
            i11 = (i11 & 127) + CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        }
        if ((i12 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 128) {
            i12 = (i12 & 127) + CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        }
        if ((i13 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 128) {
            i13 = (i13 & 127) + CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        }
        if ((i14 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 128) {
            i14 = (i14 & 127) + CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        }
        return (((long) i11) << 24) + (((long) i12) << 16) + (((long) i13) << 8) + ((long) i14);
    }

    private static long n(byte[] bArr, int i10) {
        long jM = m(bArr, i10);
        long jM2 = m(bArr, i10 + 4);
        if (jM == 0 && jM2 == 0) {
            return 0L;
        }
        return ((jM - 2208988800L) * 1000) + ((jM2 * 1000) / 4294967296L);
    }

    private static void o(byte[] bArr, int i10, long j10) {
        if (j10 == 0) {
            Arrays.fill(bArr, i10, i10 + 8, (byte) 0);
            return;
        }
        long j11 = j10 / 1000;
        long j12 = j10 - (j11 * 1000);
        long j13 = j11 + 2208988800L;
        bArr[i10] = (byte) (j13 >> 24);
        bArr[i10 + 1] = (byte) (j13 >> 16);
        bArr[i10 + 2] = (byte) (j13 >> 8);
        bArr[i10 + 3] = (byte) j13;
        long j14 = (j12 * 4294967296L) / 1000;
        bArr[i10 + 4] = (byte) (j14 >> 24);
        bArr[i10 + 5] = (byte) (j14 >> 16);
        bArr[i10 + 6] = (byte) (j14 >> 8);
        bArr[i10 + 7] = (byte) (Math.random() * 255.0d);
    }

    private static final class d implements l.e {
        private d() {
        }

        @Override // O0.l.e
        public void load() {
            synchronized (b.f5632a) {
                synchronized (b.f5633b) {
                    if (b.f5634c) {
                        return;
                    }
                    long jL = b.l();
                    synchronized (b.f5633b) {
                        long unused = b.f5635d = jL;
                        boolean unused2 = b.f5634c = true;
                    }
                }
            }
        }

        @Override // O0.l.e
        public void b() {
        }
    }

    private static final class c implements l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0118b f5637a;

        public c(InterfaceC0118b interfaceC0118b) {
            this.f5637a = interfaceC0118b;
        }

        @Override // O0.l.b
        public void m(l.e eVar, long j10, long j11) {
            if (this.f5637a != null) {
                if (b.k()) {
                    this.f5637a.a();
                } else {
                    this.f5637a.b(new IOException(new ConcurrentModificationException()));
                }
            }
        }

        @Override // O0.l.b
        public l.c o(l.e eVar, long j10, long j11, IOException iOException, int i10) {
            InterfaceC0118b interfaceC0118b = this.f5637a;
            if (interfaceC0118b != null) {
                interfaceC0118b.b(iOException);
            }
            return l.f5339f;
        }

        @Override // O0.l.b
        public void i(l.e eVar, long j10, long j11, boolean z10) {
        }
    }
}
