package aa0;

import android.content.res.Resources;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: KVUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0004\"\u0015\u0010\u0003\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"", "a", "(I)I", "dpi", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {
    public static final int a(int i11) {
        return (int) Math.ceil(i11 / Resources.getSystem().getDisplayMetrics().density);
    }
}
