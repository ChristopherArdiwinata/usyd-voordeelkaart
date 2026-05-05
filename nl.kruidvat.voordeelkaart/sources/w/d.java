package w;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import f.m;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s.o;
import s.v;
import s.w;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f82101a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f82102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f82103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f82104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f82105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f82106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f82107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f82108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f82109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public w f82110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public v f82111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public OTPublishersHeadlessSDK f82112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Context f82113m;

    public static void c(@NonNull JSONObject jSONObject, @NonNull TextView textView, @NonNull TextView textView2, @NonNull String str, @NonNull m mVar) {
        if (!jSONObject.getBoolean("IsIabPurpose") && f(jSONObject)) {
            if ("top".equalsIgnoreCase(str)) {
                textView2.setVisibility(0);
                textView = textView2;
            } else {
                textView.setVisibility(0);
            }
            textView.setText(mVar.f26789b);
        }
    }

    public static void d(s.c cVar, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        String strOptString = jSONObject.optString("GroupNameMobile");
        if (c.b.n(strOptString)) {
            strOptString = jSONObject.optString("GroupName");
        }
        cVar.f66732e = strOptString;
        if (c.b.n(cVar.f66730c)) {
            cVar.f66730c = jSONObject2.optString(str);
        }
    }

    public static void e(o oVar, String str, JSONObject jSONObject, String str2) {
        if (c.b.n(oVar.f66793a.f66730c)) {
            s.c cVar = oVar.f66793a;
            String strOptString = jSONObject.optString(str2);
            if (!c.b.n(cVar.f66730c)) {
                strOptString = cVar.f66730c;
            }
            cVar.f66730c = strOptString;
        }
        if (c.b.n(oVar.f66793a.f66732e)) {
            oVar.f66793a.f66732e = str;
        }
    }

    public static boolean f(@NonNull JSONObject jSONObject) {
        boolean z11;
        boolean zC = c.a.c(jSONObject.optJSONArray("GeneralVendorsIds"));
        if (!jSONObject.has("SubGroups") && !zC) {
            return true;
        }
        if (!jSONObject.has("SubGroups") || jSONObject.getBoolean("IsIabPurpose")) {
            z11 = false;
        } else {
            JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
            z11 = false;
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                if (jSONObject2.getBoolean("IsIabPurpose")) {
                    return false;
                }
                if (!c.a.c(jSONObject2.optJSONArray("GeneralVendorsIds"))) {
                    z11 = true;
                }
            }
        }
        return !zC || z11;
    }

    public static boolean i(@NonNull JSONObject jSONObject) {
        if (jSONObject.has("ShowSDKListLink") && !jSONObject.getBoolean("ShowSDKListLink")) {
            return false;
        }
        if (!jSONObject.getBoolean("IsIabPurpose") && jSONObject.getJSONArray("FirstPartyCookies").length() > 0) {
            return true;
        }
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                if (!jSONArray.getJSONObject(i11).getBoolean("IsIabPurpose")) {
                    return true;
                }
            }
        }
        return false;
    }

    @NonNull
    public Bundle a(@NonNull Map<String, String> map) {
        Bundle bundle = new Bundle();
        try {
            if (!this.f82101a.getBoolean("IsIabPurpose") && !c.a.c(this.f82101a.getJSONArray("GeneralVendorsIds"))) {
                map.put(this.f82104d, this.f82102b);
            }
            if (this.f82101a.has("SubGroups")) {
                JSONArray jSONArray = this.f82101a.getJSONArray("SubGroups");
                int length = jSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    if (!jSONObject.getBoolean("IsIabPurpose")) {
                        map.put(jSONObject.getString("CustomGroupId"), jSONObject.getString("Type"));
                    }
                }
            }
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
            return bundle;
        } catch (JSONException e11) {
            OTLogger.a(6, "PC Detail", "General vendor: error while setting filtered groups " + e11.getMessage());
            return bundle;
        }
    }

    @NonNull
    public JSONObject b() {
        return this.f82101a;
    }

    @NonNull
    public Bundle g(@NonNull Map<String, String> map) {
        Bundle bundle = new Bundle();
        try {
            if (!this.f82103c && this.f82101a.getBoolean("IsIabPurpose")) {
                map.put(this.f82104d, this.f82102b);
            }
            if (this.f82101a.has("SubGroups")) {
                JSONArray jSONArray = this.f82101a.getJSONArray("SubGroups");
                int length = jSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    if (jSONObject.getBoolean("IsIabPurpose")) {
                        map.put(jSONObject.getString("CustomGroupId"), jSONObject.getString("Type"));
                    }
                }
            }
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
            return bundle;
        } catch (JSONException e11) {
            OTLogger.a(6, "PC Detail", "error in parsing vendorlist link on setCategoriesForVendorList: " + e11.getMessage());
            return bundle;
        }
    }

    public String h() {
        return this.f82109i;
    }

    public w j() {
        return this.f82110j;
    }

    public boolean k() {
        return this.f82107g;
    }

    public boolean l() {
        return this.f82106f;
    }

    public boolean m() {
        return this.f82105e;
    }
}
