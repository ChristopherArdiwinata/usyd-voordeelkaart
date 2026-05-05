package k8;

import android.os.Build;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import kotlin.C1942o0;
import kotlin.C1943o1;
import kotlin.C1954t;
import kotlin.C1957u0;
import kotlin.EnumC1951r0;
import kotlin.InsertedViewInfo;
import kotlin.Metadata;
import kotlin.TranslationContext;

/* JADX INFO: compiled from: CheckBoxTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/widget/RemoteViews;", "Lf8/m1;", "translationContext", "Lf8/t;", "element", "Ll30/j0;", "a", "(Landroid/widget/RemoteViews;Lf8/m1;Lf8/t;)V", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final void a(RemoteViews remoteViews, TranslationContext translationContext, C1954t c1954t) {
        int i11 = Build.VERSION.SDK_INT;
        InsertedViewInfo insertedViewInfoD = C1942o0.d(remoteViews, translationContext, i11 >= 31 ? EnumC1951r0.CheckBox : EnumC1951r0.CheckBoxBackport, c1954t.getModifier());
        if (i11 >= 31) {
            c.f43434a.a(remoteViews, C1943o1.b(remoteViews, translationContext, C1957u0.f27911a, 0, null, 12, null), c1954t.i());
            c1954t.j();
            throw null;
        }
        int iB = C1943o1.b(remoteViews, translationContext, C1957u0.f27913b, 0, null, 12, null);
        C1943o1.b(remoteViews, translationContext, C1957u0.f27915c, 0, null, 12, null);
        insertedViewInfoD.getMainViewId();
        C1943o1.d(remoteViews, iB, c1954t.i());
        c1954t.j();
        throw null;
    }
}
