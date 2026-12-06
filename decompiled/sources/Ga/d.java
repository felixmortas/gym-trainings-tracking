package Ga;

import com.facebook.react.uimanager.Spacing;
import com.squareup.wire.AbstractC1948d;
import com.squareup.wire.H;
import com.squareup.wire.I;
import com.squareup.wire.m;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;

/* JADX INFO: loaded from: classes2.dex */
public enum d implements I {
    SEVERITY_NUMBER_UNSPECIFIED(0),
    SEVERITY_NUMBER_TRACE(1),
    SEVERITY_NUMBER_TRACE2(2),
    SEVERITY_NUMBER_TRACE3(3),
    SEVERITY_NUMBER_TRACE4(4),
    SEVERITY_NUMBER_DEBUG(5),
    SEVERITY_NUMBER_DEBUG2(6),
    SEVERITY_NUMBER_DEBUG3(7),
    SEVERITY_NUMBER_DEBUG4(8),
    SEVERITY_NUMBER_INFO(9),
    SEVERITY_NUMBER_INFO2(10),
    SEVERITY_NUMBER_INFO3(11),
    SEVERITY_NUMBER_INFO4(12),
    SEVERITY_NUMBER_WARN(13),
    SEVERITY_NUMBER_WARN2(14),
    SEVERITY_NUMBER_WARN3(15),
    SEVERITY_NUMBER_WARN4(16),
    SEVERITY_NUMBER_ERROR(17),
    SEVERITY_NUMBER_ERROR2(18),
    SEVERITY_NUMBER_ERROR3(19),
    SEVERITY_NUMBER_ERROR4(20),
    SEVERITY_NUMBER_FATAL(21),
    SEVERITY_NUMBER_FATAL2(22),
    SEVERITY_NUMBER_FATAL3(23),
    SEVERITY_NUMBER_FATAL4(24);


    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final m f3257A = new AbstractC1948d() { // from class: Ga.d.a
        {
            H h10 = H.PROTO_3;
            d dVar = d.SEVERITY_NUMBER_UNSPECIFIED;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.squareup.wire.AbstractC1948d
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public d w(int i10) {
            return d.b(i10);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3284a;

    d(int i10) {
        this.f3284a = i10;
    }

    public static d b(int i10) {
        switch (i10) {
            case 0:
                return SEVERITY_NUMBER_UNSPECIFIED;
            case 1:
                return SEVERITY_NUMBER_TRACE;
            case 2:
                return SEVERITY_NUMBER_TRACE2;
            case 3:
                return SEVERITY_NUMBER_TRACE3;
            case 4:
                return SEVERITY_NUMBER_TRACE4;
            case 5:
                return SEVERITY_NUMBER_DEBUG;
            case 6:
                return SEVERITY_NUMBER_DEBUG2;
            case 7:
                return SEVERITY_NUMBER_DEBUG3;
            case 8:
                return SEVERITY_NUMBER_DEBUG4;
            case Spacing.BLOCK /* 9 */:
                return SEVERITY_NUMBER_INFO;
            case Spacing.BLOCK_END /* 10 */:
                return SEVERITY_NUMBER_INFO2;
            case Spacing.BLOCK_START /* 11 */:
                return SEVERITY_NUMBER_INFO3;
            case 12:
                return SEVERITY_NUMBER_INFO4;
            case 13:
                return SEVERITY_NUMBER_WARN;
            case 14:
                return SEVERITY_NUMBER_WARN2;
            case SentryLockReason.ANY /* 15 */:
                return SEVERITY_NUMBER_WARN3;
            case 16:
                return SEVERITY_NUMBER_WARN4;
            case 17:
                return SEVERITY_NUMBER_ERROR;
            case 18:
                return SEVERITY_NUMBER_ERROR2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return SEVERITY_NUMBER_ERROR3;
            case 20:
                return SEVERITY_NUMBER_ERROR4;
            case 21:
                return SEVERITY_NUMBER_FATAL;
            case 22:
                return SEVERITY_NUMBER_FATAL2;
            case 23:
                return SEVERITY_NUMBER_FATAL3;
            case 24:
                return SEVERITY_NUMBER_FATAL4;
            default:
                return null;
        }
    }

    @Override // com.squareup.wire.I
    public int getValue() {
        return this.f3284a;
    }
}
