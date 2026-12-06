package p140k1;

import S0.InterfaceC0885q;
import java.util.ArrayDeque;
import p152l0.C;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f30649a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f30650b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f30651c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p140k1.b f30652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f30655g;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f30657b;

        private b(int i10, long j10) {
            this.f30656a = i10;
            this.f30657b = j10;
        }
    }

    private long c(InterfaceC0885q interfaceC0885q) {
        interfaceC0885q.e();
        while (true) {
            interfaceC0885q.n(this.f30649a, 0, 4);
            int iC = g.c(this.f30649a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.f30649a, iC, false);
                if (this.f30652d.f(iA)) {
                    interfaceC0885q.j(iC);
                    return iA;
                }
            }
            interfaceC0885q.j(1);
        }
    }

    private double d(InterfaceC0885q interfaceC0885q, int i10) {
        long jE = e(interfaceC0885q, i10);
        return i10 == 4 ? Float.intBitsToFloat((int) jE) : Double.longBitsToDouble(jE);
    }

    private long e(InterfaceC0885q interfaceC0885q, int i10) {
        interfaceC0885q.readFully(this.f30649a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.f30649a[i11] & 255));
        }
        return j10;
    }

    private static String f(InterfaceC0885q interfaceC0885q, int i10) {
        if (i10 == 0) {
            return "";
        }
        byte[] bArr = new byte[i10];
        interfaceC0885q.readFully(bArr, 0, i10);
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        return new String(bArr, 0, i10);
    }

    @Override // p140k1.c
    public boolean a(InterfaceC0885q interfaceC0885q) throws C {
        AbstractC2240a.i(this.f30652d);
        while (true) {
            b bVar = (b) this.f30650b.peek();
            if (bVar != null && interfaceC0885q.getPosition() >= bVar.f30657b) {
                this.f30652d.a(((b) this.f30650b.pop()).f30656a);
                return true;
            }
            if (this.f30653e == 0) {
                long jD = this.f30651c.d(interfaceC0885q, true, false, 4);
                if (jD == -2) {
                    jD = c(interfaceC0885q);
                }
                if (jD == -1) {
                    return false;
                }
                this.f30654f = (int) jD;
                this.f30653e = 1;
            }
            if (this.f30653e == 1) {
                this.f30655g = this.f30651c.d(interfaceC0885q, false, true, 8);
                this.f30653e = 2;
            }
            int iE = this.f30652d.e(this.f30654f);
            if (iE != 0) {
                if (iE == 1) {
                    long position = interfaceC0885q.getPosition();
                    this.f30650b.push(new b(this.f30654f, this.f30655g + position));
                    this.f30652d.h(this.f30654f, position, this.f30655g);
                    this.f30653e = 0;
                    return true;
                }
                if (iE == 2) {
                    long j10 = this.f30655g;
                    if (j10 <= 8) {
                        this.f30652d.d(this.f30654f, e(interfaceC0885q, (int) j10));
                        this.f30653e = 0;
                        return true;
                    }
                    throw C.a("Invalid integer size: " + this.f30655g, null);
                }
                if (iE == 3) {
                    long j11 = this.f30655g;
                    if (j11 <= 2147483647L) {
                        this.f30652d.g(this.f30654f, f(interfaceC0885q, (int) j11));
                        this.f30653e = 0;
                        return true;
                    }
                    throw C.a("String element size: " + this.f30655g, null);
                }
                if (iE == 4) {
                    this.f30652d.b(this.f30654f, (int) this.f30655g, interfaceC0885q);
                    this.f30653e = 0;
                    return true;
                }
                if (iE != 5) {
                    throw C.a("Invalid element type " + iE, null);
                }
                long j12 = this.f30655g;
                if (j12 == 4 || j12 == 8) {
                    this.f30652d.c(this.f30654f, d(interfaceC0885q, (int) j12));
                    this.f30653e = 0;
                    return true;
                }
                throw C.a("Invalid float size: " + this.f30655g, null);
            }
            interfaceC0885q.j((int) this.f30655g);
            this.f30653e = 0;
        }
    }

    @Override // p140k1.c
    public void b(p140k1.b bVar) {
        this.f30652d = bVar;
    }

    @Override // p140k1.c
    public void reset() {
        this.f30653e = 0;
        this.f30650b.clear();
        this.f30651c.e();
    }
}
