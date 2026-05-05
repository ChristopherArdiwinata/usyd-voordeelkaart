package ge0;

import android.content.Context;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import com.adyen.threeds2.R;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnalyticsWebInterface.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0019"}, d2 = {"Lge0/a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "json", "Landroid/os/Bundle;", "a", "(Ljava/lang/String;)Landroid/os/Bundle;", "name", "jsonParams", "Ll30/j0;", "logEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "value", "setUserProperty", "Lorg/json/JSONObject;", "jsonObject", "b", "(Lorg/json/JSONObject;)Landroid/os/Bundle;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "mAnalytics", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f32191c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FirebaseAnalytics mAnalytics;

    public a(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        kotlin.jvm.internal.s.h(firebaseAnalytics, "getInstance(...)");
        this.mAnalytics = firebaseAnalytics;
    }

    private final Bundle a(String json) {
        if (x60.r.q0(json)) {
            return new Bundle();
        }
        try {
            return b(new JSONObject(json));
        } catch (JSONException e11) {
            lk0.a.INSTANCE.h("AnalyticsWebInterface").g(e11, "Failed to parse JSON, returning empty Bundle.", new Object[0]);
            ou.h.a(com.google.firebase.c.f18974a).e(e11);
            return new Bundle();
        }
    }

    public final Bundle b(JSONObject jsonObject) {
        kotlin.jvm.internal.s.i(jsonObject, "jsonObject");
        Bundle bundle = new Bundle();
        try {
            Iterator<String> itKeys = jsonObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jsonObject.get(next);
                if (obj instanceof String) {
                    bundle.putString(next, (String) obj);
                } else if (obj instanceof Integer) {
                    bundle.putInt(next, ((Number) obj).intValue());
                } else if (obj instanceof Long) {
                    bundle.putLong(next, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    bundle.putDouble(next, ((Number) obj).doubleValue());
                } else if (obj instanceof Float) {
                    bundle.putFloat(next, ((Number) obj).floatValue());
                } else if (obj instanceof Boolean) {
                    bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                } else if (obj instanceof JSONObject) {
                    bundle.putBundle(next, b((JSONObject) obj));
                } else {
                    lk0.a.INSTANCE.h("AnalyticsWebInterface").f("Value for key " + next + " not typed", new Object[0]);
                }
            }
            return bundle;
        } catch (JSONException e11) {
            lk0.a.INSTANCE.h("AnalyticsWebInterface").g(e11, "Failed to parse JSON, returning empty Bundle.", new Object[0]);
            ou.h.a(com.google.firebase.c.f18974a).e(e11);
            return new Bundle();
        }
    }

    @JavascriptInterface
    public final void logEvent(String name, String jsonParams) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(jsonParams, "jsonParams");
        lk0.a.INSTANCE.h("AnalyticsWebInterface").a("logEvent:" + name + " " + jsonParams, new Object[0]);
        this.mAnalytics.a(name, a(jsonParams));
    }

    @JavascriptInterface
    public final void setUserProperty(String name, String value) {
        kotlin.jvm.internal.s.i(name, "name");
        lk0.a.INSTANCE.h("AnalyticsWebInterface").a("setUserProperty:" + name, new Object[0]);
        this.mAnalytics.e(name, value);
    }
}
