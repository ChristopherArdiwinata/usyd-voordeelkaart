package s;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i {
    @NonNull
    public static m c(@NonNull JSONObject jSONObject) {
        m mVar = new m();
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
            mVar.f66789b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        return mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s.c a(@androidx.annotation.NonNull org.json.JSONObject r4, int r5, java.lang.String r6) {
        /*
            r3 = this;
            s.c r0 = new s.c
            r0.<init>()
            boolean r1 = r4.has(r6)
            if (r1 == 0) goto L38
            org.json.JSONObject r4 = r4.getJSONObject(r6)
            java.lang.String r6 = "textColor"
            java.lang.String r6 = r4.optString(r6)
            java.lang.String r1 = "textColorDark"
            java.lang.String r1 = r4.optString(r1)
            r2 = 11
            if (r5 != r2) goto L28
            boolean r5 = c.b.n(r1)
            if (r5 == 0) goto L26
            goto L2e
        L26:
            r6 = r1
            goto L30
        L28:
            boolean r5 = c.b.n(r6)
            if (r5 == 0) goto L30
        L2e:
            java.lang.String r6 = ""
        L30:
            r0.f66730c = r6
            s.m r4 = c(r4)
            r0.f66728a = r4
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.i.a(org.json.JSONObject, int, java.lang.String):s.c");
    }

    public f b(JSONObject jSONObject, int i11) {
        f fVar = new f();
        try {
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                fVar.f66771f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            }
            if (jSONObject.has("text")) {
                fVar.f66772g = jSONObject.getString("text");
            }
            if (jSONObject.has("show")) {
                fVar.f66773h = jSONObject.getString("show");
            }
            String strOptString = jSONObject.optString("color");
            String strOptString2 = jSONObject.optString("colorDark");
            String str = "";
            if (i11 == 11) {
                strOptString = c.b.n(strOptString2) ? "" : strOptString2;
            } else if (c.b.n(strOptString)) {
            }
            fVar.f66767b = strOptString;
            String strOptString3 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString4 = jSONObject.optString("textColorDark");
            if (i11 == 11) {
                if (!c.b.n(strOptString4)) {
                    str = strOptString4;
                }
            } else if (!c.b.n(strOptString3)) {
                str = strOptString3;
            }
            fVar.f66768c = str;
            fVar.f66766a = c(jSONObject);
            return fVar;
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error in parsing button property :" + e11.getMessage());
            return fVar;
        }
    }

    public void d(@NonNull JSONObject jSONObject, c cVar, @NonNull String str) {
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2.has("text")) {
                cVar.f66732e = jSONObject2.getString("text");
            }
            if (jSONObject2.has("show")) {
                cVar.f66731d = jSONObject2.getString("show");
            }
        }
    }
}
