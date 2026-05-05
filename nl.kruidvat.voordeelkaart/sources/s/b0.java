package s;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f66722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f66723b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f66726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f66727f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f66725d = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f66724c = new e();

    public b0(@NonNull Context context) {
        this.f66722a = new g(context);
        this.f66723b = new r(context);
        this.f66726e = new b(context);
        this.f66727f = new d(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0268  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s.s a() {
        /*
            Method dump skipped, instruction units count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b0.a():s.s");
    }

    @NonNull
    public x b(int i11) {
        x xVar;
        g gVar = this.f66722a;
        JSONObject jSONObjectA = gVar.a();
        JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_PREFERENCE_CENTER_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_PREFERENCE_CENTER_THEME);
        if (jSONObject != null) {
            xVar = new x();
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                xVar.f66856a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                xVar.f66857b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                xVar.f66858c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                xVar.f66859d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                xVar.f66860e = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR)) {
                xVar.f66862g = jSONObject.getString(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC)) {
                p pVar = new p();
                pVar.f66798a = String.valueOf(jSONObject.getBoolean(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC));
                xVar.A = pVar;
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_TITLE)) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                    xVar.f66866k = gVar.g(jSONObject3);
                    xVar.f66874s = gVar.g(jSONObject3);
                    xVar.f66877v = gVar.g(jSONObject3);
                    xVar.f66868m = gVar.g(jSONObject3);
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_DESCRIPTION);
                    xVar.f66867l = gVar.g(jSONObject4);
                    xVar.f66873r = gVar.g(jSONObject4);
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_PURPOSE_TITLE)) {
                JSONObject jSONObject5 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_PURPOSE_TITLE);
                xVar.f66875t = gVar.g(jSONObject5);
                xVar.f66869n = gVar.g(jSONObject5);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS)) {
                xVar.f66876u = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject6 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR)) {
                    String string = jSONObject6.getString(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR);
                    h hVar = new h();
                    hVar.f66783e = string;
                    xVar.f66881z = hVar;
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                    JSONObject jSONObject7 = jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                    h hVar2 = xVar.f66881z;
                    f fVarB = gVar.b(jSONObject7);
                    if (!c.b.n(fVarB.f66767b)) {
                        fVarB.f66773h = "true";
                        hVar2.f66784f = fVarB;
                        xVar.f66881z = hVar2;
                    }
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                    xVar.C = jSONObject6.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                    xVar.f66878w = gVar.b(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL));
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                    xVar.f66879x = gVar.b(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL));
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CONFIRM_CHOICE)) {
                    xVar.f66880y = gVar.b(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_CONFIRM_CHOICE));
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject8 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject8.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                    xVar.D = gVar.e(jSONObject8.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK));
                }
                if (jSONObject8.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    xVar.E = gVar.e(jSONObject8.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                }
            }
        } else {
            xVar = null;
        }
        x xVarH = this.f66723b.h(i11);
        j jVar = this.f66725d;
        v vVarD = this.f66722a.d();
        jVar.getClass();
        if (xVar == null) {
            if (vVarD != null && !c.b.n(vVarD.f66839b)) {
                String str = vVarD.f66839b;
                if (xVarH == null) {
                    return null;
                }
                o oVar = xVarH.D;
                c cVar = oVar.f66793a;
                cVar.f66730c = str;
                oVar.f66793a = cVar;
                xVarH.D = oVar;
            }
            return xVarH;
        }
        if (xVarH != null) {
            String strA = j.a(xVar.f66856a, xVarH.f66856a);
            if (strA != null && !c.b.n(strA)) {
                xVar.f66856a = strA;
            }
            String strA2 = j.a(xVar.f66863h, xVarH.f66863h);
            if (strA2 != null && !c.b.n(strA2)) {
                xVar.f66863h = strA2;
            }
            String strA3 = j.a(xVar.f66862g, xVarH.f66862g);
            if (strA3 != null && !c.b.n(strA3)) {
                xVar.f66862g = strA3;
            }
            xVar.f66864i = xVarH.f66864i;
            xVar.f66866k = j.m(xVar.f66866k, xVarH.f66866k);
            xVar.f66868m = j.m(xVar.f66868m, xVarH.f66868m);
            xVar.f66872q = j.m(xVar.f66872q, xVarH.f66872q);
            xVar.f66870o = j.m(xVar.f66870o, xVarH.f66870o);
            xVar.f66871p = j.m(xVar.f66871p, xVarH.f66871p);
            xVar.K = j.a(xVar.K, xVarH.K);
            xVar.f66867l = j.m(xVar.f66867l, xVarH.f66867l);
            xVar.f66873r = j.m(xVar.f66873r, xVarH.f66873r);
            xVar.f66874s = j.m(xVar.f66874s, xVarH.f66874s);
            xVar.f66877v = j.m(xVar.f66877v, xVarH.f66877v);
            xVar.f66869n = j.m(xVar.f66869n, xVarH.f66869n);
            xVar.I = j.a(xVar.I, xVarH.I);
            xVar.J = j.a(xVar.J, xVarH.J);
            o oVarH = j.h(xVar.D, xVarH.D, vVarD);
            oVarH.f66796d = xVarH.D.f66796d;
            xVar.D = oVarH;
            xVar.E = j.g(xVar.E, xVarH.E);
            o oVarG = j.g(xVar.F, xVarH.F);
            c cVar2 = xVarH.F.f66793a;
            String str2 = cVar2.f66732e;
            if (str2 != null) {
                oVarG.f66793a.f66732e = str2;
            }
            oVarG.f66793a.f66733f = cVar2.f66733f;
            xVar.F = oVarG;
            xVar.f66865j = xVarH.f66865j;
            xVar.f66878w = j.l(xVar.f66878w, xVarH.f66878w);
            xVar.f66879x = j.l(xVar.f66879x, xVarH.f66879x);
            xVar.f66880y = j.l(xVar.f66880y, xVarH.f66880y);
            xVar.f66881z = j.e(xVar.f66881z, xVarH.f66881z);
            c cVarK = j.k(xVar.f66876u, xVarH.f66876u);
            if (!c.b.n(xVarH.f66876u.f66732e)) {
                cVarK.f66732e = xVarH.f66876u.f66732e;
            }
            xVar.f66876u = cVarK;
            xVar.f66875t = j.k(xVar.f66875t, xVarH.f66875t);
            xVar.A = j.i(xVar.A, xVarH.A);
            String strA4 = j.a(xVar.f66858c, xVarH.f66858c);
            if (strA4 != null && !c.b.n(strA4)) {
                xVar.f66858c = strA4;
            }
            String strA5 = j.a(xVar.f66859d, xVarH.f66859d);
            if (strA5 != null && !c.b.n(strA5)) {
                xVar.f66859d = strA5;
            }
            String strA6 = j.a(xVar.f66857b, xVarH.f66857b);
            if (strA6 != null && !c.b.n(strA6)) {
                xVar.f66857b = strA6;
            }
        }
        return xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01da  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s.a0 c(f.c0 r18, int r19) {
        /*
            Method dump skipped, instruction units count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b0.c(f.c0, int):s.a0");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s.w d() {
        /*
            Method dump skipped, instruction units count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b0.d():s.w");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x019a  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s.z e(int r18) {
        /*
            Method dump skipped, instruction units count: 828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b0.e(int):s.z");
    }

    @NonNull
    public c0 f() {
        g gVar = this.f66722a;
        JSONObject jSONObjectA = gVar.a();
        c0 c0Var = null;
        JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_VENDOR_DETAILS_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_VENDOR_DETAILS_THEME);
        if (jSONObject != null) {
            c0Var = new c0();
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                c0Var.f66734a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                c0Var.f66735b = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                c0Var.f66736c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                c0Var.f66737d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                c0Var.f66744k = jSONObject.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TITLE)) {
                c0Var.f66738e = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_DETAILS_SUMMARY)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_DETAILS_SUMMARY);
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_TITLE)) {
                    c0Var.f66739f = gVar.g(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_TITLE));
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
                    c0Var.f66740g = gVar.g(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_DESCRIPTION));
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_CONSENT_TITLE)) {
                c0Var.f66741h = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_CONSENT_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE)) {
                c0Var.f66742i = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_PRIVACY_NOTICE_BUTTON)) {
                    c0Var.f66743j = gVar.e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_PRIVACY_NOTICE_BUTTON));
                }
            }
        }
        r rVar = this.f66723b;
        rVar.getClass();
        k kVar = new k();
        c0 c0Var2 = new c0();
        JSONObject jSONObjectA2 = rVar.a();
        if (jSONObjectA2.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject4 = jSONObjectA2.getJSONObject(OTVendorListMode.GENERAL);
            c0Var2.f66734a = kVar.a(rVar.f66807a, jSONObject4.optString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR), jSONObject4.optString("backgroundColorDark"));
            String strA = kVar.a(rVar.f66807a, jSONObject4.optString("toggleActiveColor"), jSONObject4.optString("toggleActiveColorDark"));
            String strA2 = kVar.a(rVar.f66807a, jSONObject4.optString("toggleInactiveColor"), jSONObject4.optString("toggleInactiveColorDark"));
            c0Var2.f66735b = strA;
            c0Var2.f66736c = strA2;
        }
        if (jSONObjectA2.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject5 = jSONObjectA2.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject5.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_DESCRIPTION);
                c cVarD = r.d(jSONObject6, rVar.f66807a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                c0Var2.f66740g = cVarD;
                c0Var2.f66739f = cVarD;
                c0Var2.f66741h = cVarD;
                c0Var2.f66742i = cVarD;
                c0Var2.f66744k = kVar.a(rVar.f66807a, jSONObject6.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), jSONObject6.optString("textColorDark"));
            }
        }
        JSONObject jSONObjectB = kVar.b(jSONObjectA2, OTUXParamsKeys.OT_UX_LINKS, OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
        if (jSONObjectB != null) {
            c0Var2.f66743j = r.f(jSONObjectB, rVar.f66807a, false);
        }
        JSONObject jSONObjectB2 = kVar.b(jSONObjectA2, OTUXParamsKeys.OT_UX_SUMMARY, OTUXParamsKeys.OT_UX_TITLE);
        c cVar = new c();
        if (jSONObjectB2 != null) {
            m mVar = new m();
            if (jSONObjectB2.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
                mVar.f66789b = jSONObjectB2.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
            }
            cVar.f66728a = mVar;
        }
        if (jSONObjectA2.has("purposeListItem")) {
            JSONObject jSONObject7 = jSONObjectA2.getJSONObject("purposeListItem");
            cVar.f66730c = kVar.a(rVar.f66807a, jSONObject7.optString("titleTextColor"), jSONObject7.optString("titleTextColorDark"));
        }
        c0Var2.f66738e = cVar;
        j jVar = this.f66725d;
        v vVarD = this.f66722a.d();
        jVar.getClass();
        if (c0Var == null) {
            if (vVarD != null && !c.b.n(vVarD.f66839b)) {
                String str = vVarD.f66839b;
                o oVar = c0Var2.f66743j;
                c cVar2 = oVar.f66793a;
                cVar2.f66730c = str;
                oVar.f66793a = cVar2;
                c0Var2.f66743j = oVar;
            }
            return c0Var2;
        }
        String strA3 = j.a(c0Var.f66734a, c0Var2.f66734a);
        if (strA3 != null && !c.b.n(strA3)) {
            c0Var.f66734a = strA3;
        }
        String strA4 = j.a(c0Var.f66744k, c0Var2.f66744k);
        if (strA4 != null && !c.b.n(strA4)) {
            c0Var.f66744k = strA4;
        }
        String strA5 = j.a(c0Var.f66735b, c0Var2.f66735b);
        if (strA5 != null && !c.b.n(strA5)) {
            c0Var.f66735b = strA5;
        }
        String strA6 = j.a(c0Var.f66736c, c0Var2.f66736c);
        if (strA6 != null && !c.b.n(strA6)) {
            c0Var.f66736c = strA6;
        }
        c0Var.f66738e = j.m(c0Var.f66738e, c0Var2.f66738e);
        c0Var.f66739f = j.m(c0Var.f66739f, c0Var2.f66740g);
        c0Var.f66740g = j.m(c0Var.f66740g, c0Var2.f66740g);
        c0Var.f66743j = j.h(c0Var.f66743j, c0Var2.f66743j, vVarD);
        c0Var.f66741h = j.m(c0Var.f66741h, c0Var2.f66741h);
        c0Var.f66742i = j.m(c0Var.f66742i, c0Var2.f66742i);
        return c0Var;
    }

    public d0 g(int i11) {
        d0 d0Var;
        g gVar = this.f66722a;
        JSONObject jSONObjectA = gVar.a();
        y yVar = null;
        JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_VENDOR_LIST_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_VENDOR_LIST_THEME);
        if (jSONObject != null) {
            d0Var = new d0();
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                d0Var.f66746a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                d0Var.f66747b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON)) {
                d0Var.f66751f = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF)) {
                d0Var.f66752g = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_SELECTION_COLOR)) {
                d0Var.f66753h = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_SELECTION_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                d0Var.f66748c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                d0Var.f66749d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                d0Var.f66750e = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR)) {
                d0Var.f66754i = jSONObject.getString(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                d0Var.f66759n = g.f(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_NAVIGATION_TEXT)) {
                d0Var.f66755j = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_NAVIGATION_TEXT));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TITLE)) {
                d0Var.f66756k = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT)) {
                d0Var.f66757l = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_ITEM_TITLE_TEXT)) {
                d0Var.f66758m = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_ITEM_TITLE_TEXT));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                    d0Var.f66762q = jSONObject2.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_VL_CONFIRM_CHOICE)) {
                    d0Var.f66760o = gVar.b(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_VL_CONFIRM_CHOICE));
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON)) {
                    d0Var.f66761p = gVar.b(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON));
                }
            }
        } else {
            d0Var = null;
        }
        JSONObject jSONObjectA2 = gVar.a();
        JSONObject jSONObject3 = (jSONObjectA2 == null || !jSONObjectA2.has("pageHeader")) ? null : jSONObjectA2.getJSONObject("pageHeader");
        if (jSONObject3 != null) {
            yVar = new y();
            c cVar = new c();
            cVar.f66728a = g.c(jSONObject3);
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                cVar.f66730c = jSONObject3.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            }
            yVar.f66882a = cVar;
        }
        if (yVar != null) {
            (d0Var == null ? new d0() : d0Var).f66763r = yVar;
        }
        d0 d0VarK = this.f66723b.k(i11);
        this.f66725d.getClass();
        if (d0Var == null) {
            return d0VarK;
        }
        if (d0VarK != null) {
            String strA = j.a(d0Var.f66762q, d0VarK.f66762q);
            if (strA != null && !c.b.n(strA)) {
                d0Var.f66762q = strA;
            }
            String strA2 = j.a(d0Var.f66746a, d0VarK.f66746a);
            if (strA2 != null && !c.b.n(strA2)) {
                d0Var.f66746a = strA2;
            }
            String strA3 = j.a(d0Var.f66754i, d0VarK.f66754i);
            if (strA3 != null && !c.b.n(strA3)) {
                d0Var.f66754i = strA3;
            }
            d0Var.f66756k = j.m(d0Var.f66756k, d0VarK.f66756k);
            d0Var.f66755j = j.m(d0Var.f66755j, d0VarK.f66755j);
            d0Var.f66758m = j.k(d0Var.f66758m, d0VarK.f66758m);
            String strA4 = j.a(d0Var.f66753h, d0VarK.f66753h);
            Objects.requireNonNull(strA4);
            d0Var.f66753h = strA4;
            d0Var.f66759n = j.b(d0Var.f66759n, d0VarK.f66759n);
            d0Var.f66760o = j.l(d0Var.f66760o, d0VarK.f66760o);
            d0Var.f66761p = j.l(d0Var.f66761p, d0VarK.f66761p);
            String strA5 = j.a(d0Var.f66751f, d0VarK.f66751f);
            Objects.requireNonNull(strA5);
            d0Var.f66751f = strA5;
            String strA6 = j.a(d0Var.f66752g, d0VarK.f66752g);
            Objects.requireNonNull(strA6);
            d0Var.f66752g = strA6;
            d0Var.f66757l = j.m(d0Var.f66757l, d0VarK.f66757l);
            String strA7 = j.a(d0Var.f66748c, d0VarK.f66748c);
            if (strA7 != null && !c.b.n(strA7)) {
                d0Var.f66748c = strA7;
            }
            String strA8 = j.a(d0Var.f66749d, d0VarK.f66749d);
            if (strA8 != null && !c.b.n(strA8)) {
                d0Var.f66749d = strA8;
            }
        }
        return d0Var;
    }

    public b0(@NonNull Context context, int i11) {
        this.f66722a = new g(context);
        this.f66723b = new r(context, i11);
    }
}
