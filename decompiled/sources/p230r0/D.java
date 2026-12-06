package p230r0;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractC2287b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f34896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f34897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DatagramPacket f34898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Uri f34899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DatagramSocket f34900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MulticastSocket f34901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InetAddress f34902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f34903l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f34904m;

    public static final class a extends h {
        public a(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public D() {
        this(2000);
    }

    @Override // p230r0.g
    public long a(k kVar) throws a {
        Uri uri = kVar.f34931a;
        this.f34899h = uri;
        String str = (String) AbstractC2240a.e(uri.getHost());
        int port = this.f34899h.getPort();
        q(kVar);
        try {
            this.f34902k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f34902k, port);
            if (this.f34902k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f34901j = multicastSocket;
                multicastSocket.joinGroup(this.f34902k);
                this.f34900i = this.f34901j;
            } else {
                this.f34900i = new DatagramSocket(inetSocketAddress);
            }
            this.f34900i.setSoTimeout(this.f34896e);
            this.f34903l = true;
            r(kVar);
            return -1L;
        } catch (IOException e10) {
            throw new a(e10, 2001);
        } catch (SecurityException e11) {
            throw new a(e11, 2006);
        }
    }

    @Override // p230r0.g
    public void close() {
        this.f34899h = null;
        MulticastSocket multicastSocket = this.f34901j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) AbstractC2240a.e(this.f34902k));
            } catch (IOException unused) {
            }
            this.f34901j = null;
        }
        DatagramSocket datagramSocket = this.f34900i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f34900i = null;
        }
        this.f34902k = null;
        this.f34904m = 0;
        if (this.f34903l) {
            this.f34903l = false;
            p();
        }
    }

    @Override // p230r0.g
    public Uri l() {
        return this.f34899h;
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        if (this.f34904m == 0) {
            try {
                ((DatagramSocket) AbstractC2240a.e(this.f34900i)).receive(this.f34898g);
                int length = this.f34898g.getLength();
                this.f34904m = length;
                o(length);
            } catch (SocketTimeoutException e10) {
                throw new a(e10, 2002);
            } catch (IOException e11) {
                throw new a(e11, 2001);
            }
        }
        int length2 = this.f34898g.getLength();
        int i12 = this.f34904m;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f34897f, length2 - i12, bArr, i10, iMin);
        this.f34904m -= iMin;
        return iMin;
    }

    public D(int i10) {
        this(i10, 8000);
    }

    public D(int i10, int i11) {
        super(true);
        this.f34896e = i11;
        byte[] bArr = new byte[i10];
        this.f34897f = bArr;
        this.f34898g = new DatagramPacket(bArr, 0, i10);
    }
}
