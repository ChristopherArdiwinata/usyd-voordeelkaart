package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.user.Gender;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Review.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u001d\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\n¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\n¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010/J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010/J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010/J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010/J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010/J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010/J\u0010\u00106\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b6\u0010-J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010/J\u0012\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010/J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010/J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010/J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010/J\u0010\u0010>\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b>\u0010-J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010/J\u0018\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010/J\u0012\u0010E\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bE\u0010/J\u0012\u0010F\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bF\u0010/J\u0012\u0010G\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0012\u0010I\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u0010/J\u0012\u0010J\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bJ\u0010/J\u0012\u0010K\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bK\u0010/J\u0012\u0010L\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\bL\u0010MJÊ\u0002\u0010N\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0013\u001a\u00020\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"HÆ\u0001¢\u0006\u0004\bN\u0010OJ\u0010\u0010P\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bP\u0010/J\u0010\u0010Q\u001a\u00020\nHÖ\u0001¢\u0006\u0004\bQ\u0010-J\u001a\u0010T\u001a\u00020\"2\b\u0010S\u001a\u0004\u0018\u00010RHÖ\u0003¢\u0006\u0004\bT\u0010UR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010V\u001a\u0004\bW\u0010/R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010V\u001a\u0004\bX\u0010/R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010V\u001a\u0004\bY\u0010/R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010V\u001a\u0004\bZ\u0010/R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010V\u001a\u0004\b[\u0010/R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010V\u001a\u0004\b\\\u0010/R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010V\u001a\u0004\b]\u0010/R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010^\u001a\u0004\b_\u0010-R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010V\u001a\u0004\b`\u0010/R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010a\u001a\u0004\bb\u00109R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010V\u001a\u0004\bc\u0010/R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010V\u001a\u0004\bd\u0010/R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010V\u001a\u0004\be\u0010/R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010V\u001a\u0004\bf\u0010/R\u001a\u0010\u0013\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010^\u001a\u0004\bg\u0010-R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010V\u001a\u0004\bh\u0010/R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010i\u001a\u0004\bj\u0010AR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010k\u001a\u0004\bl\u0010CR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010V\u001a\u0004\bm\u0010/R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010V\u001a\u0004\bn\u0010/R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010V\u001a\u0004\bo\u0010/R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010p\u001a\u0004\bq\u0010HR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010V\u001a\u0004\br\u0010/R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010V\u001a\u0004\bs\u0010/R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010V\u001a\u0004\bt\u0010/R\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010u\u001a\u0004\bv\u0010M¨\u0006w"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Review;", "Landroid/os/Parcelable;", "", "alias", "age", "comment", "con1", "con2", "con3", "date", "", "dislikes", "eyeColor", "Lcom/ovolab/asw/consumer2/network/model/user/Gender;", "gender", "hairColor", "hairType", "headline", "id", "likes", "localizedGender", "", "Lcom/ovolab/asw/consumer2/network/model/product/MediasUrlData;", "mediasUrlData", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "principal", "pro1", "pro2", "pro3", "", "rating", "skinTone", "skinType", "variantBought", "", "verifiedPurchase", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/Gender;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()Lcom/ovolab/asw/consumer2/network/model/user/Gender;", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "()Ljava/util/List;", "component18", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "component19", "component20", "component21", "component22", "()Ljava/lang/Double;", "component23", "component24", "component25", "component26", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/Gender;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/product/Review;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAlias", "getAge", "getComment", "getCon1", "getCon2", "getCon3", "getDate", "I", "getDislikes", "getEyeColor", "Lcom/ovolab/asw/consumer2/network/model/user/Gender;", "getGender", "getHairColor", "getHairType", "getHeadline", "getId", "getLikes", "getLocalizedGender", "Ljava/util/List;", "getMediasUrlData", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "getPrincipal", "getPro1", "getPro2", "getPro3", "Ljava/lang/Double;", "getRating", "getSkinTone", "getSkinType", "getVariantBought", "Ljava/lang/Boolean;", "getVerifiedPurchase", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Review implements Parcelable {
    public static final Parcelable.Creator<Review> CREATOR = new Creator();

    @SerializedName("age")
    private final String age;

    @SerializedName("alias")
    private final String alias;

    @SerializedName("comment")
    private final String comment;

    @SerializedName("con1")
    private final String con1;

    @SerializedName("con2")
    private final String con2;

    @SerializedName("con3")
    private final String con3;

    @SerializedName("date")
    private final String date;

    @SerializedName("dislikes")
    private final int dislikes;

    @SerializedName("eyeColor")
    private final String eyeColor;

    @SerializedName("gender")
    private final Gender gender;

    @SerializedName("hairColor")
    private final String hairColor;

    @SerializedName("hairType")
    private final String hairType;

    @SerializedName("headline")
    private final String headline;

    @SerializedName("id")
    private final String id;

    @SerializedName("likes")
    private final int likes;

    @SerializedName("localizedGender")
    private final String localizedGender;

    @SerializedName("mediasUrlData")
    private final List<MediasUrlData> mediasUrlData;

    @SerializedName("principal")
    private final User principal;

    @SerializedName("pro1")
    private final String pro1;

    @SerializedName("pro2")
    private final String pro2;

    @SerializedName("pro3")
    private final String pro3;

    @SerializedName("rating")
    private final Double rating;

    @SerializedName("skinTone")
    private final String skinTone;

    @SerializedName("skinType")
    private final String skinType;

    @SerializedName("variantBought")
    private final String variantBought;

    @SerializedName("verifiedPurchase")
    private final Boolean verifiedPurchase;

    /* JADX INFO: compiled from: Review.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Review> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Review createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            String str;
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            int i11 = parcel.readInt();
            String string8 = parcel.readString();
            Gender genderCreateFromParcel = parcel.readInt() == 0 ? null : Gender.CREATOR.createFromParcel(parcel);
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            int i12 = parcel.readInt();
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                str = string;
                arrayList = null;
            } else {
                int i13 = parcel.readInt();
                arrayList = new ArrayList(i13);
                str = string;
                int i14 = 0;
                while (i14 != i13) {
                    arrayList.add(MediasUrlData.CREATOR.createFromParcel(parcel));
                    i14++;
                    i13 = i13;
                }
            }
            User userCreateFromParcel = parcel.readInt() == 0 ? null : User.CREATOR.createFromParcel(parcel);
            String str2 = str;
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string17 = parcel.readString();
            String string18 = parcel.readString();
            String string19 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new Review(str2, string2, string3, string4, string5, string6, string7, i11, string8, genderCreateFromParcel, string9, string10, string11, string12, i12, string13, arrayList, userCreateFromParcel, string14, string15, string16, dValueOf, string17, string18, string19, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Review[] newArray(int i11) {
            return new Review[i11];
        }
    }

    public Review(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, String str8, Gender gender, String str9, String str10, String str11, String str12, int i12, String str13, List<MediasUrlData> list, User user, String str14, String str15, String str16, Double d11, String str17, String str18, String str19, Boolean bool) {
        this.alias = str;
        this.age = str2;
        this.comment = str3;
        this.con1 = str4;
        this.con2 = str5;
        this.con3 = str6;
        this.date = str7;
        this.dislikes = i11;
        this.eyeColor = str8;
        this.gender = gender;
        this.hairColor = str9;
        this.hairType = str10;
        this.headline = str11;
        this.id = str12;
        this.likes = i12;
        this.localizedGender = str13;
        this.mediasUrlData = list;
        this.principal = user;
        this.pro1 = str14;
        this.pro2 = str15;
        this.pro3 = str16;
        this.rating = d11;
        this.skinTone = str17;
        this.skinType = str18;
        this.variantBought = str19;
        this.verifiedPurchase = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Review copy$default(Review review, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, String str8, Gender gender, String str9, String str10, String str11, String str12, int i12, String str13, List list, User user, String str14, String str15, String str16, Double d11, String str17, String str18, String str19, Boolean bool, int i13, Object obj) {
        Boolean bool2;
        String str20;
        String str21 = (i13 & 1) != 0 ? review.alias : str;
        String str22 = (i13 & 2) != 0 ? review.age : str2;
        String str23 = (i13 & 4) != 0 ? review.comment : str3;
        String str24 = (i13 & 8) != 0 ? review.con1 : str4;
        String str25 = (i13 & 16) != 0 ? review.con2 : str5;
        String str26 = (i13 & 32) != 0 ? review.con3 : str6;
        String str27 = (i13 & 64) != 0 ? review.date : str7;
        int i14 = (i13 & 128) != 0 ? review.dislikes : i11;
        String str28 = (i13 & 256) != 0 ? review.eyeColor : str8;
        Gender gender2 = (i13 & 512) != 0 ? review.gender : gender;
        String str29 = (i13 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? review.hairColor : str9;
        String str30 = (i13 & 2048) != 0 ? review.hairType : str10;
        String str31 = (i13 & 4096) != 0 ? review.headline : str11;
        String str32 = (i13 & 8192) != 0 ? review.id : str12;
        String str33 = str21;
        int i15 = (i13 & 16384) != 0 ? review.likes : i12;
        String str34 = (i13 & 32768) != 0 ? review.localizedGender : str13;
        List list2 = (i13 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? review.mediasUrlData : list;
        User user2 = (i13 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? review.principal : user;
        String str35 = (i13 & 262144) != 0 ? review.pro1 : str14;
        String str36 = (i13 & 524288) != 0 ? review.pro2 : str15;
        String str37 = (i13 & 1048576) != 0 ? review.pro3 : str16;
        Double d12 = (i13 & 2097152) != 0 ? review.rating : d11;
        String str38 = (i13 & 4194304) != 0 ? review.skinTone : str17;
        String str39 = (i13 & 8388608) != 0 ? review.skinType : str18;
        String str40 = (i13 & 16777216) != 0 ? review.variantBought : str19;
        if ((i13 & 33554432) != 0) {
            str20 = str40;
            bool2 = review.verifiedPurchase;
        } else {
            bool2 = bool;
            str20 = str40;
        }
        return review.copy(str33, str22, str23, str24, str25, str26, str27, i14, str28, gender2, str29, str30, str31, str32, i15, str34, list2, user2, str35, str36, str37, d12, str38, str39, str20, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Gender getGender() {
        return this.gender;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getHairColor() {
        return this.hairColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getHairType() {
        return this.hairType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getHeadline() {
        return this.headline;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getLikes() {
        return this.likes;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLocalizedGender() {
        return this.localizedGender;
    }

    public final List<MediasUrlData> component17() {
        return this.mediasUrlData;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final User getPrincipal() {
        return this.principal;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPro1() {
        return this.pro1;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAge() {
        return this.age;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPro2() {
        return this.pro2;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getPro3() {
        return this.pro3;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Double getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getSkinTone() {
        return this.skinTone;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getSkinType() {
        return this.skinType;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getVariantBought() {
        return this.variantBought;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Boolean getVerifiedPurchase() {
        return this.verifiedPurchase;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCon1() {
        return this.con1;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCon2() {
        return this.con2;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCon3() {
        return this.con3;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getDislikes() {
        return this.dislikes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEyeColor() {
        return this.eyeColor;
    }

    public final Review copy(String alias, String age, String comment, String con1, String con2, String con3, String date, int dislikes, String eyeColor, Gender gender, String hairColor, String hairType, String headline, String id2, int likes, String localizedGender, List<MediasUrlData> mediasUrlData, User principal, String pro1, String pro2, String pro3, Double rating, String skinTone, String skinType, String variantBought, Boolean verifiedPurchase) {
        return new Review(alias, age, comment, con1, con2, con3, date, dislikes, eyeColor, gender, hairColor, hairType, headline, id2, likes, localizedGender, mediasUrlData, principal, pro1, pro2, pro3, rating, skinTone, skinType, variantBought, verifiedPurchase);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Review)) {
            return false;
        }
        Review review = (Review) other;
        return s.e(this.alias, review.alias) && s.e(this.age, review.age) && s.e(this.comment, review.comment) && s.e(this.con1, review.con1) && s.e(this.con2, review.con2) && s.e(this.con3, review.con3) && s.e(this.date, review.date) && this.dislikes == review.dislikes && s.e(this.eyeColor, review.eyeColor) && this.gender == review.gender && s.e(this.hairColor, review.hairColor) && s.e(this.hairType, review.hairType) && s.e(this.headline, review.headline) && s.e(this.id, review.id) && this.likes == review.likes && s.e(this.localizedGender, review.localizedGender) && s.e(this.mediasUrlData, review.mediasUrlData) && s.e(this.principal, review.principal) && s.e(this.pro1, review.pro1) && s.e(this.pro2, review.pro2) && s.e(this.pro3, review.pro3) && s.e(this.rating, review.rating) && s.e(this.skinTone, review.skinTone) && s.e(this.skinType, review.skinType) && s.e(this.variantBought, review.variantBought) && s.e(this.verifiedPurchase, review.verifiedPurchase);
    }

    public final String getAge() {
        return this.age;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getCon1() {
        return this.con1;
    }

    public final String getCon2() {
        return this.con2;
    }

    public final String getCon3() {
        return this.con3;
    }

    public final String getDate() {
        return this.date;
    }

    public final int getDislikes() {
        return this.dislikes;
    }

    public final String getEyeColor() {
        return this.eyeColor;
    }

    public final Gender getGender() {
        return this.gender;
    }

    public final String getHairColor() {
        return this.hairColor;
    }

    public final String getHairType() {
        return this.hairType;
    }

    public final String getHeadline() {
        return this.headline;
    }

    public final String getId() {
        return this.id;
    }

    public final int getLikes() {
        return this.likes;
    }

    public final String getLocalizedGender() {
        return this.localizedGender;
    }

    public final List<MediasUrlData> getMediasUrlData() {
        return this.mediasUrlData;
    }

    public final User getPrincipal() {
        return this.principal;
    }

    public final String getPro1() {
        return this.pro1;
    }

    public final String getPro2() {
        return this.pro2;
    }

    public final String getPro3() {
        return this.pro3;
    }

    public final Double getRating() {
        return this.rating;
    }

    public final String getSkinTone() {
        return this.skinTone;
    }

    public final String getSkinType() {
        return this.skinType;
    }

    public final String getVariantBought() {
        return this.variantBought;
    }

    public final Boolean getVerifiedPurchase() {
        return this.verifiedPurchase;
    }

    public int hashCode() {
        String str = this.alias;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.age;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.comment;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.con1;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.con2;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.con3;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.date;
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + Integer.hashCode(this.dislikes)) * 31;
        String str8 = this.eyeColor;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Gender gender = this.gender;
        int iHashCode9 = (iHashCode8 + (gender == null ? 0 : gender.hashCode())) * 31;
        String str9 = this.hairColor;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.hairType;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.headline;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.id;
        int iHashCode13 = (((iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31) + Integer.hashCode(this.likes)) * 31;
        String str13 = this.localizedGender;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List<MediasUrlData> list = this.mediasUrlData;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        User user = this.principal;
        int iHashCode16 = (iHashCode15 + (user == null ? 0 : user.hashCode())) * 31;
        String str14 = this.pro1;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.pro2;
        int iHashCode18 = (iHashCode17 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.pro3;
        int iHashCode19 = (iHashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Double d11 = this.rating;
        int iHashCode20 = (iHashCode19 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str17 = this.skinTone;
        int iHashCode21 = (iHashCode20 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.skinType;
        int iHashCode22 = (iHashCode21 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.variantBought;
        int iHashCode23 = (iHashCode22 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Boolean bool = this.verifiedPurchase;
        return iHashCode23 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "Review(alias=" + this.alias + ", age=" + this.age + ", comment=" + this.comment + ", con1=" + this.con1 + ", con2=" + this.con2 + ", con3=" + this.con3 + ", date=" + this.date + ", dislikes=" + this.dislikes + ", eyeColor=" + this.eyeColor + ", gender=" + this.gender + ", hairColor=" + this.hairColor + ", hairType=" + this.hairType + ", headline=" + this.headline + ", id=" + this.id + ", likes=" + this.likes + ", localizedGender=" + this.localizedGender + ", mediasUrlData=" + this.mediasUrlData + ", principal=" + this.principal + ", pro1=" + this.pro1 + ", pro2=" + this.pro2 + ", pro3=" + this.pro3 + ", rating=" + this.rating + ", skinTone=" + this.skinTone + ", skinType=" + this.skinType + ", variantBought=" + this.variantBought + ", verifiedPurchase=" + this.verifiedPurchase + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.alias);
        dest.writeString(this.age);
        dest.writeString(this.comment);
        dest.writeString(this.con1);
        dest.writeString(this.con2);
        dest.writeString(this.con3);
        dest.writeString(this.date);
        dest.writeInt(this.dislikes);
        dest.writeString(this.eyeColor);
        Gender gender = this.gender;
        if (gender == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gender.writeToParcel(dest, flags);
        }
        dest.writeString(this.hairColor);
        dest.writeString(this.hairType);
        dest.writeString(this.headline);
        dest.writeString(this.id);
        dest.writeInt(this.likes);
        dest.writeString(this.localizedGender);
        List<MediasUrlData> list = this.mediasUrlData;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<MediasUrlData> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        User user = this.principal;
        if (user == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            user.writeToParcel(dest, flags);
        }
        dest.writeString(this.pro1);
        dest.writeString(this.pro2);
        dest.writeString(this.pro3);
        Double d11 = this.rating;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.skinTone);
        dest.writeString(this.skinType);
        dest.writeString(this.variantBought);
        Boolean bool = this.verifiedPurchase;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public /* synthetic */ Review(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, String str8, Gender gender, String str9, String str10, String str11, String str12, int i12, String str13, List list, User user, String str14, String str15, String str16, Double d11, String str17, String str18, String str19, Boolean bool, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, (i13 & 128) != 0 ? 0 : i11, str8, gender, str9, str10, str11, str12, (i13 & 16384) != 0 ? 0 : i12, str13, list, user, str14, str15, str16, d11, str17, str18, str19, bool);
    }
}
