package vy;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.aswgandalf.model.GandalfColoredBannerCarouselItemComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: vy.a, reason: from toString */
/* JADX INFO: compiled from: GandalfColoredBannerCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lvy/a;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Lcom/ovolab/aswgandalf/model/GandalfColoredBannerCarouselItemComponent;", "a", "Ljava/util/List;", "getGandalfNestedComponents", "()Ljava/util/List;", "gandalfNestedComponents", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfColoredBannerCarouselComponent extends GandalfComponent {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("gandalfNestedComponents")
    private final List<GandalfColoredBannerCarouselItemComponent> gandalfNestedComponents;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfColoredBannerCarouselComponent) && s.e(this.gandalfNestedComponents, ((GandalfColoredBannerCarouselComponent) other).gandalfNestedComponents);
    }

    public final List<GandalfColoredBannerCarouselItemComponent> getGandalfNestedComponents() {
        return this.gandalfNestedComponents;
    }

    public int hashCode() {
        List<GandalfColoredBannerCarouselItemComponent> list = this.gandalfNestedComponents;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "GandalfColoredBannerCarouselComponent(gandalfNestedComponents=" + this.gandalfNestedComponents + ')';
    }
}
