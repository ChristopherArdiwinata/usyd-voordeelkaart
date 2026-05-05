package nl.kruidvat.customer.utils;

import aa0.p2;
import android.content.Context;
import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.Metadata;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: LanguageUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "Landroid/content/Context;", "context", "Laa0/p2;", "a", "(Ljava/lang/String;Landroid/content/Context;)Laa0/p2;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {
    public static final p2 a(String str, Context context) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(context, "context");
        Map map = (Map) KVApp.INSTANCE.a(context, aa0.a.NavigationUrlPath);
        if (map != null) {
            Object obj = map.get(nl.kruidvat.customer.app.core.b.c());
            kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            Map map2 = (Map) obj;
            p2 p2Var = kotlin.jvm.internal.s.e(str, map2.get("EXTRA_KORTING")) ? p2.EXTRA_KORTING : kotlin.jvm.internal.s.e(str, map2.get("BABY_CLUB")) ? p2.BABYVORDEEL : p2.UNSPECIFIED;
            if (p2Var != null) {
                return p2Var;
            }
        }
        return p2.UNSPECIFIED;
    }
}
