package androidx.compose.ui.platform;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.inputmethodservice.InputMethodService;
import android.view.View;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import pa.WindowMetrics;

/* JADX INFO: compiled from: AndroidWindowInfo.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/view/View;", "view", "Landroidx/compose/ui/platform/f1;", "a", "(Landroid/view/View;)Landroidx/compose/ui/platform/f1;", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Landroid/content/Context;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 {
    public static final f1 a(View view) {
        Context context = view.getContext();
        Context contextB = b(context);
        if (contextB == null) {
            Configuration configuration = context.getResources().getConfiguration();
            return f1.INSTANCE.a(l6.j.a(l6.i.j(configuration.screenWidthDp), l6.i.j(configuration.screenHeightDp)), l6.a.a(context));
        }
        WindowMetrics windowMetricsA = pa.c.INSTANCE.c().a(contextB);
        return f1.INSTANCE.b(l6.s.c((((long) windowMetricsA.a().width()) << 32) | (((long) windowMetricsA.a().height()) & 4294967295L)), l6.a.a(contextB));
    }

    private static final Context b(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return context;
            }
            if (context instanceof InputMethodService) {
                return context;
            }
            if (context instanceof Application) {
                return context;
            }
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() == null) {
                return null;
            }
            context = contextWrapper.getBaseContext();
        }
        return null;
    }
}
