package g8;

import android.content.Context;
import android.content.Intent;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActionTrampoline.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lg8/f;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Ll30/j0;", "a", "(Landroid/content/Context;Landroid/content/Intent;)V", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f31485a = new f();

    private f() {
    }

    public final void a(Context context, Intent intent) {
        context.startForegroundService(intent);
    }
}
