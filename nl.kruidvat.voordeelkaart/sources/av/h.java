package av;

import org.json.JSONException;
import org.json.JSONObject;
import su.c0;

/* JADX INFO: compiled from: SettingsJsonParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f9293a;

    h(c0 c0Var) {
        this.f9293a = c0Var;
    }

    private static i a(int i11) {
        if (i11 == 3) {
            return new m();
        }
        pu.g.f().d("Could not determine SettingsJsonTransform for settings version " + i11 + ". Using default settings values.");
        return new b();
    }

    public d b(JSONObject jSONObject) throws JSONException {
        return a(jSONObject.getInt("settings_version")).a(this.f9293a, jSONObject);
    }
}
