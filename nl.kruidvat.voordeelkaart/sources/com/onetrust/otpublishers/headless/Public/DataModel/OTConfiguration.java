package com.onetrust.otpublishers.headless.Public.DataModel;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import c.b;
import com.onetrust.otpublishers.headless.Public.OTBackButtonMode;
import com.onetrust.otpublishers.headless.Public.OTVendorListDismissMode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class OTConfiguration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, Typeface> f21220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f21224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f21225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Drawable f21226g;

    public static class OTConfigurationBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap<String, Typeface> f21227a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f21229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f21230d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f21231e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Drawable f21232f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Drawable f21233g;

        @NonNull
        public static OTConfigurationBuilder newInstance() {
            return new OTConfigurationBuilder();
        }

        @NonNull
        public OTConfigurationBuilder addOTTypeFace(@NonNull String str, @NonNull Typeface typeface) {
            this.f21227a.put(str, typeface);
            return this;
        }

        @NonNull
        public OTConfiguration build() {
            return new OTConfiguration(this);
        }

        @NonNull
        public OTConfigurationBuilder setBackButton(@NonNull String str) {
            this.f21228b = str;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setBannerLogo(@NonNull Drawable drawable) {
            this.f21232f = drawable;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setPCLogo(@NonNull Drawable drawable) {
            this.f21233g = drawable;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setSyncNotificationView(@NonNull View view) {
            this.f21231e = view;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setVendorListJourney(@NonNull String str) {
            this.f21229c = str;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder shouldEnableDarkMode(@NonNull String str) {
            this.f21230d = str;
            return this;
        }
    }

    public OTConfiguration(@NonNull OTConfigurationBuilder oTConfigurationBuilder) {
        this.f21220a = oTConfigurationBuilder.f21227a;
        this.f21221b = oTConfigurationBuilder.f21228b;
        this.f21222c = oTConfigurationBuilder.f21229c;
        this.f21223d = oTConfigurationBuilder.f21230d;
        this.f21224e = oTConfigurationBuilder.f21231e;
        this.f21225f = oTConfigurationBuilder.f21232f;
        this.f21226g = oTConfigurationBuilder.f21233g;
    }

    public Drawable getBannerLogo() {
        return this.f21225f;
    }

    public String getDarkModeThemeValue() {
        return this.f21223d;
    }

    public Typeface getOtTypeFaceMap(@NonNull String str) {
        if (this.f21220a.containsKey(str)) {
            return this.f21220a.get(str);
        }
        return null;
    }

    public Drawable getPcLogo() {
        return this.f21226g;
    }

    public View getView() {
        return this.f21224e;
    }

    public boolean isBannerBackButtonCloseBanner() {
        if (b.n(this.f21221b)) {
            return false;
        }
        return OTBackButtonMode.DEFAULT_CONSENT_AND_CLOSE_BANNER.equalsIgnoreCase(this.f21221b);
    }

    public boolean isBannerBackButtonDisMissUI() {
        if (b.n(this.f21221b)) {
            return false;
        }
        return OTBackButtonMode.DISMISS_BANNER.equalsIgnoreCase(this.f21221b);
    }

    public boolean isBannerBackButtonDisabled() {
        return (isBannerBackButtonDisMissUI() || isBannerBackButtonCloseBanner()) ? false : true;
    }

    public boolean isShowConfirmMyChoice() {
        if (b.n(this.f21222c)) {
            return false;
        }
        return OTVendorListDismissMode.SHOW_CONFIRM_MY_CHOICE.equalsIgnoreCase(this.f21222c);
    }

    @NonNull
    public String toString() {
        return "OTConfig{otTypeFaceMap=" + this.f21220a + "bannerBackButton=" + this.f21221b + "vendorListMode=" + this.f21222c + "darkMode=" + this.f21223d + '}';
    }

    @NonNull
    public HashMap<String, Typeface> getOtTypeFaceMap() {
        return this.f21220a;
    }
}
