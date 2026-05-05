package com.ovolab.asw.consumer2.lang.locale;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import o9.b;

/* JADX INFO: compiled from: LocaleHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u000fJ\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u000fJ+\u0010 \u001a\u00020\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#¨\u0006&"}, d2 = {"Lcom/ovolab/asw/consumer2/lang/locale/LocaleHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "defaultLanguage", "defaultCountry", "Lcom/ovolab/asw/consumer2/lang/locale/LocaleHelper$Item;", "getPersistedData", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/lang/locale/LocaleHelper$Item;", "language", "country", "updateResources", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Context;", "Landroid/content/SharedPreferences;", "getPrefs", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "updateResourcesLegacy", "onAttach", "(Landroid/content/Context;)Landroid/content/Context;", "Landroid/content/res/Configuration;", "getNewConfiguration", "(Landroid/content/Context;)Landroid/content/res/Configuration;", "", "getPersisted", "Ljava/util/Locale;", "getLanguage", "(Landroid/content/Context;Z)Ljava/util/Locale;", "setLocale", "Ll30/j0;", "persist", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "SELECTED_LANGUAGE", "Ljava/lang/String;", "SELECTED_COUNTRY", "Item", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class LocaleHelper {
    public static final LocaleHelper INSTANCE = new LocaleHelper();
    private static final String SELECTED_COUNTRY = "Locale.Helper.Selected.Country";
    private static final String SELECTED_LANGUAGE = "Locale.Helper.Selected.Language";

    /* JADX INFO: compiled from: LocaleHelper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/ovolab/asw/consumer2/lang/locale/LocaleHelper$Item;", "", "language", "", "country", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLanguage", "()Ljava/lang/String;", "getCountry", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class Item {
        private final String country;
        private final String language;

        public Item(String language, String country) {
            s.i(language, "language");
            s.i(country, "country");
            this.language = language;
            this.country = country;
        }

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = item.language;
            }
            if ((i11 & 2) != 0) {
                str2 = item.country;
            }
            return item.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        public final Item copy(String language, String country) {
            s.i(language, "language");
            s.i(country, "country");
            return new Item(language, country);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return s.e(this.language, item.language) && s.e(this.country, item.country);
        }

        public final String getCountry() {
            return this.country;
        }

        public final String getLanguage() {
            return this.language;
        }

        public int hashCode() {
            return (this.language.hashCode() * 31) + this.country.hashCode();
        }

        public String toString() {
            return "Item(language=" + this.language + ", country=" + this.country + ')';
        }
    }

    private LocaleHelper() {
    }

    public static /* synthetic */ Locale getLanguage$default(LocaleHelper localeHelper, Context context, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return localeHelper.getLanguage(context, z11);
    }

    private final Item getPersistedData(Context context, String defaultLanguage, String defaultCountry) {
        SharedPreferences prefs = getPrefs(context);
        String string = prefs.getString(SELECTED_LANGUAGE, defaultLanguage);
        if (string != null) {
            defaultLanguage = string;
        }
        String string2 = prefs.getString(SELECTED_COUNTRY, defaultCountry);
        if (string2 != null) {
            defaultCountry = string2;
        }
        return new Item(defaultLanguage, defaultCountry);
    }

    private final SharedPreferences getPrefs(Context context) {
        SharedPreferences sharedPreferencesA = b.a(context);
        s.h(sharedPreferencesA, "getDefaultSharedPreferences(...)");
        return sharedPreferencesA;
    }

    private final Context updateResources(Context context, String language, String country) {
        Locale locale = new Locale(language, country);
        Locale.setDefault(locale);
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        s.h(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }

    private final Context updateResourcesLegacy(Context context, String language, String country) {
        Locale locale = new Locale(language, country);
        Locale.setDefault(locale);
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return context;
    }

    public final Locale getLanguage(Context context, boolean getPersisted) {
        s.i(context, "context");
        if (!getPersisted) {
            return new Locale(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
        }
        String language = Locale.getDefault().getLanguage();
        s.h(language, "getLanguage(...)");
        String country = Locale.getDefault().getCountry();
        s.h(country, "getCountry(...)");
        Item persistedData = getPersistedData(context, language, country);
        return new Locale(persistedData.getLanguage(), persistedData.getCountry());
    }

    public final Configuration getNewConfiguration(Context context) {
        if (context == null) {
            return null;
        }
        LocaleHelper localeHelper = INSTANCE;
        String language = Locale.getDefault().getLanguage();
        s.h(language, "getLanguage(...)");
        String country = Locale.getDefault().getCountry();
        s.h(country, "getCountry(...)");
        Item persistedData = localeHelper.getPersistedData(context, language, country);
        Locale locale = new Locale(persistedData.getLanguage(), persistedData.getCountry());
        Locale.setDefault(locale);
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        return configuration;
    }

    public final Context onAttach(Context context) {
        if (context == null) {
            return null;
        }
        LocaleHelper localeHelper = INSTANCE;
        String language = Locale.getDefault().getLanguage();
        s.h(language, "getLanguage(...)");
        String country = Locale.getDefault().getCountry();
        s.h(country, "getCountry(...)");
        Item persistedData = localeHelper.getPersistedData(context, language, country);
        return localeHelper.setLocale(context, persistedData.getLanguage(), persistedData.getCountry());
    }

    public final void persist(Context context, String language, String country) {
        if (context != null) {
            SharedPreferences.Editor editorEdit = INSTANCE.getPrefs(context).edit();
            editorEdit.putString(SELECTED_LANGUAGE, language);
            editorEdit.putString(SELECTED_COUNTRY, country);
            editorEdit.apply();
        }
    }

    public final Context setLocale(Context context, String language, String country) {
        s.i(context, "context");
        s.i(language, "language");
        s.i(country, "country");
        persist(context, language, country);
        return updateResources(context, language, country);
    }

    public final Context onAttach(Context context, String defaultLanguage, String defaultCountry) {
        s.i(defaultLanguage, "defaultLanguage");
        s.i(defaultCountry, "defaultCountry");
        if (context == null) {
            return null;
        }
        LocaleHelper localeHelper = INSTANCE;
        Item persistedData = localeHelper.getPersistedData(context, defaultLanguage, defaultCountry);
        return localeHelper.setLocale(context, persistedData.getLanguage(), persistedData.getCountry());
    }
}
