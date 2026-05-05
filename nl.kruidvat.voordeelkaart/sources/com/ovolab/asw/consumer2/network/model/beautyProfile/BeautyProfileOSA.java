package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BeautyProfileOSA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b8\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 [2\u00020\u0001:\u0001[Bù\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0005¢\u0006\u0004\b\u001f\u0010 J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010A\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010B\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010C\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010D\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010E\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010F\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010G\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010H\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010I\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010J\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010K\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010L\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010M\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010N\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010O\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010P\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010Q\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010R\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010(J\u0011\u0010S\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0005HÆ\u0003J®\u0002\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010UJ\u0013\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Y\u001a\u00020\nHÖ\u0001J\t\u0010Z\u001a\u00020\u001eHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b*\u0010(R\u001a\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b+\u0010(R\u001a\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b,\u0010(R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b-\u0010(R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b.\u0010(R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b/\u0010(R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b0\u0010(R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b1\u0010(R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b2\u0010(R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b3\u0010(R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b4\u0010(R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b5\u0010(R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b6\u0010(R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b7\u0010(R\u001a\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b8\u0010(R\u001a\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b9\u0010(R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b:\u0010(R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b;\u0010(R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010$¨\u0006\\"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileOSA;", "", "skinType", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinType;", "skinConcerns", "", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinConcern;", "skinCareRoutine", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinRoutine;", "selfieOverall", "", "selfieRedness", "selfieAcne", "selfieDarkCircles", "selfieEyeBags", "selfieWrinkles", "selfiePoreDilation", "selfieSkinSagging", "selfieSkinFirmness", "selfieSkinShine", "selfieDullSkin", "selfieTexture", "selfieUnevenSkinTone", "selfieSmoothness", "selfieRadiance", "selfieDarkSpots", "selfieMelasma", "selfieHyperPigmentation", "selfieFreckles", "skinProduct", "", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinType;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinRoutine;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getSkinType", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinType;", "getSkinConcerns", "()Ljava/util/List;", "getSkinCareRoutine", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinRoutine;", "getSelfieOverall", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSelfieRedness", "getSelfieAcne", "getSelfieDarkCircles", "getSelfieEyeBags", "getSelfieWrinkles", "getSelfiePoreDilation", "getSelfieSkinSagging", "getSelfieSkinFirmness", "getSelfieSkinShine", "getSelfieDullSkin", "getSelfieTexture", "getSelfieUnevenSkinTone", "getSelfieSmoothness", "getSelfieRadiance", "getSelfieDarkSpots", "getSelfieMelasma", "getSelfieHyperPigmentation", "getSelfieFreckles", "getSkinProduct", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinType;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinRoutine;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileOSA;", "equals", "", "other", "hashCode", "toString", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BeautyProfileOSA {
    public static final String OSA_ACNE_API_KEY = "osa_acne";
    public static final String OSA_DARK_CIRCLES_API_KEY = "osa_darkcircles";
    public static final String OSA_DARK_SPOTS_API_KEY = "osa_darkspots";
    public static final String OSA_DULL_SKIN_API_KEY = "osa_dullskin";
    public static final String OSA_EYE_BAGS_API_KEY = "osa_eyebags";
    public static final String OSA_FRECKLES_API_KEY = "osa_freckles";
    public static final String OSA_HYPER_PIGMENTATION_API_KEY = "osa_hyperpigmentation";
    public static final String OSA_MELASMA_API_KEY = "osa_melasma";
    public static final String OSA_OVERALL_API_KEY = "osa_overall";
    public static final String OSA_PORE_DILATION_API_KEY = "osa_poreDilation";
    public static final String OSA_RADIANCE_API_KEY = "osa_radiance";
    public static final String OSA_REDNESS_API_KEY = "osa_redness";
    public static final String OSA_SKINCARE_ROUTINE_API_KEY = "osa_skincareroutine";
    public static final String OSA_SKIN_CONCERNS_API_KEY = "osa_skin_concerns";
    public static final String OSA_SKIN_FIRMNESS_API_KEY = "osa_skinfirmness";
    public static final String OSA_SKIN_PRODUCT_API_KEY = "osa_products";
    public static final String OSA_SKIN_SAGGING_API_KEY = "osa_skinsagging";
    public static final String OSA_SKIN_SHINE_API_KEY = "osa_skinshine";
    public static final String OSA_SKIN_TYPE_API_KEY = "osa_skin_type";
    public static final String OSA_SMOOTHNESS_API_KEY = "osa_smoothness";
    public static final String OSA_TEXTURE_API_KEY = "osa_texture";
    public static final String OSA_UNEVEN_SKINTONE_API_KEY = "osa_unevenskintone";
    public static final String OSA_WRINKLES_API_KEY = "osa_wrinkles";

    @SerializedName(OSA_ACNE_API_KEY)
    private final Integer selfieAcne;

    @SerializedName(OSA_DARK_CIRCLES_API_KEY)
    private final Integer selfieDarkCircles;

    @SerializedName(OSA_DARK_SPOTS_API_KEY)
    private final Integer selfieDarkSpots;

    @SerializedName(OSA_DULL_SKIN_API_KEY)
    private final Integer selfieDullSkin;

    @SerializedName(OSA_EYE_BAGS_API_KEY)
    private final Integer selfieEyeBags;

    @SerializedName(OSA_FRECKLES_API_KEY)
    private final Integer selfieFreckles;

    @SerializedName(OSA_HYPER_PIGMENTATION_API_KEY)
    private final Integer selfieHyperPigmentation;

    @SerializedName(OSA_MELASMA_API_KEY)
    private final Integer selfieMelasma;

    @SerializedName(OSA_OVERALL_API_KEY)
    private final Integer selfieOverall;

    @SerializedName(OSA_PORE_DILATION_API_KEY)
    private final Integer selfiePoreDilation;

    @SerializedName(OSA_RADIANCE_API_KEY)
    private final Integer selfieRadiance;

    @SerializedName(OSA_REDNESS_API_KEY)
    private final Integer selfieRedness;

    @SerializedName(OSA_SKIN_FIRMNESS_API_KEY)
    private final Integer selfieSkinFirmness;

    @SerializedName(OSA_SKIN_SAGGING_API_KEY)
    private final Integer selfieSkinSagging;

    @SerializedName(OSA_SKIN_SHINE_API_KEY)
    private final Integer selfieSkinShine;

    @SerializedName(OSA_SMOOTHNESS_API_KEY)
    private final Integer selfieSmoothness;

    @SerializedName(OSA_TEXTURE_API_KEY)
    private final Integer selfieTexture;

    @SerializedName(OSA_UNEVEN_SKINTONE_API_KEY)
    private final Integer selfieUnevenSkinTone;

    @SerializedName(OSA_WRINKLES_API_KEY)
    private final Integer selfieWrinkles;

    @SerializedName(OSA_SKINCARE_ROUTINE_API_KEY)
    private final OSASkinRoutine skinCareRoutine;

    @SerializedName(OSA_SKIN_CONCERNS_API_KEY)
    private final List<OSASkinConcern> skinConcerns;

    @SerializedName(OSA_SKIN_PRODUCT_API_KEY)
    private final List<String> skinProduct;

    @SerializedName(OSA_SKIN_TYPE_API_KEY)
    private final OSASkinType skinType;

    public BeautyProfileOSA(OSASkinType oSASkinType, List<OSASkinConcern> list, OSASkinRoutine oSASkinRoutine, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, Integer num15, Integer num16, Integer num17, Integer num18, Integer num19, List<String> list2) {
        this.skinType = oSASkinType;
        this.skinConcerns = list;
        this.skinCareRoutine = oSASkinRoutine;
        this.selfieOverall = num;
        this.selfieRedness = num2;
        this.selfieAcne = num3;
        this.selfieDarkCircles = num4;
        this.selfieEyeBags = num5;
        this.selfieWrinkles = num6;
        this.selfiePoreDilation = num7;
        this.selfieSkinSagging = num8;
        this.selfieSkinFirmness = num9;
        this.selfieSkinShine = num10;
        this.selfieDullSkin = num11;
        this.selfieTexture = num12;
        this.selfieUnevenSkinTone = num13;
        this.selfieSmoothness = num14;
        this.selfieRadiance = num15;
        this.selfieDarkSpots = num16;
        this.selfieMelasma = num17;
        this.selfieHyperPigmentation = num18;
        this.selfieFreckles = num19;
        this.skinProduct = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BeautyProfileOSA copy$default(BeautyProfileOSA beautyProfileOSA, OSASkinType oSASkinType, List list, OSASkinRoutine oSASkinRoutine, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, Integer num15, Integer num16, Integer num17, Integer num18, Integer num19, List list2, int i11, Object obj) {
        List list3;
        Integer num20;
        OSASkinType oSASkinType2 = (i11 & 1) != 0 ? beautyProfileOSA.skinType : oSASkinType;
        List list4 = (i11 & 2) != 0 ? beautyProfileOSA.skinConcerns : list;
        OSASkinRoutine oSASkinRoutine2 = (i11 & 4) != 0 ? beautyProfileOSA.skinCareRoutine : oSASkinRoutine;
        Integer num21 = (i11 & 8) != 0 ? beautyProfileOSA.selfieOverall : num;
        Integer num22 = (i11 & 16) != 0 ? beautyProfileOSA.selfieRedness : num2;
        Integer num23 = (i11 & 32) != 0 ? beautyProfileOSA.selfieAcne : num3;
        Integer num24 = (i11 & 64) != 0 ? beautyProfileOSA.selfieDarkCircles : num4;
        Integer num25 = (i11 & 128) != 0 ? beautyProfileOSA.selfieEyeBags : num5;
        Integer num26 = (i11 & 256) != 0 ? beautyProfileOSA.selfieWrinkles : num6;
        Integer num27 = (i11 & 512) != 0 ? beautyProfileOSA.selfiePoreDilation : num7;
        Integer num28 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? beautyProfileOSA.selfieSkinSagging : num8;
        Integer num29 = (i11 & 2048) != 0 ? beautyProfileOSA.selfieSkinFirmness : num9;
        Integer num30 = (i11 & 4096) != 0 ? beautyProfileOSA.selfieSkinShine : num10;
        Integer num31 = (i11 & 8192) != 0 ? beautyProfileOSA.selfieDullSkin : num11;
        OSASkinType oSASkinType3 = oSASkinType2;
        Integer num32 = (i11 & 16384) != 0 ? beautyProfileOSA.selfieTexture : num12;
        Integer num33 = (i11 & 32768) != 0 ? beautyProfileOSA.selfieUnevenSkinTone : num13;
        Integer num34 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? beautyProfileOSA.selfieSmoothness : num14;
        Integer num35 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? beautyProfileOSA.selfieRadiance : num15;
        Integer num36 = (i11 & 262144) != 0 ? beautyProfileOSA.selfieDarkSpots : num16;
        Integer num37 = (i11 & 524288) != 0 ? beautyProfileOSA.selfieMelasma : num17;
        Integer num38 = (i11 & 1048576) != 0 ? beautyProfileOSA.selfieHyperPigmentation : num18;
        Integer num39 = (i11 & 2097152) != 0 ? beautyProfileOSA.selfieFreckles : num19;
        if ((i11 & 4194304) != 0) {
            num20 = num39;
            list3 = beautyProfileOSA.skinProduct;
        } else {
            list3 = list2;
            num20 = num39;
        }
        return beautyProfileOSA.copy(oSASkinType3, list4, oSASkinRoutine2, num21, num22, num23, num24, num25, num26, num27, num28, num29, num30, num31, num32, num33, num34, num35, num36, num37, num38, num20, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OSASkinType getSkinType() {
        return this.skinType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getSelfiePoreDilation() {
        return this.selfiePoreDilation;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getSelfieSkinSagging() {
        return this.selfieSkinSagging;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getSelfieSkinFirmness() {
        return this.selfieSkinFirmness;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getSelfieSkinShine() {
        return this.selfieSkinShine;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getSelfieDullSkin() {
        return this.selfieDullSkin;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getSelfieTexture() {
        return this.selfieTexture;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getSelfieUnevenSkinTone() {
        return this.selfieUnevenSkinTone;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getSelfieSmoothness() {
        return this.selfieSmoothness;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getSelfieRadiance() {
        return this.selfieRadiance;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getSelfieDarkSpots() {
        return this.selfieDarkSpots;
    }

    public final List<OSASkinConcern> component2() {
        return this.skinConcerns;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Integer getSelfieMelasma() {
        return this.selfieMelasma;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getSelfieHyperPigmentation() {
        return this.selfieHyperPigmentation;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getSelfieFreckles() {
        return this.selfieFreckles;
    }

    public final List<String> component23() {
        return this.skinProduct;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OSASkinRoutine getSkinCareRoutine() {
        return this.skinCareRoutine;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSelfieOverall() {
        return this.selfieOverall;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getSelfieRedness() {
        return this.selfieRedness;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getSelfieAcne() {
        return this.selfieAcne;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getSelfieDarkCircles() {
        return this.selfieDarkCircles;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getSelfieEyeBags() {
        return this.selfieEyeBags;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getSelfieWrinkles() {
        return this.selfieWrinkles;
    }

    public final BeautyProfileOSA copy(OSASkinType skinType, List<OSASkinConcern> skinConcerns, OSASkinRoutine skinCareRoutine, Integer selfieOverall, Integer selfieRedness, Integer selfieAcne, Integer selfieDarkCircles, Integer selfieEyeBags, Integer selfieWrinkles, Integer selfiePoreDilation, Integer selfieSkinSagging, Integer selfieSkinFirmness, Integer selfieSkinShine, Integer selfieDullSkin, Integer selfieTexture, Integer selfieUnevenSkinTone, Integer selfieSmoothness, Integer selfieRadiance, Integer selfieDarkSpots, Integer selfieMelasma, Integer selfieHyperPigmentation, Integer selfieFreckles, List<String> skinProduct) {
        return new BeautyProfileOSA(skinType, skinConcerns, skinCareRoutine, selfieOverall, selfieRedness, selfieAcne, selfieDarkCircles, selfieEyeBags, selfieWrinkles, selfiePoreDilation, selfieSkinSagging, selfieSkinFirmness, selfieSkinShine, selfieDullSkin, selfieTexture, selfieUnevenSkinTone, selfieSmoothness, selfieRadiance, selfieDarkSpots, selfieMelasma, selfieHyperPigmentation, selfieFreckles, skinProduct);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeautyProfileOSA)) {
            return false;
        }
        BeautyProfileOSA beautyProfileOSA = (BeautyProfileOSA) other;
        return s.e(this.skinType, beautyProfileOSA.skinType) && s.e(this.skinConcerns, beautyProfileOSA.skinConcerns) && s.e(this.skinCareRoutine, beautyProfileOSA.skinCareRoutine) && s.e(this.selfieOverall, beautyProfileOSA.selfieOverall) && s.e(this.selfieRedness, beautyProfileOSA.selfieRedness) && s.e(this.selfieAcne, beautyProfileOSA.selfieAcne) && s.e(this.selfieDarkCircles, beautyProfileOSA.selfieDarkCircles) && s.e(this.selfieEyeBags, beautyProfileOSA.selfieEyeBags) && s.e(this.selfieWrinkles, beautyProfileOSA.selfieWrinkles) && s.e(this.selfiePoreDilation, beautyProfileOSA.selfiePoreDilation) && s.e(this.selfieSkinSagging, beautyProfileOSA.selfieSkinSagging) && s.e(this.selfieSkinFirmness, beautyProfileOSA.selfieSkinFirmness) && s.e(this.selfieSkinShine, beautyProfileOSA.selfieSkinShine) && s.e(this.selfieDullSkin, beautyProfileOSA.selfieDullSkin) && s.e(this.selfieTexture, beautyProfileOSA.selfieTexture) && s.e(this.selfieUnevenSkinTone, beautyProfileOSA.selfieUnevenSkinTone) && s.e(this.selfieSmoothness, beautyProfileOSA.selfieSmoothness) && s.e(this.selfieRadiance, beautyProfileOSA.selfieRadiance) && s.e(this.selfieDarkSpots, beautyProfileOSA.selfieDarkSpots) && s.e(this.selfieMelasma, beautyProfileOSA.selfieMelasma) && s.e(this.selfieHyperPigmentation, beautyProfileOSA.selfieHyperPigmentation) && s.e(this.selfieFreckles, beautyProfileOSA.selfieFreckles) && s.e(this.skinProduct, beautyProfileOSA.skinProduct);
    }

    public final Integer getSelfieAcne() {
        return this.selfieAcne;
    }

    public final Integer getSelfieDarkCircles() {
        return this.selfieDarkCircles;
    }

    public final Integer getSelfieDarkSpots() {
        return this.selfieDarkSpots;
    }

    public final Integer getSelfieDullSkin() {
        return this.selfieDullSkin;
    }

    public final Integer getSelfieEyeBags() {
        return this.selfieEyeBags;
    }

    public final Integer getSelfieFreckles() {
        return this.selfieFreckles;
    }

    public final Integer getSelfieHyperPigmentation() {
        return this.selfieHyperPigmentation;
    }

    public final Integer getSelfieMelasma() {
        return this.selfieMelasma;
    }

    public final Integer getSelfieOverall() {
        return this.selfieOverall;
    }

    public final Integer getSelfiePoreDilation() {
        return this.selfiePoreDilation;
    }

    public final Integer getSelfieRadiance() {
        return this.selfieRadiance;
    }

    public final Integer getSelfieRedness() {
        return this.selfieRedness;
    }

    public final Integer getSelfieSkinFirmness() {
        return this.selfieSkinFirmness;
    }

    public final Integer getSelfieSkinSagging() {
        return this.selfieSkinSagging;
    }

    public final Integer getSelfieSkinShine() {
        return this.selfieSkinShine;
    }

    public final Integer getSelfieSmoothness() {
        return this.selfieSmoothness;
    }

    public final Integer getSelfieTexture() {
        return this.selfieTexture;
    }

    public final Integer getSelfieUnevenSkinTone() {
        return this.selfieUnevenSkinTone;
    }

    public final Integer getSelfieWrinkles() {
        return this.selfieWrinkles;
    }

    public final OSASkinRoutine getSkinCareRoutine() {
        return this.skinCareRoutine;
    }

    public final List<OSASkinConcern> getSkinConcerns() {
        return this.skinConcerns;
    }

    public final List<String> getSkinProduct() {
        return this.skinProduct;
    }

    public final OSASkinType getSkinType() {
        return this.skinType;
    }

    public int hashCode() {
        OSASkinType oSASkinType = this.skinType;
        int iHashCode = (oSASkinType == null ? 0 : oSASkinType.hashCode()) * 31;
        List<OSASkinConcern> list = this.skinConcerns;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        OSASkinRoutine oSASkinRoutine = this.skinCareRoutine;
        int iHashCode3 = (iHashCode2 + (oSASkinRoutine == null ? 0 : oSASkinRoutine.hashCode())) * 31;
        Integer num = this.selfieOverall;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.selfieRedness;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.selfieAcne;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.selfieDarkCircles;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.selfieEyeBags;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.selfieWrinkles;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.selfiePoreDilation;
        int iHashCode10 = (iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.selfieSkinSagging;
        int iHashCode11 = (iHashCode10 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.selfieSkinFirmness;
        int iHashCode12 = (iHashCode11 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.selfieSkinShine;
        int iHashCode13 = (iHashCode12 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.selfieDullSkin;
        int iHashCode14 = (iHashCode13 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.selfieTexture;
        int iHashCode15 = (iHashCode14 + (num12 == null ? 0 : num12.hashCode())) * 31;
        Integer num13 = this.selfieUnevenSkinTone;
        int iHashCode16 = (iHashCode15 + (num13 == null ? 0 : num13.hashCode())) * 31;
        Integer num14 = this.selfieSmoothness;
        int iHashCode17 = (iHashCode16 + (num14 == null ? 0 : num14.hashCode())) * 31;
        Integer num15 = this.selfieRadiance;
        int iHashCode18 = (iHashCode17 + (num15 == null ? 0 : num15.hashCode())) * 31;
        Integer num16 = this.selfieDarkSpots;
        int iHashCode19 = (iHashCode18 + (num16 == null ? 0 : num16.hashCode())) * 31;
        Integer num17 = this.selfieMelasma;
        int iHashCode20 = (iHashCode19 + (num17 == null ? 0 : num17.hashCode())) * 31;
        Integer num18 = this.selfieHyperPigmentation;
        int iHashCode21 = (iHashCode20 + (num18 == null ? 0 : num18.hashCode())) * 31;
        Integer num19 = this.selfieFreckles;
        int iHashCode22 = (iHashCode21 + (num19 == null ? 0 : num19.hashCode())) * 31;
        List<String> list2 = this.skinProduct;
        return iHashCode22 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "BeautyProfileOSA(skinType=" + this.skinType + ", skinConcerns=" + this.skinConcerns + ", skinCareRoutine=" + this.skinCareRoutine + ", selfieOverall=" + this.selfieOverall + ", selfieRedness=" + this.selfieRedness + ", selfieAcne=" + this.selfieAcne + ", selfieDarkCircles=" + this.selfieDarkCircles + ", selfieEyeBags=" + this.selfieEyeBags + ", selfieWrinkles=" + this.selfieWrinkles + ", selfiePoreDilation=" + this.selfiePoreDilation + ", selfieSkinSagging=" + this.selfieSkinSagging + ", selfieSkinFirmness=" + this.selfieSkinFirmness + ", selfieSkinShine=" + this.selfieSkinShine + ", selfieDullSkin=" + this.selfieDullSkin + ", selfieTexture=" + this.selfieTexture + ", selfieUnevenSkinTone=" + this.selfieUnevenSkinTone + ", selfieSmoothness=" + this.selfieSmoothness + ", selfieRadiance=" + this.selfieRadiance + ", selfieDarkSpots=" + this.selfieDarkSpots + ", selfieMelasma=" + this.selfieMelasma + ", selfieHyperPigmentation=" + this.selfieHyperPigmentation + ", selfieFreckles=" + this.selfieFreckles + ", skinProduct=" + this.skinProduct + ')';
    }
}
