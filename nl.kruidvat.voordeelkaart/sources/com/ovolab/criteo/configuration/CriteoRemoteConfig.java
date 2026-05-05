package com.ovolab.criteo.configuration;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u001e\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u001e\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ¾\u0001\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0014J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020%HÖ\u0001¢\u0006\u0004\b,\u0010'J \u00101\u001a\u0002002\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020%HÖ\u0001¢\u0006\u0004\b1\u00102R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b5\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b6\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b7\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b8\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b9\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b:\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\b<\u0010\u001cR\u001a\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\b=\u0010\u001cR(\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010>\u001a\u0004\b?\u0010\u001fR(\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\b@\u0010\u001fR(\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010>\u001a\u0004\bA\u0010\u001f¨\u0006B"}, d2 = {"Lcom/ovolab/criteo/configuration/CriteoRemoteConfig;", "Landroid/os/Parcelable;", "", "baseUrl", "defaultProductRenderPositions", "defaultProductRenderSearchPositions", "defaultButterflyRenderLinePositions", "defaultButterflyRenderSearchLinePositions", "defaultMidBannerRenderPosition", "defaultPartnerId", "", "shouldEnableNoLog", "enabled", "", "sponsoredGridAdPosition", "sponsoredGridPrdPosition", "partnerIdKeys", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Z", "component9", "component10", "()Ljava/util/Map;", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Map;Ljava/util/Map;Ljava/util/Map;)Lcom/ovolab/criteo/configuration/CriteoRemoteConfig;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getBaseUrl", "getDefaultProductRenderPositions", "getDefaultProductRenderSearchPositions", "getDefaultButterflyRenderLinePositions", "getDefaultButterflyRenderSearchLinePositions", "getDefaultMidBannerRenderPosition", "getDefaultPartnerId", "Z", "getShouldEnableNoLog", "getEnabled", "Ljava/util/Map;", "getSponsoredGridAdPosition", "getSponsoredGridPrdPosition", "getPartnerIdKeys", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoRemoteConfig implements Parcelable {
    public static final Parcelable.Creator<CriteoRemoteConfig> CREATOR = new a();

    @SerializedName("BaseUrl")
    private final String baseUrl;

    @SerializedName("DefaultButterflyRenderLinePositions")
    private final String defaultButterflyRenderLinePositions;

    @SerializedName("DefaultButterflyRenderSearchLinePositions")
    private final String defaultButterflyRenderSearchLinePositions;

    @SerializedName("DefaultMidBannerRenderPosition")
    private final String defaultMidBannerRenderPosition;

    @SerializedName("DefaultPartnerId")
    private final String defaultPartnerId;

    @SerializedName("DefaultProductRenderPositions")
    private final String defaultProductRenderPositions;

    @SerializedName("DefaultProductRenderSearchPositions")
    private final String defaultProductRenderSearchPositions;

    @SerializedName("Enabled")
    private final boolean enabled;

    @SerializedName("PartnerIdKeys")
    private final Map<String, String> partnerIdKeys;

    @SerializedName("ShouldEnableNoLog")
    private final boolean shouldEnableNoLog;

    @SerializedName("SponsoredGridAdPosition")
    private final Map<String, String> sponsoredGridAdPosition;

    @SerializedName("SponsoredGridPrdPosition")
    private final Map<String, String> sponsoredGridPrdPosition;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<CriteoRemoteConfig> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CriteoRemoteConfig createFromParcel(Parcel parcel) {
            int i11;
            LinkedHashMap linkedHashMap;
            LinkedHashMap linkedHashMap2;
            LinkedHashMap linkedHashMap3;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                i11 = 0;
                z11 = true;
            } else {
                i11 = 0;
            }
            boolean z12 = parcel.readInt() == 0 ? i11 : 1;
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i12 = parcel.readInt();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(i12);
                for (int i13 = i11; i13 != i12; i13++) {
                    linkedHashMap4.put(parcel.readString(), parcel.readString());
                }
                linkedHashMap = linkedHashMap4;
            }
            if (parcel.readInt() == 0) {
                linkedHashMap2 = null;
            } else {
                int i14 = parcel.readInt();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(i14);
                for (int i15 = 0; i15 != i14; i15++) {
                    linkedHashMap5.put(parcel.readString(), parcel.readString());
                }
                linkedHashMap2 = linkedHashMap5;
            }
            if (parcel.readInt() == 0) {
                linkedHashMap3 = null;
            } else {
                int i16 = parcel.readInt();
                linkedHashMap3 = new LinkedHashMap(i16);
                int i17 = 0;
                while (i17 != i16) {
                    linkedHashMap3.put(parcel.readString(), parcel.readString());
                    i17++;
                    i16 = i16;
                }
            }
            return new CriteoRemoteConfig(string, string2, string3, string4, string5, string6, string7, z11, z12, linkedHashMap, linkedHashMap2, linkedHashMap3);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CriteoRemoteConfig[] newArray(int i11) {
            return new CriteoRemoteConfig[i11];
        }
    }

    public CriteoRemoteConfig() {
        this(null, null, null, null, null, null, null, false, false, null, null, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CriteoRemoteConfig copy$default(CriteoRemoteConfig criteoRemoteConfig, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z11, boolean z12, Map map, Map map2, Map map3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = criteoRemoteConfig.baseUrl;
        }
        if ((i11 & 2) != 0) {
            str2 = criteoRemoteConfig.defaultProductRenderPositions;
        }
        if ((i11 & 4) != 0) {
            str3 = criteoRemoteConfig.defaultProductRenderSearchPositions;
        }
        if ((i11 & 8) != 0) {
            str4 = criteoRemoteConfig.defaultButterflyRenderLinePositions;
        }
        if ((i11 & 16) != 0) {
            str5 = criteoRemoteConfig.defaultButterflyRenderSearchLinePositions;
        }
        if ((i11 & 32) != 0) {
            str6 = criteoRemoteConfig.defaultMidBannerRenderPosition;
        }
        if ((i11 & 64) != 0) {
            str7 = criteoRemoteConfig.defaultPartnerId;
        }
        if ((i11 & 128) != 0) {
            z11 = criteoRemoteConfig.shouldEnableNoLog;
        }
        if ((i11 & 256) != 0) {
            z12 = criteoRemoteConfig.enabled;
        }
        if ((i11 & 512) != 0) {
            map = criteoRemoteConfig.sponsoredGridAdPosition;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            map2 = criteoRemoteConfig.sponsoredGridPrdPosition;
        }
        if ((i11 & 2048) != 0) {
            map3 = criteoRemoteConfig.partnerIdKeys;
        }
        Map map4 = map2;
        Map map5 = map3;
        boolean z13 = z12;
        Map map6 = map;
        String str8 = str7;
        boolean z14 = z11;
        String str9 = str5;
        String str10 = str6;
        return criteoRemoteConfig.copy(str, str2, str3, str4, str9, str10, str8, z14, z13, map6, map4, map5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final Map<String, String> component10() {
        return this.sponsoredGridAdPosition;
    }

    public final Map<String, String> component11() {
        return this.sponsoredGridPrdPosition;
    }

    public final Map<String, String> component12() {
        return this.partnerIdKeys;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDefaultProductRenderPositions() {
        return this.defaultProductRenderPositions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDefaultProductRenderSearchPositions() {
        return this.defaultProductRenderSearchPositions;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDefaultButterflyRenderLinePositions() {
        return this.defaultButterflyRenderLinePositions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDefaultButterflyRenderSearchLinePositions() {
        return this.defaultButterflyRenderSearchLinePositions;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDefaultMidBannerRenderPosition() {
        return this.defaultMidBannerRenderPosition;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDefaultPartnerId() {
        return this.defaultPartnerId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShouldEnableNoLog() {
        return this.shouldEnableNoLog;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final CriteoRemoteConfig copy(String baseUrl, String defaultProductRenderPositions, String defaultProductRenderSearchPositions, String defaultButterflyRenderLinePositions, String defaultButterflyRenderSearchLinePositions, String defaultMidBannerRenderPosition, String defaultPartnerId, boolean shouldEnableNoLog, boolean enabled, Map<String, String> sponsoredGridAdPosition, Map<String, String> sponsoredGridPrdPosition, Map<String, String> partnerIdKeys) {
        s.i(baseUrl, "baseUrl");
        return new CriteoRemoteConfig(baseUrl, defaultProductRenderPositions, defaultProductRenderSearchPositions, defaultButterflyRenderLinePositions, defaultButterflyRenderSearchLinePositions, defaultMidBannerRenderPosition, defaultPartnerId, shouldEnableNoLog, enabled, sponsoredGridAdPosition, sponsoredGridPrdPosition, partnerIdKeys);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoRemoteConfig)) {
            return false;
        }
        CriteoRemoteConfig criteoRemoteConfig = (CriteoRemoteConfig) other;
        return s.e(this.baseUrl, criteoRemoteConfig.baseUrl) && s.e(this.defaultProductRenderPositions, criteoRemoteConfig.defaultProductRenderPositions) && s.e(this.defaultProductRenderSearchPositions, criteoRemoteConfig.defaultProductRenderSearchPositions) && s.e(this.defaultButterflyRenderLinePositions, criteoRemoteConfig.defaultButterflyRenderLinePositions) && s.e(this.defaultButterflyRenderSearchLinePositions, criteoRemoteConfig.defaultButterflyRenderSearchLinePositions) && s.e(this.defaultMidBannerRenderPosition, criteoRemoteConfig.defaultMidBannerRenderPosition) && s.e(this.defaultPartnerId, criteoRemoteConfig.defaultPartnerId) && this.shouldEnableNoLog == criteoRemoteConfig.shouldEnableNoLog && this.enabled == criteoRemoteConfig.enabled && s.e(this.sponsoredGridAdPosition, criteoRemoteConfig.sponsoredGridAdPosition) && s.e(this.sponsoredGridPrdPosition, criteoRemoteConfig.sponsoredGridPrdPosition) && s.e(this.partnerIdKeys, criteoRemoteConfig.partnerIdKeys);
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getDefaultButterflyRenderLinePositions() {
        return this.defaultButterflyRenderLinePositions;
    }

    public final String getDefaultButterflyRenderSearchLinePositions() {
        return this.defaultButterflyRenderSearchLinePositions;
    }

    public final String getDefaultMidBannerRenderPosition() {
        return this.defaultMidBannerRenderPosition;
    }

    public final String getDefaultPartnerId() {
        return this.defaultPartnerId;
    }

    public final String getDefaultProductRenderPositions() {
        return this.defaultProductRenderPositions;
    }

    public final String getDefaultProductRenderSearchPositions() {
        return this.defaultProductRenderSearchPositions;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Map<String, String> getPartnerIdKeys() {
        return this.partnerIdKeys;
    }

    public final boolean getShouldEnableNoLog() {
        return this.shouldEnableNoLog;
    }

    public final Map<String, String> getSponsoredGridAdPosition() {
        return this.sponsoredGridAdPosition;
    }

    public final Map<String, String> getSponsoredGridPrdPosition() {
        return this.sponsoredGridPrdPosition;
    }

    public int hashCode() {
        int iHashCode = this.baseUrl.hashCode() * 31;
        String str = this.defaultProductRenderPositions;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.defaultProductRenderSearchPositions;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.defaultButterflyRenderLinePositions;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.defaultButterflyRenderSearchLinePositions;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.defaultMidBannerRenderPosition;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.defaultPartnerId;
        int iHashCode7 = (Boolean.hashCode(this.enabled) + ((Boolean.hashCode(this.shouldEnableNoLog) + ((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31)) * 31;
        Map<String, String> map = this.sponsoredGridAdPosition;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.sponsoredGridPrdPosition;
        int iHashCode9 = (iHashCode8 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.partnerIdKeys;
        return iHashCode9 + (map3 != null ? map3.hashCode() : 0);
    }

    public String toString() {
        return "CriteoRemoteConfig(baseUrl=" + this.baseUrl + ", defaultProductRenderPositions=" + this.defaultProductRenderPositions + ", defaultProductRenderSearchPositions=" + this.defaultProductRenderSearchPositions + ", defaultButterflyRenderLinePositions=" + this.defaultButterflyRenderLinePositions + ", defaultButterflyRenderSearchLinePositions=" + this.defaultButterflyRenderSearchLinePositions + ", defaultMidBannerRenderPosition=" + this.defaultMidBannerRenderPosition + ", defaultPartnerId=" + this.defaultPartnerId + ", shouldEnableNoLog=" + this.shouldEnableNoLog + ", enabled=" + this.enabled + ", sponsoredGridAdPosition=" + this.sponsoredGridAdPosition + ", sponsoredGridPrdPosition=" + this.sponsoredGridPrdPosition + ", partnerIdKeys=" + this.partnerIdKeys + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeString(this.baseUrl);
        parcel.writeString(this.defaultProductRenderPositions);
        parcel.writeString(this.defaultProductRenderSearchPositions);
        parcel.writeString(this.defaultButterflyRenderLinePositions);
        parcel.writeString(this.defaultButterflyRenderSearchLinePositions);
        parcel.writeString(this.defaultMidBannerRenderPosition);
        parcel.writeString(this.defaultPartnerId);
        parcel.writeInt(this.shouldEnableNoLog ? 1 : 0);
        parcel.writeInt(this.enabled ? 1 : 0);
        Map<String, String> map = this.sponsoredGridAdPosition;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeString(entry.getValue());
            }
        }
        Map<String, String> map2 = this.sponsoredGridPrdPosition;
        if (map2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map2.size());
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                parcel.writeString(entry2.getKey());
                parcel.writeString(entry2.getValue());
            }
        }
        Map<String, String> map3 = this.partnerIdKeys;
        if (map3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map3.size());
        for (Map.Entry<String, String> entry3 : map3.entrySet()) {
            parcel.writeString(entry3.getKey());
            parcel.writeString(entry3.getValue());
        }
    }

    public CriteoRemoteConfig(String baseUrl, String str, String str2, String str3, String str4, String str5, String str6, boolean z11, boolean z12, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        s.i(baseUrl, "baseUrl");
        this.baseUrl = baseUrl;
        this.defaultProductRenderPositions = str;
        this.defaultProductRenderSearchPositions = str2;
        this.defaultButterflyRenderLinePositions = str3;
        this.defaultButterflyRenderSearchLinePositions = str4;
        this.defaultMidBannerRenderPosition = str5;
        this.defaultPartnerId = str6;
        this.shouldEnableNoLog = z11;
        this.enabled = z12;
        this.sponsoredGridAdPosition = map;
        this.sponsoredGridPrdPosition = map2;
        this.partnerIdKeys = map3;
    }

    public /* synthetic */ CriteoRemoteConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z11, boolean z12, Map map, Map map2, Map map3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? false : z11, (i11 & 256) != 0 ? true : z12, (i11 & 512) != 0 ? r0.i() : map, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? r0.i() : map2, (i11 & 2048) != 0 ? r0.i() : map3);
    }
}
