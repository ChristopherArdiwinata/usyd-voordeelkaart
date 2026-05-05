package com.ovolab.asw.consumer2;

import kotlin.Metadata;
import p00.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ConfigKey.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/ovolab/asw/consumer2/ConfigKey;", "Lp00/a;", "", "<init>", "(Ljava/lang/String;I)V", "", "getCode", "()Ljava/lang/String;", "code", "ApiBaseUrl", "BaseSiteId", "ApiVersion", "ClientSecret", "ClientIdKey", "AppStoreURL", "HardMode", "Operator", "AppVersion", "Versions", "CatalogId", "CatalogVersionId", "RootCatalogCategoryId", "TopCategories", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class ConfigKey implements a {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ ConfigKey[] $VALUES;
    public static final ConfigKey ApiBaseUrl = new ConfigKey("ApiBaseUrl", 0);
    public static final ConfigKey BaseSiteId = new ConfigKey("BaseSiteId", 1);
    public static final ConfigKey ApiVersion = new ConfigKey("ApiVersion", 2);
    public static final ConfigKey ClientSecret = new ConfigKey("ClientSecret", 3);
    public static final ConfigKey ClientIdKey = new ConfigKey("ClientIdKey", 4);
    public static final ConfigKey AppStoreURL = new ConfigKey("AppStoreURL", 5);
    public static final ConfigKey HardMode = new ConfigKey("HardMode", 6);
    public static final ConfigKey Operator = new ConfigKey("Operator", 7);
    public static final ConfigKey AppVersion = new ConfigKey("AppVersion", 8);
    public static final ConfigKey Versions = new ConfigKey("Versions", 9);
    public static final ConfigKey CatalogId = new ConfigKey("CatalogId", 10);
    public static final ConfigKey CatalogVersionId = new ConfigKey("CatalogVersionId", 11);
    public static final ConfigKey RootCatalogCategoryId = new ConfigKey("RootCatalogCategoryId", 12);
    public static final ConfigKey TopCategories = new ConfigKey("TopCategories", 13);

    private static final /* synthetic */ ConfigKey[] $values() {
        return new ConfigKey[]{ApiBaseUrl, BaseSiteId, ApiVersion, ClientSecret, ClientIdKey, AppStoreURL, HardMode, Operator, AppVersion, Versions, CatalogId, CatalogVersionId, RootCatalogCategoryId, TopCategories};
    }

    static {
        ConfigKey[] configKeyArr$values = $values();
        $VALUES = configKeyArr$values;
        $ENTRIES = b.a(configKeyArr$values);
    }

    private ConfigKey(String str, int i11) {
    }

    public static r30.a<ConfigKey> getEntries() {
        return $ENTRIES;
    }

    public static ConfigKey valueOf(String str) {
        return (ConfigKey) Enum.valueOf(ConfigKey.class, str);
    }

    public static ConfigKey[] values() {
        return (ConfigKey[]) $VALUES.clone();
    }

    @Override // p00.a
    public String getCode() {
        return name();
    }
}
