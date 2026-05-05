package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfCMSLinkComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCMSLinkComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "linkName", "", "localizedUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkName", "()Ljava/lang/String;", "getLocalizedUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfCMSLinkComponent extends GandalfComponent {

    @SerializedName("linkName")
    private final String linkName;

    @SerializedName("localizedUrl")
    private final String localizedUrl;

    public GandalfCMSLinkComponent(String str, String str2) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.linkName = str;
        this.localizedUrl = str2;
    }

    public static /* synthetic */ GandalfCMSLinkComponent copy$default(GandalfCMSLinkComponent gandalfCMSLinkComponent, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfCMSLinkComponent.linkName;
        }
        if ((i11 & 2) != 0) {
            str2 = gandalfCMSLinkComponent.localizedUrl;
        }
        return gandalfCMSLinkComponent.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocalizedUrl() {
        return this.localizedUrl;
    }

    public final GandalfCMSLinkComponent copy(String linkName, String localizedUrl) {
        return new GandalfCMSLinkComponent(linkName, localizedUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfCMSLinkComponent)) {
            return false;
        }
        GandalfCMSLinkComponent gandalfCMSLinkComponent = (GandalfCMSLinkComponent) other;
        return s.e(this.linkName, gandalfCMSLinkComponent.linkName) && s.e(this.localizedUrl, gandalfCMSLinkComponent.localizedUrl);
    }

    public final String getLinkName() {
        return this.linkName;
    }

    public final String getLocalizedUrl() {
        return this.localizedUrl;
    }

    public int hashCode() {
        String str = this.linkName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.localizedUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GandalfCMSLinkComponent(linkName=" + this.linkName + ", localizedUrl=" + this.localizedUrl + ')';
    }
}
