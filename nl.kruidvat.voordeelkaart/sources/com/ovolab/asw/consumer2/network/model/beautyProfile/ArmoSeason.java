package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BeautyProfileArmo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/ArmoSeason;", "", "<init>", "(Ljava/lang/String;I)V", "autumn", "winter", "summer", "spring", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ArmoSeason {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ArmoSeason[] $VALUES;
    public static final String ARMO_SEASON_API_KEY = "armo_season";
    public static final ArmoSeason autumn = new ArmoSeason("autumn", 0);
    public static final ArmoSeason winter = new ArmoSeason("winter", 1);
    public static final ArmoSeason summer = new ArmoSeason("summer", 2);
    public static final ArmoSeason spring = new ArmoSeason("spring", 3);

    private static final /* synthetic */ ArmoSeason[] $values() {
        return new ArmoSeason[]{autumn, winter, summer, spring};
    }

    static {
        ArmoSeason[] armoSeasonArr$values = $values();
        $VALUES = armoSeasonArr$values;
        $ENTRIES = b.a(armoSeasonArr$values);
        INSTANCE = new Companion(null);
    }

    private ArmoSeason(String str, int i11) {
    }

    public static a<ArmoSeason> getEntries() {
        return $ENTRIES;
    }

    public static ArmoSeason valueOf(String str) {
        return (ArmoSeason) Enum.valueOf(ArmoSeason.class, str);
    }

    public static ArmoSeason[] values() {
        return (ArmoSeason[]) $VALUES.clone();
    }
}
