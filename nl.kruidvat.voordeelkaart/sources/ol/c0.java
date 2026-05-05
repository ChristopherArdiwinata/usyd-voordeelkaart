package ol;

import android.content.Context;
import android.view.LayoutInflater;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lol/c0;", "", "Lol/j;", "viewType", "Landroid/content/Context;", "context", "Lol/i;", "b", "(Lol/j;Landroid/content/Context;)Lol/i;", "Landroid/view/LayoutInflater;", "layoutInflater", "a", "(Lol/j;Landroid/view/LayoutInflater;)Lol/i;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c0 {

    /* JADX INFO: compiled from: ViewProvider.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static i a(c0 c0Var, j viewType, LayoutInflater layoutInflater) {
            kotlin.jvm.internal.s.i(viewType, "viewType");
            kotlin.jvm.internal.s.i(layoutInflater, "layoutInflater");
            Context context = layoutInflater.getContext();
            kotlin.jvm.internal.s.h(context, "getContext(...)");
            return c0Var.b(viewType, context);
        }
    }

    i a(j viewType, LayoutInflater layoutInflater);

    i b(j viewType, Context context);
}
