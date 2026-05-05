package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;

/* JADX INFO: loaded from: classes4.dex */
public class OTSdkParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OTProfileSyncParams f21247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OTUXParams f21248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f21249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f21250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f21251h;

    public static class SdkParamsBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f21254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public OTProfileSyncParams f21255d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f21256e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f21257f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public OTUXParams f21258g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f21259h;

        @NonNull
        public static SdkParamsBuilder newInstance() {
            return new SdkParamsBuilder();
        }

        @NonNull
        public OTSdkParams build() {
            return new OTSdkParams(this);
        }

        @NonNull
        public SdkParamsBuilder setAPIVersion(@NonNull String str) {
            this.f21254c = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setOTCountryCode(@NonNull String str) {
            this.f21252a = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setOTRegionCode(@NonNull String str) {
            this.f21253b = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setOTUXParams(@NonNull OTUXParams oTUXParams) {
            this.f21258g = oTUXParams;
            return this;
        }

        @NonNull
        @Deprecated
        public SdkParamsBuilder setOtBannerHeightRatio(@NonNull String str) {
            OTLogger.a(5, "OneTrust", "setOtBannerHeightRatio() method is deprecated and eventually will get removed from SDK. Please configure the banner height from OT admin UI template settings");
            this.f21257f = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setProfileSyncParams(@NonNull OTProfileSyncParams oTProfileSyncParams) {
            this.f21255d = oTProfileSyncParams;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setSyncWebSDKConsent(boolean z11) {
            this.f21259h = z11;
            return this;
        }

        @NonNull
        public SdkParamsBuilder shouldCreateProfile(@NonNull String str) {
            this.f21256e = str;
            return this;
        }
    }

    public OTSdkParams(@NonNull SdkParamsBuilder sdkParamsBuilder) {
        this.f21244a = sdkParamsBuilder.f21252a;
        this.f21245b = sdkParamsBuilder.f21253b;
        this.f21246c = sdkParamsBuilder.f21254c;
        this.f21247d = sdkParamsBuilder.f21255d;
        this.f21249f = sdkParamsBuilder.f21256e;
        this.f21250g = sdkParamsBuilder.f21257f;
        this.f21248e = sdkParamsBuilder.f21258g;
        this.f21251h = sdkParamsBuilder.f21259h;
    }

    public String getCreateProfile() {
        return this.f21249f;
    }

    public String getOTCountryCode() {
        return this.f21244a;
    }

    public String getOTRegionCode() {
        return this.f21245b;
    }

    public String getOTSdkAPIVersion() {
        return this.f21246c;
    }

    public OTUXParams getOTUXParams() {
        return this.f21248e;
    }

    public String getOtBannerHeight() {
        return this.f21250g;
    }

    public OTProfileSyncParams getOtProfileSyncParams() {
        return this.f21247d;
    }

    public boolean getSyncWebSDKConsent() {
        return this.f21251h;
    }
}
