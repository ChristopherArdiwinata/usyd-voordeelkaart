package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class OTCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21218a;

    public static class OTCacheBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21219a;

        @NonNull
        public static OTCacheBuilder newInstance() {
            return new OTCacheBuilder();
        }

        @NonNull
        public OTCache build() {
            return new OTCache(this);
        }

        @NonNull
        @Deprecated
        public OTCacheBuilder setDataSubjectIdentifier(@NonNull String str) {
            this.f21219a = str;
            return this;
        }
    }

    public OTCache(@NonNull OTCacheBuilder oTCacheBuilder) {
        this.f21218a = oTCacheBuilder.f21219a;
    }

    public String getDataSubjectIdentifier() {
        return this.f21218a;
    }

    @NonNull
    public String toString() {
        return "OTCache{dataSubjectIdentifier='" + this.f21218a + "'}";
    }
}
