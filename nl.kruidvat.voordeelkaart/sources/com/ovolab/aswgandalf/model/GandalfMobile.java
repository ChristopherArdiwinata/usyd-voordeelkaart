package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfMobile.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfMobile;", "", "mobile", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfImage;)V", "getMobile", "()Lcom/ovolab/aswgandalf/model/GandalfImage;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfMobile {

    @SerializedName("mobile")
    private final GandalfImage mobile;

    public GandalfMobile(GandalfImage gandalfImage) {
        this.mobile = gandalfImage;
    }

    public static /* synthetic */ GandalfMobile copy$default(GandalfMobile gandalfMobile, GandalfImage gandalfImage, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfImage = gandalfMobile.mobile;
        }
        return gandalfMobile.copy(gandalfImage);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfImage getMobile() {
        return this.mobile;
    }

    public final GandalfMobile copy(GandalfImage mobile) {
        return new GandalfMobile(mobile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfMobile) && s.e(this.mobile, ((GandalfMobile) other).mobile);
    }

    public final GandalfImage getMobile() {
        return this.mobile;
    }

    public int hashCode() {
        GandalfImage gandalfImage = this.mobile;
        if (gandalfImage == null) {
            return 0;
        }
        return gandalfImage.hashCode();
    }

    public String toString() {
        return "GandalfMobile(mobile=" + this.mobile + ')';
    }
}
