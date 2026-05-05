package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfTextComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfTextComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfIconLinkComponents", "", "Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", "urlLink", "", "localizedUrl", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getGandalfIconLinkComponents", "()Ljava/util/List;", "getUrlLink", "()Ljava/lang/String;", "getLocalizedUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfTextComponent extends GandalfComponent {

    @SerializedName("gandalfIconLinkComponents")
    private final List<GandalfIconLinkComponent> gandalfIconLinkComponents;

    @SerializedName("localizedUrl")
    private final String localizedUrl;

    @SerializedName("urlLink")
    private final String urlLink;

    public GandalfTextComponent(List<GandalfIconLinkComponent> list, String str, String str2) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfIconLinkComponents = list;
        this.urlLink = str;
        this.localizedUrl = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfTextComponent copy$default(GandalfTextComponent gandalfTextComponent, List list, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfTextComponent.gandalfIconLinkComponents;
        }
        if ((i11 & 2) != 0) {
            str = gandalfTextComponent.urlLink;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfTextComponent.localizedUrl;
        }
        return gandalfTextComponent.copy(list, str, str2);
    }

    public final List<GandalfIconLinkComponent> component1() {
        return this.gandalfIconLinkComponents;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocalizedUrl() {
        return this.localizedUrl;
    }

    public final GandalfTextComponent copy(List<GandalfIconLinkComponent> gandalfIconLinkComponents, String urlLink, String localizedUrl) {
        return new GandalfTextComponent(gandalfIconLinkComponents, urlLink, localizedUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfTextComponent)) {
            return false;
        }
        GandalfTextComponent gandalfTextComponent = (GandalfTextComponent) other;
        return s.e(this.gandalfIconLinkComponents, gandalfTextComponent.gandalfIconLinkComponents) && s.e(this.urlLink, gandalfTextComponent.urlLink) && s.e(this.localizedUrl, gandalfTextComponent.localizedUrl);
    }

    public final List<GandalfIconLinkComponent> getGandalfIconLinkComponents() {
        return this.gandalfIconLinkComponents;
    }

    public final String getLocalizedUrl() {
        return this.localizedUrl;
    }

    public final String getUrlLink() {
        return this.urlLink;
    }

    public int hashCode() {
        List<GandalfIconLinkComponent> list = this.gandalfIconLinkComponents;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.urlLink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.localizedUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GandalfTextComponent(gandalfIconLinkComponents=" + this.gandalfIconLinkComponents + ", urlLink=" + this.urlLink + ", localizedUrl=" + this.localizedUrl + ')';
    }
}
