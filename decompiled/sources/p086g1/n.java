package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.uimanager.Spacing;
import com.google.common.collect.AbstractC1768x;
import com.google.common.primitives.f;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.List;
import p152l0.z;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class n extends i {
    public static final Parcelable.Creator<n> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC1768x f28293d;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n createFromParcel(Parcel parcel) {
            return new n(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public n[] newArray(int i10) {
            return new n[i10];
        }
    }

    /* synthetic */ n(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static List d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (N.c(this.f28279a, nVar.f28279a) && N.c(this.f28291b, nVar.f28291b) && this.f28293d.equals(nVar.f28293d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // l0.A.b
    public void h(z.b bVar) {
        String str = this.f28279a;
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b10 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b10 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b10 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b10 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b10 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b10 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b10 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b10 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b10 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b10 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b10 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b10 = 11;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b10 = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b10 = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b10 = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b10 = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b10 = 16;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b10 = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b10 = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b10 = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b10 = 20;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b10 = 21;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b10 = 22;
                }
                break;
        }
        try {
            switch (b10) {
                case 0:
                case Spacing.BLOCK_END /* 10 */:
                    bVar.O((CharSequence) this.f28293d.get(0));
                    break;
                case 1:
                case Spacing.BLOCK_START /* 11 */:
                    bVar.T((CharSequence) this.f28293d.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = (String) this.f28293d.get(0);
                    bVar.g0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).f0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    bVar.P((CharSequence) this.f28293d.get(0));
                    break;
                case 4:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    bVar.N((CharSequence) this.f28293d.get(0));
                    break;
                case 5:
                case 20:
                    bVar.U((CharSequence) this.f28293d.get(0));
                    break;
                case 6:
                case 21:
                    String[] strArrR1 = N.r1((String) this.f28293d.get(0), "/");
                    bVar.q0(Integer.valueOf(Integer.parseInt(strArrR1[0]))).p0(strArrR1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrR1[1])) : null);
                    break;
                case 7:
                case 17:
                    bVar.n0((CharSequence) this.f28293d.get(0));
                    break;
                case 8:
                case 16:
                    bVar.r0((CharSequence) this.f28293d.get(0));
                    break;
                case Spacing.BLOCK /* 9 */:
                case 22:
                    bVar.h0(Integer.valueOf(Integer.parseInt((String) this.f28293d.get(0))));
                    break;
                case 12:
                    Integer numN = f.n((String) this.f28293d.get(0));
                    if (numN != null) {
                        String strA = j.a(numN.intValue());
                        if (strA != null) {
                            bVar.b0(strA);
                        }
                    } else {
                        bVar.b0((CharSequence) this.f28293d.get(0));
                    }
                    break;
                case 14:
                    List listD = d((String) this.f28293d.get(0));
                    int size = listD.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.f0((Integer) listD.get(2));
                            }
                        }
                        bVar.g0((Integer) listD.get(1));
                    }
                    bVar.h0((Integer) listD.get(0));
                    break;
                case SentryLockReason.ANY /* 15 */:
                    List listD2 = d((String) this.f28293d.get(0));
                    int size2 = listD2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.i0((Integer) listD2.get(2));
                            }
                        }
                        bVar.j0((Integer) listD2.get(1));
                    }
                    bVar.k0((Integer) listD2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public int hashCode() {
        int iHashCode = (527 + this.f28279a.hashCode()) * 31;
        String str = this.f28291b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f28293d.hashCode();
    }

    @Override // p086g1.i
    public String toString() {
        return this.f28279a + ": description=" + this.f28291b + ": values=" + this.f28293d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28279a);
        parcel.writeString(this.f28291b);
        parcel.writeStringArray((String[]) this.f28293d.toArray(new String[0]));
    }

    public n(String str, String str2, List list) {
        super(str);
        AbstractC2240a.a(!list.isEmpty());
        this.f28291b = str2;
        AbstractC1768x abstractC1768xR = AbstractC1768x.r(list);
        this.f28293d = abstractC1768xR;
        this.f28292c = (String) abstractC1768xR.get(0);
    }

    private n(Parcel parcel) {
        this((String) AbstractC2240a.e(parcel.readString()), parcel.readString(), AbstractC1768x.s((String[]) AbstractC2240a.e(parcel.createStringArray())));
    }
}
