package p224q7;

import com.facebook.react.uimanager.Spacing;
import java.util.Map;
import p263t7.b;
import p315x7.d;
import p315x7.f;
import p315x7.h;
import p315x7.j;
import p315x7.k;
import p315x7.l;
import p315x7.o;
import p315x7.s;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements g {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34762a;

        static {
            int[] iArr = new int[p224q7.a.values().length];
            f34762a = iArr;
            try {
                iArr[p224q7.a.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34762a[p224q7.a.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34762a[p224q7.a.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34762a[p224q7.a.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34762a[p224q7.a.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34762a[p224q7.a.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34762a[p224q7.a.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f34762a[p224q7.a.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f34762a[p224q7.a.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f34762a[p224q7.a.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f34762a[p224q7.a.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f34762a[p224q7.a.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f34762a[p224q7.a.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // p224q7.g
    public b a(String str, p224q7.a aVar, int i10, int i11, Map map) {
        g kVar;
        switch (a.f34762a[aVar.ordinal()]) {
            case 1:
                kVar = new k();
                break;
            case 2:
                kVar = new s();
                break;
            case 3:
                kVar = new j();
                break;
            case 4:
                kVar = new o();
                break;
            case 5:
                kVar = new A7.a();
                break;
            case 6:
                kVar = new f();
                break;
            case 7:
                kVar = new h();
                break;
            case 8:
                kVar = new d();
                break;
            case Spacing.BLOCK /* 9 */:
                kVar = new l();
                break;
            case Spacing.BLOCK_END /* 10 */:
                kVar = new p328y7.a();
                break;
            case Spacing.BLOCK_START /* 11 */:
                kVar = new p315x7.b();
                break;
            case 12:
                kVar = new p289v7.a();
                break;
            case 13:
                kVar = new p237r7.a();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(aVar)));
        }
        return kVar.a(str, aVar, i10, i11, map);
    }
}
