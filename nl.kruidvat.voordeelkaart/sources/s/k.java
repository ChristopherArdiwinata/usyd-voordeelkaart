package s;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k {
    @NonNull
    public String a(int i11, @NonNull String str, @NonNull String str2) {
        return i11 == 11 ? c.b.n(str2) ? "" : str2 : c.b.n(str) ? "" : str;
    }

    public JSONObject b(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2) {
        if (!jSONObject.has(str)) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        if (jSONObject2.has(str2)) {
            return jSONObject2.getJSONObject(str2);
        }
        return null;
    }
}
