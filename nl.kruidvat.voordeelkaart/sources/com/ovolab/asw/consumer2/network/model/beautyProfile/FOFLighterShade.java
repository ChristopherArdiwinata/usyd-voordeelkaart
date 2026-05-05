package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BeautyProfileFOF.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFLighterShade;", "", "colorHex", "", "productSKU", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getColorHex", "()Ljava/lang/String;", "getProductSKU", "id", "getId", "multi", "", "getMulti", "()Z", "toBeautyProfile", "", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfile;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FOFLighterShade {
    private final String colorHex;
    private final String id;
    private final boolean multi;
    private final String productSKU;

    public FOFLighterShade(String str, String productSKU) {
        s.i(productSKU, "productSKU");
        this.colorHex = str;
        this.productSKU = productSKU;
        this.id = BeautyProfileFOF.FOF_LIGHTER_SHADE_API_KEY;
        this.multi = true;
    }

    public static /* synthetic */ FOFLighterShade copy$default(FOFLighterShade fOFLighterShade, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = fOFLighterShade.colorHex;
        }
        if ((i11 & 2) != 0) {
            str2 = fOFLighterShade.productSKU;
        }
        return fOFLighterShade.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColorHex() {
        return this.colorHex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductSKU() {
        return this.productSKU;
    }

    public final FOFLighterShade copy(String colorHex, String productSKU) {
        s.i(productSKU, "productSKU");
        return new FOFLighterShade(colorHex, productSKU);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FOFLighterShade)) {
            return false;
        }
        FOFLighterShade fOFLighterShade = (FOFLighterShade) other;
        return s.e(this.colorHex, fOFLighterShade.colorHex) && s.e(this.productSKU, fOFLighterShade.productSKU);
    }

    public final String getColorHex() {
        return this.colorHex;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getMulti() {
        return this.multi;
    }

    public final String getProductSKU() {
        return this.productSKU;
    }

    public int hashCode() {
        String str = this.colorHex;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.productSKU.hashCode();
    }

    public final List<BeautyProfile> toBeautyProfile() {
        return u.q(new BeautyProfile(this.id, this.colorHex, Boolean.valueOf(this.multi), null, 8, null), new BeautyProfile(this.id, this.productSKU, Boolean.valueOf(this.multi), null, 8, null));
    }

    public String toString() {
        return "FOFLighterShade(colorHex=" + this.colorHex + ", productSKU=" + this.productSKU + ')';
    }
}
