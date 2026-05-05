package androidx.datastore.core.util;

import android.content.Context;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DirectBootUtil.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0001¨\u0006\u0002"}, d2 = {"requireDeviceProtectedStorageContext", "Landroid/content/Context;", "datastore-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DirectBootUtil_androidKt {
    public static final Context requireDeviceProtectedStorageContext(Context context) {
        s.i(context, "<this>");
        if (context.isDeviceProtectedStorage()) {
            return context;
        }
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        s.f(contextCreateDeviceProtectedStorageContext);
        return contextCreateDeviceProtectedStorageContext;
    }
}
