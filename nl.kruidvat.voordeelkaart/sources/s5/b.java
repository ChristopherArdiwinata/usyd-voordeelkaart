package s5;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import v4.f3;
import v4.o0;

/* JADX INFO: compiled from: ImageResources.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lv4/f3$a;", "Landroid/content/res/Resources;", "res", "", "id", "Lv4/f3;", "a", "(Lv4/f3$a;Landroid/content/res/Resources;I)Lv4/f3;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final f3 a(f3.Companion companion, Resources resources, int i11) {
        Drawable drawable = resources.getDrawable(i11, null);
        s.g(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        return o0.c(((BitmapDrawable) drawable).getBitmap());
    }
}
