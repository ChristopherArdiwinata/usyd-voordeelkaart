package com.onetrust.otpublishers.headless.Public.Response;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class OTResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21277d;

    public OTResponse(@NonNull String str, int i11, @NonNull String str2, String str3) {
        this.f21274a = str;
        this.f21275b = i11;
        this.f21276c = str2;
        this.f21277d = str3;
    }

    public int getResponseCode() {
        return this.f21275b;
    }

    public String getResponseData() {
        return this.f21277d;
    }

    @NonNull
    public String getResponseMessage() {
        return this.f21276c;
    }

    @NonNull
    public String getResponseType() {
        return this.f21274a;
    }

    @NonNull
    public String toString() {
        return "OTResponse{responseType='" + this.f21274a + "', responseCode=" + this.f21275b + ", responseMessage='" + this.f21276c + "', responseData='" + this.f21277d + "'}";
    }
}
