package com.google.android.gms.internal.play_billing;

import com.facebook.react.uimanager.Spacing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1706t2 {
    static String a(AbstractC1681o1 abstractC1681o1) {
        StringBuilder sb2 = new StringBuilder(abstractC1681o1.e());
        for (int i10 = 0; i10 < abstractC1681o1.e(); i10++) {
            byte b10 = abstractC1681o1.b(i10);
            if (b10 == 34) {
                sb2.append("\\\"");
            } else if (b10 == 39) {
                sb2.append("\\'");
            } else if (b10 != 92) {
                switch (b10) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case Spacing.BLOCK /* 9 */:
                        sb2.append("\\t");
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        sb2.append("\\n");
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (b10 < 32 || b10 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((b10 >>> 6) & 3) + 48));
                            sb2.append((char) (((b10 >>> 3) & 7) + 48));
                            sb2.append((char) ((b10 & 7) + 48));
                        } else {
                            sb2.append((char) b10);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }
}
