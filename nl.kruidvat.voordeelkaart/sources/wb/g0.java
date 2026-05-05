package wb;

import android.content.Context;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import wb.d0;

/* JADX INFO: compiled from: SingletonImageLoader.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/content/Context;", "Lcoil3/PlatformContext;", "Lwb/d0$a;", "a", "(Landroid/content/Context;)Lwb/d0$a;", "coil_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {
    public static final d0.a a(Context context) {
        Object applicationContext = context.getApplicationContext();
        if (applicationContext instanceof d0.a) {
            return (d0.a) applicationContext;
        }
        return null;
    }
}
