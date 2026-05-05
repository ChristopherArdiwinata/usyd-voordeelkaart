package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GandalfGeneralTabComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfGeneralTabComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfNestedComponents", "", "nestedComponents", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getGandalfNestedComponents", "()Ljava/util/List;", "getNestedComponents", "()Ljava/lang/String;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GandalfGeneralTabComponent extends GandalfComponent {

    @SerializedName("gandalfNestedComponents")
    private final List<GandalfComponent> gandalfNestedComponents;

    @SerializedName("nestedComponents")
    private final String nestedComponents;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfGeneralTabComponent(List<? extends GandalfComponent> list, String str) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfNestedComponents = list;
        this.nestedComponents = str;
    }

    public final List<GandalfComponent> getGandalfNestedComponents() {
        return this.gandalfNestedComponents;
    }

    public final String getNestedComponents() {
        return this.nestedComponents;
    }

    public /* synthetic */ GandalfGeneralTabComponent(List list, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : str);
    }
}
