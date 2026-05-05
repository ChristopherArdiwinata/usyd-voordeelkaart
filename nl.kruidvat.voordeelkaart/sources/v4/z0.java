package v4;

import android.graphics.Shader;
import android.os.Build;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.j4;

/* JADX INFO: compiled from: AndroidTileMode.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lv4/j4;", "Landroid/graphics/Shader$TileMode;", "a", "(I)Landroid/graphics/Shader$TileMode;", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 {
    public static final Shader.TileMode a(int i11) {
        j4.Companion companion = j4.INSTANCE;
        return j4.f(i11, companion.a()) ? Shader.TileMode.CLAMP : j4.f(i11, companion.d()) ? Shader.TileMode.REPEAT : j4.f(i11, companion.c()) ? Shader.TileMode.MIRROR : j4.f(i11, companion.b()) ? Build.VERSION.SDK_INT >= 31 ? l4.f79940a.a() : Shader.TileMode.CLAMP : Shader.TileMode.CLAMP;
    }
}
