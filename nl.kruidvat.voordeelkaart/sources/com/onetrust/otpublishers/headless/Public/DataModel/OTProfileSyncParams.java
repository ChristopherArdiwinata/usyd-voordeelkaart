package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class OTProfileSyncParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f21235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21238e;

    public static class OTProfileSyncParamsBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f21241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f21242d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f21243e;

        @NonNull
        public static OTProfileSyncParamsBuilder newInstance() {
            return new OTProfileSyncParamsBuilder();
        }

        @NonNull
        public OTProfileSyncParams build() {
            return new OTProfileSyncParams(this);
        }

        public OTProfileSyncParamsBuilder setIdentifier(@NonNull String str) {
            this.f21240b = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setSyncGroupId(@NonNull String str) {
            this.f21243e = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setSyncProfile(@NonNull String str) {
            this.f21239a = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setSyncProfileAuth(@NonNull String str) {
            this.f21241c = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setTenantId(@NonNull String str) {
            this.f21242d = str;
            return this;
        }
    }

    public OTProfileSyncParams(@NonNull OTProfileSyncParamsBuilder oTProfileSyncParamsBuilder) {
        this.f21234a = oTProfileSyncParamsBuilder.f21239a;
        this.f21235b = oTProfileSyncParamsBuilder.f21240b;
        this.f21236c = oTProfileSyncParamsBuilder.f21241c;
        this.f21237d = oTProfileSyncParamsBuilder.f21242d;
        this.f21238e = oTProfileSyncParamsBuilder.f21243e;
    }

    public String getIdentifier() {
        return this.f21235b;
    }

    public String getSyncGroupId() {
        return this.f21238e;
    }

    public String getSyncProfile() {
        return this.f21234a;
    }

    public String getSyncProfileAuth() {
        return this.f21236c;
    }

    public String getTenantId() {
        return this.f21237d;
    }

    @NonNull
    public String toString() {
        return "OTProfileSyncParams{syncProfile=" + this.f21234a + ", identifier='" + this.f21235b + "', syncProfileAuth='" + this.f21236c + "', tenantId='" + this.f21237d + "', syncGroupId='" + this.f21238e + "'}";
    }
}
