package k8;

import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.TranslationContext;
import r8.ResourceColorProvider;
import v4.t1;

/* JADX INFO: compiled from: ImageTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lk8/e;", "", "<init>", "()V", "Lf8/m1;", "translationContext", "Landroid/widget/RemoteViews;", "rv", "Lr8/a;", "colorProvider", "", "viewId", "Ll30/j0;", "a", "(Lf8/m1;Landroid/widget/RemoteViews;Lr8/a;I)V", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f43436a = new e();

    private e() {
    }

    public final void a(TranslationContext translationContext, RemoteViews rv2, r8.a colorProvider, int viewId) {
        if (colorProvider instanceof l8.b) {
            l8.b bVar = (l8.b) colorProvider;
            f.c(rv2, viewId, bVar.b(), bVar.c());
        } else if (colorProvider instanceof ResourceColorProvider) {
            androidx.core.widget.l.f(rv2, viewId, ((ResourceColorProvider) colorProvider).getResId());
        } else {
            androidx.core.widget.l.d(rv2, viewId, t1.j(colorProvider.a(translationContext.getContext())));
        }
    }
}
