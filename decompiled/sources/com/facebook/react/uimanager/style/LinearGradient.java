package com.facebook.react.uimanager.style;

import Cb.a;
import android.graphics.Shader;
import com.BV.LinearGradient.LinearGradientManager;
import com.facebook.react.bridge.ReadableMap;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.o;

/* JADX INFO: loaded from: classes2.dex */
public final class LinearGradient {
    private final int[] colors;
    private final Direction direction;
    private final float[] positions;

    private static abstract class Direction {

        public static final class Angle extends Direction {
            private final double value;

            public Angle(double d10) {
                super(null);
                this.value = d10;
            }

            public static /* synthetic */ Angle copy$default(Angle angle, double d10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    d10 = angle.value;
                }
                return angle.copy(d10);
            }

            public final double component1() {
                return this.value;
            }

            public final Angle copy(double d10) {
                return new Angle(d10);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Angle) && Double.compare(this.value, ((Angle) obj).value) == 0;
            }

            public final double getValue() {
                return this.value;
            }

            public int hashCode() {
                return Double.hashCode(this.value);
            }

            public String toString() {
                return "Angle(value=" + this.value + ")";
            }
        }

        public static final class Keyword extends Direction {
            private final Keywords value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Keyword(Keywords value) {
                super(null);
                q.g(value, "value");
                this.value = value;
            }

            public static /* synthetic */ Keyword copy$default(Keyword keyword, Keywords keywords, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    keywords = keyword.value;
                }
                return keyword.copy(keywords);
            }

            public final Keywords component1() {
                return this.value;
            }

            public final Keyword copy(Keywords value) {
                q.g(value, "value");
                return new Keyword(value);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Keyword) && this.value == ((Keyword) obj).value;
            }

            public final Keywords getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            public String toString() {
                return "Keyword(value=" + this.value + ")";
            }
        }

        public enum Keywords {
            TO_TOP_RIGHT,
            TO_BOTTOM_RIGHT,
            TO_TOP_LEFT,
            TO_BOTTOM_LEFT;

            private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ Direction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Direction() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Direction.Keywords.values().length];
            try {
                iArr[Direction.Keywords.TO_TOP_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Direction.Keywords.TO_BOTTOM_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Direction.Keywords.TO_TOP_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Direction.Keywords.TO_BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public LinearGradient(ReadableMap directionMap, int[] colors, float[] positions) {
        Direction.Keywords keywords;
        Direction keyword;
        q.g(directionMap, "directionMap");
        q.g(colors, "colors");
        q.g(positions, "positions");
        this.colors = colors;
        this.positions = positions;
        String string = directionMap.getString("type");
        if (!q.b(string, LinearGradientManager.PROP_ANGLE)) {
            if (!q.b(string, "keyword")) {
                throw new IllegalArgumentException("Invalid direction type: " + string);
            }
            String string2 = directionMap.getString("value");
            if (string2 != null) {
                switch (string2.hashCode()) {
                    case -1849920841:
                        if (string2.equals("to bottom left")) {
                            keywords = Direction.Keywords.TO_BOTTOM_LEFT;
                            keyword = new Direction.Keyword(keywords);
                        }
                        break;
                    case -1507310228:
                        if (string2.equals("to bottom right")) {
                            keywords = Direction.Keywords.TO_BOTTOM_RIGHT;
                            keyword = new Direction.Keyword(keywords);
                        }
                        break;
                    case -1359525897:
                        if (string2.equals("to top left")) {
                            keywords = Direction.Keywords.TO_TOP_LEFT;
                            keyword = new Direction.Keyword(keywords);
                        }
                        break;
                    case 810031148:
                        if (string2.equals("to top right")) {
                            keywords = Direction.Keywords.TO_TOP_RIGHT;
                            keyword = new Direction.Keyword(keywords);
                        }
                        break;
                }
            }
            throw new IllegalArgumentException("Invalid linear gradient direction keyword: " + directionMap.getString("value"));
        }
        keyword = new Direction.Angle(directionMap.getDouble("value"));
        this.direction = keyword;
    }

    private final p293vb.q endPointsFromAngle(double d10, float f10, float f11) {
        float[] fArr;
        double d11 = 360;
        double d12 = d10 % d11;
        if (d12 < 0.0d) {
            d12 += d11;
        }
        if (d12 == 0.0d) {
            return new p293vb.q(new float[]{0.0f, f10}, new float[]{0.0f, 0.0f});
        }
        if (d12 == 90.0d) {
            return new p293vb.q(new float[]{0.0f, 0.0f}, new float[]{f11, 0.0f});
        }
        if (d12 == 180.0d) {
            return new p293vb.q(new float[]{0.0f, 0.0f}, new float[]{0.0f, f10});
        }
        if (d12 == 270.0d) {
            return new p293vb.q(new float[]{f11, 0.0f}, new float[]{0.0f, 0.0f});
        }
        float fTan = (float) Math.tan(Math.toRadians(((double) 90) - d12));
        float f12 = (-1) / fTan;
        float f13 = 2;
        float f14 = f10 / f13;
        float f15 = f11 / f13;
        if (d12 < 90.0d) {
            fArr = new float[]{f15, f14};
        } else if (d12 < 180.0d) {
            fArr = new float[]{f15, -f14};
        } else {
            fArr = d12 < 270.0d ? new float[]{-f15, -f14} : new float[]{-f15, f14};
        }
        float f16 = fArr[1] - (fArr[0] * f12);
        float f17 = f16 / (fTan - f12);
        float f18 = (f12 * f17) + f16;
        return new p293vb.q(new float[]{f15 - f17, f14 + f18}, new float[]{f15 + f17, f14 - f18});
    }

    private final double getAngleForKeyword(Direction.Keywords keywords, double d10, double d11) {
        double degrees;
        double d12;
        int i10;
        int i11 = WhenMappings.$EnumSwitchMapping$0[keywords.ordinal()];
        if (i11 == 1) {
            return ((double) 90) - Math.toDegrees(Math.atan(d10 / d11));
        }
        if (i11 != 2) {
            if (i11 == 3) {
                degrees = Math.toDegrees(Math.atan(d10 / d11));
                i10 = 270;
            } else {
                if (i11 != 4) {
                    throw new o();
                }
                degrees = Math.toDegrees(Math.atan(d11 / d10));
                i10 = 180;
            }
            d12 = i10;
        } else {
            degrees = Math.toDegrees(Math.atan(d10 / d11));
            d12 = 90;
        }
        return degrees + d12;
    }

    public final Shader getShader(float f10, float f11) {
        LinearGradient linearGradient;
        double angleForKeyword;
        Direction direction = this.direction;
        if (direction instanceof Direction.Angle) {
            angleForKeyword = ((Direction.Angle) direction).getValue();
            linearGradient = this;
        } else {
            if (!(direction instanceof Direction.Keyword)) {
                throw new o();
            }
            linearGradient = this;
            angleForKeyword = linearGradient.getAngleForKeyword(((Direction.Keyword) direction).getValue(), f10, f11);
        }
        p293vb.q qVarEndPointsFromAngle = endPointsFromAngle(angleForKeyword, f11, f10);
        float[] fArr = (float[]) qVarEndPointsFromAngle.a();
        float[] fArr2 = (float[]) qVarEndPointsFromAngle.b();
        return new android.graphics.LinearGradient(fArr[0], fArr[1], fArr2[0], fArr2[1], linearGradient.colors, linearGradient.positions, Shader.TileMode.CLAMP);
    }
}
