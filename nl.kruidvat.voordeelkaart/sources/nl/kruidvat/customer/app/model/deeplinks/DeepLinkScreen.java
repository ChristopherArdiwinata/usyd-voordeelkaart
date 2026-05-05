package nl.kruidvat.customer.app.model.deeplinks;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DeepLinkScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkScreen;", "", "<init>", "(Ljava/lang/String;I)V", "home", "login", "registration", "profile", "digitalSavings", "genericGandalf", "user_preferences", "loyalty_card", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DeepLinkScreen {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ DeepLinkScreen[] $VALUES;
    public static final DeepLinkScreen home = new DeepLinkScreen("home", 0);
    public static final DeepLinkScreen login = new DeepLinkScreen("login", 1);
    public static final DeepLinkScreen registration = new DeepLinkScreen("registration", 2);
    public static final DeepLinkScreen profile = new DeepLinkScreen("profile", 3);
    public static final DeepLinkScreen digitalSavings = new DeepLinkScreen("digitalSavings", 4);
    public static final DeepLinkScreen genericGandalf = new DeepLinkScreen("genericGandalf", 5);
    public static final DeepLinkScreen user_preferences = new DeepLinkScreen("user_preferences", 6);
    public static final DeepLinkScreen loyalty_card = new DeepLinkScreen("loyalty_card", 7);

    private static final /* synthetic */ DeepLinkScreen[] $values() {
        return new DeepLinkScreen[]{home, login, registration, profile, digitalSavings, genericGandalf, user_preferences, loyalty_card};
    }

    static {
        DeepLinkScreen[] deepLinkScreenArr$values = $values();
        $VALUES = deepLinkScreenArr$values;
        $ENTRIES = b.a(deepLinkScreenArr$values);
    }

    private DeepLinkScreen(String str, int i11) {
    }

    public static a<DeepLinkScreen> getEntries() {
        return $ENTRIES;
    }

    public static DeepLinkScreen valueOf(String str) {
        return (DeepLinkScreen) Enum.valueOf(DeepLinkScreen.class, str);
    }

    public static DeepLinkScreen[] values() {
        return (DeepLinkScreen[]) $VALUES.clone();
    }
}
