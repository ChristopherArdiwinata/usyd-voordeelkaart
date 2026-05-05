package uu;

import org.json.JSONException;
import org.json.JSONObject;
import vu.f0;

/* JADX INFO: compiled from: RolloutAssignment.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gv.a f76540a = new iv.d().j(a.f76491a).i();

    static j a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        return b(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    public static j b(String str, String str2, String str3, String str4, long j11) {
        return new b(str, str2, i(str3), str4, j11);
    }

    private static String i(String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract long f();

    public abstract String g();

    public f0.e.d.AbstractC1223e h() {
        return f0.e.d.AbstractC1223e.a().d(f0.e.d.AbstractC1223e.b.a().c(g()).b(e()).a()).b(c()).c(d()).e(f()).a();
    }
}
