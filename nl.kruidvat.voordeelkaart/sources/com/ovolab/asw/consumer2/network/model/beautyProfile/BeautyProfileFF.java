package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BeautyProfileFF.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileFF;", "", "favorites", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFFavorites;", "gender", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFGender;", "intensity", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFIntensity;", "scents", "", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFScent;", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFFavorites;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFGender;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFIntensity;Ljava/util/List;)V", "getFavorites", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFFavorites;", "getGender", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFGender;", "getIntensity", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFIntensity;", "getScents", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BeautyProfileFF {
    public static final String FF_FAVORITES_API_KEY = "ff_favorites";
    public static final String FF_GENDER_API_KEY = "ff_gender";
    public static final String FF_INTENSITY_API_KEY = "ff_intensity";
    public static final String FF_SCENTS_API_KEY = "ff_scents";
    private final FFFavorites favorites;
    private final FFGender gender;
    private final FFIntensity intensity;
    private final List<FFScent> scents;

    public BeautyProfileFF(FFFavorites fFFavorites, FFGender fFGender, FFIntensity fFIntensity, List<FFScent> list) {
        this.favorites = fFFavorites;
        this.gender = fFGender;
        this.intensity = fFIntensity;
        this.scents = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BeautyProfileFF copy$default(BeautyProfileFF beautyProfileFF, FFFavorites fFFavorites, FFGender fFGender, FFIntensity fFIntensity, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fFFavorites = beautyProfileFF.favorites;
        }
        if ((i11 & 2) != 0) {
            fFGender = beautyProfileFF.gender;
        }
        if ((i11 & 4) != 0) {
            fFIntensity = beautyProfileFF.intensity;
        }
        if ((i11 & 8) != 0) {
            list = beautyProfileFF.scents;
        }
        return beautyProfileFF.copy(fFFavorites, fFGender, fFIntensity, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FFFavorites getFavorites() {
        return this.favorites;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FFGender getGender() {
        return this.gender;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FFIntensity getIntensity() {
        return this.intensity;
    }

    public final List<FFScent> component4() {
        return this.scents;
    }

    public final BeautyProfileFF copy(FFFavorites favorites, FFGender gender, FFIntensity intensity, List<FFScent> scents) {
        return new BeautyProfileFF(favorites, gender, intensity, scents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeautyProfileFF)) {
            return false;
        }
        BeautyProfileFF beautyProfileFF = (BeautyProfileFF) other;
        return s.e(this.favorites, beautyProfileFF.favorites) && s.e(this.gender, beautyProfileFF.gender) && s.e(this.intensity, beautyProfileFF.intensity) && s.e(this.scents, beautyProfileFF.scents);
    }

    public final FFFavorites getFavorites() {
        return this.favorites;
    }

    public final FFGender getGender() {
        return this.gender;
    }

    public final FFIntensity getIntensity() {
        return this.intensity;
    }

    public final List<FFScent> getScents() {
        return this.scents;
    }

    public int hashCode() {
        FFFavorites fFFavorites = this.favorites;
        int iHashCode = (fFFavorites == null ? 0 : fFFavorites.hashCode()) * 31;
        FFGender fFGender = this.gender;
        int iHashCode2 = (iHashCode + (fFGender == null ? 0 : fFGender.hashCode())) * 31;
        FFIntensity fFIntensity = this.intensity;
        int iHashCode3 = (iHashCode2 + (fFIntensity == null ? 0 : fFIntensity.hashCode())) * 31;
        List<FFScent> list = this.scents;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "BeautyProfileFF(favorites=" + this.favorites + ", gender=" + this.gender + ", intensity=" + this.intensity + ", scents=" + this.scents + ')';
    }
}
