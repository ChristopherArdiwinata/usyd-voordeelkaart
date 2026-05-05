package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfComponentContainer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R \u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfComponentContainer;", "", "component", "", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "<init>", "(Ljava/util/List;)V", "getComponent", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfComponentContainer {

    @SerializedName("component")
    private final List<GandalfComponent> component;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfComponentContainer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfComponentContainer copy$default(GandalfComponentContainer gandalfComponentContainer, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfComponentContainer.component;
        }
        return gandalfComponentContainer.copy(list);
    }

    public final List<GandalfComponent> component1() {
        return this.component;
    }

    public final GandalfComponentContainer copy(List<? extends GandalfComponent> component) {
        return new GandalfComponentContainer(component);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfComponentContainer) && s.e(this.component, ((GandalfComponentContainer) other).component);
    }

    public final List<GandalfComponent> getComponent() {
        return this.component;
    }

    public int hashCode() {
        List<GandalfComponent> list = this.component;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "GandalfComponentContainer(component=" + this.component + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfComponentContainer(List<? extends GandalfComponent> list) {
        this.component = list;
    }

    public /* synthetic */ GandalfComponentContainer(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
