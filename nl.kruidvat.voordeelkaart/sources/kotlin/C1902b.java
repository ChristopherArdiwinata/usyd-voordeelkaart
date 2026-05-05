package kotlin;

import android.util.SizeF;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: f8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RemoteViewsTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lf8/b;", "", "<init>", "()V", "", "Landroid/util/SizeF;", "Landroid/widget/RemoteViews;", "sizeMap", "a", "(Ljava/util/Map;)Landroid/widget/RemoteViews;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C1902b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1902b f27584a = new C1902b();

    private C1902b() {
    }

    public final RemoteViews a(Map<SizeF, ? extends RemoteViews> sizeMap) {
        return new RemoteViews((Map<SizeF, RemoteViews>) sizeMap);
    }
}
