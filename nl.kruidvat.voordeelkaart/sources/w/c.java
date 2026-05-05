package w;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import o.j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s.b0;
import s.h;
import s.m;
import s.o;
import s.p;
import s.v;
import s.x;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public s.c A;
    public s.c B;
    public s.c C;
    public s.c D;
    public s.c E;
    public String F;
    public String G;
    public boolean I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o.a f82075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o.a f82076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f82077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f82078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o.a f82079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o.a f82080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o.a f82081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o.a f82082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o.a f82083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o.a f82084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o.a f82085k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o.a f82086l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o.a f82087m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public o.a f82088n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f82089o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f82091q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f82092r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f82093s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f82094t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public x f82095u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public v f82096v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public o.a f82097w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public o.a f82098x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f82099y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f82100z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public JSONArray f82090p = new JSONArray();
    public String H = "";
    public boolean J = true;

    public static x b(@NonNull JSONObject jSONObject, @NonNull x xVar) {
        s.c cVar = xVar.f66866k;
        if (c.b.n(cVar.f66732e) && !c.b.n(jSONObject.optString("MainText"))) {
            cVar.f66732e = jSONObject.optString("MainText");
            cVar.f66731d = String.valueOf(true);
            xVar.f66866k = cVar;
        }
        s.c cVar2 = xVar.f66867l;
        if (c.b.n(cVar2.f66732e) && !c.b.n(jSONObject.optString("MainInfoText"))) {
            cVar2.f66732e = jSONObject.optString("MainInfoText");
            cVar2.f66731d = String.valueOf(true);
            xVar.f66867l = cVar2;
        }
        p pVar = xVar.A;
        if (c.b.n(pVar.a()) && !c.b.n(jSONObject.optString("OptanonLogo"))) {
            pVar.f66799b = jSONObject.optString("OptanonLogo");
            xVar.A = pVar;
        }
        o oVar = xVar.D;
        if (!c.b.n(jSONObject.optString("AboutText")) && c.b.n(oVar.f66793a.f66732e)) {
            oVar.f66793a.f66732e = jSONObject.optString("AboutText");
            oVar.f66793a.f66731d = String.valueOf(true);
            if (c.b.n(oVar.f66794b)) {
                oVar.f66794b = jSONObject.optString("AboutLink");
            }
            xVar.D = oVar;
        }
        xVar.f66877v.f66731d = String.valueOf(true);
        o oVar2 = xVar.E;
        if (!c.b.n(jSONObject.optString("PCenterVendorsListText")) && c.b.n(oVar2.f66793a.f66732e)) {
            oVar2.f66793a.f66732e = jSONObject.optString("PCenterVendorsListText");
            oVar2.f66793a.f66731d = String.valueOf(true);
            xVar.E = oVar2;
        }
        s.c cVar3 = xVar.f66874s;
        if (c.b.n(cVar3.f66732e) && !c.b.n(jSONObject.optString("PreferenceCenterManagePreferencesText"))) {
            cVar3.f66732e = jSONObject.optString("PreferenceCenterManagePreferencesText");
        }
        cVar3.f66731d = String.valueOf(true);
        xVar.f66874s = cVar3;
        s.f fVar = xVar.f66878w;
        if (c.b.n(fVar.a())) {
            fVar.f66772g = jSONObject.optString("ConfirmText", "");
            fVar.f66773h = c.b.n(jSONObject.optString("ConfirmText", "")) ? String.valueOf(false) : String.valueOf(true);
            xVar.f66878w = fVar;
        }
        s.f fVar2 = xVar.f66879x;
        if (c.b.n(fVar2.a())) {
            fVar2.f66772g = jSONObject.optString("PCenterRejectAllButtonText", "");
            fVar2.f66773h = (!jSONObject.optBoolean("PCenterShowRejectAllButton") || c.b.n(jSONObject.optString("PCenterRejectAllButtonText", ""))) ? String.valueOf(false) : String.valueOf(true);
            xVar.f66879x = fVar2;
        }
        s.f fVar3 = xVar.f66880y;
        if (c.b.n(fVar3.a())) {
            fVar3.f66772g = jSONObject.optString("PreferenceCenterConfirmText", "");
        }
        fVar3.f66773h = String.valueOf(true);
        xVar.f66880y = fVar3;
        return xVar;
    }

    public x a() {
        return this.f82095u;
    }

    public final void c(@NonNull Context context) {
        if (!c.b.n(this.f82095u.I) && "true".equals(this.f82095u.I)) {
            x xVar = this.f82095u;
            this.f82099y = xVar.I;
            if (!c.b.n(xVar.J) && "true".equals(this.f82095u.J)) {
                x xVar2 = this.f82095u;
                this.f82100z = xVar2.J;
                JSONObject jSONObject = this.f82078d;
                s.c cVar = xVar2.f66873r;
                s.c cVar2 = new s.c();
                m mVar = cVar.f66728a;
                cVar2.f66728a = mVar;
                cVar2.f66730c = f.b(jSONObject, cVar.f66730c, "PcTextColor");
                if (!c.b.n(mVar.f66789b)) {
                    cVar2.f66728a.f66789b = mVar.f66789b;
                }
                if (!c.b.n(cVar.f66729b)) {
                    cVar2.f66729b = cVar.f66729b;
                }
                cVar2.f66732e = f.a("", cVar.f66732e, jSONObject);
                this.B = cVar2;
            }
            JSONObject jSONObject2 = this.f82078d;
            s.c cVar3 = this.f82095u.f66869n;
            s.c cVar4 = new s.c();
            m mVar2 = cVar3.f66728a;
            cVar4.f66728a = mVar2;
            cVar4.f66730c = f.b(jSONObject2, cVar3.f66730c, "PcTextColor");
            if (!c.b.n(mVar2.f66789b)) {
                cVar4.f66728a.f66789b = mVar2.f66789b;
            }
            if (!c.b.n(cVar3.f66729b)) {
                cVar4.f66729b = cVar3.f66729b;
            }
            cVar4.f66732e = f.a("", cVar3.f66732e, jSONObject2);
            this.C = cVar4;
            JSONObject jSONObject3 = this.f82078d;
            s.c cVar5 = this.f82095u.f66868m;
            s.c cVar6 = new s.c();
            m mVar3 = cVar5.f66728a;
            cVar6.f66728a = mVar3;
            cVar6.f66730c = f.b(jSONObject3, cVar5.f66730c, "PcTextColor");
            if (!c.b.n(mVar3.f66789b)) {
                cVar6.f66728a.f66789b = mVar3.f66789b;
            }
            if (!c.b.n(cVar5.f66729b)) {
                cVar6.f66729b = cVar5.f66729b;
            }
            cVar6.f66732e = f.a("", cVar5.f66732e, jSONObject3);
            this.A = cVar6;
            this.I = this.f82095u.L;
        }
        if (c.b.n(this.f82095u.K) || !"true".equals(this.f82095u.K)) {
            return;
        }
        this.F = this.f82095u.K;
        String string = new i.d(context, "OTT_DEFAULT_USER").a().getString("OTT_LAST_GIVEN_CONSENT", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
        h((c.b.n(string) ? 0L : Long.parseLong(string)) != 0 ? this.f82095u.f66871p : this.f82095u.f66872q);
    }

    public void d(@NonNull TextView textView, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        x xVar = this.f82095u;
        if (xVar == null || !xVar.f66864i) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        s.c cVar = this.f82095u.f66867l;
        textView.setTextColor(Color.parseColor(cVar.f66730c));
        String str = cVar.f66728a.f66789b;
        if (str != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
        m mVar = cVar.f66728a;
        String str2 = mVar.f66791d;
        if (!c.b.n(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = mVar.f66790c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        if (c.b.n(mVar.f66788a)) {
            textView.setTypeface(Typeface.create(textView.getTypeface(), style));
        } else {
            textView.setTypeface(Typeface.create(mVar.f66788a, style));
        }
    }

    public void e(@NonNull TextView textView, @NonNull String str, String str2) {
        textView.setVisibility(("true".equals(str) || !c.b.n(str2)) ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(@androidx.annotation.NonNull android.widget.TextView r2, @androidx.annotation.NonNull s.c r3, @androidx.annotation.NonNull o.a r4, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r5) {
        /*
            r1 = this;
            java.lang.String r0 = r4.c()
            boolean r0 = c.b.n(r0)
            if (r0 != 0) goto L16
            java.lang.String r0 = r4.c()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTextColor(r0)
            goto L27
        L16:
            java.lang.String r0 = r3.f66730c
            boolean r0 = c.b.n(r0)
            if (r0 != 0) goto L27
            java.lang.String r0 = r3.f66730c
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTextColor(r0)
        L27:
            int r0 = r4.f55400n
            r2.setTextAlignment(r0)
            java.lang.String r0 = r4.f55401o
            boolean r0 = c.b.n(r0)
            if (r0 != 0) goto L37
            java.lang.String r3 = r4.f55401o
            goto L45
        L37:
            s.m r0 = r3.f66728a
            java.lang.String r0 = r0.f66789b
            boolean r0 = c.b.n(r0)
            if (r0 != 0) goto L4c
            s.m r3 = r3.f66728a
            java.lang.String r3 = r3.f66789b
        L45:
            float r3 = java.lang.Float.parseFloat(r3)
            r2.setTextSize(r3)
        L4c:
            s.m r3 = r4.f66766a
            java.lang.String r4 = r3.f66791d
            boolean r0 = c.b.n(r4)
            if (r0 != 0) goto L62
            if (r5 == 0) goto L62
            android.graphics.Typeface r4 = r5.getOtTypeFaceMap(r4)
            if (r4 == 0) goto L62
            r2.setTypeface(r4)
            return
        L62:
            int r4 = r3.f66790c
            r5 = -1
            if (r4 != r5) goto L71
            android.graphics.Typeface r5 = r2.getTypeface()
            if (r5 == 0) goto L71
            int r4 = r5.getStyle()
        L71:
            java.lang.String r5 = r3.f66788a
            boolean r5 = c.b.n(r5)
            if (r5 != 0) goto L83
            java.lang.String r3 = r3.f66788a
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r4)
        L7f:
            r2.setTypeface(r3)
            return
        L83:
            android.graphics.Typeface r3 = r2.getTypeface()
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r4)
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: w.c.f(android.widget.TextView, s.c, o.a, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    public final void g(@NonNull JSONObject jSONObject) {
        this.f82095u.f66881z.f66780b = jSONObject.optString("CloseText");
        this.f82095u.A.f66800c = jSONObject.optString("PCLogoScreenReader");
        this.f82095u.G.f66792a = jSONObject.optString("PCDSIDCopyAriaLabel");
        this.f82095u.D.f66797e = jSONObject.optString("PCPrivacyLinkActionAriaLabel");
    }

    public final void h(@NonNull s.c cVar) {
        JSONObject jSONObject = this.f82078d;
        s.c cVar2 = new s.c();
        m mVar = cVar.f66728a;
        cVar2.f66728a = mVar;
        cVar2.f66730c = f.b(jSONObject, cVar.f66730c, "PcTextColor");
        if (!c.b.n(mVar.f66789b)) {
            cVar2.f66728a.f66789b = mVar.f66789b;
        }
        if (!c.b.n(cVar.f66729b)) {
            cVar2.f66729b = cVar.f66729b;
        }
        cVar2.f66732e = f.a("", cVar.f66732e, jSONObject);
        this.D = cVar2;
        JSONObject jSONObject2 = this.f82078d;
        s.c cVar3 = this.f82095u.f66870o;
        s.c cVar4 = new s.c();
        m mVar2 = cVar3.f66728a;
        cVar4.f66728a = mVar2;
        cVar4.f66730c = f.b(jSONObject2, cVar3.f66730c, "PcTextColor");
        if (!c.b.n(mVar2.f66789b)) {
            cVar4.f66728a.f66789b = mVar2.f66789b;
        }
        if (!c.b.n(cVar3.f66729b)) {
            cVar4.f66729b = cVar3.f66729b;
        }
        cVar4.f66732e = f.a("", cVar3.f66732e, jSONObject2);
        this.E = cVar4;
    }

    public final void i(@NonNull s.c cVar, @NonNull o.a aVar, @NonNull String str) {
        if (aVar == this.f82097w) {
            String strOptString = c.b.n(cVar.f66732e) ? this.f82078d.optString("AlwaysActiveText", "") : cVar.f66732e;
            aVar.f66768c = this.f82077c.b(cVar.f66730c, this.f82078d.optString(str), "#3860BE", "#3860BE");
            aVar.f66772g = strOptString;
        } else {
            aVar.f66768c = this.f82077c.b(cVar.f66730c, this.f82078d.optString(str), "#696969", "#FFFFFF");
            aVar.f55399m = 0;
        }
        aVar.f55400n = (aVar == this.f82097w && c.b.n(cVar.f66729b)) ? 6 : this.f82077c.a(cVar.f66729b);
        m mVar = cVar.f66728a;
        if (!c.b.n(mVar.f66789b)) {
            aVar.f55401o = mVar.f66789b;
        }
        aVar.f66766a = mVar;
    }

    public final void j(@NonNull s.c cVar, @NonNull s.c cVar2, @NonNull o.a aVar, @NonNull String str) {
        if (aVar == this.f82081g && !this.f82078d.optBoolean("IsIabEnabled") && "".equals(this.f82078d.optString("IabType"))) {
            aVar.f55399m = 8;
        }
        if (aVar == this.f82082h) {
            aVar.f55399m = cVar.f66733f;
        }
        aVar.f66772g = cVar.f66732e;
        aVar.f66768c = this.f82077c.b(cVar2.f66730c, this.f82078d.optString(str), "#696969", "#FFFFFF");
        aVar.f55400n = this.f82077c.a(cVar2.f66729b);
        m mVar = cVar2.f66728a;
        if (!c.b.n(mVar.f66789b)) {
            aVar.f55401o = mVar.f66789b;
        }
        aVar.f66766a = mVar;
    }

    public final void k(@NonNull s.f fVar, @NonNull o.a aVar) {
        m mVar = fVar.f66766a;
        if (!c.b.n(mVar.f66789b)) {
            aVar.f55401o = mVar.f66789b;
        }
        aVar.f66766a = mVar;
        String strB = this.f82077c.b(fVar.c(), this.f82078d.optString("PcButtonTextColor"), "#FFFFFF", "#FFFFFF");
        String strB2 = this.f82077c.b(fVar.f66767b, this.f82078d.optString("PcButtonColor"), "#6CC04A", "#80BE5A");
        if (aVar == this.f82087m) {
            strB = this.f82077c.b(fVar.c(), this.f82078d.optString("PcButtonTextColor"), "#FFFFFF", "#80BE5A");
            strB2 = this.f82077c.b(fVar.f66767b, this.f82078d.optString("PcButtonColor"), "#6CC04A", "#FFFFFF");
        }
        aVar.f66768c = strB;
        aVar.f66767b = strB2;
        aVar.f55402p = fVar;
        if (!c.b.n(fVar.f66769d)) {
            aVar.f66769d = fVar.f66769d;
        }
        aVar.f66772g = fVar.a();
        if (aVar == this.f82087m) {
            aVar.f55399m = 0;
        } else {
            aVar.f55399m = fVar.f66773h.equals(String.valueOf(true)) ? 0 : 8;
        }
    }

    public final void l(@NonNull h hVar, @NonNull o.a aVar, v vVar) {
        String strOptString;
        if (!f.x.v(hVar.f66782d, false)) {
            aVar.f55399m = 8;
            aVar.f55403q = 8;
            aVar.f55404r = 8;
            return;
        }
        if (!f.x.v(hVar.f66781c, false) || c.b.n(hVar.f66784f.a())) {
            String strB = this.f82077c.b(hVar.f66783e, this.f82078d.optString("PcTextColor"), "#FFFFFF", "#696969");
            aVar.f55399m = 0;
            aVar.f55403q = 8;
            aVar.f55404r = 8;
            aVar.f66768c = strB;
            strOptString = this.f82078d.optString("CloseText");
        } else {
            if (f.x.v(hVar.f66784f.f66773h, false)) {
                aVar.f55404r = 0;
                aVar.f55403q = 8;
                aVar.f55399m = 8;
                String str = hVar.f66779a;
                s.f fVar = hVar.f66784f;
                m mVar = fVar.f66766a;
                if (!c.b.n(mVar.f66789b)) {
                    aVar.f55401o = mVar.f66789b;
                }
                aVar.f66766a = mVar;
                String strC = fVar.c();
                if (!c.b.n(strC)) {
                    str = strC;
                }
                aVar.f66768c = this.f82077c.b(str, this.f82078d.optString("PcTextColor"), "#696969", "#FFFFFF");
                aVar.f66767b = fVar.f66767b;
                aVar.f55402p = fVar;
                if (!c.b.n(fVar.f66769d)) {
                    aVar.f66769d = fVar.f66769d;
                }
            } else {
                String strC2 = this.f82077c.c(hVar.f66779a, "PcTextColor", this.f82078d);
                if (vVar != null && !c.b.n(vVar.f66839b)) {
                    strC2 = vVar.f66839b;
                }
                if (!c.b.n(strC2)) {
                    aVar.f66768c = strC2;
                }
                aVar.f55403q = 0;
                aVar.f55404r = 8;
                aVar.f55399m = 8;
            }
            strOptString = hVar.f66784f.a();
        }
        aVar.f66772g = strOptString;
    }

    public boolean m(@NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull Context context, int i11) {
        try {
            JSONObject preferenceCenterData = oTPublishersHeadlessSDK.getPreferenceCenterData();
            this.f82078d = preferenceCenterData;
            int i12 = 0;
            if (preferenceCenterData == null) {
                return false;
            }
            this.f82077c = new a(i11);
            j.v(preferenceCenterData, false);
            b0 b0Var = new b0(context);
            x xVarB = b0Var.b(i11);
            this.f82095u = xVarB;
            this.f82095u = b(this.f82078d, xVarB);
            this.f82096v = b0Var.f66722a.d();
            this.f82075a = new o.a();
            this.f82076b = new o.a();
            this.f82079e = new o.a();
            this.f82080f = new o.a();
            this.f82081g = new o.a();
            this.f82082h = new o.a();
            this.f82083i = new o.a();
            this.f82084j = new o.a();
            this.f82085k = new o.a();
            this.f82086l = new o.a();
            this.f82087m = new o.a();
            this.f82088n = new o.a();
            this.f82097w = new o.a();
            this.f82098x = new o.a();
            this.H = this.f82078d.optString("BConsentText");
            o(this.f82095u.f66866k, this.f82075a, "PcTextColor");
            o(this.f82095u.f66867l, this.f82076b, "PcTextColor");
            o oVar = this.f82095u.D;
            String string = this.f82078d.getString("PcLinksTextColor");
            o.a aVar = this.f82079e;
            s.c cVar = oVar.f66793a;
            o(cVar, aVar, "PcLinksTextColor");
            if (!c.b.n(cVar.f66730c)) {
                string = cVar.f66730c;
            }
            aVar.f66768c = string;
            aVar.f55399m = f.x.v(oVar.f66796d, false) ? 0 : 8;
            o(this.f82095u.f66877v, this.f82080f, "PcTextColor");
            x xVar = this.f82095u;
            j(xVar.E.f66793a, xVar.f66875t, this.f82081g, "PcTextColor");
            x xVar2 = this.f82095u;
            j(xVar2.F.f66793a, xVar2.f66875t, this.f82082h, "PcTextColor");
            p pVar = this.f82095u.A;
            o.a aVar2 = this.f82083i;
            aVar2.f66772g = (pVar.a() == null || pVar.a().equals("")) ? null : pVar.a();
            if (!pVar.b()) {
                i12 = 8;
            }
            aVar2.f55399m = i12;
            o(this.f82095u.f66874s, this.f82084j, "PcTextColor");
            k(this.f82095u.f66878w, this.f82085k);
            k(this.f82095u.f66879x, this.f82086l);
            k(this.f82095u.f66880y, this.f82087m);
            if (this.f82078d.has("LegIntSettings") && !this.f82078d.isNull("LegIntSettings")) {
                this.f82089o = this.f82078d.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            this.f82090p = f.x.i(this.f82078d);
            x xVar3 = this.f82095u;
            this.f82091q = xVar3.D.f66794b;
            this.f82092r = this.f82077c.b(xVar3.f66856a, this.f82078d.optString("PcBackgroundColor"), "#FFFFFF", "#2F2F2F");
            this.f82093s = this.f82077c.c(this.f82095u.f66862g, "PcTextColor", this.f82078d);
            this.f82077c.c("", "PcTextColor", this.f82078d);
            this.f82094t = this.f82077c.b(this.f82095u.f66857b, "", "#E8E8E8", "#555555");
            x xVar4 = this.f82095u;
            this.G = xVar4.f66863h;
            l(xVar4.f66881z, this.f82088n, this.f82096v);
            i(this.f82095u.f66876u, this.f82097w, "PcLinksTextColor");
            i(this.f82095u.f66875t, this.f82098x, "PcTextColor");
            c(context);
            g(this.f82078d);
            this.J = this.f82095u.f66865j;
            return true;
        } catch (JSONException e11) {
            OTLogger.a(6, "PC Config", "Error in ui property object, error message = " + e11.getMessage());
            return true;
        }
    }

    public JSONArray n() {
        return this.f82090p;
    }

    public final void o(@NonNull s.c cVar, @NonNull o.a aVar, @NonNull String str) {
        if (!cVar.a() || c.b.n(cVar.f66732e)) {
            aVar.f55399m = 8;
            return;
        }
        aVar.f66772g = cVar.f66732e;
        aVar.f55399m = 0;
        String strB = this.f82077c.b(cVar.f66730c, this.f82078d.optString(str), "#696969", "#FFFFFF");
        if (aVar == this.f82079e) {
            strB = this.f82077c.b(cVar.f66730c, this.f82078d.optString(str), "#3860BE", "#3860BE");
        }
        aVar.f66768c = strB;
        aVar.f55400n = this.f82077c.a(cVar.f66729b);
        m mVar = cVar.f66728a;
        if (!c.b.n(mVar.f66789b)) {
            aVar.f55401o = mVar.f66789b;
        }
        aVar.f66766a = mVar;
    }
}
