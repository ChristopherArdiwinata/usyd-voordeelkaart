package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfCategoriesComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCategoriesComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfIconLinkComponents", "", "Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", "<init>", "(Ljava/util/List;)V", "getGandalfIconLinkComponents", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfCategoriesComponent extends GandalfComponent {

    @SerializedName("gandalfIconLinkComponents")
    private final List<GandalfIconLinkComponent> gandalfIconLinkComponents;

    public GandalfCategoriesComponent(List<GandalfIconLinkComponent> list) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfIconLinkComponents = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfCategoriesComponent copy$default(GandalfCategoriesComponent gandalfCategoriesComponent, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfCategoriesComponent.gandalfIconLinkComponents;
        }
        return gandalfCategoriesComponent.copy(list);
    }

    public final List<GandalfIconLinkComponent> component1() {
        return this.gandalfIconLinkComponents;
    }

    public final GandalfCategoriesComponent copy(List<GandalfIconLinkComponent> gandalfIconLinkComponents) {
        return new GandalfCategoriesComponent(gandalfIconLinkComponents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfCategoriesComponent) && s.e(this.gandalfIconLinkComponents, ((GandalfCategoriesComponent) other).gandalfIconLinkComponents);
    }

    public final List<GandalfIconLinkComponent> getGandalfIconLinkComponents() {
        return this.gandalfIconLinkComponents;
    }

    public int hashCode() {
        List<GandalfIconLinkComponent> list = this.gandalfIconLinkComponents;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "GandalfCategoriesComponent(gandalfIconLinkComponents=" + this.gandalfIconLinkComponents + ')';
    }
}
