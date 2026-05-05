package y4;

import android.graphics.Outline;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.q3;
import v4.s0;

/* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ly4/n;", "", "<init>", "()V", "Landroid/graphics/Outline;", "outline", "Lv4/q3;", "path", "Ll30/j0;", "a", "(Landroid/graphics/Outline;Lv4/q3;)V", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f89713a = new n();

    private n() {
    }

    public final void a(Outline outline, q3 path) {
        if (!(path instanceof s0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((s0) path).getInternalPath());
    }
}
