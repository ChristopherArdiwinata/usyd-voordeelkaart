package av;

import av.d;
import com.adjust.sdk.Constants;
import org.json.JSONObject;
import su.c0;

/* JADX INFO: compiled from: DefaultSettingsJsonTransform.java */
/* JADX INFO: loaded from: classes4.dex */
class b implements i {
    b() {
    }

    static d b(c0 c0Var) {
        return new d(c0Var.a() + ((long) Constants.ONE_HOUR), new d.b(8, 4), new d.a(true, false, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // av.i
    public d a(c0 c0Var, JSONObject jSONObject) {
        return b(c0Var);
    }
}
