package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class OTUXParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f21260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21261b;

    public static class OTUXParamsBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public JSONObject f21263b;

        @NonNull
        public static OTUXParamsBuilder newInstance() {
            return new OTUXParamsBuilder();
        }

        @NonNull
        public OTUXParams build() {
            return new OTUXParams(this);
        }

        @NonNull
        public OTUXParamsBuilder setOTSDKTheme(String str) {
            this.f21262a = str;
            return this;
        }

        @NonNull
        public OTUXParamsBuilder setUXParams(@NonNull JSONObject jSONObject) {
            this.f21263b = jSONObject;
            return this;
        }
    }

    public OTUXParams(@NonNull OTUXParamsBuilder oTUXParamsBuilder) {
        this.f21260a = oTUXParamsBuilder.f21263b;
        this.f21261b = oTUXParamsBuilder.f21262a;
    }

    public String getOTSDKTheme() {
        return this.f21261b;
    }

    public JSONObject getUxParam() {
        return this.f21260a;
    }

    @NonNull
    public String toString() {
        return "OTUXParams{uxParam=" + this.f21260a + ", otSDKTheme='" + this.f21261b + "'}";
    }
}
