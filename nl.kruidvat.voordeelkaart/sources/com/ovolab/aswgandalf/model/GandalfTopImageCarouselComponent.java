package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfTopImageCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfTopImageCarouselComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfBanners", "", "<init>", "(Ljava/util/List;)V", "getGandalfBanners", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfTopImageCarouselComponent extends GandalfComponent {

    @SerializedName("gandalfBanners")
    private final List<GandalfComponent> gandalfBanners;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfTopImageCarouselComponent(List<? extends GandalfComponent> list) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfBanners = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfTopImageCarouselComponent copy$default(GandalfTopImageCarouselComponent gandalfTopImageCarouselComponent, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfTopImageCarouselComponent.gandalfBanners;
        }
        return gandalfTopImageCarouselComponent.copy(list);
    }

    public final List<GandalfComponent> component1() {
        return this.gandalfBanners;
    }

    public final GandalfTopImageCarouselComponent copy(List<? extends GandalfComponent> gandalfBanners) {
        return new GandalfTopImageCarouselComponent(gandalfBanners);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfTopImageCarouselComponent) && s.e(this.gandalfBanners, ((GandalfTopImageCarouselComponent) other).gandalfBanners);
    }

    public final List<GandalfComponent> getGandalfBanners() {
        return this.gandalfBanners;
    }

    public int hashCode() {
        List<GandalfComponent> list = this.gandalfBanners;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "GandalfTopImageCarouselComponent(gandalfBanners=" + this.gandalfBanners + ')';
    }
}
