package ra0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ra0.a1, reason: from toString */
/* JADX INFO: compiled from: AccountStates.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lra0/a1;", "Lra0/x0;", "", "icon", "endIcon", OTUXParamsKeys.OT_UX_TITLE, "", "badgeText", "innerText", "Lra0/a;", "action", "<init>", "(Ljava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lra0/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "g", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "h", "I", "c", "i", "f", "j", "Ljava/lang/String;", "b", "k", "e", "l", "Lra0/a;", "a", "()Lra0/a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AccountNavItem extends x0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer icon;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final int endIcon;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer title;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String badgeText;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final String innerText;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final a action;

    public AccountNavItem() {
        this(null, 0, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public a getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getBadgeText() {
        return this.badgeText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public int getEndIcon() {
        return this.endIcon;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public Integer getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getInnerText() {
        return this.innerText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountNavItem)) {
            return false;
        }
        AccountNavItem accountNavItem = (AccountNavItem) other;
        return kotlin.jvm.internal.s.e(this.icon, accountNavItem.icon) && this.endIcon == accountNavItem.endIcon && kotlin.jvm.internal.s.e(this.title, accountNavItem.title) && kotlin.jvm.internal.s.e(this.badgeText, accountNavItem.badgeText) && kotlin.jvm.internal.s.e(this.innerText, accountNavItem.innerText) && kotlin.jvm.internal.s.e(this.action, accountNavItem.action);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public Integer getTitle() {
        return this.title;
    }

    public int hashCode() {
        Integer num = this.icon;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.endIcon)) * 31;
        Integer num2 = this.title;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.badgeText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.innerText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        a aVar = this.action;
        return iHashCode4 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "AccountNavItem(icon=" + this.icon + ", endIcon=" + this.endIcon + ", title=" + this.title + ", badgeText=" + this.badgeText + ", innerText=" + this.innerText + ", action=" + this.action + ")";
    }

    public AccountNavItem(Integer num, int i11, Integer num2, String str, String str2, a aVar) {
        super(num, i11, num2, str, aVar, str2, null);
        this.icon = num;
        this.endIcon = i11;
        this.title = num2;
        this.badgeText = str;
        this.innerText = str2;
        this.action = aVar;
    }

    public /* synthetic */ AccountNavItem(Integer num, int i11, Integer num2, String str, String str2, a aVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : num, (i12 & 2) != 0 ? nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right : i11, (i12 & 4) != 0 ? null : num2, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? null : str2, (i12 & 32) != 0 ? null : aVar);
    }
}
