package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BeautyProfileHC.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileHC;", "", "currentColor", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCCurrentColor;", "chosenColor", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCChosenColor;", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCCurrentColor;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCChosenColor;)V", "getCurrentColor", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCCurrentColor;", "getChosenColor", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCChosenColor;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BeautyProfileHC {
    public static final String HC_CHOSEN_COLOR_API_KEY = "hc_chosen_color";
    public static final String HC_CURRENT_COLOR_API_KEY = "hc_current_color";
    private final HCChosenColor chosenColor;
    private final HCCurrentColor currentColor;

    public BeautyProfileHC(HCCurrentColor hCCurrentColor, HCChosenColor hCChosenColor) {
        this.currentColor = hCCurrentColor;
        this.chosenColor = hCChosenColor;
    }

    public static /* synthetic */ BeautyProfileHC copy$default(BeautyProfileHC beautyProfileHC, HCCurrentColor hCCurrentColor, HCChosenColor hCChosenColor, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hCCurrentColor = beautyProfileHC.currentColor;
        }
        if ((i11 & 2) != 0) {
            hCChosenColor = beautyProfileHC.chosenColor;
        }
        return beautyProfileHC.copy(hCCurrentColor, hCChosenColor);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HCCurrentColor getCurrentColor() {
        return this.currentColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HCChosenColor getChosenColor() {
        return this.chosenColor;
    }

    public final BeautyProfileHC copy(HCCurrentColor currentColor, HCChosenColor chosenColor) {
        return new BeautyProfileHC(currentColor, chosenColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeautyProfileHC)) {
            return false;
        }
        BeautyProfileHC beautyProfileHC = (BeautyProfileHC) other;
        return s.e(this.currentColor, beautyProfileHC.currentColor) && s.e(this.chosenColor, beautyProfileHC.chosenColor);
    }

    public final HCChosenColor getChosenColor() {
        return this.chosenColor;
    }

    public final HCCurrentColor getCurrentColor() {
        return this.currentColor;
    }

    public int hashCode() {
        HCCurrentColor hCCurrentColor = this.currentColor;
        int iHashCode = (hCCurrentColor == null ? 0 : hCCurrentColor.hashCode()) * 31;
        HCChosenColor hCChosenColor = this.chosenColor;
        return iHashCode + (hCChosenColor != null ? hCChosenColor.hashCode() : 0);
    }

    public String toString() {
        return "BeautyProfileHC(currentColor=" + this.currentColor + ", chosenColor=" + this.chosenColor + ')';
    }
}
