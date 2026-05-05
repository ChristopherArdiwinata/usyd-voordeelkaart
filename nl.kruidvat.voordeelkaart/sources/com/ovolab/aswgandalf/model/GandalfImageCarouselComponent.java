package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfImageCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfImageCarouselComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfBanners", "", "rotationSpeed", "", "autoplay", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getGandalfBanners", "()Ljava/util/List;", "getRotationSpeed", "()Ljava/lang/String;", "getAutoplay", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfImageCarouselComponent extends GandalfComponent {

    @SerializedName("autoplay")
    private final String autoplay;

    @SerializedName("gandalfBanners")
    private final List<GandalfComponent> gandalfBanners;

    @SerializedName("rotationSpeed")
    private final String rotationSpeed;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfImageCarouselComponent(List<? extends GandalfComponent> list, String str, String str2) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfBanners = list;
        this.rotationSpeed = str;
        this.autoplay = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfImageCarouselComponent copy$default(GandalfImageCarouselComponent gandalfImageCarouselComponent, List list, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfImageCarouselComponent.gandalfBanners;
        }
        if ((i11 & 2) != 0) {
            str = gandalfImageCarouselComponent.rotationSpeed;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfImageCarouselComponent.autoplay;
        }
        return gandalfImageCarouselComponent.copy(list, str, str2);
    }

    public final List<GandalfComponent> component1() {
        return this.gandalfBanners;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRotationSpeed() {
        return this.rotationSpeed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAutoplay() {
        return this.autoplay;
    }

    public final GandalfImageCarouselComponent copy(List<? extends GandalfComponent> gandalfBanners, String rotationSpeed, String autoplay) {
        return new GandalfImageCarouselComponent(gandalfBanners, rotationSpeed, autoplay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfImageCarouselComponent)) {
            return false;
        }
        GandalfImageCarouselComponent gandalfImageCarouselComponent = (GandalfImageCarouselComponent) other;
        return s.e(this.gandalfBanners, gandalfImageCarouselComponent.gandalfBanners) && s.e(this.rotationSpeed, gandalfImageCarouselComponent.rotationSpeed) && s.e(this.autoplay, gandalfImageCarouselComponent.autoplay);
    }

    public final String getAutoplay() {
        return this.autoplay;
    }

    public final List<GandalfComponent> getGandalfBanners() {
        return this.gandalfBanners;
    }

    public final String getRotationSpeed() {
        return this.rotationSpeed;
    }

    public int hashCode() {
        List<GandalfComponent> list = this.gandalfBanners;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.rotationSpeed;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.autoplay;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GandalfImageCarouselComponent(gandalfBanners=" + this.gandalfBanners + ", rotationSpeed=" + this.rotationSpeed + ", autoplay=" + this.autoplay + ')';
    }

    public /* synthetic */ GandalfImageCarouselComponent(List list, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2);
    }
}
