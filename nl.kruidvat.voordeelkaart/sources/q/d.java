package q;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import f.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s.d0;
import s.f;
import s.r;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static d f62144h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f62145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f62147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f62149e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d0 f62150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f62151g;

    public static void c(@NonNull JSONArray jSONArray, JSONArray jSONArray2, int i11, JSONObject jSONObject) {
        if (!jSONArray.getJSONObject(i11).has("ShowSDKListLink") || jSONArray.getJSONObject(i11).getBoolean("ShowSDKListLink")) {
            if (jSONArray.getJSONObject(i11).getString("Type").equals("COOKIE") && jSONArray.getJSONObject(i11).getJSONArray("FirstPartyCookies").length() > 0) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                String strOptString = jSONObject2.optString("GroupNameMobile");
                if (c.b.n(strOptString)) {
                    strOptString = jSONObject2.optString("GroupName");
                }
                jSONObject.put("GroupName", strOptString);
                jSONObject.put("CustomGroupId", jSONArray.getJSONObject(i11).optString("CustomGroupId", ""));
                jSONArray2.put(jSONObject);
            }
            if (jSONArray.getJSONObject(i11).has("SubGroups")) {
                JSONArray jSONArray3 = jSONArray.getJSONObject(i11).getJSONArray("SubGroups");
                for (int i12 = 0; i12 < jSONArray3.length(); i12++) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONArray3.getJSONObject(i12).getString("Type").equals("COOKIE") && jSONArray3.getJSONObject(i12).getJSONArray("FirstPartyCookies").length() > 0) {
                        JSONObject jSONObject4 = jSONArray3.getJSONObject(i12);
                        String strOptString2 = jSONObject4.optString("GroupNameMobile");
                        if (c.b.n(strOptString2)) {
                            strOptString2 = jSONObject4.optString("GroupName");
                        }
                        jSONObject3.put("GroupName", strOptString2);
                        jSONObject3.put("CustomGroupId", jSONArray3.getJSONObject(i12).optString("CustomGroupId", ""));
                        jSONArray2.put(jSONObject3);
                    }
                }
            }
        }
    }

    public static synchronized d d() {
        try {
            if (f62144h == null) {
                f62144h = new d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62144h;
    }

    @NonNull
    public JSONArray a() {
        JSONArray jSONArrayI = x.i(this.f62145a);
        JSONArray jSONArray = new JSONArray();
        for (int i11 = 0; i11 < jSONArrayI.length(); i11++) {
            try {
                c(jSONArrayI, jSONArray, i11, new JSONObject());
            } catch (JSONException e11) {
                OTLogger.a(6, "TVDataUtils", "Error on parsing Categories list. Error msg = " + e11.getMessage());
                return jSONArray;
            }
        }
        return jSONArray;
    }

    public JSONObject b(@NonNull Context context) {
        JSONObject jSONObject = this.f62145a;
        if (jSONObject != null) {
            return jSONObject;
        }
        String string = new i.d(context, "OTT_DEFAULT_USER").a().getString("OTT_PC_DATA", null);
        if (c.b.n(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    public void e(@NonNull Context context) {
        try {
            JSONObject jSONObjectB = b(context);
            this.f62145a = jSONObjectB;
            if (jSONObjectB == null) {
                return;
            }
            this.f62146b = jSONObjectB.optString("PcTextColor");
            if (this.f62145a.has("LegIntSettings") && !c.b.n("LegIntSettings")) {
                this.f62145a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            String strOptString = this.f62145a.optString("PCenterVendorsListText");
            this.f62147c = this.f62145a.optString("PCenterApplyFiltersText");
            this.f62148d = this.f62145a.optString("PCenterClearFiltersText");
            this.f62149e = this.f62145a.optString("ThirdPartyCookieListText");
            d0 d0VarK = new r(context).k(22);
            this.f62150f = d0VarK;
            if (d0VarK != null) {
                if (c.b.n(d0VarK.f66763r.f66882a.f66732e)) {
                    this.f62150f.f66763r.f66882a.f66732e = strOptString;
                }
                this.f62151g = new f();
                if (b.a().f62125r) {
                    this.f62151g.b(0);
                } else {
                    this.f62151g.b(8);
                }
                if (c.b.n(this.f62150f.f66751f)) {
                    this.f62150f.f66751f = this.f62145a.optString("PcButtonColor");
                }
                f fVar = this.f62151g;
                d0 d0Var = this.f62150f;
                fVar.f66768c = d0Var.f66751f;
                if (c.b.n(d0Var.f66752g)) {
                    this.f62150f.f66752g = this.f62145a.optString("PcTextColor");
                }
                f fVar2 = this.f62151g;
                fVar2.f66767b = this.f62150f.f66752g;
                fVar2.f66774i = b.a().f62114g;
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error while parsing PC data for VL rendering, error: " + e11.getMessage());
        }
    }

    @NonNull
    public JSONArray f() {
        return x.i(this.f62145a);
    }

    @NonNull
    public String g() {
        String str;
        d0 d0Var = this.f62150f;
        return (d0Var == null || (str = d0Var.f66763r.f66882a.f66732e) == null) ? "" : str;
    }
}
