package androidx.view.result;

import androidx.core.app.d;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityResultLauncher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H'¢\u0006\u0004\b\r\u0010\u0004¨\u0006\u000e"}, d2 = {"Landroidx/activity/result/ActivityResultLauncher;", "I", "", "<init>", "()V", "input", "Ll30/j0;", "a", "(Ljava/lang/Object;)V", "Landroidx/core/app/d;", "options", "b", "(Ljava/lang/Object;Landroidx/core/app/d;)V", "c", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class ActivityResultLauncher<I> {
    public void a(I input) {
        b(input, null);
    }

    public abstract void b(I input, d options);

    public abstract void c();
}
