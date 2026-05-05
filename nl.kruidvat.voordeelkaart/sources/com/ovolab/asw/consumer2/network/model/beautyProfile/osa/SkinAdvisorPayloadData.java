package com.ovolab.asw.consumer2.network.model.beautyProfile.osa;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SkinAdvisorPayloadData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/SkinAdvisorPayloadData;", "", "data", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/SkinAdvisorUserData;", "historyId", "", "locale", "partnerId", "userId", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/SkinAdvisorUserData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getData", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/SkinAdvisorUserData;", "getHistoryId", "()Ljava/lang/String;", "getLocale", "getPartnerId", "getUserId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SkinAdvisorPayloadData {
    private final SkinAdvisorUserData data;
    private final String historyId;
    private final String locale;
    private final String partnerId;
    private final String userId;

    public SkinAdvisorPayloadData(SkinAdvisorUserData skinAdvisorUserData, String str, String str2, String str3, String str4) {
        this.data = skinAdvisorUserData;
        this.historyId = str;
        this.locale = str2;
        this.partnerId = str3;
        this.userId = str4;
    }

    public static /* synthetic */ SkinAdvisorPayloadData copy$default(SkinAdvisorPayloadData skinAdvisorPayloadData, SkinAdvisorUserData skinAdvisorUserData, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            skinAdvisorUserData = skinAdvisorPayloadData.data;
        }
        if ((i11 & 2) != 0) {
            str = skinAdvisorPayloadData.historyId;
        }
        if ((i11 & 4) != 0) {
            str2 = skinAdvisorPayloadData.locale;
        }
        if ((i11 & 8) != 0) {
            str3 = skinAdvisorPayloadData.partnerId;
        }
        if ((i11 & 16) != 0) {
            str4 = skinAdvisorPayloadData.userId;
        }
        String str5 = str4;
        String str6 = str2;
        return skinAdvisorPayloadData.copy(skinAdvisorUserData, str, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SkinAdvisorUserData getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHistoryId() {
        return this.historyId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final SkinAdvisorPayloadData copy(SkinAdvisorUserData data, String historyId, String locale, String partnerId, String userId) {
        return new SkinAdvisorPayloadData(data, historyId, locale, partnerId, userId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkinAdvisorPayloadData)) {
            return false;
        }
        SkinAdvisorPayloadData skinAdvisorPayloadData = (SkinAdvisorPayloadData) other;
        return s.e(this.data, skinAdvisorPayloadData.data) && s.e(this.historyId, skinAdvisorPayloadData.historyId) && s.e(this.locale, skinAdvisorPayloadData.locale) && s.e(this.partnerId, skinAdvisorPayloadData.partnerId) && s.e(this.userId, skinAdvisorPayloadData.userId);
    }

    public final SkinAdvisorUserData getData() {
        return this.data;
    }

    public final String getHistoryId() {
        return this.historyId;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getPartnerId() {
        return this.partnerId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        SkinAdvisorUserData skinAdvisorUserData = this.data;
        int iHashCode = (skinAdvisorUserData == null ? 0 : skinAdvisorUserData.hashCode()) * 31;
        String str = this.historyId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.locale;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.partnerId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "SkinAdvisorPayloadData(data=" + this.data + ", historyId=" + this.historyId + ", locale=" + this.locale + ", partnerId=" + this.partnerId + ", userId=" + this.userId + ')';
    }
}
