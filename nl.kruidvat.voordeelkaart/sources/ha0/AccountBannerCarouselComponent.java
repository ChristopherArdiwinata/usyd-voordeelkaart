package ha0;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfImageTextBannerComponent;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ha0.a, reason: from toString */
/* JADX INFO: compiled from: AccountBannerCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0005R\"\u0010\u001f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lha0/a;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "Ljava/io/Serializable;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Lcom/ovolab/aswgandalf/model/GandalfImageTextBannerComponent;", "a", "Ljava/util/List;", "getGandalfBanners", "()Ljava/util/List;", "gandalfBanners", "b", "Ljava/lang/String;", "getContent", "content", "c", "Z", "getShowBabyClubBackground", "()Z", "setShowBabyClubBackground", "(Z)V", "showBabyClubBackground", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AccountBannerCarouselComponent extends GandalfComponent implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("gandalfBanners")
    private final List<GandalfImageTextBannerComponent> gandalfBanners;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("content")
    private final String content;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean showBabyClubBackground;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountBannerCarouselComponent)) {
            return false;
        }
        AccountBannerCarouselComponent accountBannerCarouselComponent = (AccountBannerCarouselComponent) other;
        return s.e(this.gandalfBanners, accountBannerCarouselComponent.gandalfBanners) && s.e(this.content, accountBannerCarouselComponent.content) && this.showBabyClubBackground == accountBannerCarouselComponent.showBabyClubBackground;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<GandalfImageTextBannerComponent> getGandalfBanners() {
        return this.gandalfBanners;
    }

    public int hashCode() {
        List<GandalfImageTextBannerComponent> list = this.gandalfBanners;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.content;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.showBabyClubBackground);
    }

    public final void setShowBabyClubBackground(boolean z11) {
        this.showBabyClubBackground = z11;
    }

    public String toString() {
        return "AccountBannerCarouselComponent(gandalfBanners=" + this.gandalfBanners + ", content=" + this.content + ", showBabyClubBackground=" + this.showBabyClubBackground + ")";
    }
}
