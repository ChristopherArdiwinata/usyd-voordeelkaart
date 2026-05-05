package w;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s.b0;
import s.z;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f82114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f82115b;

    public static void d(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, int i11, @NonNull JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
        if (!jSONObject2.has("ShowSDKListLink") || jSONObject2.getBoolean("ShowSDKListLink")) {
            if ((jSONObject2.getString("Type").equals("COOKIE") && jSONObject2.getJSONArray("FirstPartyCookies").length() > 0) || !jSONObject2.optBoolean("ShowSubgroup", false)) {
                String strOptString = jSONObject2.optString("GroupNameMobile");
                if (c.b.n(strOptString)) {
                    strOptString = jSONObject2.optString("GroupName");
                }
                jSONObject.put("GroupName", strOptString);
                jSONObject.put("CustomGroupId", jSONObject2.getString("CustomGroupId"));
                jSONArray2.put(jSONObject);
            }
            if (jSONObject2.has("SubGroups") && jSONObject2.optBoolean("ShowSubgroup", false)) {
                JSONArray jSONArray3 = jSONObject2.getJSONArray("SubGroups");
                for (int i12 = 0; i12 < jSONArray3.length(); i12++) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONArray3.getJSONObject(i12).getString("Type").equals("COOKIE") && jSONArray3.getJSONObject(i12).getJSONArray("FirstPartyCookies").length() > 0) {
                        JSONObject jSONObject4 = jSONArray3.getJSONObject(i12);
                        String strOptString2 = jSONObject4.optString("GroupNameMobile");
                        if (c.b.n(strOptString2)) {
                            strOptString2 = jSONObject4.optString("GroupName");
                        }
                        jSONObject3.put("GroupName", strOptString2);
                        jSONObject3.put("CustomGroupId", jSONArray3.getJSONObject(i12).getString("CustomGroupId"));
                        jSONArray2.put(jSONObject3);
                    }
                }
            }
        }
    }

    @NonNull
    public List<String> a(@NonNull JSONArray jSONArray) {
        JSONArray jSONArrayE = e(jSONArray);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArrayE.length(); i11++) {
            try {
                JSONObject jSONObject = jSONArrayE.getJSONObject(i11);
                if (jSONObject.has("CustomGroupId")) {
                    arrayList.add(jSONObject.getString("CustomGroupId"));
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "OTSDKListFilter", "Error on parsing Categories list to get category string list. Error msg = " + e11.getMessage());
            }
        }
        return arrayList;
    }

    public z b() {
        return this.f82114a;
    }

    public void c(@NonNull Context context, @NonNull int i11, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        try {
            this.f82115b = oTPublishersHeadlessSDK.getPreferenceCenterData();
            z zVarE = new b0(context).e(i11);
            this.f82114a = zVarE;
            String str = zVarE.f66883a;
            String strOptString = this.f82115b.optString("PcBackgroundColor");
            String str2 = "#FFFFFF";
            if (c.b.n(str)) {
                str = !c.b.n(strOptString) ? strOptString : i11 == 11 ? "#2F2F2F" : "#FFFFFF";
            }
            zVarE.f66883a = str;
            z zVar = this.f82114a;
            String str3 = zVar.f66892j;
            String strOptString2 = this.f82115b.optString("PcButtonColor");
            if (c.b.n(str3)) {
                str3 = !c.b.n(strOptString2) ? strOptString2 : i11 == 11 ? "#80BE5A" : "#6CC04A";
            }
            zVar.f66892j = str3;
            s.c cVar = this.f82114a.f66894l;
            String str4 = cVar.f66730c;
            String strOptString3 = this.f82115b.optString("PcTextColor");
            if (!c.b.n(str4)) {
                str2 = str4;
            } else if (!c.b.n(strOptString3)) {
                str2 = strOptString3;
            } else if (i11 != 11) {
                str2 = "#696969";
            }
            cVar.f66730c = str2;
            s.f fVar = this.f82114a.f66895m;
            fVar.f66772g = this.f82115b.optString("PCenterApplyFiltersText");
            if (c.b.n(fVar.c())) {
                fVar.f66768c = this.f82115b.optString("PcButtonTextColor");
            }
            if (c.b.n(fVar.f66767b)) {
                fVar.f66767b = this.f82115b.optString("PcButtonColor");
            }
            s.c cVar2 = this.f82114a.f66893k;
            if (c.b.n(cVar2.f66732e)) {
                cVar2.f66732e = this.f82115b.optString("PCenterCancelFiltersText");
            }
            if (c.b.n(cVar2.f66730c)) {
                cVar2.f66730c = this.f82115b.optString("PcTextColor");
            }
            s.c cVar3 = this.f82114a.f66894l;
            if (c.b.n(cVar3.f66730c)) {
                cVar3.f66730c = this.f82115b.optString("PcTextColor");
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OTSDKListFilter", "failed to initialize SDK list filter data, e: " + e11);
        }
    }

    @NonNull
    public JSONArray e(@NonNull JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            try {
                d(jSONArray, jSONArray2, i11, new JSONObject());
            } catch (JSONException e11) {
                OTLogger.a(6, "OTSDKListFilter", "Error on parsing Categories list. Error msg = " + e11.getMessage());
                return jSONArray2;
            }
        }
        return jSONArray2;
    }
}
