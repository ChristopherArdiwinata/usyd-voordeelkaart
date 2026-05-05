package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfBrandCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfBrandCarouselComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "brands", "", "gandalfBrands", "", "Lcom/ovolab/aswgandalf/model/GandalfBrand;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getBrands", "()Ljava/lang/String;", "getGandalfBrands", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfBrandCarouselComponent extends GandalfComponent {

    @SerializedName("brands")
    private final String brands;

    @SerializedName("gandalfBrands")
    private final List<GandalfBrand> gandalfBrands;

    public GandalfBrandCarouselComponent(String str, List<GandalfBrand> list) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.brands = str;
        this.gandalfBrands = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfBrandCarouselComponent copy$default(GandalfBrandCarouselComponent gandalfBrandCarouselComponent, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfBrandCarouselComponent.brands;
        }
        if ((i11 & 2) != 0) {
            list = gandalfBrandCarouselComponent.gandalfBrands;
        }
        return gandalfBrandCarouselComponent.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrands() {
        return this.brands;
    }

    public final List<GandalfBrand> component2() {
        return this.gandalfBrands;
    }

    public final GandalfBrandCarouselComponent copy(String brands, List<GandalfBrand> gandalfBrands) {
        return new GandalfBrandCarouselComponent(brands, gandalfBrands);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfBrandCarouselComponent)) {
            return false;
        }
        GandalfBrandCarouselComponent gandalfBrandCarouselComponent = (GandalfBrandCarouselComponent) other;
        return s.e(this.brands, gandalfBrandCarouselComponent.brands) && s.e(this.gandalfBrands, gandalfBrandCarouselComponent.gandalfBrands);
    }

    public final String getBrands() {
        return this.brands;
    }

    public final List<GandalfBrand> getGandalfBrands() {
        return this.gandalfBrands;
    }

    public int hashCode() {
        String str = this.brands;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<GandalfBrand> list = this.gandalfBrands;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GandalfBrandCarouselComponent(brands=" + this.brands + ", gandalfBrands=" + this.gandalfBrands + ')';
    }
}
