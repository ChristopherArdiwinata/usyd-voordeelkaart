package com.ovolab.asw.consumer2.network.model.page;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;
import x60.r;

/* JADX INFO: compiled from: ComponentAdaptedData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0005LMNOPB\u0093\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001eJ\u001d\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020#¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010+J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010+J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010+J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b/\u0010\u001aJ\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b0\u0010\u001aJ\u0018\u00101\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b1\u0010\u001aJ\u0012\u00102\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010+J\u0018\u00105\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b5\u0010\u001aJ\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010+J¬\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b9\u0010+J\u0010\u0010:\u001a\u00020#HÖ\u0001¢\u0006\u0004\b:\u0010)J\u001a\u0010=\u001a\u00020\u001c2\b\u0010<\u001a\u0004\u0018\u00010;HÖ\u0003¢\u0006\u0004\b=\u0010>R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010+R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010?\u001a\u0004\b\u0017\u0010+R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\bA\u0010+R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010?\u001a\u0004\bB\u0010+R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010C\u001a\u0004\bD\u0010\u001aR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010C\u001a\u0004\bE\u0010\u001aR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010C\u001a\u0004\bF\u0010\u001aR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010G\u001a\u0004\bH\u00103R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\bI\u0010+R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010C\u001a\u0004\bJ\u0010\u001aR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010?\u001a\u0004\bK\u0010+¨\u0006Q"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData;", "Landroid/os/Parcelable;", "", "uid", "componentType", "name", "content", "", "Lcom/ovolab/asw/consumer2/network/model/page/BannerComponent;", "igcBanners", "Lcom/ovolab/asw/consumer2/network/model/page/Brand;", "brands", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent;", "brandCategorySlotsComponents", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$FallbackTileImage;", "fallbackTileImage", "fallbackTileUrl", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent;", "gridLayoutComponents", OTUXParamsKeys.OT_UX_TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$FallbackTileImage;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$ComponentType;", "getComponentType", "()Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$ComponentType;", "getMainBanners", "()Ljava/util/List;", "getExtraBanners", "", "checkIsListedBlog", "()Z", "checkIsBlog", "checkIsAllProducts", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$FallbackTileImage;", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$FallbackTileImage;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUid", "getName", "getContent", "Ljava/util/List;", "getIgcBanners", "getBrands", "getBrandCategorySlotsComponents", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$FallbackTileImage;", "getFallbackTileImage", "getFallbackTileUrl", "getGridLayoutComponents", "getTitle", "GridLayoutComponent", "BrandCategorySlotsComponent", "FallbackTileImage", "ComponentType", "Size", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ComponentAdaptedData implements Parcelable {
    public static final Parcelable.Creator<ComponentAdaptedData> CREATOR = new Creator();

    @SerializedName("brandCategorySlotsComponents")
    private final List<BrandCategorySlotsComponent> brandCategorySlotsComponents;

    @SerializedName("brands")
    private final List<Brand> brands;

    @SerializedName("typeCode")
    private final String componentType;

    @SerializedName("content")
    private final String content;

    @SerializedName("fallbackTileImage")
    private final FallbackTileImage fallbackTileImage;

    @SerializedName("fallbackTileUrl")
    private final String fallbackTileUrl;

    @SerializedName("gridLayoutComponents")
    private final List<GridLayoutComponent> gridLayoutComponents;

    @SerializedName("igcBanners")
    private final List<BannerComponent> igcBanners;

    @SerializedName("name")
    private final String name;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    @SerializedName("uid")
    private final String uid;

    /* JADX INFO: compiled from: ComponentAdaptedData.kt */
    @Keep
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u000201B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0006HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\rJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\rJH\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\"\u0010\rJ\u0010\u0010#\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b#\u0010\u0019J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u001dR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b/\u0010\r¨\u00062"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategory;", "brandCategory", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategoryImage;", "brandCategoryImage", "", "componentType", "name", "uid", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategory;Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategoryImage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component3", "()Ljava/lang/String;", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$ComponentType;", "getComponentType", "()Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$ComponentType;", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategory;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategoryImage;", "component4", "component5", "copy", "(Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategory;Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategoryImage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategory;", "getBrandCategory", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategoryImage;", "getBrandCategoryImage", "Ljava/lang/String;", "getName", "getUid", "BrandCategory", "BrandCategoryImage", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class BrandCategorySlotsComponent implements Parcelable {
        public static final Parcelable.Creator<BrandCategorySlotsComponent> CREATOR = new Creator();

        @SerializedName("brandCategory")
        private final BrandCategory brandCategory;

        @SerializedName("brandCategoryImage")
        private final BrandCategoryImage brandCategoryImage;

        @SerializedName("typeCode")
        private final String componentType;

        @SerializedName("name")
        private final String name;

        @SerializedName("uid")
        private final String uid;

        /* JADX INFO: compiled from: ComponentAdaptedData.kt */
        @Keep
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J0\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\u0012¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategory;", "Landroid/os/Parcelable;", "", "code", "name", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategory;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getName", "getUrl", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class BrandCategory implements Parcelable {
            public static final Parcelable.Creator<BrandCategory> CREATOR = new Creator();

            @SerializedName("code")
            private final String code;

            @SerializedName("name")
            private final String name;

            @SerializedName("url")
            private final String url;

            /* JADX INFO: compiled from: ComponentAdaptedData.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class Creator implements Parcelable.Creator<BrandCategory> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BrandCategory createFromParcel(Parcel parcel) {
                    s.i(parcel, "parcel");
                    return new BrandCategory(parcel.readString(), parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BrandCategory[] newArray(int i11) {
                    return new BrandCategory[i11];
                }
            }

            public BrandCategory(String code, String str, String url) {
                s.i(code, "code");
                s.i(url, "url");
                this.code = code;
                this.name = str;
                this.url = url;
            }

            public static /* synthetic */ BrandCategory copy$default(BrandCategory brandCategory, String str, String str2, String str3, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = brandCategory.code;
                }
                if ((i11 & 2) != 0) {
                    str2 = brandCategory.name;
                }
                if ((i11 & 4) != 0) {
                    str3 = brandCategory.url;
                }
                return brandCategory.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final BrandCategory copy(String code, String name, String url) {
                s.i(code, "code");
                s.i(url, "url");
                return new BrandCategory(code, name, url);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BrandCategory)) {
                    return false;
                }
                BrandCategory brandCategory = (BrandCategory) other;
                return s.e(this.code, brandCategory.code) && s.e(this.name, brandCategory.name) && s.e(this.url, brandCategory.url);
            }

            public final String getCode() {
                return this.code;
            }

            public final String getName() {
                return this.name;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                int iHashCode = this.code.hashCode() * 31;
                String str = this.name;
                return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.url.hashCode();
            }

            public String toString() {
                return "BrandCategory(code=" + this.code + ", name=" + this.name + ", url=" + this.url + ')';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                s.i(dest, "dest");
                dest.writeString(this.code);
                dest.writeString(this.name);
                dest.writeString(this.url);
            }
        }

        /* JADX INFO: compiled from: ComponentAdaptedData.kt */
        @Keep
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J.\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\u0012¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategoryImage;", "Landroid/os/Parcelable;", "", "altText", "realFileName", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$BrandCategorySlotsComponent$BrandCategoryImage;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAltText", "getRealFileName", "getUrl", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class BrandCategoryImage implements Parcelable {
            public static final Parcelable.Creator<BrandCategoryImage> CREATOR = new Creator();

            @SerializedName("altText")
            private final String altText;

            @SerializedName("realFileName")
            private final String realFileName;

            @SerializedName("url")
            private final String url;

            /* JADX INFO: compiled from: ComponentAdaptedData.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class Creator implements Parcelable.Creator<BrandCategoryImage> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BrandCategoryImage createFromParcel(Parcel parcel) {
                    s.i(parcel, "parcel");
                    return new BrandCategoryImage(parcel.readString(), parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BrandCategoryImage[] newArray(int i11) {
                    return new BrandCategoryImage[i11];
                }
            }

            public BrandCategoryImage(String altText, String realFileName, String url) {
                s.i(altText, "altText");
                s.i(realFileName, "realFileName");
                s.i(url, "url");
                this.altText = altText;
                this.realFileName = realFileName;
                this.url = url;
            }

            public static /* synthetic */ BrandCategoryImage copy$default(BrandCategoryImage brandCategoryImage, String str, String str2, String str3, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = brandCategoryImage.altText;
                }
                if ((i11 & 2) != 0) {
                    str2 = brandCategoryImage.realFileName;
                }
                if ((i11 & 4) != 0) {
                    str3 = brandCategoryImage.url;
                }
                return brandCategoryImage.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAltText() {
                return this.altText;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getRealFileName() {
                return this.realFileName;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final BrandCategoryImage copy(String altText, String realFileName, String url) {
                s.i(altText, "altText");
                s.i(realFileName, "realFileName");
                s.i(url, "url");
                return new BrandCategoryImage(altText, realFileName, url);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BrandCategoryImage)) {
                    return false;
                }
                BrandCategoryImage brandCategoryImage = (BrandCategoryImage) other;
                return s.e(this.altText, brandCategoryImage.altText) && s.e(this.realFileName, brandCategoryImage.realFileName) && s.e(this.url, brandCategoryImage.url);
            }

            public final String getAltText() {
                return this.altText;
            }

            public final String getRealFileName() {
                return this.realFileName;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return (((this.altText.hashCode() * 31) + this.realFileName.hashCode()) * 31) + this.url.hashCode();
            }

            public String toString() {
                return "BrandCategoryImage(altText=" + this.altText + ", realFileName=" + this.realFileName + ", url=" + this.url + ')';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                s.i(dest, "dest");
                dest.writeString(this.altText);
                dest.writeString(this.realFileName);
                dest.writeString(this.url);
            }
        }

        /* JADX INFO: compiled from: ComponentAdaptedData.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<BrandCategorySlotsComponent> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BrandCategorySlotsComponent createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return new BrandCategorySlotsComponent(BrandCategory.CREATOR.createFromParcel(parcel), BrandCategoryImage.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BrandCategorySlotsComponent[] newArray(int i11) {
                return new BrandCategorySlotsComponent[i11];
            }
        }

        public BrandCategorySlotsComponent(BrandCategory brandCategory, BrandCategoryImage brandCategoryImage, String str, String str2, String str3) {
            s.i(brandCategory, "brandCategory");
            s.i(brandCategoryImage, "brandCategoryImage");
            this.brandCategory = brandCategory;
            this.brandCategoryImage = brandCategoryImage;
            this.componentType = str;
            this.name = str2;
            this.uid = str3;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        private final String getComponentType() {
            return this.componentType;
        }

        public static /* synthetic */ BrandCategorySlotsComponent copy$default(BrandCategorySlotsComponent brandCategorySlotsComponent, BrandCategory brandCategory, BrandCategoryImage brandCategoryImage, String str, String str2, String str3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                brandCategory = brandCategorySlotsComponent.brandCategory;
            }
            if ((i11 & 2) != 0) {
                brandCategoryImage = brandCategorySlotsComponent.brandCategoryImage;
            }
            if ((i11 & 4) != 0) {
                str = brandCategorySlotsComponent.componentType;
            }
            if ((i11 & 8) != 0) {
                str2 = brandCategorySlotsComponent.name;
            }
            if ((i11 & 16) != 0) {
                str3 = brandCategorySlotsComponent.uid;
            }
            String str4 = str3;
            String str5 = str;
            return brandCategorySlotsComponent.copy(brandCategory, brandCategoryImage, str5, str2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BrandCategory getBrandCategory() {
            return this.brandCategory;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BrandCategoryImage getBrandCategoryImage() {
            return this.brandCategoryImage;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        public final BrandCategorySlotsComponent copy(BrandCategory brandCategory, BrandCategoryImage brandCategoryImage, String componentType, String name, String uid) {
            s.i(brandCategory, "brandCategory");
            s.i(brandCategoryImage, "brandCategoryImage");
            return new BrandCategorySlotsComponent(brandCategory, brandCategoryImage, componentType, name, uid);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BrandCategorySlotsComponent)) {
                return false;
            }
            BrandCategorySlotsComponent brandCategorySlotsComponent = (BrandCategorySlotsComponent) other;
            return s.e(this.brandCategory, brandCategorySlotsComponent.brandCategory) && s.e(this.brandCategoryImage, brandCategorySlotsComponent.brandCategoryImage) && s.e(this.componentType, brandCategorySlotsComponent.componentType) && s.e(this.name, brandCategorySlotsComponent.name) && s.e(this.uid, brandCategorySlotsComponent.uid);
        }

        public final BrandCategory getBrandCategory() {
            return this.brandCategory;
        }

        public final BrandCategoryImage getBrandCategoryImage() {
            return this.brandCategoryImage;
        }

        public final ComponentType getComponentType() {
            ComponentType componentType;
            ComponentType[] componentTypeArrValues = ComponentType.values();
            int length = componentTypeArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    componentType = null;
                    break;
                }
                componentType = componentTypeArrValues[i11];
                if (componentType.name().equals(this.componentType)) {
                    break;
                }
                i11++;
            }
            return componentType == null ? ComponentType.Unknown : componentType;
        }

        public final String getName() {
            return this.name;
        }

        public final String getUid() {
            return this.uid;
        }

        public int hashCode() {
            int iHashCode = ((this.brandCategory.hashCode() * 31) + this.brandCategoryImage.hashCode()) * 31;
            String str = this.componentType;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.name;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.uid;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "BrandCategorySlotsComponent(brandCategory=" + this.brandCategory + ", brandCategoryImage=" + this.brandCategoryImage + ", componentType=" + this.componentType + ", name=" + this.name + ", uid=" + this.uid + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            this.brandCategory.writeToParcel(dest, flags);
            this.brandCategoryImage.writeToParcel(dest, flags);
            dest.writeString(this.componentType);
            dest.writeString(this.name);
            dest.writeString(this.uid);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ComponentAdaptedData.kt */
    @Keep
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$ComponentType;", "", "<init>", "(Ljava/lang/String;I)V", "ImageCarouselComponent", "MarionnaudRotatingBannerComponent", "MarionnaudBannerComponent", "MarionnaudBrandCategoryMatrixComponent", "MarionnaudBrandCategorySlotComponent", "BlocksGridComponent", "ShopCategoriesNavigationBarComponent", "BrandsNavigationBarComponent", "IgcAdvancedNavigationBarComponent", "GridLayoutComponent", "ProductCarouselSlot", "BannerBlockSlotComponent", "Unknown", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class ComponentType {
        private static final /* synthetic */ a $ENTRIES;
        private static final /* synthetic */ ComponentType[] $VALUES;
        public static final ComponentType ImageCarouselComponent = new ComponentType("ImageCarouselComponent", 0);
        public static final ComponentType MarionnaudRotatingBannerComponent = new ComponentType("MarionnaudRotatingBannerComponent", 1);
        public static final ComponentType MarionnaudBannerComponent = new ComponentType("MarionnaudBannerComponent", 2);
        public static final ComponentType MarionnaudBrandCategoryMatrixComponent = new ComponentType("MarionnaudBrandCategoryMatrixComponent", 3);
        public static final ComponentType MarionnaudBrandCategorySlotComponent = new ComponentType("MarionnaudBrandCategorySlotComponent", 4);
        public static final ComponentType BlocksGridComponent = new ComponentType("BlocksGridComponent", 5);
        public static final ComponentType ShopCategoriesNavigationBarComponent = new ComponentType("ShopCategoriesNavigationBarComponent", 6);
        public static final ComponentType BrandsNavigationBarComponent = new ComponentType("BrandsNavigationBarComponent", 7);
        public static final ComponentType IgcAdvancedNavigationBarComponent = new ComponentType("IgcAdvancedNavigationBarComponent", 8);
        public static final ComponentType GridLayoutComponent = new ComponentType("GridLayoutComponent", 9);
        public static final ComponentType ProductCarouselSlot = new ComponentType("ProductCarouselSlot", 10);
        public static final ComponentType BannerBlockSlotComponent = new ComponentType("BannerBlockSlotComponent", 11);
        public static final ComponentType Unknown = new ComponentType("Unknown", 12);

        private static final /* synthetic */ ComponentType[] $values() {
            return new ComponentType[]{ImageCarouselComponent, MarionnaudRotatingBannerComponent, MarionnaudBannerComponent, MarionnaudBrandCategoryMatrixComponent, MarionnaudBrandCategorySlotComponent, BlocksGridComponent, ShopCategoriesNavigationBarComponent, BrandsNavigationBarComponent, IgcAdvancedNavigationBarComponent, GridLayoutComponent, ProductCarouselSlot, BannerBlockSlotComponent, Unknown};
        }

        static {
            ComponentType[] componentTypeArr$values = $values();
            $VALUES = componentTypeArr$values;
            $ENTRIES = b.a(componentTypeArr$values);
        }

        private ComponentType(String str, int i11) {
        }

        public static a<ComponentType> getEntries() {
            return $ENTRIES;
        }

        public static ComponentType valueOf(String str) {
            return (ComponentType) Enum.valueOf(ComponentType.class, str);
        }

        public static ComponentType[] values() {
            return (ComponentType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: ComponentAdaptedData.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ComponentAdaptedData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ComponentAdaptedData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(BannerComponent.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(Brand.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i15 = parcel.readInt();
                arrayList3 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList3.add(BrandCategorySlotsComponent.CREATOR.createFromParcel(parcel));
                }
            }
            FallbackTileImage fallbackTileImageCreateFromParcel = parcel.readInt() == 0 ? null : FallbackTileImage.CREATOR.createFromParcel(parcel);
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList4 = null;
            } else {
                int i17 = parcel.readInt();
                arrayList4 = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList4.add(GridLayoutComponent.CREATOR.createFromParcel(parcel));
                }
            }
            return new ComponentAdaptedData(string, string2, string3, string4, arrayList, arrayList2, arrayList3, fallbackTileImageCreateFromParcel, string5, arrayList4, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ComponentAdaptedData[] newArray(int i11) {
            return new ComponentAdaptedData[i11];
        }
    }

    /* JADX INFO: compiled from: ComponentAdaptedData.kt */
    @Keep
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$FallbackTileImage;", "Landroid/os/Parcelable;", "", "realFileName", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$FallbackTileImage;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRealFileName", "getUrl", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class FallbackTileImage implements Parcelable {
        public static final Parcelable.Creator<FallbackTileImage> CREATOR = new Creator();

        @SerializedName("realFileName")
        private final String realFileName;

        @SerializedName("url")
        private final String url;

        /* JADX INFO: compiled from: ComponentAdaptedData.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<FallbackTileImage> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FallbackTileImage createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return new FallbackTileImage(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FallbackTileImage[] newArray(int i11) {
                return new FallbackTileImage[i11];
            }
        }

        public FallbackTileImage(String realFileName, String url) {
            s.i(realFileName, "realFileName");
            s.i(url, "url");
            this.realFileName = realFileName;
            this.url = url;
        }

        public static /* synthetic */ FallbackTileImage copy$default(FallbackTileImage fallbackTileImage, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = fallbackTileImage.realFileName;
            }
            if ((i11 & 2) != 0) {
                str2 = fallbackTileImage.url;
            }
            return fallbackTileImage.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRealFileName() {
            return this.realFileName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final FallbackTileImage copy(String realFileName, String url) {
            s.i(realFileName, "realFileName");
            s.i(url, "url");
            return new FallbackTileImage(realFileName, url);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FallbackTileImage)) {
                return false;
            }
            FallbackTileImage fallbackTileImage = (FallbackTileImage) other;
            return s.e(this.realFileName, fallbackTileImage.realFileName) && s.e(this.url, fallbackTileImage.url);
        }

        public final String getRealFileName() {
            return this.realFileName;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (this.realFileName.hashCode() * 31) + this.url.hashCode();
        }

        public String toString() {
            return "FallbackTileImage(realFileName=" + this.realFileName + ", url=" + this.url + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            dest.writeString(this.realFileName);
            dest.writeString(this.url);
        }
    }

    /* JADX INFO: compiled from: ComponentAdaptedData.kt */
    @Keep
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0001+B5\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÂ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\fJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\fJF\u0010\u001d\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\fJ\u0010\u0010 \u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b \u0010\u0018J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010\u001aR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b*\u0010\f¨\u0006,"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent$BlockSlotComponent;", "blockSlotComponents", "", "componentType", "name", "uid", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component2", "()Ljava/lang/String;", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$ComponentType;", "getComponentType", "()Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$ComponentType;", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getBlockSlotComponents", "Ljava/lang/String;", "getName", "getUid", "BlockSlotComponent", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class GridLayoutComponent implements Parcelable {
        public static final Parcelable.Creator<GridLayoutComponent> CREATOR = new Creator();

        @SerializedName("blockSlotComponents")
        private final List<BlockSlotComponent> blockSlotComponents;

        @SerializedName("typeCode")
        private final String componentType;

        @SerializedName("name")
        private final String name;

        @SerializedName("uid")
        private final String uid;

        /* JADX INFO: compiled from: ComponentAdaptedData.kt */
        @Keep
        @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0001EBm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u0014J\u0010\u0010$\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\u0014J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u0014J\u0012\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u0014J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u0014J\u0010\u0010*\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b*\u0010\u0014J\u0012\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b-\u0010,J\u008c\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b0\u0010\u0014J\u0010\u00101\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b1\u0010 J\u001a\u00105\u001a\u0002042\b\u00103\u001a\u0004\u0018\u000102HÖ\u0003¢\u0006\u0004\b5\u00106R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b:\u0010\u0014R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u00109R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b;\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b<\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\b>\u0010'R\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b?\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\b@\u0010\u0014R\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\bA\u0010\u0014R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010B\u001a\u0004\bC\u0010,R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010B\u001a\u0004\bD\u0010,¨\u0006F"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent$BlockSlotComponent;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent$BlockSlotComponent$Banner;", "banner", "", "buttonText", "componentType", "content", "name", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", OTUXParamsKeys.OT_UX_TITLE, "uid", "urlLink", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$Size;", "horizontalLength", "verticalLength", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent$BlockSlotComponent$Banner;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$Size;Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$Size;)V", "component3", "()Ljava/lang/String;", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$ComponentType;", "getComponentType", "()Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$ComponentType;", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent$BlockSlotComponent$Banner;", "component2", "component4", "component5", "component6", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "component7", "component8", "component9", "component10", "()Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$Size;", "component11", "copy", "(Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent$BlockSlotComponent$Banner;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$Size;Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$Size;)Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent$BlockSlotComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent$BlockSlotComponent$Banner;", "getBanner", "Ljava/lang/String;", "getButtonText", "getContent", "getName", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getProduct", "getTitle", "getUid", "getUrlLink", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$Size;", "getHorizontalLength", "getVerticalLength", "Banner", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class BlockSlotComponent implements Parcelable {
            public static final Parcelable.Creator<BlockSlotComponent> CREATOR = new Creator();

            @SerializedName("banner")
            private final Banner banner;

            @SerializedName("buttonText")
            private final String buttonText;

            @SerializedName("typeCode")
            private final String componentType;

            @SerializedName("content")
            private final String content;

            @SerializedName("horizontalLength")
            private final Size horizontalLength;

            @SerializedName("name")
            private final String name;

            @SerializedName("product")
            private final Product product;

            @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
            private final String title;

            @SerializedName("uid")
            private final String uid;

            @SerializedName("urlLink")
            private final String urlLink;

            @SerializedName("verticalLength")
            private final Size verticalLength;

            /* JADX INFO: compiled from: ComponentAdaptedData.kt */
            @Keep
            @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J\u0010\u0010\u001d\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018Jb\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0018J\u0010\u0010$\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u001a\u0010'\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b.\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b3\u0010\u0018¨\u00064"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent$BlockSlotComponent$Banner;", "Landroid/os/Parcelable;", "", "altText", "code", OTUXParamsKeys.OT_UX_DESCRIPTION, "downloadURL", "mime", "", "removable", "", "size", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Z", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$GridLayoutComponent$BlockSlotComponent$Banner;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAltText", "getCode", "getDescription", "getDownloadURL", "getMime", "Z", "getRemovable", "I", "getSize", "getUrl", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final /* data */ class Banner implements Parcelable {
                public static final Parcelable.Creator<Banner> CREATOR = new Creator();

                @SerializedName("altText")
                private final String altText;

                @SerializedName("code")
                private final String code;

                @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
                private final String description;

                @SerializedName("downloadURL")
                private final String downloadURL;

                @SerializedName("mime")
                private final String mime;

                @SerializedName("removable")
                private final boolean removable;

                @SerializedName("size")
                private final int size;

                @SerializedName("url")
                private final String url;

                /* JADX INFO: compiled from: ComponentAdaptedData.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class Creator implements Parcelable.Creator<Banner> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Banner createFromParcel(Parcel parcel) {
                        s.i(parcel, "parcel");
                        return new Banner(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Banner[] newArray(int i11) {
                        return new Banner[i11];
                    }
                }

                public Banner(String altText, String code, String description, String downloadURL, String mime, boolean z11, int i11, String str) {
                    s.i(altText, "altText");
                    s.i(code, "code");
                    s.i(description, "description");
                    s.i(downloadURL, "downloadURL");
                    s.i(mime, "mime");
                    this.altText = altText;
                    this.code = code;
                    this.description = description;
                    this.downloadURL = downloadURL;
                    this.mime = mime;
                    this.removable = z11;
                    this.size = i11;
                    this.url = str;
                }

                public static /* synthetic */ Banner copy$default(Banner banner, String str, String str2, String str3, String str4, String str5, boolean z11, int i11, String str6, int i12, Object obj) {
                    if ((i12 & 1) != 0) {
                        str = banner.altText;
                    }
                    if ((i12 & 2) != 0) {
                        str2 = banner.code;
                    }
                    if ((i12 & 4) != 0) {
                        str3 = banner.description;
                    }
                    if ((i12 & 8) != 0) {
                        str4 = banner.downloadURL;
                    }
                    if ((i12 & 16) != 0) {
                        str5 = banner.mime;
                    }
                    if ((i12 & 32) != 0) {
                        z11 = banner.removable;
                    }
                    if ((i12 & 64) != 0) {
                        i11 = banner.size;
                    }
                    if ((i12 & 128) != 0) {
                        str6 = banner.url;
                    }
                    int i13 = i11;
                    String str7 = str6;
                    String str8 = str5;
                    boolean z12 = z11;
                    return banner.copy(str, str2, str3, str4, str8, z12, i13, str7);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getAltText() {
                    return this.altText;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getCode() {
                    return this.code;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getDescription() {
                    return this.description;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getDownloadURL() {
                    return this.downloadURL;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getMime() {
                    return this.mime;
                }

                /* JADX INFO: renamed from: component6, reason: from getter */
                public final boolean getRemovable() {
                    return this.removable;
                }

                /* JADX INFO: renamed from: component7, reason: from getter */
                public final int getSize() {
                    return this.size;
                }

                /* JADX INFO: renamed from: component8, reason: from getter */
                public final String getUrl() {
                    return this.url;
                }

                public final Banner copy(String altText, String code, String description, String downloadURL, String mime, boolean removable, int size, String url) {
                    s.i(altText, "altText");
                    s.i(code, "code");
                    s.i(description, "description");
                    s.i(downloadURL, "downloadURL");
                    s.i(mime, "mime");
                    return new Banner(altText, code, description, downloadURL, mime, removable, size, url);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Banner)) {
                        return false;
                    }
                    Banner banner = (Banner) other;
                    return s.e(this.altText, banner.altText) && s.e(this.code, banner.code) && s.e(this.description, banner.description) && s.e(this.downloadURL, banner.downloadURL) && s.e(this.mime, banner.mime) && this.removable == banner.removable && this.size == banner.size && s.e(this.url, banner.url);
                }

                public final String getAltText() {
                    return this.altText;
                }

                public final String getCode() {
                    return this.code;
                }

                public final String getDescription() {
                    return this.description;
                }

                public final String getDownloadURL() {
                    return this.downloadURL;
                }

                public final String getMime() {
                    return this.mime;
                }

                public final boolean getRemovable() {
                    return this.removable;
                }

                public final int getSize() {
                    return this.size;
                }

                public final String getUrl() {
                    return this.url;
                }

                public int hashCode() {
                    int iHashCode = ((((((((((((this.altText.hashCode() * 31) + this.code.hashCode()) * 31) + this.description.hashCode()) * 31) + this.downloadURL.hashCode()) * 31) + this.mime.hashCode()) * 31) + Boolean.hashCode(this.removable)) * 31) + Integer.hashCode(this.size)) * 31;
                    String str = this.url;
                    return iHashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "Banner(altText=" + this.altText + ", code=" + this.code + ", description=" + this.description + ", downloadURL=" + this.downloadURL + ", mime=" + this.mime + ", removable=" + this.removable + ", size=" + this.size + ", url=" + this.url + ')';
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    s.i(dest, "dest");
                    dest.writeString(this.altText);
                    dest.writeString(this.code);
                    dest.writeString(this.description);
                    dest.writeString(this.downloadURL);
                    dest.writeString(this.mime);
                    dest.writeInt(this.removable ? 1 : 0);
                    dest.writeInt(this.size);
                    dest.writeString(this.url);
                }
            }

            /* JADX INFO: compiled from: ComponentAdaptedData.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class Creator implements Parcelable.Creator<BlockSlotComponent> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BlockSlotComponent createFromParcel(Parcel parcel) {
                    s.i(parcel, "parcel");
                    return new BlockSlotComponent(parcel.readInt() == 0 ? null : Banner.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Product.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Size.valueOf(parcel.readString()), parcel.readInt() != 0 ? Size.valueOf(parcel.readString()) : null);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BlockSlotComponent[] newArray(int i11) {
                    return new BlockSlotComponent[i11];
                }
            }

            public BlockSlotComponent(Banner banner, String buttonText, String str, String content, String str2, Product product, String title, String str3, String urlLink, Size size, Size size2) {
                s.i(buttonText, "buttonText");
                s.i(content, "content");
                s.i(title, "title");
                s.i(urlLink, "urlLink");
                this.banner = banner;
                this.buttonText = buttonText;
                this.componentType = str;
                this.content = content;
                this.name = str2;
                this.product = product;
                this.title = title;
                this.uid = str3;
                this.urlLink = urlLink;
                this.horizontalLength = size;
                this.verticalLength = size2;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            private final String getComponentType() {
                return this.componentType;
            }

            public static /* synthetic */ BlockSlotComponent copy$default(BlockSlotComponent blockSlotComponent, Banner banner, String str, String str2, String str3, String str4, Product product, String str5, String str6, String str7, Size size, Size size2, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    banner = blockSlotComponent.banner;
                }
                if ((i11 & 2) != 0) {
                    str = blockSlotComponent.buttonText;
                }
                if ((i11 & 4) != 0) {
                    str2 = blockSlotComponent.componentType;
                }
                if ((i11 & 8) != 0) {
                    str3 = blockSlotComponent.content;
                }
                if ((i11 & 16) != 0) {
                    str4 = blockSlotComponent.name;
                }
                if ((i11 & 32) != 0) {
                    product = blockSlotComponent.product;
                }
                if ((i11 & 64) != 0) {
                    str5 = blockSlotComponent.title;
                }
                if ((i11 & 128) != 0) {
                    str6 = blockSlotComponent.uid;
                }
                if ((i11 & 256) != 0) {
                    str7 = blockSlotComponent.urlLink;
                }
                if ((i11 & 512) != 0) {
                    size = blockSlotComponent.horizontalLength;
                }
                if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
                    size2 = blockSlotComponent.verticalLength;
                }
                Size size3 = size;
                Size size4 = size2;
                String str8 = str6;
                String str9 = str7;
                Product product2 = product;
                String str10 = str5;
                String str11 = str4;
                String str12 = str2;
                return blockSlotComponent.copy(banner, str, str12, str3, str11, product2, str10, str8, str9, size3, size4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Banner getBanner() {
                return this.banner;
            }

            /* JADX INFO: renamed from: component10, reason: from getter */
            public final Size getHorizontalLength() {
                return this.horizontalLength;
            }

            /* JADX INFO: renamed from: component11, reason: from getter */
            public final Size getVerticalLength() {
                return this.verticalLength;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getButtonText() {
                return this.buttonText;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getContent() {
                return this.content;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Product getProduct() {
                return this.product;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final String getUid() {
                return this.uid;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getUrlLink() {
                return this.urlLink;
            }

            public final BlockSlotComponent copy(Banner banner, String buttonText, String componentType, String content, String name, Product product, String title, String uid, String urlLink, Size horizontalLength, Size verticalLength) {
                s.i(buttonText, "buttonText");
                s.i(content, "content");
                s.i(title, "title");
                s.i(urlLink, "urlLink");
                return new BlockSlotComponent(banner, buttonText, componentType, content, name, product, title, uid, urlLink, horizontalLength, verticalLength);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BlockSlotComponent)) {
                    return false;
                }
                BlockSlotComponent blockSlotComponent = (BlockSlotComponent) other;
                return s.e(this.banner, blockSlotComponent.banner) && s.e(this.buttonText, blockSlotComponent.buttonText) && s.e(this.componentType, blockSlotComponent.componentType) && s.e(this.content, blockSlotComponent.content) && s.e(this.name, blockSlotComponent.name) && s.e(this.product, blockSlotComponent.product) && s.e(this.title, blockSlotComponent.title) && s.e(this.uid, blockSlotComponent.uid) && s.e(this.urlLink, blockSlotComponent.urlLink) && this.horizontalLength == blockSlotComponent.horizontalLength && this.verticalLength == blockSlotComponent.verticalLength;
            }

            public final Banner getBanner() {
                return this.banner;
            }

            public final String getButtonText() {
                return this.buttonText;
            }

            public final ComponentType getComponentType() {
                ComponentType componentType;
                ComponentType[] componentTypeArrValues = ComponentType.values();
                int length = componentTypeArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        componentType = null;
                        break;
                    }
                    componentType = componentTypeArrValues[i11];
                    if (componentType.name().equals(this.componentType)) {
                        break;
                    }
                    i11++;
                }
                return componentType == null ? ComponentType.Unknown : componentType;
            }

            public final String getContent() {
                return this.content;
            }

            public final Size getHorizontalLength() {
                return this.horizontalLength;
            }

            public final String getName() {
                return this.name;
            }

            public final Product getProduct() {
                return this.product;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getUid() {
                return this.uid;
            }

            public final String getUrlLink() {
                return this.urlLink;
            }

            public final Size getVerticalLength() {
                return this.verticalLength;
            }

            public int hashCode() {
                Banner banner = this.banner;
                int iHashCode = (((banner == null ? 0 : banner.hashCode()) * 31) + this.buttonText.hashCode()) * 31;
                String str = this.componentType;
                int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.content.hashCode()) * 31;
                String str2 = this.name;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Product product = this.product;
                int iHashCode4 = (((iHashCode3 + (product == null ? 0 : product.hashCode())) * 31) + this.title.hashCode()) * 31;
                String str3 = this.uid;
                int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.urlLink.hashCode()) * 31;
                Size size = this.horizontalLength;
                int iHashCode6 = (iHashCode5 + (size == null ? 0 : size.hashCode())) * 31;
                Size size2 = this.verticalLength;
                return iHashCode6 + (size2 != null ? size2.hashCode() : 0);
            }

            public String toString() {
                return "BlockSlotComponent(banner=" + this.banner + ", buttonText=" + this.buttonText + ", componentType=" + this.componentType + ", content=" + this.content + ", name=" + this.name + ", product=" + this.product + ", title=" + this.title + ", uid=" + this.uid + ", urlLink=" + this.urlLink + ", horizontalLength=" + this.horizontalLength + ", verticalLength=" + this.verticalLength + ')';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                s.i(dest, "dest");
                Banner banner = this.banner;
                if (banner == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    banner.writeToParcel(dest, flags);
                }
                dest.writeString(this.buttonText);
                dest.writeString(this.componentType);
                dest.writeString(this.content);
                dest.writeString(this.name);
                Product product = this.product;
                if (product == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    product.writeToParcel(dest, flags);
                }
                dest.writeString(this.title);
                dest.writeString(this.uid);
                dest.writeString(this.urlLink);
                Size size = this.horizontalLength;
                if (size == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeString(size.name());
                }
                Size size2 = this.verticalLength;
                if (size2 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeString(size2.name());
                }
            }
        }

        /* JADX INFO: compiled from: ComponentAdaptedData.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<GridLayoutComponent> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GridLayoutComponent createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                s.i(parcel, "parcel");
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i11 = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i11);
                    for (int i12 = 0; i12 != i11; i12++) {
                        arrayList2.add(BlockSlotComponent.CREATOR.createFromParcel(parcel));
                    }
                    arrayList = arrayList2;
                }
                return new GridLayoutComponent(arrayList, parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GridLayoutComponent[] newArray(int i11) {
                return new GridLayoutComponent[i11];
            }
        }

        public GridLayoutComponent(List<BlockSlotComponent> list, String str, String str2, String str3) {
            this.blockSlotComponents = list;
            this.componentType = str;
            this.name = str2;
            this.uid = str3;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final String getComponentType() {
            return this.componentType;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GridLayoutComponent copy$default(GridLayoutComponent gridLayoutComponent, List list, String str, String str2, String str3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = gridLayoutComponent.blockSlotComponents;
            }
            if ((i11 & 2) != 0) {
                str = gridLayoutComponent.componentType;
            }
            if ((i11 & 4) != 0) {
                str2 = gridLayoutComponent.name;
            }
            if ((i11 & 8) != 0) {
                str3 = gridLayoutComponent.uid;
            }
            return gridLayoutComponent.copy(list, str, str2, str3);
        }

        public final List<BlockSlotComponent> component1() {
            return this.blockSlotComponents;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        public final GridLayoutComponent copy(List<BlockSlotComponent> blockSlotComponents, String componentType, String name, String uid) {
            return new GridLayoutComponent(blockSlotComponents, componentType, name, uid);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GridLayoutComponent)) {
                return false;
            }
            GridLayoutComponent gridLayoutComponent = (GridLayoutComponent) other;
            return s.e(this.blockSlotComponents, gridLayoutComponent.blockSlotComponents) && s.e(this.componentType, gridLayoutComponent.componentType) && s.e(this.name, gridLayoutComponent.name) && s.e(this.uid, gridLayoutComponent.uid);
        }

        public final List<BlockSlotComponent> getBlockSlotComponents() {
            return this.blockSlotComponents;
        }

        public final ComponentType getComponentType() {
            ComponentType componentType;
            ComponentType[] componentTypeArrValues = ComponentType.values();
            int length = componentTypeArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    componentType = null;
                    break;
                }
                componentType = componentTypeArrValues[i11];
                if (componentType.name().equals(this.componentType)) {
                    break;
                }
                i11++;
            }
            return componentType == null ? ComponentType.Unknown : componentType;
        }

        public final String getName() {
            return this.name;
        }

        public final String getUid() {
            return this.uid;
        }

        public int hashCode() {
            List<BlockSlotComponent> list = this.blockSlotComponents;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.componentType;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.name;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.uid;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "GridLayoutComponent(blockSlotComponents=" + this.blockSlotComponents + ", componentType=" + this.componentType + ", name=" + this.name + ", uid=" + this.uid + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            List<BlockSlotComponent> list = this.blockSlotComponents;
            if (list == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list.size());
                Iterator<BlockSlotComponent> it = list.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(dest, flags);
                }
            }
            dest.writeString(this.componentType);
            dest.writeString(this.name);
            dest.writeString(this.uid);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ComponentAdaptedData.kt */
    @Keep
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData$Size;", "", "<init>", "(Ljava/lang/String;I)V", "SHORT", "LONG", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Size {
        private static final /* synthetic */ a $ENTRIES;
        private static final /* synthetic */ Size[] $VALUES;
        public static final Size SHORT = new Size("SHORT", 0);
        public static final Size LONG = new Size("LONG", 1);

        private static final /* synthetic */ Size[] $values() {
            return new Size[]{SHORT, LONG};
        }

        static {
            Size[] sizeArr$values = $values();
            $VALUES = sizeArr$values;
            $ENTRIES = b.a(sizeArr$values);
        }

        private Size(String str, int i11) {
        }

        public static a<Size> getEntries() {
            return $ENTRIES;
        }

        public static Size valueOf(String str) {
            return (Size) Enum.valueOf(Size.class, str);
        }

        public static Size[] values() {
            return (Size[]) $VALUES.clone();
        }
    }

    public ComponentAdaptedData(String str, String str2, String str3, String str4, List<BannerComponent> list, List<Brand> list2, List<BrandCategorySlotsComponent> list3, FallbackTileImage fallbackTileImage, String str5, List<GridLayoutComponent> list4, String str6) {
        this.uid = str;
        this.componentType = str2;
        this.name = str3;
        this.content = str4;
        this.igcBanners = list;
        this.brands = list2;
        this.brandCategorySlotsComponents = list3;
        this.fallbackTileImage = fallbackTileImage;
        this.fallbackTileUrl = str5;
        this.gridLayoutComponents = list4;
        this.title = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ComponentAdaptedData copy$default(ComponentAdaptedData componentAdaptedData, String str, String str2, String str3, String str4, List list, List list2, List list3, FallbackTileImage fallbackTileImage, String str5, List list4, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = componentAdaptedData.uid;
        }
        if ((i11 & 2) != 0) {
            str2 = componentAdaptedData.componentType;
        }
        if ((i11 & 4) != 0) {
            str3 = componentAdaptedData.name;
        }
        if ((i11 & 8) != 0) {
            str4 = componentAdaptedData.content;
        }
        if ((i11 & 16) != 0) {
            list = componentAdaptedData.igcBanners;
        }
        if ((i11 & 32) != 0) {
            list2 = componentAdaptedData.brands;
        }
        if ((i11 & 64) != 0) {
            list3 = componentAdaptedData.brandCategorySlotsComponents;
        }
        if ((i11 & 128) != 0) {
            fallbackTileImage = componentAdaptedData.fallbackTileImage;
        }
        if ((i11 & 256) != 0) {
            str5 = componentAdaptedData.fallbackTileUrl;
        }
        if ((i11 & 512) != 0) {
            list4 = componentAdaptedData.gridLayoutComponents;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            str6 = componentAdaptedData.title;
        }
        List list5 = list4;
        String str7 = str6;
        FallbackTileImage fallbackTileImage2 = fallbackTileImage;
        String str8 = str5;
        List list6 = list2;
        List list7 = list3;
        List list8 = list;
        String str9 = str3;
        return componentAdaptedData.copy(str, str2, str9, str4, list8, list6, list7, fallbackTileImage2, str8, list5, str7);
    }

    public final boolean checkIsAllProducts() {
        List<GridLayoutComponent> list = this.gridLayoutComponents;
        if (list == null) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<GridLayoutComponent.BlockSlotComponent> blockSlotComponents = ((GridLayoutComponent) it.next()).getBlockSlotComponents();
            if (blockSlotComponents != null) {
                Iterator<T> it2 = blockSlotComponents.iterator();
                while (it2.hasNext()) {
                    if (((GridLayoutComponent.BlockSlotComponent) it2.next()).getProduct() == null) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean checkIsBlog() {
        List<GridLayoutComponent> list = this.gridLayoutComponents;
        if (list != null) {
            Iterator<T> it = list.iterator();
            loop0: while (it.hasNext()) {
                List<GridLayoutComponent.BlockSlotComponent> blockSlotComponents = ((GridLayoutComponent) it.next()).getBlockSlotComponents();
                if (blockSlotComponents != null) {
                    for (GridLayoutComponent.BlockSlotComponent blockSlotComponent : blockSlotComponents) {
                        if (!TextUtils.isEmpty(blockSlotComponent.getTitle()) && !TextUtils.isEmpty(blockSlotComponent.getContent())) {
                            break loop0;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean checkIsListedBlog() {
        return r.H(this.title, "blogs", true);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    public final List<GridLayoutComponent> component10() {
        return this.gridLayoutComponents;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComponentType() {
        return this.componentType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final List<BannerComponent> component5() {
        return this.igcBanners;
    }

    public final List<Brand> component6() {
        return this.brands;
    }

    public final List<BrandCategorySlotsComponent> component7() {
        return this.brandCategorySlotsComponents;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FallbackTileImage getFallbackTileImage() {
        return this.fallbackTileImage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFallbackTileUrl() {
        return this.fallbackTileUrl;
    }

    public final ComponentAdaptedData copy(String uid, String componentType, String name, String content, List<BannerComponent> igcBanners, List<Brand> brands, List<BrandCategorySlotsComponent> brandCategorySlotsComponents, FallbackTileImage fallbackTileImage, String fallbackTileUrl, List<GridLayoutComponent> gridLayoutComponents, String title) {
        return new ComponentAdaptedData(uid, componentType, name, content, igcBanners, brands, brandCategorySlotsComponents, fallbackTileImage, fallbackTileUrl, gridLayoutComponents, title);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComponentAdaptedData)) {
            return false;
        }
        ComponentAdaptedData componentAdaptedData = (ComponentAdaptedData) other;
        return s.e(this.uid, componentAdaptedData.uid) && s.e(this.componentType, componentAdaptedData.componentType) && s.e(this.name, componentAdaptedData.name) && s.e(this.content, componentAdaptedData.content) && s.e(this.igcBanners, componentAdaptedData.igcBanners) && s.e(this.brands, componentAdaptedData.brands) && s.e(this.brandCategorySlotsComponents, componentAdaptedData.brandCategorySlotsComponents) && s.e(this.fallbackTileImage, componentAdaptedData.fallbackTileImage) && s.e(this.fallbackTileUrl, componentAdaptedData.fallbackTileUrl) && s.e(this.gridLayoutComponents, componentAdaptedData.gridLayoutComponents) && s.e(this.title, componentAdaptedData.title);
    }

    public final List<BrandCategorySlotsComponent> getBrandCategorySlotsComponents() {
        return this.brandCategorySlotsComponents;
    }

    public final List<Brand> getBrands() {
        return this.brands;
    }

    /* JADX INFO: renamed from: getComponentType, reason: collision with other method in class */
    public final String m68getComponentType() {
        return this.componentType;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<BannerComponent> getExtraBanners() {
        List<BannerComponent> list = this.igcBanners;
        return (list == null || list.size() <= 3) ? u.n() : list.subList(3, list.size());
    }

    public final FallbackTileImage getFallbackTileImage() {
        return this.fallbackTileImage;
    }

    public final String getFallbackTileUrl() {
        return this.fallbackTileUrl;
    }

    public final List<GridLayoutComponent> getGridLayoutComponents() {
        return this.gridLayoutComponents;
    }

    public final List<BannerComponent> getIgcBanners() {
        return this.igcBanners;
    }

    public final List<BannerComponent> getMainBanners() {
        List<BannerComponent> list = this.igcBanners;
        return list != null ? list.subList(0, Math.min(3, list.size())) : u.n();
    }

    public final String getName() {
        return this.name;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.componentType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.content;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<BannerComponent> list = this.igcBanners;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<Brand> list2 = this.brands;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<BrandCategorySlotsComponent> list3 = this.brandCategorySlotsComponents;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        FallbackTileImage fallbackTileImage = this.fallbackTileImage;
        int iHashCode8 = (iHashCode7 + (fallbackTileImage == null ? 0 : fallbackTileImage.hashCode())) * 31;
        String str5 = this.fallbackTileUrl;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<GridLayoutComponent> list4 = this.gridLayoutComponents;
        int iHashCode10 = (iHashCode9 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str6 = this.title;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "ComponentAdaptedData(uid=" + this.uid + ", componentType=" + this.componentType + ", name=" + this.name + ", content=" + this.content + ", igcBanners=" + this.igcBanners + ", brands=" + this.brands + ", brandCategorySlotsComponents=" + this.brandCategorySlotsComponents + ", fallbackTileImage=" + this.fallbackTileImage + ", fallbackTileUrl=" + this.fallbackTileUrl + ", gridLayoutComponents=" + this.gridLayoutComponents + ", title=" + this.title + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.uid);
        dest.writeString(this.componentType);
        dest.writeString(this.name);
        dest.writeString(this.content);
        List<BannerComponent> list = this.igcBanners;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<BannerComponent> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<Brand> list2 = this.brands;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Brand> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        List<BrandCategorySlotsComponent> list3 = this.brandCategorySlotsComponents;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<BrandCategorySlotsComponent> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        FallbackTileImage fallbackTileImage = this.fallbackTileImage;
        if (fallbackTileImage == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fallbackTileImage.writeToParcel(dest, flags);
        }
        dest.writeString(this.fallbackTileUrl);
        List<GridLayoutComponent> list4 = this.gridLayoutComponents;
        if (list4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list4.size());
            Iterator<GridLayoutComponent> it4 = list4.iterator();
            while (it4.hasNext()) {
                it4.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.title);
    }

    public final ComponentType getComponentType() {
        ComponentType componentType;
        ComponentType[] componentTypeArrValues = ComponentType.values();
        int length = componentTypeArrValues.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                componentType = null;
                break;
            }
            componentType = componentTypeArrValues[i11];
            if (componentType.name().equals(this.componentType)) {
                break;
            }
            i11++;
        }
        return componentType == null ? ComponentType.Unknown : componentType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ComponentAdaptedData(String str, String str2, String str3, String str4, List list, List list2, List list3, FallbackTileImage fallbackTileImage, String str5, List list4, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        List list5;
        String str8;
        FallbackTileImage fallbackTileImage2;
        List list6;
        List list7;
        str4 = (i11 & 8) != 0 ? null : str4;
        list = (i11 & 16) != 0 ? null : list;
        if ((i11 & 32) != 0) {
            str7 = str6;
            list5 = list4;
            str8 = str5;
            fallbackTileImage2 = fallbackTileImage;
            list6 = list3;
            list7 = null;
        } else {
            str7 = str6;
            list5 = list4;
            str8 = str5;
            fallbackTileImage2 = fallbackTileImage;
            list6 = list3;
            list7 = list2;
        }
        this(str, str2, str3, str4, list, list7, list6, fallbackTileImage2, str8, list5, str7);
    }
}
