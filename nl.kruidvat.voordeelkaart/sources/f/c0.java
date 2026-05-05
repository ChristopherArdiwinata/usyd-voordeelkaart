package f;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i.d f26757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c.a f26758b = new c.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f26759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f26760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONObject f26761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONObject f26762f;

    public c0(@NonNull Context context) {
        this.f26759c = context;
        this.f26757a = new i.d(context, "OTT_DEFAULT_USER");
        e();
    }

    public static void m(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        String strOptString;
        if (jSONObject2.has(str)) {
            jSONObject.put("userConsentStatus", jSONObject2.optJSONObject(str).optString("userConsentStatus"));
            strOptString = jSONObject2.optJSONObject(str).optString("transactionType");
        } else {
            strOptString = "OPT_OUT";
            jSONObject.put("userConsentStatus", "OPT_OUT");
        }
        jSONObject.put("transactionType", strOptString);
    }

    public int a(@NonNull String str, @NonNull String str2) {
        int iA = x.a(this.f26762f, str.trim() + str2.trim());
        OTLogger.a(4, "UCPurposesDataHandler", "UCP: Consent Status for Topic id " + str + " : " + iA);
        return iA;
    }

    public int b(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        int iA = x.a(this.f26761e, str.trim() + str2.trim() + str3.trim());
        OTLogger.a(4, "UCPurposesDataHandler", "UCP: Consent Status for Custom Preference Options id " + str + " : " + iA);
        return iA;
    }

    public JSONArray c(@NonNull String str) {
        String string = this.f26757a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i11 = 0; i11 < jSONObject.length(); i11++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i11).toString());
                if (str.equals(jSONObject2.optString("purposeId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in fetching CP data by purpose  :" + e11.getMessage());
        }
        OTLogger.a(3, "UCPurposesDataHandler", "Custom Prefs by PurposeId :" + jSONArray);
        return jSONArray;
    }

    public JSONArray d(@NonNull JSONArray jSONArray, @NonNull String str, @NonNull JSONObject jSONObject, JSONArray jSONArray2, int i11) {
        JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i11).toString());
        OTLogger.a(3, "UCPurposesDataHandler", "purposeObject :" + jSONObject2);
        String string = jSONObject.names().get(i11).toString();
        JSONArray jSONArrayS = s(string);
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        for (int i12 = 0; i12 < jSONArrayS.length(); i12++) {
            JSONObject jSONObject4 = jSONArrayS.getJSONObject(i12);
            if (string.equals(jSONObject4.optString("purposeId"))) {
                jSONObject3.put("name", str);
                jSONArray4.put(jSONObject4);
                jSONObject3.put("options", jSONArray4);
            } else {
                JSONObject jSONObject5 = new JSONObject();
                JSONArray jSONArray5 = new JSONArray();
                jSONObject2.put("topics", jSONArray5);
                jSONObject3 = jSONObject5;
                jSONArray3 = jSONArray5;
            }
        }
        if (jSONObject3.length() > 0) {
            jSONArray3.put(jSONObject3);
        }
        jSONObject2.put("topics", jSONArray3);
        JSONArray jSONArrayC = c(string);
        JSONArray jSONArray6 = new JSONArray();
        JSONArray jSONArrayN = jSONArray2;
        for (int i13 = 0; i13 < jSONArrayC.length(); i13++) {
            JSONObject jSONObject6 = jSONArrayC.getJSONObject(i13);
            String strOptString = jSONObject6.optString("id");
            JSONArray jSONArray7 = new JSONArray();
            if (string.equals(jSONObject6.optString("purposeId"))) {
                if (!c.b.n(strOptString)) {
                    strOptString = jSONObject6.optString("id");
                    jSONArrayN = n(strOptString);
                }
                if (jSONArrayN != null) {
                    for (int i14 = 0; i14 < jSONArrayN.length(); i14++) {
                        JSONObject jSONObject7 = jSONArrayN.getJSONObject(i14);
                        if (strOptString != null && strOptString.equals(jSONObject7.optString("customPreferenceId"))) {
                            jSONArray7.put(jSONObject7);
                            jSONObject6.put("customPreferenceOptions", jSONArray7);
                        }
                    }
                }
                jSONArray6.put(jSONObject6);
                jSONObject2.put("customPreferences", jSONArray6);
            } else {
                jSONArray6 = new JSONArray();
            }
        }
        jSONObject2.put("customPreferences", jSONArray6);
        jSONArray.put(jSONObject2);
        return jSONArrayN;
    }

    public final void e() {
        String string = this.f26757a.a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "{}");
        String string2 = this.f26757a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "{}");
        String string3 = this.f26757a.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "{}");
        try {
            this.f26760d = new JSONObject(string);
            this.f26761e = new JSONObject(string2);
            this.f26762f = new JSONObject(string3);
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in initializing user state object :" + e11.getMessage());
        }
    }

    public void f(@NonNull String str, @NonNull String str2, boolean z11) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (this.f26761e.has(str2) && (jSONObjectOptJSONObject = this.f26761e.optJSONObject(str2)) != null) {
                x.z(z11, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str, jSONObjectOptJSONObject.optString("customPreferenceId"));
            }
            OTLogger.a(3, "UCPurposesDataHandler", "Updated CustomPref options object : " + this.f26761e.optJSONObject(str2));
            x.r(this.f26757a, this.f26760d, this.f26762f, this.f26761e);
            r(this.f26761e);
            e();
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for CP options :" + e11.getMessage());
        }
    }

    public void g(@NonNull String str, @NonNull String str2, boolean z11, @NonNull String str3) {
        try {
            if (this.f26761e.has(str2)) {
                JSONObject jSONObjectOptJSONObject = this.f26761e.optJSONObject(str2);
                if (x.z(z11, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str, jSONObjectOptJSONObject.optString("customPreferenceId"))) {
                    OTLogger.a(3, "UCPurposesDataHandler", "Updated Custom Preference options: " + str3 + " of Custom Preference Id: " + str + " with status: " + z11);
                    return;
                }
            }
            OTLogger.a(5, "UCPurposesDataHandler", "Invalid id passed to update custom preference options");
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for CP options :" + e11.getMessage());
        }
    }

    public void h(@NonNull String str, boolean z11) {
        try {
            if (x.A(z11, this.f26760d.optJSONObject(str), "ACTIVE", "OPT_OUT", this.f26760d, str)) {
                OTLogger.a(3, "UCPurposesDataHandler", "Updated purpose id: " + str + " with status: " + z11);
                if (z11) {
                    return;
                }
                o(str, this.f26757a.a().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}"));
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for purposes :" + e11.getMessage());
        }
    }

    public final void i(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i11) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("customPreferences")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferences");
            for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i12);
                this.f26758b.b(jSONObject3, jSONObject4, "id");
                this.f26758b.b(jSONObject3, jSONObject4, "name");
                this.f26758b.b(jSONObject3, jSONObject4, OTUXParamsKeys.OT_UX_DESCRIPTION);
                this.f26758b.b(jSONObject3, jSONObject4, "selectionType");
                jSONObject3.put("selectionType", "MULTI_CHOICE");
                this.f26758b.b(jSONObject3, jSONObject4, "displayAs");
                this.f26758b.b(jSONObject3, jSONObject4, "required");
                jSONObject3.put("purposeId", strOptString);
                jSONObject.put(jSONObject4.optString("id"), jSONObject3);
            }
            OTLogger.a(3, "UCPurposesDataHandler", "customPrefObjectToSave :" + jSONObject);
            this.f26757a.a().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    public void j(@NonNull JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            jSONObject2.put(OTVendorListMode.GENERAL, jSONObject.getJSONObject(OTVendorListMode.GENERAL));
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
            jSONObject2.put(OTUXParamsKeys.OT_UX_DESCRIPTION, jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_DESCRIPTION));
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TITLE)) {
            jSONObject2.put(OTUXParamsKeys.OT_UX_TITLE, jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TITLE));
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
            jSONObject2.put(OTUXParamsKeys.OT_UX_BUTTONS, jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS));
        }
        this.f26757a.a().edit().putString("OT_UC_PURPOSES_UI_SERVER_DATA", String.valueOf(jSONObject2)).apply();
        OTLogger.a(3, "UCPurposesDataHandler", "Saved server UCPurpose UI Data :" + this.f26757a.a().getString("OT_UC_PURPOSES_UI_SERVER_DATA", ""));
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject4 = this.f26760d;
        if (jSONArrayOptJSONArray != null) {
            int i11 = 0;
            while (i11 < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObject5 = new JSONObject();
                JSONObject jSONObject6 = jSONArrayOptJSONArray.getJSONObject(i11);
                this.f26758b.b(jSONObject5, jSONObject6, "id");
                this.f26758b.b(jSONObject5, jSONObject6, "version");
                this.f26758b.b(jSONObject5, jSONObject6, "label");
                this.f26758b.b(jSONObject5, jSONObject6, OTUXParamsKeys.OT_UX_DESCRIPTION);
                this.f26758b.b(jSONObject5, jSONObject6, "status");
                this.f26758b.b(jSONObject5, jSONObject6, "newVersionAvailable");
                this.f26758b.b(jSONObject5, jSONObject6, "purposeType");
                this.f26758b.b(jSONObject5, jSONObject6, "consentLifeSpan");
                this.f26758b.b(jSONObject5, jSONObject6, "externalReference");
                this.f26758b.b(jSONObject5, jSONObject6, "order");
                m(jSONObject5, this.f26760d, jSONObject6.optString("id"));
                jSONObject5.put("defaultConsentStatus", "OPT_OUT");
                jSONObject4.put(jSONObject6.optString("id"), jSONObject5);
                i11++;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            }
            this.f26757a.a().edit().putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject4)).apply();
            OTLogger.a(3, "UCPurposesDataHandler", "Saved UC Purpose Server Data :" + this.f26757a.a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", ""));
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject7 = new JSONObject();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                try {
                    q(jSONArrayOptJSONArray2, jSONObject7, i12);
                } catch (JSONException e11) {
                    OTLogger.a(6, "UCPurposesDataHandler", "Error in saving topics data :" + e11.getMessage());
                }
                OTLogger.a(3, "UCPurposesDataHandler", "Saved server Topic Data :" + this.f26757a.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", ""));
            }
        }
        try {
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("purposes");
            JSONObject jSONObject8 = new JSONObject();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i13 = 0; i13 < jSONArrayOptJSONArray3.length(); i13++) {
                    i(jSONArrayOptJSONArray3, jSONObject8, i13);
                }
                OTLogger.a(3, "UCPurposesDataHandler", "Saved server Custom Pref Data :" + this.f26757a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", ""));
            }
        } catch (JSONException e12) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in saving custom pref data :" + e12.getMessage());
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject9 = this.f26761e;
        if (jSONArrayOptJSONArray4 != null) {
            for (int i14 = 0; i14 < jSONArrayOptJSONArray4.length(); i14++) {
                try {
                    JSONObject jSONObject10 = jSONArrayOptJSONArray4.getJSONObject(i14);
                    String strOptString = jSONObject10.optString("id");
                    if (jSONObject10.has("customPreferences")) {
                        JSONArray jSONArray = jSONObject10.getJSONArray("customPreferences");
                        for (int i15 = 0; i15 < jSONArray.length(); i15++) {
                            k(jSONObject9, jSONArray, i15, strOptString);
                        }
                    }
                } catch (JSONException e13) {
                    OTLogger.a(6, "UCPurposesDataHandler", "Error in saving CP options data :" + e13.getMessage());
                }
                OTLogger.a(3, "UCPurposesDataHandler", "Saved server Custom Pref options Data :" + this.f26757a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", ""));
            }
        }
        e();
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("purposes");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i16 = 0; i16 < jSONArrayOptJSONArray5.length(); i16++) {
                try {
                    l(jSONArrayOptJSONArray5.getJSONObject(i16), jSONObject3);
                } catch (JSONException e14) {
                    OTLogger.a(6, "UCPurposesDataHandler", "UCP: error while creating broadcasting object:" + e14.toString());
                }
            }
        }
        this.f26757a.a().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", jSONObject3.toString()).apply();
        Context context = this.f26759c;
        if (c.a.d(jSONObject3) || (jSONArrayNames = jSONObject3.names()) == null) {
            return;
        }
        for (int i17 = 0; i17 < jSONArrayNames.length(); i17++) {
            try {
                String string = jSONArrayNames.getString(i17);
                JSONObject jSONObject11 = jSONObject3.getJSONObject(string);
                OTLogger.a(4, "OTConsentChanges", "UCP: Sending " + string + " broadcast, value = " + jSONObject11);
                Intent intent = new Intent(string);
                intent.putExtra(OTBroadcastServiceKeys.UCP_EVENT_STATUS, jSONObject11.toString());
                intent.setPackage(context.getApplicationContext().getPackageName());
                context.sendBroadcast(intent);
            } catch (JSONException e15) {
                OTLogger.a(6, "OTConsentChanges", "UCP: Failed to broadcast UCP consent changes," + e15.toString());
                return;
            }
        }
    }

    public final void k(@NonNull JSONObject jSONObject, @NonNull JSONArray jSONArray, int i11, @NonNull String str) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("customPreferenceOptions")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferenceOptions");
            OTLogger.a(3, "UCPurposesDataHandler", "customPrefArraylength() optionsArray :" + jSONArray2.length());
            for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i12);
                String str2 = jSONObject4.optString("id") + str + strOptString;
                this.f26758b.b(jSONObject3, jSONObject4, "id");
                this.f26758b.b(jSONObject3, jSONObject4, "label");
                jSONObject3.put("customPreferenceId", strOptString);
                jSONObject3.put("purposeOptionsId", str2);
                jSONObject3.put("purposeId", str);
                m(jSONObject3, this.f26761e, str2);
                jSONObject.put(str2, jSONObject3);
            }
            this.f26757a.a().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    public final void l(@NonNull JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        String strOptString = jSONObject.optString("id");
        jSONObject3.put("status", u(strOptString));
        if (jSONObject.has("topics")) {
            JSONArray jSONArray = jSONObject.getJSONObject("topics").getJSONArray("options");
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String strOptString2 = jSONArray.getJSONObject(i11).optString("id", "");
                int iA = a(strOptString2, strOptString);
                if (iA == -1) {
                    iA = 0;
                }
                jSONObject4.put(strOptString2, iA);
            }
        }
        jSONObject3.put("topics", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        if (jSONObject.has("customPreferences")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("customPreferences");
            for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                JSONObject jSONObject6 = jSONArray2.getJSONObject(i12);
                String string = jSONObject6.getString("id");
                JSONArray jSONArray3 = jSONObject6.getJSONArray("customPreferenceOptions");
                JSONObject jSONObject7 = new JSONObject();
                for (int i13 = 0; i13 < jSONArray3.length(); i13++) {
                    String string2 = jSONArray3.getJSONObject(i13).getString("id");
                    int iB = b(string2, strOptString, string);
                    if (iB == -1) {
                        iB = 0;
                    }
                    jSONObject7.put(string2, iB);
                }
                jSONObject5.put(string, jSONObject7);
            }
        }
        jSONObject3.put("custom_preferences", jSONObject5);
        jSONObject2.put(strOptString, jSONObject3);
    }

    public JSONArray n(@NonNull String str) {
        String string = this.f26757a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i11 = 0; i11 < jSONObject.length(); i11++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i11).toString());
                if (str.equals(jSONObject2.optString("customPreferenceId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in fetching CP options data by purposeCPId  :" + e11.getMessage());
        }
        OTLogger.a(3, "UCPurposesDataHandler", "Options by Purpose and CustomPrefId :" + jSONArray);
        return jSONArray;
    }

    public final void o(@NonNull String str, @NonNull String str2) {
        JSONObject jSONObject = new JSONObject(str2);
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2.has("topics") && !c.a.d(jSONObject2.getJSONObject("topics"))) {
                JSONArray jSONArrayNames = jSONObject2.getJSONObject("topics").names();
                for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
                    String string = jSONArrayNames.getString(i11);
                    t(string.trim() + str.trim(), string, false);
                }
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("custom_preferences");
            if (c.a.d(jSONObject3)) {
                return;
            }
            for (int i12 = 0; i12 < jSONObject3.length(); i12++) {
                String string2 = jSONObject3.names().getString(i12);
                JSONObject jSONObject4 = jSONObject3.getJSONObject(string2);
                for (int i13 = 0; i13 < jSONObject4.length(); i13++) {
                    String string3 = jSONObject4.names().getString(i13);
                    g(string2, string3.trim() + str.trim() + string2.trim(), false, string3);
                }
            }
        }
    }

    public void p(@NonNull String str, @NonNull String str2, boolean z11) {
        try {
            if (this.f26762f.has(str)) {
                JSONObject jSONObjectOptJSONObject = this.f26762f.optJSONObject(str);
                x.z(z11, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str2, jSONObjectOptJSONObject.optString("id"));
            }
            OTLogger.a(3, "UCPurposesDataHandler", "Updated topic object : " + this.f26762f.optJSONObject(str));
            x.r(this.f26757a, this.f26760d, this.f26762f, this.f26761e);
            r(this.f26762f);
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for topics :" + e11.getMessage());
        }
    }

    public final void q(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i11) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("topics")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("topics");
            if (jSONObject3.has("options")) {
                JSONArray jSONArray2 = jSONObject3.getJSONArray("options");
                for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONArray2.getJSONObject(i12);
                    this.f26758b.b(jSONObject4, jSONObject5, "id");
                    this.f26758b.b(jSONObject4, jSONObject5, "name");
                    this.f26758b.b(jSONObject4, jSONObject5, "integrationKey");
                    jSONObject4.put("purposeId", strOptString);
                    jSONObject4.put("purposeTopicId", jSONObject5.optString("id") + strOptString);
                    m(jSONObject4, this.f26762f, jSONObject5.optString("id") + strOptString);
                    jSONObject.put(jSONObject5.optString("id") + strOptString, jSONObject4);
                }
                this.f26757a.a().edit().putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject)).apply();
            }
        }
    }

    public void r(@NonNull JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit;
        String strValueOf;
        String str;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
            if (jSONObjectOptJSONObject != null) {
                try {
                    jSONObjectOptJSONObject.put("transactionType", jSONObjectOptJSONObject.optString("userConsentStatus"));
                } catch (JSONException e11) {
                    OTLogger.a(6, "UCPurposesDataHandler", "Error while updating previous selection to latest selection :" + e11.getMessage());
                }
            }
        }
        if (jSONObject.equals(this.f26760d)) {
            editorEdit = this.f26757a.a().edit();
            strValueOf = String.valueOf(this.f26760d);
            str = "OT_UC_PURPOSES_PURPOSE_SERVER_DATA";
        } else if (jSONObject.equals(this.f26762f)) {
            editorEdit = this.f26757a.a().edit();
            strValueOf = String.valueOf(this.f26762f);
            str = "OT_UC_PURPOSES_TOPIC_SERVER_DATA";
        } else {
            if (!jSONObject.equals(this.f26761e)) {
                return;
            }
            editorEdit = this.f26757a.a().edit();
            strValueOf = String.valueOf(this.f26761e);
            str = "OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA";
        }
        editorEdit.putString(str, strValueOf).apply();
    }

    public JSONArray s(@NonNull String str) {
        String string = this.f26757a.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i11 = 0; i11 < jSONObject.length(); i11++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i11).toString());
                if (str.equals(jSONObject2.optString("purposeId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in fetching topics data by purpose :" + e11.getMessage());
        }
        OTLogger.a(3, "UCPurposesDataHandler", "Topics by PurposeId :" + jSONArray);
        return jSONArray;
    }

    public void t(@NonNull String str, @NonNull String str2, boolean z11) {
        try {
            if (!this.f26762f.has(str)) {
                OTLogger.a(5, "UCPurposesDataHandler", "Invalid id passed to update topics");
                return;
            }
            JSONObject jSONObjectOptJSONObject = this.f26762f.optJSONObject(str);
            x.z(z11, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str2, jSONObjectOptJSONObject.optString("id"));
            OTLogger.a(3, "UCPurposesDataHandler", "Updated topic id: " + str2 + " with status: " + z11);
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for topics :" + e11.getMessage());
        }
    }

    public int u(@NonNull String str) {
        int iA = x.a(this.f26760d, str);
        OTLogger.a(4, "UCPurposesDataHandler", "UCP: Consent Status for Purpose id " + str + " : " + iA);
        return iA;
    }
}
