package ju;

import androidx.annotation.NonNull;
import com.google.android.gms.common.util.n;
import com.google.firebase.FirebaseException;
import kq.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeneratePlayIntegrityChallengeResponse.java */
/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f42731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42732b;

    private c(@NonNull String str, @NonNull String str2) {
        q.l(str);
        q.l(str2);
        this.f42731a = str;
        this.f42732b = str2;
    }

    @NonNull
    public static c a(@NonNull String str) throws FirebaseException, JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String strA = n.a(jSONObject.optString("challenge"));
        String strA2 = n.a(jSONObject.optString("ttl"));
        if (strA == null || strA2 == null) {
            throw new FirebaseException("Unexpected server response.");
        }
        return new c(strA, strA2);
    }

    @NonNull
    public String b() {
        return this.f42731a;
    }
}
