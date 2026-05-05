package sb0;

import com.adyen.threeds2.R;
import com.google.gson.JsonObject;
import kotlin.Metadata;

/* JADX INFO: compiled from: CheckoutViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "code", "uid", "", "fallback", "start", "end", "Lcom/google/gson/JsonObject;", "a", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/google/gson/JsonObject;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z5 {
    public static final JsonObject a(String str, String str2, boolean z11, String str3, String str4) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("code", str);
        jsonObject.addProperty("uid", str2);
        jsonObject.addProperty("fallback", Boolean.valueOf(z11));
        jsonObject.addProperty("deliveryPromiseStart", str3);
        jsonObject.addProperty("deliveryPromiseEnd", str4);
        return jsonObject;
    }
}
