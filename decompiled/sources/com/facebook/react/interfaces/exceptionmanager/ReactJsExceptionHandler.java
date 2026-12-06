package com.facebook.react.interfaces.exceptionmanager;

import com.facebook.proguard.annotations.DoNotStripAny;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
@DoNotStripAny
@UnstableReactNativeAPI
public interface ReactJsExceptionHandler {

    @DoNotStripAny
    public interface ParsedError {

        @DoNotStripAny
        public interface StackFrame {
            Integer getColumn();

            String getFile();

            Integer getLineNumber();

            String getMethodName();
        }

        String getComponentStack();

        ReadableMap getExtraData();

        int getId();

        String getMessage();

        String getName();

        String getOriginalMessage();

        List<StackFrame> getStack();

        boolean isFatal();
    }

    @DoNotStripAny
    private static final class ParsedErrorImpl implements ParsedError {
        private final String componentStack;
        private final ReadableNativeMap extraData;
        private final int id;
        private final boolean isFatal;
        private final String message;
        private final String name;
        private final String originalMessage;
        private final ArrayList<ParsedStackFrameImpl> stack;

        public ParsedErrorImpl(String message, String str, String str2, String str3, ArrayList<ParsedStackFrameImpl> stack, int i10, boolean z10, ReadableNativeMap extraData) {
            q.g(message, "message");
            q.g(stack, "stack");
            q.g(extraData, "extraData");
            this.message = message;
            this.originalMessage = str;
            this.name = str2;
            this.componentStack = str3;
            this.stack = stack;
            this.id = i10;
            this.isFatal = z10;
            this.extraData = extraData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParsedErrorImpl copy$default(ParsedErrorImpl parsedErrorImpl, String str, String str2, String str3, String str4, ArrayList arrayList, int i10, boolean z10, ReadableNativeMap readableNativeMap, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = parsedErrorImpl.message;
            }
            if ((i11 & 2) != 0) {
                str2 = parsedErrorImpl.originalMessage;
            }
            if ((i11 & 4) != 0) {
                str3 = parsedErrorImpl.name;
            }
            if ((i11 & 8) != 0) {
                str4 = parsedErrorImpl.componentStack;
            }
            if ((i11 & 16) != 0) {
                arrayList = parsedErrorImpl.stack;
            }
            if ((i11 & 32) != 0) {
                i10 = parsedErrorImpl.id;
            }
            if ((i11 & 64) != 0) {
                z10 = parsedErrorImpl.isFatal;
            }
            if ((i11 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
                readableNativeMap = parsedErrorImpl.extraData;
            }
            boolean z11 = z10;
            ReadableNativeMap readableNativeMap2 = readableNativeMap;
            ArrayList arrayList2 = arrayList;
            int i12 = i10;
            return parsedErrorImpl.copy(str, str2, str3, str4, arrayList2, i12, z11, readableNativeMap2);
        }

        public final String component1() {
            return this.message;
        }

        public final String component2() {
            return this.originalMessage;
        }

        public final String component3() {
            return this.name;
        }

        public final String component4() {
            return this.componentStack;
        }

        public final ArrayList<ParsedStackFrameImpl> component5() {
            return this.stack;
        }

        public final int component6() {
            return this.id;
        }

        public final boolean component7() {
            return this.isFatal;
        }

        public final ReadableNativeMap component8() {
            return this.extraData;
        }

        public final ParsedErrorImpl copy(String message, String str, String str2, String str3, ArrayList<ParsedStackFrameImpl> stack, int i10, boolean z10, ReadableNativeMap extraData) {
            q.g(message, "message");
            q.g(stack, "stack");
            q.g(extraData, "extraData");
            return new ParsedErrorImpl(message, str, str2, str3, stack, i10, z10, extraData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedErrorImpl)) {
                return false;
            }
            ParsedErrorImpl parsedErrorImpl = (ParsedErrorImpl) obj;
            return q.b(this.message, parsedErrorImpl.message) && q.b(this.originalMessage, parsedErrorImpl.originalMessage) && q.b(this.name, parsedErrorImpl.name) && q.b(this.componentStack, parsedErrorImpl.componentStack) && q.b(this.stack, parsedErrorImpl.stack) && this.id == parsedErrorImpl.id && this.isFatal == parsedErrorImpl.isFatal && q.b(this.extraData, parsedErrorImpl.extraData);
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError
        public String getComponentStack() {
            return this.componentStack;
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError
        public int getId() {
            return this.id;
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError
        public String getMessage() {
            return this.message;
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError
        public String getName() {
            return this.name;
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError
        public String getOriginalMessage() {
            return this.originalMessage;
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            String str = this.originalMessage;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.name;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.componentStack;
            return ((((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.stack.hashCode()) * 31) + Integer.hashCode(this.id)) * 31) + Boolean.hashCode(this.isFatal)) * 31) + this.extraData.hashCode();
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError
        public boolean isFatal() {
            return this.isFatal;
        }

        public String toString() {
            return "ParsedErrorImpl(message=" + this.message + ", originalMessage=" + this.originalMessage + ", name=" + this.name + ", componentStack=" + this.componentStack + ", stack=" + this.stack + ", id=" + this.id + ", isFatal=" + this.isFatal + ", extraData=" + this.extraData + ")";
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError
        public ReadableNativeMap getExtraData() {
            return this.extraData;
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError
        public ArrayList<ParsedStackFrameImpl> getStack() {
            return this.stack;
        }
    }

    @DoNotStripAny
    private static final class ParsedStackFrameImpl implements ParsedError.StackFrame {
        private final Integer column;
        private final String file;
        private final Integer lineNumber;
        private final String methodName;

        public ParsedStackFrameImpl(String str, String methodName, Integer num, Integer num2) {
            q.g(methodName, "methodName");
            this.file = str;
            this.methodName = methodName;
            this.lineNumber = num;
            this.column = num2;
        }

        public static /* synthetic */ ParsedStackFrameImpl copy$default(ParsedStackFrameImpl parsedStackFrameImpl, String str, String str2, Integer num, Integer num2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = parsedStackFrameImpl.file;
            }
            if ((i10 & 2) != 0) {
                str2 = parsedStackFrameImpl.methodName;
            }
            if ((i10 & 4) != 0) {
                num = parsedStackFrameImpl.lineNumber;
            }
            if ((i10 & 8) != 0) {
                num2 = parsedStackFrameImpl.column;
            }
            return parsedStackFrameImpl.copy(str, str2, num, num2);
        }

        public final String component1() {
            return this.file;
        }

        public final String component2() {
            return this.methodName;
        }

        public final Integer component3() {
            return this.lineNumber;
        }

        public final Integer component4() {
            return this.column;
        }

        public final ParsedStackFrameImpl copy(String str, String methodName, Integer num, Integer num2) {
            q.g(methodName, "methodName");
            return new ParsedStackFrameImpl(str, methodName, num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedStackFrameImpl)) {
                return false;
            }
            ParsedStackFrameImpl parsedStackFrameImpl = (ParsedStackFrameImpl) obj;
            return q.b(this.file, parsedStackFrameImpl.file) && q.b(this.methodName, parsedStackFrameImpl.methodName) && q.b(this.lineNumber, parsedStackFrameImpl.lineNumber) && q.b(this.column, parsedStackFrameImpl.column);
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError.StackFrame
        public Integer getColumn() {
            return this.column;
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError.StackFrame
        public String getFile() {
            return this.file;
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError.StackFrame
        public Integer getLineNumber() {
            return this.lineNumber;
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler.ParsedError.StackFrame
        public String getMethodName() {
            return this.methodName;
        }

        public int hashCode() {
            String str = this.file;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.methodName.hashCode()) * 31;
            Integer num = this.lineNumber;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.column;
            return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            return "ParsedStackFrameImpl(file=" + this.file + ", methodName=" + this.methodName + ", lineNumber=" + this.lineNumber + ", column=" + this.column + ")";
        }
    }

    void reportJsException(ParsedError parsedError);
}
