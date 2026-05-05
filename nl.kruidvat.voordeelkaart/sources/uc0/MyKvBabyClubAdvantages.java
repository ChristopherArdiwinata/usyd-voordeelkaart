package uc0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;

/* JADX INFO: renamed from: uc0.j1, reason: from toString */
/* JADX INFO: compiled from: MyKVState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Luc0/j1;", "Luc0/b;", "", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "endIcon", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "e", "b", "f", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MyKvBabyClubAdvantages extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer title;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer subtitle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer endIcon;

    public MyKvBabyClubAdvantages(Integer num, Integer num2, Integer num3) {
        super(num, num2, num3, null);
        this.title = num;
        this.subtitle = num2;
        this.endIcon = num3;
    }

    @Override // uc0.b
    /* JADX INFO: renamed from: a, reason: from getter */
    public Integer getEndIcon() {
        return this.endIcon;
    }

    @Override // uc0.b
    /* JADX INFO: renamed from: b, reason: from getter */
    public Integer getSubtitle() {
        return this.subtitle;
    }

    @Override // uc0.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public Integer getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyKvBabyClubAdvantages)) {
            return false;
        }
        MyKvBabyClubAdvantages myKvBabyClubAdvantages = (MyKvBabyClubAdvantages) other;
        return kotlin.jvm.internal.s.e(this.title, myKvBabyClubAdvantages.title) && kotlin.jvm.internal.s.e(this.subtitle, myKvBabyClubAdvantages.subtitle) && kotlin.jvm.internal.s.e(this.endIcon, myKvBabyClubAdvantages.endIcon);
    }

    public int hashCode() {
        Integer num = this.title;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.subtitle;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.endIcon;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "MyKvBabyClubAdvantages(title=" + this.title + ", subtitle=" + this.subtitle + ", endIcon=" + this.endIcon + ")";
    }
}
