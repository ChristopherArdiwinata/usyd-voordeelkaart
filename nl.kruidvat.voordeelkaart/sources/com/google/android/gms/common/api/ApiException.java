package com.google.android.gms.common.api;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class ApiException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    @Deprecated
    protected final Status f15044a;

    public ApiException(@NonNull Status status) {
        int i11 = status.i();
        String strW = status.w() != null ? status.w() : "";
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 2 + String.valueOf(strW).length());
        sb2.append(i11);
        sb2.append(": ");
        sb2.append(strW);
        super(sb2.toString());
        this.f15044a = status;
    }

    @NonNull
    public Status a() {
        return this.f15044a;
    }

    public int b() {
        return this.f15044a.i();
    }
}
