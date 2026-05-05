package com.ovolab.asw.consumer2.lang;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.app.Consumer;
import com.ovolab.asw.consumer2.app.ConsumerApp;
import com.ovolab.asw.consumer2.lang.locale.LocaleHelper;
import com.ovolab.asw.consumer2.lang.locale.SupportedEnvironment;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: LocaleAppExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u001f\u0010\t\u001a\u0004\u0018\u0001H\n\"\u0004\b\u0000\u0010\n*\u00020\b2\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"getStartingEnvironment", "Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "Lcom/ovolab/asw/consumer2/app/Consumer;", "getPersisted", "", "getSupportedEnvironmentFromLocale", "locale", "Ljava/util/Locale;", "Lcom/ovolab/asw/consumer2/app/ConsumerApp;", "getConfigValueLang", "T", "key", "", "(Lcom/ovolab/asw/consumer2/app/ConsumerApp;Ljava/lang/String;)Ljava/lang/Object;", "consumer2_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class LocaleAppExtKt {
    public static final <T> T getConfigValueLang(ConsumerApp consumerApp, String key) {
        String configKey;
        s.i(consumerApp, "<this>");
        s.i(key, "key");
        SupportedEnvironment currentEnvironment = consumerApp.getCurrentEnvironment();
        if (currentEnvironment == null || (configKey = currentEnvironment.getConfigKey()) == null) {
            return null;
        }
        return (T) consumerApp.getConfiguration().u(key, configKey);
    }

    public static final SupportedEnvironment getStartingEnvironment(Consumer consumer, boolean z11) {
        s.i(consumer, "<this>");
        SupportedEnvironment supportedEnvironmentFromLocale = getSupportedEnvironmentFromLocale(consumer, LocaleHelper.INSTANCE.getLanguage(consumer.getContext(), z11));
        return supportedEnvironmentFromLocale == null ? (SupportedEnvironment) u.s0(consumer.getSupportedLanguage()) : supportedEnvironmentFromLocale;
    }

    public static /* synthetic */ SupportedEnvironment getStartingEnvironment$default(Consumer consumer, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return getStartingEnvironment(consumer, z11);
    }

    public static final SupportedEnvironment getSupportedEnvironmentFromLocale(Consumer consumer, Locale locale) {
        Object next;
        s.i(consumer, "<this>");
        s.i(locale, "locale");
        Iterator<T> it = consumer.getSupportedLanguage().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SupportedEnvironment supportedEnvironment = (SupportedEnvironment) next;
            if (r.H(locale.getCountry(), supportedEnvironment.getCountry(), false) && r.H(locale.getLanguage(), supportedEnvironment.getLang(), false)) {
                break;
            }
        }
        return (SupportedEnvironment) next;
    }

    public static /* synthetic */ SupportedEnvironment getStartingEnvironment$default(ConsumerApp consumerApp, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return getStartingEnvironment(consumerApp, z11);
    }

    public static final SupportedEnvironment getStartingEnvironment(ConsumerApp consumerApp, boolean z11) {
        s.i(consumerApp, "<this>");
        SupportedEnvironment supportedEnvironmentFromLocale = getSupportedEnvironmentFromLocale(consumerApp, LocaleHelper.INSTANCE.getLanguage(consumerApp, z11));
        return supportedEnvironmentFromLocale == null ? (SupportedEnvironment) u.s0(consumerApp.getSupportedLanguage()) : supportedEnvironmentFromLocale;
    }

    public static final SupportedEnvironment getSupportedEnvironmentFromLocale(ConsumerApp consumerApp, Locale locale) {
        Object next;
        s.i(consumerApp, "<this>");
        s.i(locale, "locale");
        Iterator<T> it = consumerApp.getSupportedLanguage().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SupportedEnvironment supportedEnvironment = (SupportedEnvironment) next;
            if (r.H(locale.getCountry(), supportedEnvironment.getCountry(), false) && r.H(locale.getLanguage(), supportedEnvironment.getLang(), false)) {
                break;
            }
        }
        return (SupportedEnvironment) next;
    }
}
