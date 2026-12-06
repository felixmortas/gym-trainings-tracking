package p166m1;

import S0.I;
import S0.InterfaceC0885q;
import java.util.ArrayList;
import java.util.List;
import p100h1.b;
import p152l0.C;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final K6.p f32155d = K6.p.d(':');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final K6.p f32156e = K6.p.d('*');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f32157a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32158b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32159c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f32161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32162c;

        public a(int i10, long j10, int i11) {
            this.f32160a = i10;
            this.f32161b = j10;
            this.f32162c = i11;
        }
    }

    private void a(InterfaceC0885q interfaceC0885q, I i10) {
        B b10 = new B(8);
        interfaceC0885q.readFully(b10.e(), 0, 8);
        this.f32159c = b10.u() + 8;
        if (b10.q() != 1397048916) {
            i10.f6601a = 0L;
        } else {
            i10.f6601a = interfaceC0885q.getPosition() - ((long) (this.f32159c - 12));
            this.f32158b = 2;
        }
    }

    private static int b(String str) throws C {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw C.a("Invalid SEF name", null);
        }
    }

    private void d(InterfaceC0885q interfaceC0885q, I i10) {
        long length = interfaceC0885q.getLength();
        int i11 = this.f32159c - 20;
        B b10 = new B(i11);
        interfaceC0885q.readFully(b10.e(), 0, i11);
        for (int i12 = 0; i12 < i11 / 12; i12++) {
            b10.V(2);
            short sW = b10.w();
            if (sW == 2192 || sW == 2816 || sW == 2817 || sW == 2819 || sW == 2820) {
                this.f32157a.add(new a(sW, (length - ((long) this.f32159c)) - ((long) b10.u()), b10.u()));
            } else {
                b10.V(8);
            }
        }
        if (this.f32157a.isEmpty()) {
            i10.f6601a = 0L;
        } else {
            this.f32158b = 3;
            i10.f6601a = ((a) this.f32157a.get(0)).f32161b;
        }
    }

    private void e(InterfaceC0885q interfaceC0885q, List list) throws C {
        long position = interfaceC0885q.getPosition();
        int length = (int) ((interfaceC0885q.getLength() - interfaceC0885q.getPosition()) - ((long) this.f32159c));
        B b10 = new B(length);
        interfaceC0885q.readFully(b10.e(), 0, length);
        for (int i10 = 0; i10 < this.f32157a.size(); i10++) {
            a aVar = (a) this.f32157a.get(i10);
            b10.U((int) (aVar.f32161b - position));
            b10.V(4);
            int iU = b10.u();
            int iB = b(b10.E(iU));
            int i11 = aVar.f32162c - (iU + 8);
            if (iB == 2192) {
                list.add(f(b10, i11));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static b f(B b10, int i10) throws C {
        ArrayList arrayList = new ArrayList();
        List listF = f32156e.f(b10.E(i10));
        for (int i11 = 0; i11 < listF.size(); i11++) {
            List listF2 = f32155d.f((CharSequence) listF.get(i11));
            if (listF2.size() != 3) {
                throw C.a(null, null);
            }
            try {
                arrayList.add(new b.C0550b(Long.parseLong((String) listF2.get(0)), Long.parseLong((String) listF2.get(1)), 1 << (Integer.parseInt((String) listF2.get(2)) - 1)));
            } catch (NumberFormatException e10) {
                throw C.a(null, e10);
            }
        }
        return new b(arrayList);
    }

    public int c(InterfaceC0885q interfaceC0885q, I i10, List list) throws C {
        int i11 = this.f32158b;
        long j10 = 0;
        if (i11 == 0) {
            long length = interfaceC0885q.getLength();
            if (length != -1 && length >= 8) {
                j10 = length - 8;
            }
            i10.f6601a = j10;
            this.f32158b = 1;
        } else if (i11 == 1) {
            a(interfaceC0885q, i10);
        } else if (i11 == 2) {
            d(interfaceC0885q, i10);
        } else {
            if (i11 != 3) {
                throw new IllegalStateException();
            }
            e(interfaceC0885q, list);
            i10.f6601a = 0L;
        }
        return 1;
    }

    public void g() {
        this.f32157a.clear();
        this.f32158b = 0;
    }
}
