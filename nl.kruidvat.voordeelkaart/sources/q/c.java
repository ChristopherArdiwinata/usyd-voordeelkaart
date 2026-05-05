package q;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import f.s;
import o.j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s.f;
import s.q;
import s.r;
import s.x;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static c f62130n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f62131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f62133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f62134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f62135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f62137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f62138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x f62139i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f62140j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f62141k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f62142l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f62143m;

    public static void g(@NonNull f fVar, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        String str4;
        if (c.b.n(fVar.a())) {
            fVar.f66772g = str;
        }
        if (c.b.n(fVar.f66767b)) {
            fVar.f66767b = str2;
        }
        b bVarA = b.a();
        if (c.b.n(fVar.c())) {
            fVar.f66768c = str3;
        }
        if (bVarA.f62127t) {
            fVar.f66769d = str3;
            str4 = bVarA.f62115h;
        } else {
            str4 = "";
            fVar.f66769d = "";
        }
        fVar.f66776k = str4;
        fVar.b((!f.x.v(fVar.f66773h, false) || c.b.n(fVar.a())) ? 8 : 0);
        fVar.f66774i = bVarA.f62114g;
        fVar.f66775j = bVarA.f62115h;
    }

    public static boolean j(@NonNull JSONObject jSONObject) {
        if (!c.a.c(jSONObject.optJSONArray("FirstPartyCookies"))) {
            return true;
        }
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("SubGroups");
            if (!c.a.c(jSONArrayOptJSONArray)) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    if (!c.a.c(jSONArrayOptJSONArray.optJSONObject(i11).optJSONArray("FirstPartyCookies"))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @NonNull
    public static String l(@NonNull JSONObject jSONObject) {
        return (!jSONObject.has("GroupDescriptionOTT") || c.b.n(jSONObject.optString("GroupDescriptionOTT")) || jSONObject.isNull("GroupDescriptionOTT")) ? jSONObject.optString("GroupDescription") : jSONObject.optString("GroupDescriptionOTT");
    }

    @NonNull
    public static String n(@NonNull JSONObject jSONObject) {
        return new SpannableStringBuilder(Html.fromHtml(jSONObject.optString("DescriptionLegal"), null, new j.a())).toString().replace("\n\n", "\n\n• ").concat("*").replace("\n\n• *", "");
    }

    public static synchronized c o() {
        try {
            if (f62130n == null) {
                f62130n = new c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62130n;
    }

    public static JSONArray v(JSONObject jSONObject) {
        if (jSONObject.optJSONArray("SubGroups") == null || jSONObject.optJSONArray("SubGroups").length() <= 0) {
            return null;
        }
        return jSONObject.optJSONArray("SubGroups");
    }

    public static boolean w(@NonNull JSONObject jSONObject) {
        return (jSONObject.has("SubGroups") && jSONObject.optBoolean("ShowSubgroup")) ? false : true;
    }

    public int a(int i11) {
        return (!this.f62138h || i11 <= -1) ? 8 : 0;
    }

    @NonNull
    public String b() {
        String str = this.f62139i.f66876u.f66732e;
        return str != null ? str : this.f62132b;
    }

    @NonNull
    public String c(boolean z11) {
        return z11 ? b.a().f62123p : this.f62136f;
    }

    @NonNull
    public final JSONObject d(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (jSONArray.length() > 0) {
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                try {
                    if (jSONArray.getJSONObject(i11).has("SubGroups")) {
                        String strOptString = jSONArray.getJSONObject(i11).optString("CustomGroupId");
                        JSONArray jSONArray2 = new JSONArray();
                        JSONArray jSONArray3 = jSONArray.getJSONObject(i11).getJSONArray("SubGroups");
                        jSONObject2.put(strOptString, jSONArray.getJSONObject(i11).optBoolean("ShowSubgroupToggle"));
                        for (int i12 = 0; i12 < jSONArray3.length(); i12++) {
                            jSONArray2.put(jSONArray3.getJSONObject(i12).optString("CustomGroupId"));
                            jSONObject.put(strOptString, jSONArray2);
                        }
                    }
                } catch (JSONException e11) {
                    OTLogger.a(6, "OneTrust", "Error in getting subgroups for a category on TV, err: " + e11.getMessage());
                }
            }
        }
        this.f62134d = jSONObject2;
        return jSONObject;
    }

    public final void e(@NonNull Context context) {
        x xVar = this.f62139i;
        s.c cVar = xVar.f66869n;
        s.c cVar2 = xVar.f66868m;
        s.c cVar3 = xVar.f66871p;
        s.c cVar4 = xVar.f66870o;
        s.c cVar5 = xVar.f66873r;
        boolean z11 = Boolean.parseBoolean(xVar.I);
        boolean z12 = Boolean.parseBoolean(this.f62139i.K);
        boolean z13 = Boolean.parseBoolean(this.f62139i.J);
        int i11 = 8;
        int i12 = z11 ? 0 : 8;
        int i13 = z12 ? 0 : 8;
        if (z13 && !c.b.n(this.f62139i.f66873r.f66732e)) {
            i11 = 0;
        }
        cVar.f66733f = i12;
        cVar2.f66733f = i12;
        cVar3.f66733f = i13;
        cVar4.f66733f = i13;
        cVar5.f66733f = i11;
        String string = new i.d(context, "OTT_DEFAULT_USER").a().getString("OTT_LAST_GIVEN_CONSENT", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
        if (0 == (c.b.n(string) ? 0L : Long.parseLong(string))) {
            cVar3.f66732e = this.f62139i.f66872q.f66732e;
        }
    }

    public final void f(b bVar) {
        q qVar = this.f62139i.B;
        String str = bVar.f62116i;
        qVar.f66801a = str;
        if (c.b.n(str)) {
            qVar.f66801a = this.f62139i.f66856a;
        }
        String str2 = bVar.f62117j;
        qVar.f66802b = str2;
        if (c.b.n(str2)) {
            qVar.f66801a = this.f62139i.f66875t.f66730c;
        }
        qVar.f66803c = bVar.f62118k;
        qVar.f66804d = bVar.f62119l;
        qVar.f66805e = bVar.f62120m;
        qVar.f66806f = bVar.f62121n;
    }

    public boolean h(@NonNull String str) {
        JSONObject jSONObject = this.f62134d;
        if (jSONObject == null || c.b.n(str)) {
            return true;
        }
        return jSONObject.optBoolean(str);
    }

    public boolean i(@NonNull String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        JSONObject jSONObject = this.f62133c;
        if (!jSONObject.names().toString().contains(str)) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONArrayOptJSONArray.getString(i11)) == 0) {
                return false;
            }
        }
        return true;
    }

    @NonNull
    public String k() {
        String str = this.f62139i.f66856a;
        return str != null ? str : "#FFFFFF";
    }

    public JSONObject m(@NonNull Context context) {
        JSONObject jSONObject = this.f62131a;
        if (jSONObject != null) {
            return jSONObject;
        }
        String string = new i.d(context, "OTT_DEFAULT_USER").a().getString("OTT_PC_DATA", null);
        if (c.b.n(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    public void p(@NonNull Context context) {
        try {
            JSONObject jSONObjectM = m(context);
            this.f62131a = jSONObjectM;
            if (jSONObjectM == null) {
                return;
            }
            String strOptString = jSONObjectM.optString("PcBackgroundColor");
            String strOptString2 = this.f62131a.optString("PcTextColor");
            String strOptString3 = this.f62131a.optString("PcButtonColor");
            String strOptString4 = this.f62131a.optString("MainText");
            String strOptString5 = this.f62131a.optString("MainInfoText");
            String strOptString6 = this.f62131a.optString("ConfirmText");
            String strOptString7 = this.f62131a.optString("PCenterRejectAllButtonText");
            String strOptString8 = this.f62131a.optString("PreferenceCenterConfirmText");
            String strOptString9 = this.f62131a.optString("PcButtonTextColor");
            this.f62132b = this.f62131a.optString("AlwaysActiveText").isEmpty() ? "Always On" : this.f62131a.optString("AlwaysActiveText");
            String strOptString10 = this.f62131a.optString("OptanonLogo");
            this.f62133c = d(f.x.i(this.f62131a));
            this.f62135e = this.f62131a.optBoolean("IsIabEnabled");
            this.f62136f = this.f62131a.optString("BConsentText");
            this.f62137g = this.f62131a.optString("BLegitInterestText");
            if (this.f62131a.has("LegIntSettings") && !c.b.n("LegIntSettings")) {
                this.f62138h = this.f62131a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            String strOptString11 = this.f62131a.optString("VendorListText");
            b bVarA = b.a();
            x xVarH = new r(context).h(22);
            this.f62139i = xVarH;
            if (xVarH != null) {
                if (c.b.n(xVarH.f66866k.f66732e)) {
                    this.f62139i.f66866k.f66732e = strOptString4;
                }
                if (c.b.n(this.f62139i.f66867l.f66732e)) {
                    this.f62139i.f66867l.f66732e = strOptString5;
                }
                g(this.f62139i.f66878w, strOptString6, strOptString3, strOptString9);
                g(this.f62139i.f66879x, strOptString7, strOptString3, strOptString9);
                g(this.f62139i.f66880y, strOptString8, strOptString3, strOptString9);
                this.f62139i.f66880y.b(0);
                if (c.b.n(this.f62139i.A.a())) {
                    this.f62139i.A.f66799b = strOptString10;
                }
                if (c.b.n(this.f62139i.f66856a)) {
                    this.f62139i.f66856a = strOptString;
                }
                f(bVarA);
                s.c cVar = this.f62139i.f66867l;
                if (c.b.n(cVar.f66730c)) {
                    cVar.f66730c = strOptString2;
                }
                if (c.b.n(this.f62139i.E.f66793a.f66732e)) {
                    this.f62139i.E.f66793a.f66732e = strOptString11;
                }
                this.f62139i.F.f66793a.f66732e = this.f62131a.optString("ThirdPartyCookieListText");
                e(context);
            }
            s sVar = new s(context);
            this.f62141k = sVar.a(context);
            this.f62140j = sVar.b(this.f62131a);
            this.f62142l = this.f62131a.optString("PCenterVendorListDescText", "");
            this.f62143m = this.f62131a.optBoolean("ShowCookieList");
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error while parsing preference center data, error: " + e11.getMessage());
        }
    }

    public int q(@NonNull JSONObject jSONObject) {
        String strN = n(jSONObject);
        return (c.b.n(strN) || !this.f62135e || "*".equals(strN)) ? 8 : 0;
    }

    @NonNull
    public String r() {
        String str = this.f62139i.f66867l.f66730c;
        return str != null ? str : "#696969";
    }

    public int s(@NonNull JSONObject jSONObject) {
        return (jSONObject.optBoolean("ShowSDKListLink") && this.f62143m && j(jSONObject)) ? 0 : 8;
    }

    public boolean t() {
        return this.f62135e || b.a().f62122o;
    }

    public int u(@NonNull JSONObject jSONObject) {
        return (jSONObject.optString("Status").contains("always") || !h(jSONObject.optString("Parent"))) ? 8 : 0;
    }
}
