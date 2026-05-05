package w;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82073a;

    public a(int i11) {
        this.f82073a = i11;
    }

    public int a(String str) {
        if (c.b.n(str)) {
            return 2;
        }
        return Integer.parseInt(str);
    }

    @NonNull
    public String b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        return !c.b.n(str) ? str : !c.b.n(str2) ? str2 : this.f82073a == 11 ? str4 : str3;
    }

    @NonNull
    public String c(String str, @NonNull String str2, JSONObject jSONObject) {
        return (str == null || c.b.n(str)) ? jSONObject != null ? jSONObject.optString(str2) : "#E8E8E8" : str;
    }
}
