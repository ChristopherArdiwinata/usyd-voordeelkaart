package nl.kruidvat.customer.app.core;

import android.content.Context;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: KVApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\r\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "a", "()Landroid/content/Context;", "", "c", "()Ljava/lang/String;", "b", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final Context a() {
        Context applicationContext = KVApp.INSTANCE.get().getApplicationContext();
        s.h(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    public static final String b() {
        return KVApp.INSTANCE.get().G();
    }

    public static final String c() {
        return KVApp.INSTANCE.get().I();
    }
}
