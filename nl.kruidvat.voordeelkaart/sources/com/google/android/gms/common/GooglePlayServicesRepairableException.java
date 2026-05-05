package com.google.android.gms.common;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class GooglePlayServicesRepairableException extends UserRecoverableException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15032b;

    public GooglePlayServicesRepairableException(int i11, @NonNull String str, @NonNull Intent intent) {
        super(str, intent);
        this.f15032b = i11;
    }
}
