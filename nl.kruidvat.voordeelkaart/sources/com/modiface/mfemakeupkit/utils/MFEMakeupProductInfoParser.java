package com.modiface.mfemakeupkit.utils;

import androidx.annotation.NonNull;
import com.modiface.mfemakeupkit.effects.MFEMakeupLook;
import com.modiface.mfemakeupkit.effects.MFEMakeupProductInfo;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class MFEMakeupProductInfoParser {

    public enum ErrorCode {
        DataFormat("Invalid data format"),
        VersionMismatch("Incompatible data version");

        String message;

        ErrorCode(String str) {
            this.message = str;
        }
    }

    public static class Result {
        public final ArrayList<MFEMakeupProductInfo> productInfoList;
        public final HashMap<String, MFEMakeupProductInfo> upcToProductInfoMap;

        Result(ArrayList<MFEMakeupProductInfo> arrayList, HashMap<String, MFEMakeupProductInfo> map) {
            this.productInfoList = arrayList;
            this.upcToProductInfoMap = map;
        }
    }

    public static Result parse(String str) throws ParserException {
        return b.a(str, (String) null, (String) null);
    }

    public static MFEMakeupLook parseLookFromJSONArray(JSONArray jSONArray) throws ParserException {
        return b.a(jSONArray, (String) null, (String) null);
    }

    public static class ParserException extends Exception {
        public final ErrorCode errorCode;

        public ParserException(@NonNull ErrorCode errorCode, @NonNull String str) {
            super(constructMessage(errorCode, str));
            this.errorCode = errorCode;
        }

        private static String constructMessage(@NonNull ErrorCode errorCode, @NonNull String str) {
            return "Parser Error: " + errorCode.message + "(" + errorCode.name() + ")\n" + str;
        }

        public ParserException(@NonNull ErrorCode errorCode, @NonNull String str, Throwable th2) {
            super(constructMessage(errorCode, str), th2);
            this.errorCode = errorCode;
        }
    }

    public static Result parse(String str, String str2, String str3) throws ParserException {
        return b.a(str, str2, str3);
    }

    public static MFEMakeupLook parseLookFromJSONArray(JSONArray jSONArray, String str, String str2) throws ParserException {
        return b.a(jSONArray, str, str2);
    }
}
