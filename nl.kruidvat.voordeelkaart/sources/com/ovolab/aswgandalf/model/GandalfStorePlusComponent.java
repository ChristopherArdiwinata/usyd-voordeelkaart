package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GandalfStorePlusComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfStorePlusComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfTiles", "", "Lcom/ovolab/aswgandalf/model/GandalfContentHubTileComponent;", "rangeMeters", "", "<init>", "(Ljava/util/List;Ljava/lang/Double;)V", "getGandalfTiles", "()Ljava/util/List;", "getRangeMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GandalfStorePlusComponent extends GandalfComponent {

    @SerializedName("gandalfTiles")
    private final List<GandalfContentHubTileComponent> gandalfTiles;

    @SerializedName("rangeMeters")
    private final Double rangeMeters;

    public GandalfStorePlusComponent(List<GandalfContentHubTileComponent> list, Double d11) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfTiles = list;
        this.rangeMeters = d11;
    }

    public final List<GandalfContentHubTileComponent> getGandalfTiles() {
        return this.gandalfTiles;
    }

    public final Double getRangeMeters() {
        return this.rangeMeters;
    }

    public /* synthetic */ GandalfStorePlusComponent(List list, Double d11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : d11);
    }
}
