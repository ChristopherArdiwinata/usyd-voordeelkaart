package com.ovolab.criteo.configuration;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/ovolab/criteo/configuration/CriteoDynamicConfiguration;", "", "hasOneTrustPermission", "", "customerId", "", "customCookies", "noLog", "(ZLjava/lang/String;Ljava/lang/String;Z)V", "getCustomCookies", "()Ljava/lang/String;", "getCustomerId", "getHasOneTrustPermission", "()Z", "getNoLog", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoDynamicConfiguration {
    private final String customCookies;
    private final String customerId;
    private final boolean hasOneTrustPermission;
    private final boolean noLog;

    public CriteoDynamicConfiguration() {
        this(false, null, null, false, 15, null);
    }

    public static /* synthetic */ CriteoDynamicConfiguration copy$default(CriteoDynamicConfiguration criteoDynamicConfiguration, boolean z11, String str, String str2, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = criteoDynamicConfiguration.hasOneTrustPermission;
        }
        if ((i11 & 2) != 0) {
            str = criteoDynamicConfiguration.customerId;
        }
        if ((i11 & 4) != 0) {
            str2 = criteoDynamicConfiguration.customCookies;
        }
        if ((i11 & 8) != 0) {
            z12 = criteoDynamicConfiguration.noLog;
        }
        return criteoDynamicConfiguration.copy(z11, str, str2, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasOneTrustPermission() {
        return this.hasOneTrustPermission;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCustomCookies() {
        return this.customCookies;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNoLog() {
        return this.noLog;
    }

    public final CriteoDynamicConfiguration copy(boolean hasOneTrustPermission, String customerId, String customCookies, boolean noLog) {
        return new CriteoDynamicConfiguration(hasOneTrustPermission, customerId, customCookies, noLog);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoDynamicConfiguration)) {
            return false;
        }
        CriteoDynamicConfiguration criteoDynamicConfiguration = (CriteoDynamicConfiguration) other;
        return this.hasOneTrustPermission == criteoDynamicConfiguration.hasOneTrustPermission && s.e(this.customerId, criteoDynamicConfiguration.customerId) && s.e(this.customCookies, criteoDynamicConfiguration.customCookies) && this.noLog == criteoDynamicConfiguration.noLog;
    }

    public final String getCustomCookies() {
        return this.customCookies;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final boolean getHasOneTrustPermission() {
        return this.hasOneTrustPermission;
    }

    public final boolean getNoLog() {
        return this.noLog;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.hasOneTrustPermission) * 31;
        String str = this.customerId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.customCookies;
        return Boolean.hashCode(this.noLog) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "CriteoDynamicConfiguration(hasOneTrustPermission=" + this.hasOneTrustPermission + ", customerId=" + this.customerId + ", customCookies=" + this.customCookies + ", noLog=" + this.noLog + ')';
    }

    public CriteoDynamicConfiguration(boolean z11, String str, String str2, boolean z12) {
        this.hasOneTrustPermission = z11;
        this.customerId = str;
        this.customCookies = str2;
        this.noLog = z12;
    }

    public /* synthetic */ CriteoDynamicConfiguration(boolean z11, String str, String str2, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? false : z12);
    }
}
