package com.ovolab.criteo.model;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/ovolab/criteo/model/CriteoPlacementRendering;", "", "backgroundImage", "", "mobileBackgroundImage", "desktopBackgroundImage", "mobileLogoImage", "redirectUrl", "redirectUrlApp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundImage", "()Ljava/lang/String;", "getDesktopBackgroundImage", "getMobileBackgroundImage", "getMobileLogoImage", "getRedirectUrl", "getRedirectUrlApp", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoPlacementRendering {

    @SerializedName("background_image")
    private final String backgroundImage;

    @SerializedName("desktop_background_image")
    private final String desktopBackgroundImage;

    @SerializedName("mobile_background_image")
    private final String mobileBackgroundImage;

    @SerializedName("mobile_logo_image")
    private final String mobileLogoImage;

    @SerializedName("redirect_url")
    private final String redirectUrl;

    @SerializedName("redirect_url_app")
    private final String redirectUrlApp;

    public CriteoPlacementRendering() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CriteoPlacementRendering copy$default(CriteoPlacementRendering criteoPlacementRendering, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = criteoPlacementRendering.backgroundImage;
        }
        if ((i11 & 2) != 0) {
            str2 = criteoPlacementRendering.mobileBackgroundImage;
        }
        if ((i11 & 4) != 0) {
            str3 = criteoPlacementRendering.desktopBackgroundImage;
        }
        if ((i11 & 8) != 0) {
            str4 = criteoPlacementRendering.mobileLogoImage;
        }
        if ((i11 & 16) != 0) {
            str5 = criteoPlacementRendering.redirectUrl;
        }
        if ((i11 & 32) != 0) {
            str6 = criteoPlacementRendering.redirectUrlApp;
        }
        String str7 = str5;
        String str8 = str6;
        return criteoPlacementRendering.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMobileBackgroundImage() {
        return this.mobileBackgroundImage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDesktopBackgroundImage() {
        return this.desktopBackgroundImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMobileLogoImage() {
        return this.mobileLogoImage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRedirectUrlApp() {
        return this.redirectUrlApp;
    }

    public final CriteoPlacementRendering copy(String backgroundImage, String mobileBackgroundImage, String desktopBackgroundImage, String mobileLogoImage, String redirectUrl, String redirectUrlApp) {
        return new CriteoPlacementRendering(backgroundImage, mobileBackgroundImage, desktopBackgroundImage, mobileLogoImage, redirectUrl, redirectUrlApp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoPlacementRendering)) {
            return false;
        }
        CriteoPlacementRendering criteoPlacementRendering = (CriteoPlacementRendering) other;
        return s.e(this.backgroundImage, criteoPlacementRendering.backgroundImage) && s.e(this.mobileBackgroundImage, criteoPlacementRendering.mobileBackgroundImage) && s.e(this.desktopBackgroundImage, criteoPlacementRendering.desktopBackgroundImage) && s.e(this.mobileLogoImage, criteoPlacementRendering.mobileLogoImage) && s.e(this.redirectUrl, criteoPlacementRendering.redirectUrl) && s.e(this.redirectUrlApp, criteoPlacementRendering.redirectUrlApp);
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getDesktopBackgroundImage() {
        return this.desktopBackgroundImage;
    }

    public final String getMobileBackgroundImage() {
        return this.mobileBackgroundImage;
    }

    public final String getMobileLogoImage() {
        return this.mobileLogoImage;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final String getRedirectUrlApp() {
        return this.redirectUrlApp;
    }

    public int hashCode() {
        String str = this.backgroundImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mobileBackgroundImage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desktopBackgroundImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mobileLogoImage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.redirectUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.redirectUrlApp;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "CriteoPlacementRendering(backgroundImage=" + this.backgroundImage + ", mobileBackgroundImage=" + this.mobileBackgroundImage + ", desktopBackgroundImage=" + this.desktopBackgroundImage + ", mobileLogoImage=" + this.mobileLogoImage + ", redirectUrl=" + this.redirectUrl + ", redirectUrlApp=" + this.redirectUrlApp + ')';
    }

    public CriteoPlacementRendering(String str, String str2, String str3, String str4, String str5, String str6) {
        this.backgroundImage = str;
        this.mobileBackgroundImage = str2;
        this.desktopBackgroundImage = str3;
        this.mobileLogoImage = str4;
        this.redirectUrl = str5;
        this.redirectUrlApp = str6;
    }

    public /* synthetic */ CriteoPlacementRendering(String str, String str2, String str3, String str4, String str5, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6);
    }
}
