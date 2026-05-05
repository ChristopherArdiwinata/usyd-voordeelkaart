package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfExtendedBrandsCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfExtendedBrandsCarouselComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfNestedComponents", "", "<init>", "(Ljava/util/List;)V", "getGandalfNestedComponents", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfExtendedBrandsCarouselComponent extends GandalfComponent {

    @SerializedName("gandalfNestedComponents")
    private final List<GandalfComponent> gandalfNestedComponents;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfExtendedBrandsCarouselComponent(List<? extends GandalfComponent> list) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfNestedComponents = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfExtendedBrandsCarouselComponent copy$default(GandalfExtendedBrandsCarouselComponent gandalfExtendedBrandsCarouselComponent, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfExtendedBrandsCarouselComponent.gandalfNestedComponents;
        }
        return gandalfExtendedBrandsCarouselComponent.copy(list);
    }

    public final List<GandalfComponent> component1() {
        return this.gandalfNestedComponents;
    }

    public final GandalfExtendedBrandsCarouselComponent copy(List<? extends GandalfComponent> gandalfNestedComponents) {
        return new GandalfExtendedBrandsCarouselComponent(gandalfNestedComponents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfExtendedBrandsCarouselComponent) && s.e(this.gandalfNestedComponents, ((GandalfExtendedBrandsCarouselComponent) other).gandalfNestedComponents);
    }

    public final List<GandalfComponent> getGandalfNestedComponents() {
        return this.gandalfNestedComponents;
    }

    public int hashCode() {
        List<GandalfComponent> list = this.gandalfNestedComponents;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "GandalfExtendedBrandsCarouselComponent(gandalfNestedComponents=" + this.gandalfNestedComponents + ')';
    }
}
