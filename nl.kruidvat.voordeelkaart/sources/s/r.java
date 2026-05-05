package s;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f66808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f66809c;

    public r(@NonNull Context context) {
        String string;
        this.f66809c = context;
        try {
            string = new i.d(context, "OTT_DEFAULT_USER").a().getString("OT_MOBILE_DATA", "");
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e11.getMessage());
        }
        JSONObject jSONObject = !c.b.n(string) ? new JSONObject(string) : new JSONObject();
        this.f66808b = jSONObject;
        this.f66807a = 22;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static s.c b(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            s.c r0 = new s.c
            r0.<init>()
            java.lang.String r1 = "alwaysActiveLabelColor"
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "alwaysActiveLabelColorDark"
            java.lang.String r2 = r5.optString(r2)
            r3 = 11
            java.lang.String r4 = ""
            if (r6 != r3) goto L20
            boolean r6 = c.b.n(r2)
            if (r6 == 0) goto L1e
            goto L26
        L1e:
            r1 = r2
            goto L27
        L20:
            boolean r6 = c.b.n(r1)
            if (r6 == 0) goto L27
        L26:
            r1 = r4
        L27:
            r0.f66730c = r1
            java.lang.String r6 = "alwaysActiveLabelText"
            boolean r1 = r5.has(r6)
            if (r1 == 0) goto L37
            java.lang.String r6 = r5.getString(r6)
            r0.f66732e = r6
        L37:
            s.m r6 = new s.m
            r6.<init>()
            java.lang.String r1 = "alwaysActiveLabelFontSize"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L4a
            java.lang.String r5 = r5.getString(r1)
            r6.f66789b = r5
        L4a:
            r0.f66728a = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.b(org.json.JSONObject, int):s.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static s.c c(@androidx.annotation.NonNull org.json.JSONObject r4, int r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            s.c r0 = new s.c
            r0.<init>()
            java.lang.String r1 = "titleTextAlign"
            boolean r2 = r4.has(r1)
            if (r2 == 0) goto L17
            java.lang.String r1 = r4.getString(r1)
            java.lang.String r1 = o.j.e(r1)
            r0.f66729b = r1
        L17:
            r0.f66732e = r6
            java.lang.String r6 = "textColor"
            java.lang.String r6 = r4.optString(r6)
            java.lang.String r1 = "textColorDark"
            java.lang.String r1 = r4.optString(r1)
            r2 = 11
            java.lang.String r3 = ""
            if (r5 != r2) goto L34
            boolean r5 = c.b.n(r1)
            if (r5 == 0) goto L32
            goto L3a
        L32:
            r6 = r1
            goto L3b
        L34:
            boolean r5 = c.b.n(r6)
            if (r5 == 0) goto L3b
        L3a:
            r6 = r3
        L3b:
            r0.f66730c = r6
            s.m r5 = new s.m
            r5.<init>()
            java.lang.String r6 = "titleFontSize"
            boolean r1 = r4.has(r6)
            if (r1 == 0) goto L50
            java.lang.String r4 = r4.getString(r6)
            r5.f66789b = r4
        L50:
            r0.f66728a = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.c(org.json.JSONObject, int, java.lang.String):s.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static s.c d(@androidx.annotation.NonNull org.json.JSONObject r2, int r3, @androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.NonNull java.lang.String r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            s.c r0 = new s.c
            r0.<init>()
            java.lang.String r4 = r2.optString(r4)
            java.lang.String r5 = r2.optString(r5)
            r1 = 11
            if (r3 != r1) goto L1a
            boolean r3 = c.b.n(r5)
            if (r3 == 0) goto L18
            goto L20
        L18:
            r4 = r5
            goto L22
        L1a:
            boolean r3 = c.b.n(r4)
            if (r3 == 0) goto L22
        L20:
            java.lang.String r4 = ""
        L22:
            r0.f66730c = r4
            s.m r3 = new s.m
            r3.<init>()
            boolean r4 = r2.has(r6)
            if (r4 == 0) goto L35
            java.lang.String r2 = r2.getString(r6)
            r3.f66789b = r2
        L35:
            r0.f66728a = r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.d(org.json.JSONObject, int, java.lang.String, java.lang.String, java.lang.String):s.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static s.c e(@androidx.annotation.NonNull org.json.JSONObject r3, @androidx.annotation.NonNull org.json.JSONObject r4, int r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            s.c r0 = new s.c
            r0.<init>()
            java.lang.String r1 = "titleTextAlign"
            boolean r2 = r3.has(r1)
            if (r2 == 0) goto L17
            java.lang.String r1 = r3.getString(r1)
            java.lang.String r1 = o.j.e(r1)
            r0.f66729b = r1
        L17:
            boolean r1 = r4.has(r6)
            if (r1 == 0) goto L23
            java.lang.String r4 = r4.getString(r6)
            r0.f66732e = r4
        L23:
            java.lang.String r4 = "titleTextColor"
            java.lang.String r4 = r3.optString(r4)
            java.lang.String r6 = "titleTextColorDark"
            java.lang.String r6 = r3.optString(r6)
            r1 = 11
            if (r5 != r1) goto L3c
            boolean r4 = c.b.n(r6)
            if (r4 == 0) goto L3a
            goto L42
        L3a:
            r4 = r6
            goto L44
        L3c:
            boolean r5 = c.b.n(r4)
            if (r5 == 0) goto L44
        L42:
            java.lang.String r4 = ""
        L44:
            r0.f66730c = r4
            s.m r4 = new s.m
            r4.<init>()
            java.lang.String r5 = "titleFontSize"
            boolean r6 = r3.has(r5)
            if (r6 == 0) goto L59
            java.lang.String r3 = r3.getString(r5)
            r4.f66789b = r3
        L59:
            r0.f66728a = r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.e(org.json.JSONObject, org.json.JSONObject, int, java.lang.String):s.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static s.o f(org.json.JSONObject r5, int r6, boolean r7) {
        /*
            s.o r0 = new s.o
            r0.<init>()
            java.lang.String r1 = "url"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L13
            java.lang.String r1 = r5.getString(r1)
            r0.f66794b = r1
        L13:
            java.lang.String r1 = "show"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L25
            boolean r2 = r5.getBoolean(r1)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r0.f66796d = r2
        L25:
            s.c r2 = new s.c
            r2.<init>()
            java.lang.String r3 = "text"
            boolean r4 = r5.has(r3)
            if (r4 == 0) goto L3a
            if (r7 == 0) goto L3a
            java.lang.String r7 = r5.getString(r3)
            r2.f66732e = r7
        L3a:
            java.lang.String r7 = "textAlign"
            boolean r3 = r5.has(r7)
            if (r3 == 0) goto L4c
            java.lang.String r7 = r5.getString(r7)
            java.lang.String r7 = o.j.e(r7)
            r2.f66729b = r7
        L4c:
            boolean r7 = r5.has(r1)
            if (r7 == 0) goto L58
            java.lang.String r7 = r5.getString(r1)
            r2.f66731d = r7
        L58:
            java.lang.String r7 = "textColor"
            java.lang.String r7 = r5.optString(r7)
            java.lang.String r1 = "textColorDark"
            java.lang.String r1 = r5.optString(r1)
            r3 = 11
            if (r6 != r3) goto L71
            boolean r6 = c.b.n(r1)
            if (r6 == 0) goto L6f
            goto L77
        L6f:
            r7 = r1
            goto L79
        L71:
            boolean r6 = c.b.n(r7)
            if (r6 == 0) goto L79
        L77:
            java.lang.String r7 = ""
        L79:
            r2.f66730c = r7
            s.m r5 = s.i.c(r5)
            r2.f66728a = r5
            r0.f66793a = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.f(org.json.JSONObject, int, boolean):s.o");
    }

    @NonNull
    public static p g(@NonNull JSONObject jSONObject) {
        p pVar = new p();
        if (jSONObject.has("show")) {
            pVar.f66798a = jSONObject.getString("show");
        }
        if (jSONObject.has("url")) {
            pVar.f66799b = jSONObject.getString("url");
        }
        return pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static s.h i(@androidx.annotation.NonNull org.json.JSONObject r6, int r7) {
        /*
            s.h r0 = new s.h
            r0.<init>()
            java.lang.String r1 = "show"
            boolean r2 = r6.has(r1)
            if (r2 == 0) goto L13
            java.lang.String r1 = r6.getString(r1)
            r0.f66782d = r1
        L13:
            java.lang.String r1 = "showText"
            boolean r2 = r6.has(r1)
            if (r2 == 0) goto L21
            java.lang.String r1 = r6.getString(r1)
            r0.f66781c = r1
        L21:
            java.lang.String r1 = "textColor"
            java.lang.String r1 = r6.optString(r1)
            java.lang.String r2 = "textColorDark"
            java.lang.String r2 = r6.optString(r2)
            java.lang.String r3 = ""
            r4 = 11
            if (r7 != r4) goto L3c
            boolean r1 = c.b.n(r2)
            if (r1 == 0) goto L3a
            goto L42
        L3a:
            r1 = r2
            goto L43
        L3c:
            boolean r2 = c.b.n(r1)
            if (r2 == 0) goto L43
        L42:
            r1 = r3
        L43:
            r0.f66779a = r1
            r0.f66783e = r1
            s.f r1 = new s.f
            r1.<init>()
            java.lang.String r2 = "color"
            java.lang.String r2 = r6.optString(r2)
            java.lang.String r5 = "colorDark"
            java.lang.String r5 = r6.optString(r5)
            if (r7 != r4) goto L63
            boolean r7 = c.b.n(r5)
            if (r7 == 0) goto L61
            goto L6b
        L61:
            r3 = r5
            goto L6b
        L63:
            boolean r7 = c.b.n(r2)
            if (r7 == 0) goto L6a
            goto L6b
        L6a:
            r3 = r2
        L6b:
            r1.f66767b = r3
            s.m r7 = new s.m
            r7.<init>()
            java.lang.String r2 = "fontSize"
            boolean r3 = r6.has(r2)
            if (r3 == 0) goto L80
            java.lang.String r2 = r6.getString(r2)
            r7.f66789b = r2
        L80:
            r1.f66766a = r7
            java.lang.String r7 = "borderRadius"
            boolean r2 = r6.has(r7)
            if (r2 == 0) goto L90
            java.lang.String r7 = r6.getString(r7)
            r1.f66771f = r7
        L90:
            java.lang.String r7 = "showAsLink"
            boolean r2 = r6.has(r7)
            if (r2 == 0) goto La4
            boolean r7 = r6.getBoolean(r7)
            r7 = r7 ^ 1
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r1.f66773h = r7
        La4:
            java.lang.String r7 = "text"
            boolean r2 = r6.has(r7)
            if (r2 == 0) goto Lb2
            java.lang.String r6 = r6.getString(r7)
            r1.f66772g = r6
        Lb2:
            r0.f66784f = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.i(org.json.JSONObject, int):s.h");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static s.c l(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            s.c r0 = new s.c
            r0.<init>()
            java.lang.String r1 = "titleTextAlign"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L17
            java.lang.String r1 = r5.getString(r1)
            java.lang.String r1 = o.j.e(r1)
            r0.f66729b = r1
        L17:
            java.lang.String r1 = "titleText"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L25
            java.lang.String r1 = r5.getString(r1)
            r0.f66732e = r1
        L25:
            java.lang.String r1 = "titleTextColor"
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "titleTextColorDark"
            java.lang.String r2 = r5.optString(r2)
            r3 = 11
            java.lang.String r4 = ""
            if (r6 != r3) goto L40
            boolean r6 = c.b.n(r2)
            if (r6 == 0) goto L3e
            goto L46
        L3e:
            r1 = r2
            goto L47
        L40:
            boolean r6 = c.b.n(r1)
            if (r6 == 0) goto L47
        L46:
            r1 = r4
        L47:
            r0.f66730c = r1
            s.m r6 = new s.m
            r6.<init>()
            java.lang.String r1 = "titleFontSize"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L5c
            java.lang.String r5 = r5.getString(r1)
            r6.f66789b = r5
        L5c:
            r0.f66728a = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.l(org.json.JSONObject, int):s.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static s.c m(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            s.c r0 = new s.c
            r0.<init>()
            java.lang.String r1 = "titleTextColor"
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "titleTextColorDark"
            java.lang.String r2 = r5.optString(r2)
            r3 = 11
            java.lang.String r4 = ""
            if (r6 != r3) goto L20
            boolean r6 = c.b.n(r2)
            if (r6 == 0) goto L1e
            goto L26
        L1e:
            r1 = r2
            goto L27
        L20:
            boolean r6 = c.b.n(r1)
            if (r6 == 0) goto L27
        L26:
            r1 = r4
        L27:
            r0.f66730c = r1
            java.lang.String r6 = "titleShow"
            boolean r1 = r5.has(r6)
            if (r1 == 0) goto L37
            java.lang.String r6 = r5.getString(r6)
            r0.f66731d = r6
        L37:
            s.m r6 = new s.m
            r6.<init>()
            java.lang.String r1 = "titleFontSize"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L4a
            java.lang.String r5 = r5.getString(r1)
            r6.f66789b = r5
        L4a:
            r0.f66728a = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.m(org.json.JSONObject, int):s.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static s.a n(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            s.a r0 = new s.a
            r0.<init>()
            java.lang.String r1 = "textColor"
            boolean r2 = r5.has(r1)
            r3 = 11
            java.lang.String r4 = ""
            if (r2 == 0) goto L35
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "textColorDark"
            java.lang.String r2 = r5.optString(r2)
            if (r6 != r3) goto L26
            boolean r1 = c.b.n(r2)
            if (r1 == 0) goto L24
            goto L2c
        L24:
            r1 = r2
            goto L2d
        L26:
            boolean r2 = c.b.n(r1)
            if (r2 == 0) goto L2d
        L2c:
            r1 = r4
        L2d:
            r0.f66705b = r1
            r0.f66706c = r1
            r0.f66707d = r1
            r0.f66709f = r1
        L35:
            java.lang.String r1 = "backgroundColorDark"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L5c
            java.lang.String r2 = "backgroundColor"
            java.lang.String r2 = r5.optString(r2)
            java.lang.String r5 = r5.optString(r1)
            if (r6 != r3) goto L52
            boolean r6 = c.b.n(r5)
            if (r6 == 0) goto L50
            goto L5a
        L50:
            r4 = r5
            goto L5a
        L52:
            boolean r5 = c.b.n(r2)
            if (r5 == 0) goto L59
            goto L5a
        L59:
            r4 = r2
        L5a:
            r0.f66704a = r4
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.n(org.json.JSONObject, int):s.a");
    }

    @NonNull
    public JSONObject a() {
        return this.f66808b.has("preferenceCenterData") ? this.f66808b.getJSONObject("preferenceCenterData") : new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s.x h(int r24) {
        /*
            Method dump skipped, instruction units count: 1674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.h(int):s.x");
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s.u j() {
        /*
            Method dump skipped, instruction units count: 819
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.j():s.u");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s.d0 k(int r21) {
        /*
            Method dump skipped, instruction units count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.r.k(int):s.d0");
    }

    public r(@NonNull Context context, int i11) {
        String string;
        this.f66809c = context;
        try {
            string = new i.d(context, "OTT_DEFAULT_USER").a().getString("OT_MOBILE_DATA", "");
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e11.getMessage());
        }
        JSONObject jSONObject = !c.b.n(string) ? new JSONObject(string) : new JSONObject();
        this.f66808b = jSONObject;
        this.f66807a = i11;
    }
}
