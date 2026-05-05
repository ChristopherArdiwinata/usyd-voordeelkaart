package com.ovolab.asw.consumer2.network.model.consent;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MarketingNotifications.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/consent/MarketingNotifications;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "INTERNAL_EMAIL_FLAG", "INTERNAL_MAIL_FLAG", "PERSONALIZED_RECOMMENDATIONS", "SOCIAL_MEDIA_MARKETING", "PARTNER_MARKETING", "INTERNAL_SMS_FLAG", "THIRD_PARTY_MARKETING", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class MarketingNotifications {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ MarketingNotifications[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;
    public static final MarketingNotifications INTERNAL_EMAIL_FLAG = new MarketingNotifications("INTERNAL_EMAIL_FLAG", 0, "INTERNAL_EMAIL");
    public static final MarketingNotifications INTERNAL_MAIL_FLAG = new MarketingNotifications("INTERNAL_MAIL_FLAG", 1, "INTERNAL_MAIL");
    public static final MarketingNotifications PERSONALIZED_RECOMMENDATIONS = new MarketingNotifications("PERSONALIZED_RECOMMENDATIONS", 2, "PERSONALIZED_RECOMMENDATIONS");
    public static final MarketingNotifications SOCIAL_MEDIA_MARKETING = new MarketingNotifications("SOCIAL_MEDIA_MARKETING", 3, "SOCIAL_MEDIA");
    public static final MarketingNotifications PARTNER_MARKETING = new MarketingNotifications("PARTNER_MARKETING", 4, "PARTNER_MARKETING");
    public static final MarketingNotifications INTERNAL_SMS_FLAG = new MarketingNotifications("INTERNAL_SMS_FLAG", 5, "INTERNAL_SMS");
    public static final MarketingNotifications THIRD_PARTY_MARKETING = new MarketingNotifications("THIRD_PARTY_MARKETING", 6, "THIRD_PARTY_MARKETING");

    /* JADX INFO: compiled from: MarketingNotifications.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/consent/MarketingNotifications$Companion;", "", "<init>", "()V", "getSettingsParamNameByValue", "Lcom/ovolab/asw/consumer2/network/model/consent/MarketingNotifications;", "value", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final MarketingNotifications getSettingsParamNameByValue(String value) {
            s.i(value, "value");
            switch (value.hashCode()) {
                case -2056355657:
                    if (value.equals("INTERNAL_SMS")) {
                        return MarketingNotifications.INTERNAL_SMS_FLAG;
                    }
                    return null;
                case -1158379189:
                    if (value.equals("PERSONALIZED_RECOMMENDATIONS")) {
                        return MarketingNotifications.PERSONALIZED_RECOMMENDATIONS;
                    }
                    return null;
                case -485774470:
                    if (value.equals("INTERNAL_EMAIL")) {
                        return MarketingNotifications.INTERNAL_EMAIL_FLAG;
                    }
                    return null;
                case -437482705:
                    if (value.equals("PARTNER_MARKETING")) {
                        return MarketingNotifications.PARTNER_MARKETING;
                    }
                    return null;
                case 677293561:
                    if (value.equals("INTERNAL_MAIL")) {
                        return MarketingNotifications.INTERNAL_MAIL_FLAG;
                    }
                    return null;
                case 966536405:
                    if (value.equals("THIRD_PARTY_MARKETING")) {
                        return MarketingNotifications.THIRD_PARTY_MARKETING;
                    }
                    return null;
                case 1659363442:
                    if (value.equals("SOCIAL_MEDIA")) {
                        return MarketingNotifications.SOCIAL_MEDIA_MARKETING;
                    }
                    return null;
                default:
                    return null;
            }
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ MarketingNotifications[] $values() {
        return new MarketingNotifications[]{INTERNAL_EMAIL_FLAG, INTERNAL_MAIL_FLAG, PERSONALIZED_RECOMMENDATIONS, SOCIAL_MEDIA_MARKETING, PARTNER_MARKETING, INTERNAL_SMS_FLAG, THIRD_PARTY_MARKETING};
    }

    static {
        MarketingNotifications[] marketingNotificationsArr$values = $values();
        $VALUES = marketingNotificationsArr$values;
        $ENTRIES = b.a(marketingNotificationsArr$values);
        INSTANCE = new Companion(null);
    }

    private MarketingNotifications(String str, int i11, String str2) {
        this.value = str2;
    }

    public static a<MarketingNotifications> getEntries() {
        return $ENTRIES;
    }

    public static MarketingNotifications valueOf(String str) {
        return (MarketingNotifications) Enum.valueOf(MarketingNotifications.class, str);
    }

    public static MarketingNotifications[] values() {
        return (MarketingNotifications[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
