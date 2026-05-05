package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BeautyProfileFOF.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001+BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003JW\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileFOF;", "", "bestShade", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFBestShade;", "darkerShade", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFDarkerShade;", "lighterShade", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFLighterShade;", "skinConcerns", "", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinConcern;", "skinTone", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinTone;", "skinType", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinType;", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFBestShade;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFDarkerShade;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFLighterShade;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinTone;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinType;)V", "getBestShade", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFBestShade;", "getDarkerShade", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFDarkerShade;", "getLighterShade", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFLighterShade;", "getSkinConcerns", "()Ljava/util/List;", "getSkinTone", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinTone;", "getSkinType", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BeautyProfileFOF {
    public static final String FOF_BEST_SHADE_API_KEY = "fof_best";
    public static final String FOF_DARKER_SHADE_API_KEY = "fof_darker";
    public static final String FOF_LIGHTER_SHADE_API_KEY = "fof_lighter";
    public static final String FOF_SKIN_CONCERNS_API_KEY = "fof_skinconcerns";
    public static final String FOF_SKIN_TONE_API_KEY = "fof_skintone";
    public static final String FOF_SKIN_TYPE_API_KEY = "fof_skintype";
    private final FOFBestShade bestShade;
    private final FOFDarkerShade darkerShade;
    private final FOFLighterShade lighterShade;
    private final List<FOFSkinConcern> skinConcerns;
    private final FOFSkinTone skinTone;
    private final FOFSkinType skinType;

    public BeautyProfileFOF(FOFBestShade fOFBestShade, FOFDarkerShade fOFDarkerShade, FOFLighterShade fOFLighterShade, List<FOFSkinConcern> list, FOFSkinTone fOFSkinTone, FOFSkinType fOFSkinType) {
        this.bestShade = fOFBestShade;
        this.darkerShade = fOFDarkerShade;
        this.lighterShade = fOFLighterShade;
        this.skinConcerns = list;
        this.skinTone = fOFSkinTone;
        this.skinType = fOFSkinType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BeautyProfileFOF copy$default(BeautyProfileFOF beautyProfileFOF, FOFBestShade fOFBestShade, FOFDarkerShade fOFDarkerShade, FOFLighterShade fOFLighterShade, List list, FOFSkinTone fOFSkinTone, FOFSkinType fOFSkinType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fOFBestShade = beautyProfileFOF.bestShade;
        }
        if ((i11 & 2) != 0) {
            fOFDarkerShade = beautyProfileFOF.darkerShade;
        }
        if ((i11 & 4) != 0) {
            fOFLighterShade = beautyProfileFOF.lighterShade;
        }
        if ((i11 & 8) != 0) {
            list = beautyProfileFOF.skinConcerns;
        }
        if ((i11 & 16) != 0) {
            fOFSkinTone = beautyProfileFOF.skinTone;
        }
        if ((i11 & 32) != 0) {
            fOFSkinType = beautyProfileFOF.skinType;
        }
        FOFSkinTone fOFSkinTone2 = fOFSkinTone;
        FOFSkinType fOFSkinType2 = fOFSkinType;
        return beautyProfileFOF.copy(fOFBestShade, fOFDarkerShade, fOFLighterShade, list, fOFSkinTone2, fOFSkinType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FOFBestShade getBestShade() {
        return this.bestShade;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FOFDarkerShade getDarkerShade() {
        return this.darkerShade;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FOFLighterShade getLighterShade() {
        return this.lighterShade;
    }

    public final List<FOFSkinConcern> component4() {
        return this.skinConcerns;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FOFSkinTone getSkinTone() {
        return this.skinTone;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FOFSkinType getSkinType() {
        return this.skinType;
    }

    public final BeautyProfileFOF copy(FOFBestShade bestShade, FOFDarkerShade darkerShade, FOFLighterShade lighterShade, List<FOFSkinConcern> skinConcerns, FOFSkinTone skinTone, FOFSkinType skinType) {
        return new BeautyProfileFOF(bestShade, darkerShade, lighterShade, skinConcerns, skinTone, skinType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeautyProfileFOF)) {
            return false;
        }
        BeautyProfileFOF beautyProfileFOF = (BeautyProfileFOF) other;
        return s.e(this.bestShade, beautyProfileFOF.bestShade) && s.e(this.darkerShade, beautyProfileFOF.darkerShade) && s.e(this.lighterShade, beautyProfileFOF.lighterShade) && s.e(this.skinConcerns, beautyProfileFOF.skinConcerns) && s.e(this.skinTone, beautyProfileFOF.skinTone) && s.e(this.skinType, beautyProfileFOF.skinType);
    }

    public final FOFBestShade getBestShade() {
        return this.bestShade;
    }

    public final FOFDarkerShade getDarkerShade() {
        return this.darkerShade;
    }

    public final FOFLighterShade getLighterShade() {
        return this.lighterShade;
    }

    public final List<FOFSkinConcern> getSkinConcerns() {
        return this.skinConcerns;
    }

    public final FOFSkinTone getSkinTone() {
        return this.skinTone;
    }

    public final FOFSkinType getSkinType() {
        return this.skinType;
    }

    public int hashCode() {
        FOFBestShade fOFBestShade = this.bestShade;
        int iHashCode = (fOFBestShade == null ? 0 : fOFBestShade.hashCode()) * 31;
        FOFDarkerShade fOFDarkerShade = this.darkerShade;
        int iHashCode2 = (iHashCode + (fOFDarkerShade == null ? 0 : fOFDarkerShade.hashCode())) * 31;
        FOFLighterShade fOFLighterShade = this.lighterShade;
        int iHashCode3 = (iHashCode2 + (fOFLighterShade == null ? 0 : fOFLighterShade.hashCode())) * 31;
        List<FOFSkinConcern> list = this.skinConcerns;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        FOFSkinTone fOFSkinTone = this.skinTone;
        int iHashCode5 = (iHashCode4 + (fOFSkinTone == null ? 0 : fOFSkinTone.hashCode())) * 31;
        FOFSkinType fOFSkinType = this.skinType;
        return iHashCode5 + (fOFSkinType != null ? fOFSkinType.hashCode() : 0);
    }

    public String toString() {
        return "BeautyProfileFOF(bestShade=" + this.bestShade + ", darkerShade=" + this.darkerShade + ", lighterShade=" + this.lighterShade + ", skinConcerns=" + this.skinConcerns + ", skinTone=" + this.skinTone + ", skinType=" + this.skinType + ')';
    }
}
