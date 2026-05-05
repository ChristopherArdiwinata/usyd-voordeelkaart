package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfExtendedBannerCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfExtendedBannerCarouselComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfBanners", "", "button", "Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "content", "", "<init>", "(Ljava/util/List;Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;Ljava/lang/String;)V", "getGandalfBanners", "()Ljava/util/List;", "getButton", "()Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "getContent", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfExtendedBannerCarouselComponent extends GandalfComponent {

    @SerializedName("button")
    private final GandalfButtonComponent button;

    @SerializedName("content")
    private final String content;

    @SerializedName("gandalfBanners")
    private final List<GandalfComponent> gandalfBanners;

    public GandalfExtendedBannerCarouselComponent() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfExtendedBannerCarouselComponent copy$default(GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent, List list, GandalfButtonComponent gandalfButtonComponent, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfExtendedBannerCarouselComponent.gandalfBanners;
        }
        if ((i11 & 2) != 0) {
            gandalfButtonComponent = gandalfExtendedBannerCarouselComponent.button;
        }
        if ((i11 & 4) != 0) {
            str = gandalfExtendedBannerCarouselComponent.content;
        }
        return gandalfExtendedBannerCarouselComponent.copy(list, gandalfButtonComponent, str);
    }

    public final List<GandalfComponent> component1() {
        return this.gandalfBanners;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GandalfButtonComponent getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final GandalfExtendedBannerCarouselComponent copy(List<? extends GandalfComponent> gandalfBanners, GandalfButtonComponent button, String content) {
        return new GandalfExtendedBannerCarouselComponent(gandalfBanners, button, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfExtendedBannerCarouselComponent)) {
            return false;
        }
        GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent = (GandalfExtendedBannerCarouselComponent) other;
        return s.e(this.gandalfBanners, gandalfExtendedBannerCarouselComponent.gandalfBanners) && s.e(this.button, gandalfExtendedBannerCarouselComponent.button) && s.e(this.content, gandalfExtendedBannerCarouselComponent.content);
    }

    public final GandalfButtonComponent getButton() {
        return this.button;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<GandalfComponent> getGandalfBanners() {
        return this.gandalfBanners;
    }

    public int hashCode() {
        List<GandalfComponent> list = this.gandalfBanners;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        GandalfButtonComponent gandalfButtonComponent = this.button;
        int iHashCode2 = (iHashCode + (gandalfButtonComponent == null ? 0 : gandalfButtonComponent.hashCode())) * 31;
        String str = this.content;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GandalfExtendedBannerCarouselComponent(gandalfBanners=" + this.gandalfBanners + ", button=" + this.button + ", content=" + this.content + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfExtendedBannerCarouselComponent(List<? extends GandalfComponent> list, GandalfButtonComponent gandalfButtonComponent, String str) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfBanners = list;
        this.button = gandalfButtonComponent;
        this.content = str;
    }

    public /* synthetic */ GandalfExtendedBannerCarouselComponent(List list, GandalfButtonComponent gandalfButtonComponent, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : gandalfButtonComponent, (i11 & 4) != 0 ? null : str);
    }
}
