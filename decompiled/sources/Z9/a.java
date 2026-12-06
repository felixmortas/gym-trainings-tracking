package Z9;

import Y9.e;
import Y9.f;
import com.facebook.react.uimanager.Spacing;
import java.nio.charset.StandardCharsets;
import p053da.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f10114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f10117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private X9.e f10118e;

    /* JADX INFO: renamed from: Z9.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0207a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f10120b;

        static {
            int[] iArr = new int[X9.f.values().length];
            f10120b = iArr;
            try {
                iArr[X9.f.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10120b[X9.f.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10120b[X9.f.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10120b[X9.f.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10120b[X9.f.STRING_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10120b[X9.f.BOOLEAN_ARRAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10120b[X9.f.LONG_ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10120b[X9.f.DOUBLE_ARRAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[f.values().length];
            f10119a = iArr2;
            try {
                iArr2[f.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10119a[f.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10119a[f.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10119a[f.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10119a[f.STRING_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f10119a[f.BOOLEAN_ARRAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f10119a[f.LONG_ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f10119a[f.DOUBLE_ARRAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f10119a[f.EXTENDED_ATTRIBUTES.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private a(f fVar, String str) {
        if (fVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f10114a = fVar;
        if (str == null) {
            throw new NullPointerException("Null key");
        }
        this.f10115b = str;
        this.f10116c = c(fVar, str);
    }

    private static int c(f fVar, String str) {
        return ((fVar.hashCode() ^ 1000003) * 1000003) ^ str.hashCode();
    }

    public static e d(String str, f fVar) {
        if (str == null) {
            str = "";
        }
        return new a(fVar, str);
    }

    public static X9.e f(e eVar) {
        switch (C0207a.f10119a[eVar.getType().ordinal()]) {
            case 1:
                return l.j(eVar.getKey(), X9.f.STRING);
            case 2:
                return l.j(eVar.getKey(), X9.f.BOOLEAN);
            case 3:
                return l.j(eVar.getKey(), X9.f.LONG);
            case 4:
                return l.j(eVar.getKey(), X9.f.DOUBLE);
            case 5:
                return l.j(eVar.getKey(), X9.f.STRING_ARRAY);
            case 6:
                return l.j(eVar.getKey(), X9.f.BOOLEAN_ARRAY);
            case 7:
                return l.j(eVar.getKey(), X9.f.LONG_ARRAY);
            case 8:
                return l.j(eVar.getKey(), X9.f.DOUBLE_ARRAY);
            case Spacing.BLOCK /* 9 */:
                return null;
            default:
                throw new IllegalArgumentException("Unrecognized extendedAttributeKey type: " + eVar.getType());
        }
    }

    public static e g(X9.e eVar) {
        switch (C0207a.f10120b[eVar.getType().ordinal()]) {
            case 1:
                return d(eVar.getKey(), f.STRING);
            case 2:
                return d(eVar.getKey(), f.BOOLEAN);
            case 3:
                return d(eVar.getKey(), f.LONG);
            case 4:
                return d(eVar.getKey(), f.DOUBLE);
            case 5:
                return d(eVar.getKey(), f.STRING_ARRAY);
            case 6:
                return d(eVar.getKey(), f.BOOLEAN_ARRAY);
            case 7:
                return d(eVar.getKey(), f.LONG_ARRAY);
            case 8:
                return d(eVar.getKey(), f.DOUBLE_ARRAY);
            default:
                throw new IllegalArgumentException("Unrecognized attributeKey type: " + eVar.getType());
        }
    }

    @Override // Y9.e
    public X9.e b() {
        if (this.f10118e == null) {
            this.f10118e = f(this);
        }
        return this.f10118e;
    }

    public byte[] e() {
        byte[] bArr = this.f10117d;
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f10115b.getBytes(StandardCharsets.UTF_8);
        this.f10117d = bytes;
        return bytes;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f10114a.equals(aVar.getType()) && this.f10115b.equals(aVar.getKey())) {
                return true;
            }
        }
        return false;
    }

    @Override // Y9.e
    public String getKey() {
        return this.f10115b;
    }

    @Override // Y9.e
    public f getType() {
        return this.f10114a;
    }

    public int hashCode() {
        return this.f10116c;
    }

    public String toString() {
        return this.f10115b;
    }
}
