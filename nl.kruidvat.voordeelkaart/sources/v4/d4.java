package v4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lv4/c4;", "start", "stop", "", "fraction", "a", "(Lv4/c4;Lv4/c4;F)Lv4/c4;", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d4 {
    public static final Shadow a(Shadow shadow, Shadow shadow2, float f11) {
        return new Shadow(t1.h(shadow.getColor(), shadow2.getColor(), f11), u4.f.b(shadow.getOffset(), shadow2.getOffset(), f11), n6.c.b(shadow.getBlurRadius(), shadow2.getBlurRadius(), f11), null);
    }
}
