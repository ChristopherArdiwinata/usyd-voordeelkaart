package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BeautyProfileHC.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCCurrentColor;", "", "value", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCCurrentColorEnum;", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCCurrentColorEnum;)V", "getValue", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCCurrentColorEnum;", "id", "", "getId", "()Ljava/lang/String;", "multi", "", "getMulti", "()Z", "toBeautyProfile", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfile;", "component1", "copy", "equals", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class HCCurrentColor {
    private final String id;
    private final boolean multi;
    private final HCCurrentColorEnum value;

    public HCCurrentColor(HCCurrentColorEnum value) {
        s.i(value, "value");
        this.value = value;
        this.id = BeautyProfileHC.HC_CURRENT_COLOR_API_KEY;
    }

    public static /* synthetic */ HCCurrentColor copy$default(HCCurrentColor hCCurrentColor, HCCurrentColorEnum hCCurrentColorEnum, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hCCurrentColorEnum = hCCurrentColor.value;
        }
        return hCCurrentColor.copy(hCCurrentColorEnum);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HCCurrentColorEnum getValue() {
        return this.value;
    }

    public final HCCurrentColor copy(HCCurrentColorEnum value) {
        s.i(value, "value");
        return new HCCurrentColor(value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HCCurrentColor) && this.value == ((HCCurrentColor) other).value;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getMulti() {
        return this.multi;
    }

    public final HCCurrentColorEnum getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public final BeautyProfile toBeautyProfile() {
        return new BeautyProfile(this.id, this.value, Boolean.valueOf(this.multi), null, 8, null);
    }

    public String toString() {
        return "HCCurrentColor(value=" + this.value + ')';
    }
}
