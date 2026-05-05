package fu;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: HttpErrorResponse.java */
/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f30694b;

    private m(int i11, @NonNull String str) {
        this.f30693a = i11;
        this.f30694b = str;
    }

    @NonNull
    public static m a(@NonNull String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(new JSONObject(str).optString("error"));
        return new m(jSONObject.optInt("code"), jSONObject.optString("message"));
    }

    public int b() {
        return this.f30693a;
    }

    @NonNull
    public String c() {
        return this.f30694b;
    }
}
