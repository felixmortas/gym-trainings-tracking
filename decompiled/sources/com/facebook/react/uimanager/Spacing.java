package com.facebook.react.uimanager;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes2.dex */
public final class Spacing {
    public static final int ALL = 8;
    public static final int BLOCK = 9;
    public static final int BLOCK_END = 10;
    public static final int BLOCK_START = 11;
    public static final int BOTTOM = 3;
    public static final int END = 5;
    public static final int HORIZONTAL = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 2;
    public static final int START = 4;
    public static final int TOP = 1;
    public static final int VERTICAL = 7;
    private final float defaultValue;
    private boolean hasAliasesSet;
    private final float[] spacing;
    private int valueFlags;
    public static final Companion Companion = new Companion(null);
    private static final int[] flagsMap = {1, 2, 4, 8, 16, 32, 64, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, 256, 512, 1024, CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE};

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] newFullSpacingArray() {
            return new float[]{Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN};
        }

        private Companion() {
        }
    }

    public Spacing(float f10, float[] spacing) {
        kotlin.jvm.internal.q.g(spacing, "spacing");
        this.defaultValue = f10;
        this.spacing = spacing;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000c  */
    public final float get(int i10) {
        float f10;
        if (i10 != 4 && i10 != 5) {
            switch (i10) {
                case BLOCK /* 9 */:
                case BLOCK_END /* 10 */:
                case BLOCK_START /* 11 */:
                    f10 = Float.NaN;
                    break;
                default:
                    f10 = this.defaultValue;
                    break;
            }
        } else {
            f10 = Float.NaN;
        }
        int i11 = this.valueFlags;
        if (i11 != 0) {
            int[] iArr = flagsMap;
            if ((iArr[i10] & i11) != 0) {
                return this.spacing[i10];
            }
            if (this.hasAliasesSet) {
                char c10 = (i10 == 1 || i10 == 3) ? (char) 7 : (char) 6;
                if ((iArr[c10] & i11) != 0) {
                    return this.spacing[c10];
                }
                if ((i11 & iArr[8]) != 0) {
                    return this.spacing[8];
                }
            }
        }
        return f10;
    }

    public final float getRaw(int i10) {
        return this.spacing[i10];
    }

    public final float getWithFallback(int i10, int i11) {
        return (this.valueFlags & flagsMap[i10]) != 0 ? this.spacing[i10] : get(i11);
    }

    public final void reset() {
        AbstractC2392i.p(this.spacing, Float.NaN, 0, 0, 6, null);
        this.hasAliasesSet = false;
        this.valueFlags = 0;
    }

    public final boolean set(int i10, float f10) {
        int i11;
        if (FloatUtil.floatsEqual(this.spacing[i10], f10)) {
            return false;
        }
        this.spacing[i10] = f10;
        if (com.facebook.yoga.g.a(f10)) {
            i11 = (~flagsMap[i10]) & this.valueFlags;
        } else {
            i11 = flagsMap[i10] | this.valueFlags;
        }
        this.valueFlags = i11;
        int[] iArr = flagsMap;
        this.hasAliasesSet = ((iArr[8] & i11) == 0 && (iArr[7] & i11) == 0 && (iArr[6] & i11) == 0 && (i11 & iArr[9]) == 0) ? false : true;
        return true;
    }

    public Spacing() {
        this(0.0f, Companion.newFullSpacingArray());
    }

    public Spacing(float f10) {
        this(f10, Companion.newFullSpacingArray());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Spacing(Spacing original) {
        kotlin.jvm.internal.q.g(original, "original");
        float f10 = original.defaultValue;
        float[] fArr = original.spacing;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        kotlin.jvm.internal.q.f(fArrCopyOf, "copyOf(...)");
        this(f10, fArrCopyOf);
        this.valueFlags = original.valueFlags;
        this.hasAliasesSet = original.hasAliasesSet;
    }
}
