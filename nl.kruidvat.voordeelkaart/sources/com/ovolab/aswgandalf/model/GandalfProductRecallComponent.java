package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: GandalfProductRecallComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfProductRecallComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "text", "", "titleColor", "date", "link", "Lcom/ovolab/aswgandalf/model/GandalfCMSLinkComponent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfCMSLinkComponent;)V", "getText", "()Ljava/lang/String;", "getTitleColor", "getDate", "getLink", "()Lcom/ovolab/aswgandalf/model/GandalfCMSLinkComponent;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GandalfProductRecallComponent extends GandalfComponent {

    @SerializedName("date")
    private final String date;

    @SerializedName("link")
    private final GandalfCMSLinkComponent link;

    @SerializedName("text")
    private final String text;

    @SerializedName("titleColor")
    private final String titleColor;

    public GandalfProductRecallComponent(String str, String str2, String str3, GandalfCMSLinkComponent gandalfCMSLinkComponent) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.text = str;
        this.titleColor = str2;
        this.date = str3;
        this.link = gandalfCMSLinkComponent;
    }

    public final String getDate() {
        return this.date;
    }

    public final GandalfCMSLinkComponent getLink() {
        return this.link;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }
}
