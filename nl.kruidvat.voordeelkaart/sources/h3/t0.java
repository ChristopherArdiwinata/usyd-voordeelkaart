package h3;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.util.Log;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextContextMenuTextClassificationHelper.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lh3/t0;", "", "<init>", "()V", "Landroid/app/PendingIntent;", "pendingIntent", "Ll30/j0;", "a", "(Landroid/app/PendingIntent;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f34231a = new t0();

    private t0() {
    }

    public final void a(PendingIntent pendingIntent) {
        try {
            pendingIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
        } catch (PendingIntent.CanceledException e11) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e11);
        }
    }
}
