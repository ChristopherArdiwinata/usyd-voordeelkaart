package fu;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppCheckTokenResponse.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f30655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f30656b;

    private a(@NonNull String str, @NonNull String str2) {
        kq.q.l(str);
        kq.q.l(str2);
        this.f30655a = str;
        this.f30656b = str2;
    }

    @NonNull
    public static a a(@NonNull String str) throws FirebaseException, JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String strA = com.google.android.gms.common.util.n.a(jSONObject.optString("token"));
        String strA2 = com.google.android.gms.common.util.n.a(jSONObject.optString("ttl"));
        if (strA == null || strA2 == null) {
            throw new FirebaseException("Unexpected server response.");
        }
        return new a(strA, strA2);
    }

    @NonNull
    public String b() {
        return this.f30656b;
    }

    @NonNull
    public String c() {
        return this.f30655a;
    }
}
