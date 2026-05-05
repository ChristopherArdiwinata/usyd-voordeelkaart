package e6;

import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformLocale.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004*\n\u0010\u0005\"\u00020\u00002\u00020\u0000¨\u0006\u0006"}, d2 = {"Ljava/util/Locale;", "Landroidx/compose/ui/text/intl/PlatformLocale;", "", "a", "(Ljava/util/Locale;)Ljava/lang/String;", "PlatformLocale", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final String a(Locale locale) {
        return locale.toLanguageTag();
    }
}
