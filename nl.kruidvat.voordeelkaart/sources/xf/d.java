package xf;

import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import java.util.IllformedLocaleException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: LocaleUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lxf/d;", "", "<init>", "()V", "Ljava/util/Locale;", "locale", "", "c", "(Ljava/util/Locale;)Ljava/lang/String;", "tag", "a", "(Ljava/lang/String;)Ljava/util/Locale;", "", "b", "(Ljava/util/Locale;)Z", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f87348a = new d();

    private d() {
    }

    public static final Locale a(String tag) {
        s.i(tag, "tag");
        Locale localeForLanguageTag = Locale.forLanguageTag(tag);
        s.h(localeForLanguageTag, "forLanguageTag(...)");
        return localeForLanguageTag;
    }

    public static final boolean b(Locale locale) {
        s.i(locale, "locale");
        try {
            new Locale.Builder().setLocale(locale).build();
            return true;
        } catch (IllformedLocaleException unused) {
            return false;
        }
    }

    public static final String c(Locale locale) {
        s.i(locale, "locale");
        if (b(locale)) {
            String languageTag = locale.toLanguageTag();
            s.h(languageTag, "toLanguageTag(...)");
            return languageTag;
        }
        throw new CheckoutException("Invalid shopper locale: " + locale + ".", null, 2, null);
    }
}
