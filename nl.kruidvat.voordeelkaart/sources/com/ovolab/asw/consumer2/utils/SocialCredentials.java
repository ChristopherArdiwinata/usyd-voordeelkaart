package com.ovolab.asw.consumer2.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: SocialCredentials.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u0003H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/ovolab/asw/consumer2/utils/SocialCredentials;", "", "accessToken", "", "providerId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getProviderId", "toString", "utils_appRelease"}, k = 1, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class SocialCredentials {
    private final String accessToken;
    private final String providerId;

    public SocialCredentials(String str, String str2) {
        this.accessToken = str;
        this.providerId = str2;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public String toString() {
        return "accessToken " + this.accessToken;
    }
}
