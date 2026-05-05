package fu;

import android.util.Log;
import androidx.annotation.NonNull;
import gu.a;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultAppCheckToken.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends eu.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f30657d = "fu.b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f30659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f30660c;

    b(@NonNull String str, long j11) {
        this(str, j11, new a.C0460a().a());
    }

    @NonNull
    public static b c(@NonNull a aVar) {
        long jG;
        kq.q.l(aVar);
        try {
            jG = (long) (Double.parseDouble(aVar.b().replace("s", "")) * 1000.0d);
        } catch (NumberFormatException unused) {
            Map<String, Object> mapB = gu.c.b(aVar.c());
            jG = 1000 * (g(mapB, "exp") - g(mapB, "iat"));
        }
        return new b(aVar.c(), jG);
    }

    @NonNull
    public static b d(@NonNull String str) {
        kq.q.l(str);
        Map<String, Object> mapB = gu.c.b(str);
        long jG = g(mapB, "iat");
        return new b(str, (g(mapB, "exp") - jG) * 1000, jG * 1000);
    }

    static b e(@NonNull String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new b(jSONObject.getString("token"), jSONObject.getLong("expiresIn"), jSONObject.getLong("receivedAt"));
        } catch (JSONException e11) {
            Log.e(f30657d, "Could not deserialize token: " + e11.getMessage());
            return null;
        }
    }

    private static long g(@NonNull Map<String, Object> map, @NonNull String str) {
        kq.q.l(map);
        kq.q.f(str);
        Integer num = (Integer) map.get(str);
        if (num == null) {
            return 0L;
        }
        return num.longValue();
    }

    @Override // eu.c
    public long a() {
        return this.f30659b + this.f30660c;
    }

    @Override // eu.c
    @NonNull
    public String b() {
        return this.f30658a;
    }

    long f() {
        return this.f30660c;
    }

    long h() {
        return this.f30659b;
    }

    String i() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", this.f30658a);
            jSONObject.put("receivedAt", this.f30659b);
            jSONObject.put("expiresIn", this.f30660c);
            return jSONObject.toString();
        } catch (JSONException e11) {
            Log.e(f30657d, "Could not serialize token: " + e11.getMessage());
            return null;
        }
    }

    b(@NonNull String str, long j11, long j12) {
        kq.q.f(str);
        this.f30658a = str;
        this.f30660c = j11;
        this.f30659b = j12;
    }
}
