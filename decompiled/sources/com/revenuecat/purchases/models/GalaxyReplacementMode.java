package com.revenuecat.purchases.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.revenuecat.purchases.ExperimentalPreviewRevenueCatPurchasesAPI;
import com.revenuecat.purchases.InternalRevenueCatAPI;
import com.revenuecat.purchases.ReplacementMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 com.revenuecat.purchases.models.GalaxyReplacementMode, still in use, count: 1, list:
  (r0v2 com.revenuecat.purchases.models.GalaxyReplacementMode) from 0x003d: SPUT (r0v2 com.revenuecat.purchases.models.GalaxyReplacementMode) (LINE:62) com.revenuecat.purchases.models.GalaxyReplacementMode.default com.revenuecat.purchases.models.GalaxyReplacementMode
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
@ExperimentalPreviewRevenueCatPurchasesAPI
public final class GalaxyReplacementMode implements ReplacementMode {
    INSTANT_PRORATED_DATE,
    INSTANT_PRORATED_CHARGE,
    INSTANT_NO_PRORATION,
    DEFERRED;


    /* JADX INFO: renamed from: default, reason: not valid java name */
    private static final GalaxyReplacementMode f0default = new GalaxyReplacementMode();
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<GalaxyReplacementMode> CREATOR = new Parcelable.Creator<GalaxyReplacementMode>() { // from class: com.revenuecat.purchases.models.GalaxyReplacementMode.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GalaxyReplacementMode createFromParcel(Parcel parcel) {
            q.g(parcel, "parcel");
            return GalaxyReplacementMode.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GalaxyReplacementMode[] newArray(int i10) {
            return new GalaxyReplacementMode[i10];
        }
    };

    @ExperimentalPreviewRevenueCatPurchasesAPI
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @InternalRevenueCatAPI
        public static /* synthetic */ void getDefault$annotations() {
        }

        public final GalaxyReplacementMode getDefault() {
            return GalaxyReplacementMode.f0default;
        }

        private Companion() {
        }
    }

    static {
    }

    private GalaxyReplacementMode() {
        super(str, i);
    }

    public static GalaxyReplacementMode valueOf(String str) {
        return (GalaxyReplacementMode) Enum.valueOf(GalaxyReplacementMode.class, str);
    }

    public static GalaxyReplacementMode[] values() {
        return (GalaxyReplacementMode[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.revenuecat.purchases.ReplacementMode
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        q.g(out, "out");
        out.writeString(name());
    }
}
