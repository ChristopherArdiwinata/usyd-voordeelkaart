package com.ovolab.asw.consumer2.lang.locale;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SupportedEnvironment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003JS\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\tHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000f¨\u0006&"}, d2 = {"Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "", "configKey", "", "lang", "country", "code", OTUXParamsKeys.OT_UX_DESCRIPTION, "localesCount", "", "overrideLocale", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "getConfigKey", "()Ljava/lang/String;", "getLang", "getCountry", "getCode", "getDescription", "getLocalesCount", "()I", "getOverrideLocale", "()Z", "langCountry", "getLangCountry", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SupportedEnvironment {
    private final String code;
    private final String configKey;
    private final String country;
    private final String description;
    private final String lang;
    private final int localesCount;
    private final boolean overrideLocale;

    public SupportedEnvironment(String configKey, String lang, String country, String str, String str2, int i11, boolean z11) {
        s.i(configKey, "configKey");
        s.i(lang, "lang");
        s.i(country, "country");
        this.configKey = configKey;
        this.lang = lang;
        this.country = country;
        this.code = str;
        this.description = str2;
        this.localesCount = i11;
        this.overrideLocale = z11;
    }

    public static /* synthetic */ SupportedEnvironment copy$default(SupportedEnvironment supportedEnvironment, String str, String str2, String str3, String str4, String str5, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = supportedEnvironment.configKey;
        }
        if ((i12 & 2) != 0) {
            str2 = supportedEnvironment.lang;
        }
        if ((i12 & 4) != 0) {
            str3 = supportedEnvironment.country;
        }
        if ((i12 & 8) != 0) {
            str4 = supportedEnvironment.code;
        }
        if ((i12 & 16) != 0) {
            str5 = supportedEnvironment.description;
        }
        if ((i12 & 32) != 0) {
            i11 = supportedEnvironment.localesCount;
        }
        if ((i12 & 64) != 0) {
            z11 = supportedEnvironment.overrideLocale;
        }
        int i13 = i11;
        boolean z12 = z11;
        String str6 = str5;
        String str7 = str3;
        return supportedEnvironment.copy(str, str2, str7, str4, str6, i13, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfigKey() {
        return this.configKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLocalesCount() {
        return this.localesCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getOverrideLocale() {
        return this.overrideLocale;
    }

    public final SupportedEnvironment copy(String configKey, String lang, String country, String code, String description, int localesCount, boolean overrideLocale) {
        s.i(configKey, "configKey");
        s.i(lang, "lang");
        s.i(country, "country");
        return new SupportedEnvironment(configKey, lang, country, code, description, localesCount, overrideLocale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupportedEnvironment)) {
            return false;
        }
        SupportedEnvironment supportedEnvironment = (SupportedEnvironment) other;
        return s.e(this.configKey, supportedEnvironment.configKey) && s.e(this.lang, supportedEnvironment.lang) && s.e(this.country, supportedEnvironment.country) && s.e(this.code, supportedEnvironment.code) && s.e(this.description, supportedEnvironment.description) && this.localesCount == supportedEnvironment.localesCount && this.overrideLocale == supportedEnvironment.overrideLocale;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getConfigKey() {
        return this.configKey;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getLangCountry() {
        return this.lang + '_' + this.country;
    }

    public final int getLocalesCount() {
        return this.localesCount;
    }

    public final boolean getOverrideLocale() {
        return this.overrideLocale;
    }

    public int hashCode() {
        int iHashCode = ((((this.configKey.hashCode() * 31) + this.lang.hashCode()) * 31) + this.country.hashCode()) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.localesCount)) * 31) + Boolean.hashCode(this.overrideLocale);
    }

    public String toString() {
        return "SupportedEnvironment(configKey=" + this.configKey + ", lang=" + this.lang + ", country=" + this.country + ", code=" + this.code + ", description=" + this.description + ", localesCount=" + this.localesCount + ", overrideLocale=" + this.overrideLocale + ')';
    }

    public /* synthetic */ SupportedEnvironment(String str, String str2, String str3, String str4, String str5, int i11, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i12 & 8) != 0 ? null : str4, (i12 & 16) != 0 ? null : str5, (i12 & 32) != 0 ? 0 : i11, (i12 & 64) != 0 ? true : z11);
    }
}
