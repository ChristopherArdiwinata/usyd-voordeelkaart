package qa;

import android.content.Context;
import android.os.Build;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import pa.WindowMetrics;

/* JADX INFO: compiled from: WindowMetricsCompatHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lqa/p;", "", "Landroid/content/Context;", "context", "Lqa/k;", "densityCompatHelper", "Lpa/a;", "a", "(Landroid/content/Context;Lqa/k;)Lpa/a;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f62627a;

    /* JADX INFO: renamed from: qa.p$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WindowMetricsCompatHelper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lqa/p$a;", "", "<init>", "()V", "Lqa/p;", "a", "()Lqa/p;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f62627a = new Companion();

        private Companion() {
        }

        public final p a() {
            int i11 = Build.VERSION.SDK_INT;
            return i11 >= 34 ? r.f62629b : i11 >= 30 ? q.f62628b : s.f62630b;
        }
    }

    WindowMetrics a(Context context, k densityCompatHelper);
}
