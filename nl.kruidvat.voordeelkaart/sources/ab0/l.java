package ab0;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.ovolab.asw.consumer2.network.model.user.Child;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BabyClubStates.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/Child;", "", "a", "(Lcom/ovolab/asw/consumer2/network/model/user/Child;)Z", "Lcom/google/gson/Gson;", "gson", "", "", "", "b", "(Lcom/ovolab/asw/consumer2/network/model/user/Child;Lcom/google/gson/Gson;)Ljava/util/Map;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    public static final boolean a(Child child) {
        s.i(child, "<this>");
        return child.getId() != null;
    }

    public static final Map<String, Object> b(Child child, Gson gson) {
        s.i(child, "<this>");
        s.i(gson, "gson");
        Object objFromJson = gson.fromJson(gson.toJson(child, Child.class), Map.class);
        s.h(objFromJson, "fromJson(...)");
        return (Map) objFromJson;
    }
}
