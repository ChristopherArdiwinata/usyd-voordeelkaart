package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfTitleComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfTitleComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "paragraph", "", "colorText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getParagraph", "()Ljava/lang/String;", "getColorText", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfTitleComponent extends GandalfComponent {

    @SerializedName("colorText")
    private final String colorText;

    @SerializedName("paragraph")
    private final String paragraph;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfTitleComponent() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GandalfTitleComponent copy$default(GandalfTitleComponent gandalfTitleComponent, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfTitleComponent.paragraph;
        }
        if ((i11 & 2) != 0) {
            str2 = gandalfTitleComponent.colorText;
        }
        return gandalfTitleComponent.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParagraph() {
        return this.paragraph;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColorText() {
        return this.colorText;
    }

    public final GandalfTitleComponent copy(String paragraph, String colorText) {
        return new GandalfTitleComponent(paragraph, colorText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfTitleComponent)) {
            return false;
        }
        GandalfTitleComponent gandalfTitleComponent = (GandalfTitleComponent) other;
        return s.e(this.paragraph, gandalfTitleComponent.paragraph) && s.e(this.colorText, gandalfTitleComponent.colorText);
    }

    public final String getColorText() {
        return this.colorText;
    }

    public final String getParagraph() {
        return this.paragraph;
    }

    public int hashCode() {
        String str = this.paragraph;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.colorText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GandalfTitleComponent(paragraph=" + this.paragraph + ", colorText=" + this.colorText + ')';
    }

    public GandalfTitleComponent(String str, String str2) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.paragraph = str;
        this.colorText = str2;
    }

    public /* synthetic */ GandalfTitleComponent(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2);
    }
}
