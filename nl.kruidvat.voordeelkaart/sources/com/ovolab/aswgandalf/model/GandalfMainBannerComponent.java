package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: GandalfMainBannerComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfMainBannerComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "colorText", "", "headline", "subtitle", "localizedUrlLink", "urlLink", "contentTitle", "contentTitleColor", "backgroundMedia", "Lcom/ovolab/aswgandalf/model/GandalfMobile;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfMobile;)V", "getColorText", "()Ljava/lang/String;", "getHeadline", "getSubtitle", "getLocalizedUrlLink", "getUrlLink", "getContentTitle", "getContentTitleColor", "getBackgroundMedia", "()Lcom/ovolab/aswgandalf/model/GandalfMobile;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GandalfMainBannerComponent extends GandalfComponent {

    @SerializedName("backgroundMedia")
    private final GandalfMobile backgroundMedia;

    @SerializedName("colorText")
    private final String colorText;

    @SerializedName("contentTitle")
    private final String contentTitle;

    @SerializedName("contentTitleColor")
    private final String contentTitleColor;

    @SerializedName("headline")
    private final String headline;

    @SerializedName("localizedURLLink")
    private final String localizedUrlLink;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName("urlLink")
    private final String urlLink;

    public GandalfMainBannerComponent(String str, String str2, String str3, String str4, String str5, String str6, String str7, GandalfMobile gandalfMobile) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.colorText = str;
        this.headline = str2;
        this.subtitle = str3;
        this.localizedUrlLink = str4;
        this.urlLink = str5;
        this.contentTitle = str6;
        this.contentTitleColor = str7;
        this.backgroundMedia = gandalfMobile;
    }

    public final GandalfMobile getBackgroundMedia() {
        return this.backgroundMedia;
    }

    public final String getColorText() {
        return this.colorText;
    }

    public final String getContentTitle() {
        return this.contentTitle;
    }

    public final String getContentTitleColor() {
        return this.contentTitleColor;
    }

    public final String getHeadline() {
        return this.headline;
    }

    public final String getLocalizedUrlLink() {
        return this.localizedUrlLink;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getUrlLink() {
        return this.urlLink;
    }
}
