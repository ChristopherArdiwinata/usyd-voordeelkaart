package pc0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MainTab.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB'\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\f\u0010\nj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lpc0/p;", "", "", "icon", "label", "destinationId", "<init>", "(Ljava/lang/String;IIII)V", "I", "d", "()I", "h", "b", "Companion", "a", "HOME", "FOLDER", "SEARCH", "CLUB", "CART", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;
    private final int destinationId;
    private final int icon;
    private final int label;
    public static final p HOME = new p("HOME", 0, nl.kruidvat.voordeelkaart.R.drawable.ic_tab_home, nl.kruidvat.voordeelkaart.R.string.bottom_menu_home, nl.kruidvat.voordeelkaart.R.id.homeFragment);
    public static final p FOLDER = new p("FOLDER", 1, nl.kruidvat.voordeelkaart.R.drawable.ic_tab_folder, nl.kruidvat.voordeelkaart.R.string.bottom_menu_folder, nl.kruidvat.voordeelkaart.R.id.folderFragment);
    public static final p SEARCH = new p("SEARCH", 2, nl.kruidvat.voordeelkaart.R.drawable.ic_tab_search, nl.kruidvat.voordeelkaart.R.string.bottom_menu_search, nl.kruidvat.voordeelkaart.R.id.catalogFragment);
    public static final p CLUB = new p("CLUB", 3, nl.kruidvat.voordeelkaart.R.drawable.ic_tab_club, nl.kruidvat.voordeelkaart.R.string.bottom_menu_account, nl.kruidvat.voordeelkaart.R.id.myKruidvatFragment);
    public static final p CART = new p("CART", 4, nl.kruidvat.voordeelkaart.R.drawable.icon_nav_basket_24, nl.kruidvat.voordeelkaart.R.string.bottom_menu_cart, nl.kruidvat.voordeelkaart.R.id.cartFragment);

    static {
        p[] pVarArrA = a();
        $VALUES = pVarArrA;
        $ENTRIES = r30.b.a(pVarArrA);
        INSTANCE = new Companion(null);
    }

    private p(String str, int i11, int i12, int i13, int i14) {
        this.icon = i12;
        this.label = i13;
        this.destinationId = i14;
    }

    private static final /* synthetic */ p[] a() {
        return new p[]{HOME, FOLDER, SEARCH, CLUB, CART};
    }

    public static r30.a<p> c() {
        return $ENTRIES;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDestinationId() {
        return this.destinationId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getLabel() {
        return this.label;
    }
}
