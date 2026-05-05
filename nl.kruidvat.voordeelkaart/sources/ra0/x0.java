package ra0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AccountStates.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001BO\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001a\u0082\u0001\u0006!\"#$%&¨\u0006'"}, d2 = {"Lra0/x0;", "", "", "icon", "endIcon", OTUXParamsKeys.OT_UX_TITLE, "", "badgeText", "Lra0/a;", "action", "innerText", "<init>", "(Ljava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;Lra0/a;Ljava/lang/String;)V", "a", "Ljava/lang/Integer;", "getIcon", "()Ljava/lang/Integer;", "b", "I", "getEndIcon", "()I", "c", "getTitle", "d", "Ljava/lang/String;", "getBadgeText", "()Ljava/lang/String;", "e", "Lra0/a;", "getAction", "()Lra0/a;", "f", "getInnerText", "Lra0/d;", "Lra0/u;", "Lra0/z0;", "Lra0/a1;", "Lra0/c1;", "Lra0/d1;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Integer icon;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int endIcon;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Integer title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String badgeText;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a action;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String innerText;

    public /* synthetic */ x0(Integer num, int i11, Integer num2, String str, a aVar, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, i11, num2, str, aVar, str2);
    }

    private x0(Integer num, int i11, Integer num2, String str, a aVar, String str2) {
        this.icon = num;
        this.endIcon = i11;
        this.title = num2;
        this.badgeText = str;
        this.action = aVar;
        this.innerText = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ x0(Integer num, int i11, Integer num2, String str, a aVar, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num3 = (i12 & 1) != 0 ? null : num;
        int i13 = (i12 & 2) != 0 ? nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right : i11;
        Integer num4 = (i12 & 4) != 0 ? null : num2;
        String str3 = (i12 & 8) != 0 ? null : str;
        a aVar2 = (i12 & 16) != 0 ? null : aVar;
        this(num3, i13, num4, str3, aVar2, (i12 & 32) == 0 ? str2 : null, null);
    }
}
