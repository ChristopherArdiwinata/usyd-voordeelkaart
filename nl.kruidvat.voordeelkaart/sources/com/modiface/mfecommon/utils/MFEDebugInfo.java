package com.modiface.mfecommon.utils;

import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MFEDebugInfo {
    private static final String TAG = "MFEDebugInfo";
    public final String name;
    public ConcurrentSkipListMap<String, String> simpleDebugInfoMap = new ConcurrentSkipListMap<>();
    public ConcurrentSkipListMap<String, String> detailedDebugInfoMap = new ConcurrentSkipListMap<>();
    public ConcurrentSkipListMap<String, MFEDebugInfo> subDebugInfos = new ConcurrentSkipListMap<>();

    public MFEDebugInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("cannot have empty name for MFEDebugInfo");
        }
        this.name = str;
    }

    private static int getMinimumNumberOfDecimalPlaces(double d11) {
        double dAbs = Math.abs(d11);
        int i11 = 0;
        while (dAbs < 1.0d) {
            dAbs *= 10.0d;
            i11++;
            if (i11 > 5) {
                return 0;
            }
        }
        return i11;
    }

    private boolean hasSubDebugInfo(MFEDebugInfo mFEDebugInfo) {
        for (MFEDebugInfo mFEDebugInfo2 : this.subDebugInfos.values()) {
            if (mFEDebugInfo2 == mFEDebugInfo) {
                return true;
            }
            if (mFEDebugInfo2 != null && mFEDebugInfo2.hasSubDebugInfo(mFEDebugInfo)) {
                return true;
            }
        }
        return false;
    }

    public void addDetailedDebugInfo(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        this.detailedDebugInfoMap.put(str, str2);
    }

    public void addSimpleDebugInfo(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        this.simpleDebugInfoMap.put(str, str2);
        this.detailedDebugInfoMap.put(str, str2);
    }

    public void addSubDebugInfo(MFEDebugInfo mFEDebugInfo) {
        if (mFEDebugInfo == null || mFEDebugInfo == this || mFEDebugInfo.hasSubDebugInfo(this)) {
            return;
        }
        this.subDebugInfos.put(mFEDebugInfo.name, mFEDebugInfo);
    }

    public JSONObject getDetailedJson() {
        JSONObject jSONObject = new JSONObject();
        getDetailedJson(jSONObject);
        return jSONObject;
    }

    public String getDetailedStr() {
        return getDetailedStr(0);
    }

    public MFEDebugInfo getNewCopy() {
        return getNewCopy(this.name);
    }

    public JSONObject getSimpleJson() {
        JSONObject jSONObject = new JSONObject();
        getSimpleJson(jSONObject);
        return jSONObject;
    }

    public String getSimpleStr() {
        return getSimpleStr(0);
    }

    private String getDetailedStr(int i11) {
        MFEDebugInfo value;
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append("    ");
        }
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string);
        sb3.append(this.name);
        sb3.append(":");
        for (Map.Entry<String, String> entry : this.detailedDebugInfoMap.entrySet()) {
            if (entry != null) {
                sb3.append('\n');
                sb3.append(string);
                sb3.append("    ");
                sb3.append(entry.getKey());
                sb3.append(":  ");
                sb3.append(entry.getValue());
            }
        }
        for (Map.Entry<String, MFEDebugInfo> entry2 : this.subDebugInfos.entrySet()) {
            if (entry2 != null && (value = entry2.getValue()) != null) {
                sb3.append('\n');
                sb3.append(value.getDetailedStr(i11 + 1));
            }
        }
        return sb3.toString();
    }

    private static int getMinimumNumberOfDecimalPlaces(float f11) {
        float fAbs = Math.abs(f11);
        int i11 = 0;
        while (fAbs < 1.0f) {
            fAbs *= 10.0f;
            i11++;
            if (i11 > 5) {
                return 0;
            }
        }
        return i11;
    }

    private String getSimpleStr(int i11) {
        MFEDebugInfo value;
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append("    ");
        }
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string);
        sb3.append(this.name);
        sb3.append(":");
        for (Map.Entry<String, String> entry : this.simpleDebugInfoMap.entrySet()) {
            if (entry != null) {
                sb3.append('\n');
                sb3.append(string);
                sb3.append("    ");
                sb3.append(entry.getKey());
                sb3.append(":  ");
                sb3.append(entry.getValue());
            }
        }
        for (Map.Entry<String, MFEDebugInfo> entry2 : this.subDebugInfos.entrySet()) {
            if (entry2 != null && (value = entry2.getValue()) != null) {
                sb3.append('\n');
                sb3.append(value.getSimpleStr(i11 + 1));
            }
        }
        return sb3.toString();
    }

    public MFEDebugInfo getNewCopy(String str) {
        MFEDebugInfo mFEDebugInfo = new MFEDebugInfo(str);
        mFEDebugInfo.simpleDebugInfoMap.putAll(this.simpleDebugInfoMap);
        mFEDebugInfo.detailedDebugInfoMap.putAll(this.detailedDebugInfoMap);
        mFEDebugInfo.subDebugInfos.putAll(this.subDebugInfos);
        return mFEDebugInfo;
    }

    private void getDetailedJson(JSONObject jSONObject) {
        MFEDebugInfo value;
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, String> entry : this.detailedDebugInfoMap.entrySet()) {
                if (entry != null) {
                    jSONObject2.putOpt(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry<String, MFEDebugInfo> entry2 : this.subDebugInfos.entrySet()) {
                if (entry2 != null && (value = entry2.getValue()) != null) {
                    value.getDetailedJson(jSONObject2);
                }
            }
            jSONObject.put(this.name, jSONObject2);
        } catch (JSONException e11) {
            Log.e(TAG, "error constructing json for detailed debug info with exception", e11);
        }
    }

    private void getSimpleJson(JSONObject jSONObject) {
        MFEDebugInfo value;
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, String> entry : this.simpleDebugInfoMap.entrySet()) {
                if (entry != null) {
                    jSONObject2.putOpt(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry<String, MFEDebugInfo> entry2 : this.subDebugInfos.entrySet()) {
                if (entry2 != null && (value = entry2.getValue()) != null) {
                    value.getSimpleJson(jSONObject2);
                }
            }
            jSONObject.put(this.name, jSONObject2);
        } catch (JSONException e11) {
            Log.e(TAG, "error constructing json for detailed debug info with exception", e11);
        }
    }

    public void addDetailedDebugInfo(String str, boolean z11) {
        addDetailedDebugInfo(str, z11 ? "yes" : "no");
    }

    public void addDetailedDebugInfo(String str, double d11) {
        int minimumNumberOfDecimalPlaces = getMinimumNumberOfDecimalPlaces(d11) + 2;
        addDetailedDebugInfo(str, String.format(Locale.CANADA, "%." + minimumNumberOfDecimalPlaces + "f", Double.valueOf(d11)));
    }

    public void addSimpleDebugInfo(String str, boolean z11) {
        addSimpleDebugInfo(str, z11 ? "yes" : "no");
    }

    public void addSimpleDebugInfo(String str, double d11) {
        int minimumNumberOfDecimalPlaces = getMinimumNumberOfDecimalPlaces(d11) + 2;
        addSimpleDebugInfo(str, String.format(Locale.CANADA, "%." + minimumNumberOfDecimalPlaces + "f", Double.valueOf(d11)));
    }

    public void addDetailedDebugInfo(String str, float f11) {
        int minimumNumberOfDecimalPlaces = getMinimumNumberOfDecimalPlaces(f11) + 2;
        addDetailedDebugInfo(str, String.format(Locale.CANADA, "%." + minimumNumberOfDecimalPlaces + "f", Float.valueOf(f11)));
    }

    public void addSimpleDebugInfo(String str, float f11) {
        int minimumNumberOfDecimalPlaces = getMinimumNumberOfDecimalPlaces(f11) + 2;
        addSimpleDebugInfo(str, String.format(Locale.CANADA, "%." + minimumNumberOfDecimalPlaces + "f", Float.valueOf(f11)));
    }

    public void addDetailedDebugInfo(String str, int i11) {
        addDetailedDebugInfo(str, String.valueOf(i11));
    }

    public void addDetailedDebugInfo(String str, long j11) {
        addDetailedDebugInfo(str, String.valueOf(j11));
    }

    public void addSimpleDebugInfo(String str, int i11) {
        addSimpleDebugInfo(str, String.valueOf(i11));
    }

    public void addSimpleDebugInfo(String str, long j11) {
        addSimpleDebugInfo(str, String.valueOf(j11));
    }
}
