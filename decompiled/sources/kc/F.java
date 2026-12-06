package kc;

import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class F {
    public static final B a(Number value, String key, String output) {
        kotlin.jvm.internal.q.g(value, "value");
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(output, "output");
        return e(-1, m(value, key, output));
    }

    public static final D b(Number value, String output) {
        kotlin.jvm.internal.q.g(value, "value");
        kotlin.jvm.internal.q.g(output, "output");
        return new D("Unexpected special floating-point value " + value + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) k(output, 0, 1, null)));
    }

    public static final D c(Number value, String key, String output) {
        kotlin.jvm.internal.q.g(value, "value");
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(output, "output");
        return new D(m(value, key, output));
    }

    public static final D d(p097gc.e keyDescriptor) {
        kotlin.jvm.internal.q.g(keyDescriptor, "keyDescriptor");
        return new D("Value of type '" + keyDescriptor.i() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + keyDescriptor.d() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final B e(int i10, String message) {
        kotlin.jvm.internal.q.g(message, "message");
        if (i10 >= 0) {
            message = "Unexpected JSON token at offset " + i10 + ": " + message;
        }
        return new B(message);
    }

    public static final B f(int i10, String message, CharSequence input) {
        kotlin.jvm.internal.q.g(message, "message");
        kotlin.jvm.internal.q.g(input, "input");
        return e(i10, message + "\nJSON input: " + ((Object) j(input, i10)));
    }

    public static final B g(String key, String input) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(input, "input");
        return e(-1, "Encountered an unknown key '" + key + "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: " + ((Object) k(input, 0, 1, null)));
    }

    public static final Void h(AbstractC2154a abstractC2154a, String entity) {
        kotlin.jvm.internal.q.g(abstractC2154a, "<this>");
        kotlin.jvm.internal.q.g(entity, "entity");
        abstractC2154a.w("Trailing comma before the end of JSON " + entity, abstractC2154a.f30940a - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw new C2330h();
    }

    public static /* synthetic */ Void i(AbstractC2154a abstractC2154a, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "object";
        }
        return h(abstractC2154a, str);
    }

    public static final CharSequence j(CharSequence charSequence, int i10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i10 != -1) {
                int i11 = i10 - 30;
                int i12 = i10 + 30;
                return (i11 <= 0 ? "" : ".....") + charSequence.subSequence(Ob.k.d(i11, 0), Ob.k.g(i12, charSequence.length())).toString() + (i12 >= charSequence.length() ? "" : ".....");
            }
            int length = charSequence.length() - 60;
            if (length > 0) {
                return "....." + charSequence.subSequence(length, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static /* synthetic */ CharSequence k(CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        return j(charSequence, i10);
    }

    public static final Void l(AbstractC2154a abstractC2154a, Number result) {
        kotlin.jvm.internal.q.g(abstractC2154a, "<this>");
        kotlin.jvm.internal.q.g(result, "result");
        AbstractC2154a.x(abstractC2154a, "Unexpected special floating-point value " + result + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new C2330h();
    }

    private static final String m(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) k(str2, 0, 1, null));
    }
}
