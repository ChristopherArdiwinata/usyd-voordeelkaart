package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fb0.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B5\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f¨\u0006 "}, d2 = {"Lfb0/e3;", "", "", "icon", "text", "Lv4/r1;", "tint", "Lfb0/g5;", "cartType", "Lfb0/d3;", "action", "<init>", "(Ljava/lang/String;IIIJLfb0/g5;Lfb0/d3;)V", "I", "h", "()I", "i", "J", "j", "()J", "Lfb0/g5;", "c", "()Lfb0/g5;", "Lfb0/d3;", "b", "()Lfb0/d3;", "SHARE_ONLINE", "DELETE_ONLINE", "SHARE_OFFLINE", "RESET_OFFLINE", "DELETE_SELECTED_OFFLINE", "DELETE_ALL_OFFLINE", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC2006e3 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2006e3[] $VALUES;
    public static final EnumC2006e3 DELETE_ALL_OFFLINE;
    public static final EnumC2006e3 DELETE_ONLINE;
    public static final EnumC2006e3 DELETE_SELECTED_OFFLINE;
    public static final EnumC2006e3 RESET_OFFLINE;
    public static final EnumC2006e3 SHARE_OFFLINE;
    public static final EnumC2006e3 SHARE_ONLINE;
    private final d3 action;
    private final EnumC2024g5 cartType;
    private final int icon;
    private final int text;
    private final long tint;

    static {
        long jB = ce0.a.B();
        EnumC2024g5 enumC2024g5 = EnumC2024g5.ONLINE;
        d3 d3Var = d3.SHARE;
        SHARE_ONLINE = new EnumC2006e3("SHARE_ONLINE", 0, nl.kruidvat.voordeelkaart.R.drawable.icon_share, nl.kruidvat.voordeelkaart.R.string.more_item_share_online_cart, jB, enumC2024g5, d3Var);
        long jQ = ce0.a.Q();
        d3 d3Var2 = d3.DELETE_ALL;
        DELETE_ONLINE = new EnumC2006e3("DELETE_ONLINE", 1, nl.kruidvat.voordeelkaart.R.drawable.ic_delete, nl.kruidvat.voordeelkaart.R.string.more_item_delete_all_online_cart, jQ, enumC2024g5, d3Var2);
        long jB2 = ce0.a.B();
        EnumC2024g5 enumC2024g52 = EnumC2024g5.OFFLINE;
        SHARE_OFFLINE = new EnumC2006e3("SHARE_OFFLINE", 2, nl.kruidvat.voordeelkaart.R.drawable.icon_share, nl.kruidvat.voordeelkaart.R.string.more_item_share_offline_cart, jB2, enumC2024g52, d3Var);
        RESET_OFFLINE = new EnumC2006e3("RESET_OFFLINE", 3, nl.kruidvat.voordeelkaart.R.drawable.ic_reset, nl.kruidvat.voordeelkaart.R.string.more_item_reset_offline_cart, ce0.a.B(), enumC2024g52, d3.RESET_OFFLINE);
        DELETE_SELECTED_OFFLINE = new EnumC2006e3("DELETE_SELECTED_OFFLINE", 4, nl.kruidvat.voordeelkaart.R.drawable.ic_delete, nl.kruidvat.voordeelkaart.R.string.more_item_delete_selected_offline_cart, ce0.a.B(), enumC2024g52, d3.DELETE_SELECTED_OFFLINE);
        DELETE_ALL_OFFLINE = new EnumC2006e3("DELETE_ALL_OFFLINE", 5, nl.kruidvat.voordeelkaart.R.drawable.ic_delete, nl.kruidvat.voordeelkaart.R.string.more_item_delete_offline_cart, ce0.a.Q(), enumC2024g52, d3Var2);
        EnumC2006e3[] enumC2006e3ArrA = a();
        $VALUES = enumC2006e3ArrA;
        $ENTRIES = b.a(enumC2006e3ArrA);
    }

    private EnumC2006e3(String str, int i11, int i12, int i13, long j11, EnumC2024g5 enumC2024g5, d3 d3Var) {
        this.icon = i12;
        this.text = i13;
        this.tint = j11;
        this.cartType = enumC2024g5;
        this.action = d3Var;
    }

    private static final /* synthetic */ EnumC2006e3[] a() {
        return new EnumC2006e3[]{SHARE_ONLINE, DELETE_ONLINE, SHARE_OFFLINE, RESET_OFFLINE, DELETE_SELECTED_OFFLINE, DELETE_ALL_OFFLINE};
    }

    public static a<EnumC2006e3> d() {
        return $ENTRIES;
    }

    public static EnumC2006e3 valueOf(String str) {
        return (EnumC2006e3) Enum.valueOf(EnumC2006e3.class, str);
    }

    public static EnumC2006e3[] values() {
        return (EnumC2006e3[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d3 getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EnumC2024g5 getCartType() {
        return this.cartType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getTint() {
        return this.tint;
    }
}
