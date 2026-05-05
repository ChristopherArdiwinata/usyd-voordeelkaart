package ga0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ga0.d, reason: from toString */
/* JADX INFO: compiled from: PromoBlockComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lga0/d;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "promotionBanners", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PromoBlockComponent extends GandalfComponent {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<GandalfPromoBannerComponent> promotionBanners;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromoBlockComponent(List<GandalfPromoBannerComponent> promotionBanners) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        s.i(promotionBanners, "promotionBanners");
        this.promotionBanners = promotionBanners;
    }

    public final List<GandalfPromoBannerComponent> a() {
        return this.promotionBanners;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PromoBlockComponent) && s.e(this.promotionBanners, ((PromoBlockComponent) other).promotionBanners);
    }

    public int hashCode() {
        return this.promotionBanners.hashCode();
    }

    public String toString() {
        return "PromoBlockComponent(promotionBanners=" + this.promotionBanners + ")";
    }
}
