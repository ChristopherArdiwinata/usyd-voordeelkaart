package q;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.Html;
import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import f.x;
import java.util.regex.Pattern;
import o.j;
import org.json.JSONException;
import org.json.JSONObject;
import s.f;
import s.h;
import s.o;
import s.p;
import s.r;
import s.u;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static a f62099h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f62100a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f62102c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o.a f62104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u f62105f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62101b = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62103d = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f62106g = new f();

    public static void e(@NonNull f fVar, @NonNull String str, @NonNull String str2, @NonNull String str3) {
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
        f(fVar, str3, bVarA);
        fVar.b((!x.v(fVar.f66773h, false) || c.b.n(fVar.a())) ? 8 : 0);
        fVar.f66774i = bVarA.f62112e;
        fVar.f66775j = bVarA.f62113f;
    }

    public static void f(@NonNull f fVar, @NonNull String str, b bVar) {
        String str2;
        if (bVar.f62126s) {
            fVar.f66769d = str;
            str2 = bVar.f62113f;
        } else {
            str2 = "";
            fVar.f66769d = "";
        }
        fVar.f66776k = str2;
    }

    public static synchronized a h() {
        try {
            if (f62099h == null) {
                f62099h = new a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62099h;
    }

    @NonNull
    public String a() {
        String str = this.f62105f.f66823a;
        return str != null ? str : "#FFFFFF";
    }

    public void b(@NonNull Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String strReplace;
        boolean z11;
        i.f fVar;
        try {
            JSONObject jSONObject = this.f62100a;
            String str6 = "";
            if (jSONObject == null) {
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                Boolean bool = Boolean.FALSE;
                if (x.v(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z11 = true;
                } else {
                    z11 = false;
                    fVar = null;
                }
                SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new i.f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new i.c(sharedPreferences4, context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new j.d(context).q(sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "")), 0));
                }
                if (z11) {
                    sharedPreferences = fVar;
                }
                String string = sharedPreferences.getString("OTT_BANNER_DATA", null);
                jSONObject = !c.b.n(string) ? new JSONObject(string) : null;
            }
            this.f62100a = jSONObject;
            String strOptString = jSONObject.optString("BackgroundColor");
            this.f62101b = this.f62100a.optString("TextColor");
            String strOptString2 = this.f62100a.optString("BannerTitle");
            String strOptString3 = this.f62100a.optString("AlertNoticeText");
            String strOptString4 = this.f62100a.optString("AlertAllowCookiesText");
            String strOptString5 = this.f62100a.optString("BannerRejectAllButtonText");
            String strOptString6 = this.f62100a.optString("AlertMoreInfoText");
            String strOptString7 = this.f62100a.optString("ButtonColor");
            String strOptString8 = this.f62100a.optString("ButtonColor");
            String strOptString9 = this.f62100a.optString("BannerMPButtonColor");
            String strOptString10 = this.f62100a.optString("ButtonTextColor");
            String strOptString11 = this.f62100a.optString("BannerMPButtonTextColor");
            this.f62102c = this.f62100a.optBoolean("IsIabEnabled");
            String strOptString12 = this.f62100a.optString("BannerDPDTitle");
            String strOptString13 = this.f62100a.optString("BannerDPDDescription");
            if (strOptString13.isEmpty()) {
                str3 = strOptString;
                str2 = strOptString2;
                str = strOptString3;
                str4 = strOptString6;
                str5 = strOptString9;
            } else {
                str = strOptString3;
                str2 = strOptString2;
                str3 = strOptString;
                if (Pattern.compile(".*\\<[^>]+>.*", 32).matcher(strOptString13).matches()) {
                    str4 = strOptString6;
                    str5 = strOptString9;
                    String strReplace2 = strOptString13.replace("\\/", "/");
                    if (strReplace2.startsWith("[") || strReplace2.endsWith("]")) {
                        strReplace2 = strReplace2.replace("[", "").replace("]", "").replace("\"", "").replace("\\", "");
                    }
                    strReplace = new SpannableStringBuilder(Html.fromHtml(strReplace2, null, new j.a())).toString();
                } else {
                    str4 = strOptString6;
                    str5 = strOptString9;
                    strReplace = strOptString13.replace("[", "").replace("]", "").replace("\"", "").replace("\\", "");
                }
                str6 = strReplace;
            }
            String strOptString14 = this.f62100a.optString("OptanonLogo");
            String strOptString15 = this.f62100a.optString("BannerAdditionalDescription");
            this.f62103d = this.f62100a.optString("BannerAdditionalDescPlacement");
            u uVarJ = new r(context).j();
            this.f62105f = uVarJ;
            if (uVarJ != null) {
                g(uVarJ.f66830h);
                e(this.f62105f.f66831i, strOptString4, strOptString7, strOptString10);
                e(this.f62105f.f66832j, strOptString5, strOptString8, strOptString10);
                e(this.f62105f.f66833k, str4, str5, strOptString11);
                b bVarA = b.a();
                f fVar2 = bVarA.f62129v;
                String strC = fVar2.c();
                f fVar3 = this.f62105f.f66833k;
                if (!c.b.n(strC)) {
                    fVar3.f66768c = strC;
                    if (bVarA.f62126s) {
                        fVar3.f66769d = strC;
                    }
                }
                String str7 = fVar2.f66767b;
                if (!c.b.n(str7)) {
                    fVar3.f66767b = str7;
                }
                c(this.f62100a);
                if (c.b.n(this.f62105f.f66823a)) {
                    this.f62105f.f66823a = str3;
                }
                d(this.f62105f.f66825c, str2);
                d(this.f62105f.f66827e, str);
                s.c cVar = this.f62105f.f66826d;
                d(cVar, strOptString12);
                String str8 = cVar.f66732e;
                cVar.f66733f = (str8 == null || c.b.n(str8) || !this.f62102c) ? 8 : 0;
                s.c cVar2 = this.f62105f.f66828f;
                d(cVar2, str6);
                String str9 = cVar2.f66732e;
                cVar2.f66733f = (str9 == null || c.b.n(str9) || !this.f62102c) ? 8 : 0;
                d(this.f62105f.f66829g, strOptString15);
                p pVar = this.f62105f.f66836n;
                if (c.b.n(pVar.a())) {
                    pVar.f66799b = strOptString14;
                }
                o oVar = this.f62105f.f66834l;
                if (c.b.n(oVar.f66793a.f66732e)) {
                    oVar.f66793a.f66732e = this.f62100a.optString("BannerLinkText");
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error while parsing Banner data, error: " + e11.getMessage());
        }
    }

    public final void c(@NonNull JSONObject jSONObject) {
        String strOptString = jSONObject.optString("BannerIABPartnersLink");
        o oVar = this.f62105f.f66835m;
        s.c cVar = oVar.f66793a;
        f fVar = new f();
        if (c.b.n(cVar.f66732e)) {
            cVar.f66732e = strOptString;
        }
        fVar.f66772g = cVar.f66732e;
        int i11 = (x.v(oVar.f66796d, false) && this.f62102c) ? 0 : 8;
        oVar.f66795c = i11;
        fVar.f66777l = i11;
        b bVarA = b.a();
        f fVar2 = bVarA.f62128u;
        String strC = fVar2.c();
        if (c.b.n(strC)) {
            strC = cVar.f66730c;
            if (c.b.n(strC)) {
                strC = jSONObject.optString("BannerLinksTextColor");
            }
        }
        fVar.f66768c = strC;
        String str = fVar2.f66767b;
        f fVar3 = this.f62105f.f66833k;
        if (c.b.n(str)) {
            str = fVar3.f66767b;
        }
        if (!c.b.n(str)) {
            fVar.f66767b = str;
        }
        String str2 = fVar3.f66774i;
        if (str2 != null) {
            fVar.f66774i = str2;
        }
        String str3 = fVar3.f66775j;
        if (str3 != null) {
            fVar.f66775j = str3;
        }
        f(fVar, strC, bVarA);
        this.f62106g = fVar;
    }

    public final void d(@NonNull s.c cVar, @NonNull String str) {
        if (c.b.n(cVar.f66730c)) {
            cVar.f66730c = this.f62101b;
        }
        if (c.b.n(cVar.f66732e)) {
            cVar.f66732e = str;
        }
        cVar.f66733f = c.b.n(cVar.f66732e) ? 8 : 0;
    }

    public final void g(@NonNull h hVar) {
        o.a aVar;
        this.f62104e = new o.a();
        int i11 = 0;
        if (!x.v(hVar.f66782d, false)) {
            o.a aVar2 = this.f62104e;
            aVar2.f55399m = 8;
            aVar2.f55403q = 8;
            return;
        }
        if (!x.v(hVar.f66781c, false) || c.b.n(hVar.f66784f.a())) {
            f fVar = new f();
            fVar.f66774i = b.a().f62112e;
            fVar.f66775j = b.a().f62113f;
            aVar = this.f62104e;
            aVar.f55402p = fVar;
            aVar.f55399m = 0;
            i11 = 8;
        } else {
            this.f62104e.f66772g = hVar.f66784f.a();
            String strOptString = hVar.f66779a;
            JSONObject jSONObject = this.f62100a;
            if (strOptString == null || c.b.n(strOptString)) {
                strOptString = jSONObject != null ? jSONObject.optString("BannerLinksTextColor") : "#E8E8E8";
            }
            if (!c.b.n(strOptString)) {
                this.f62104e.f66768c = strOptString;
            }
            f fVar2 = hVar.f66784f;
            fVar2.f66774i = b.a().f62112e;
            fVar2.f66775j = b.a().f62113f;
            fVar2.f66768c = strOptString;
            aVar = this.f62104e;
            aVar.f55402p = fVar2;
            aVar.f55399m = 8;
        }
        aVar.f55403q = i11;
    }
}
