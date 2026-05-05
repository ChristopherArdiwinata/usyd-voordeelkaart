package com.google.firebase.remoteconfig;

import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseRemoteConfigServerException extends FirebaseRemoteConfigException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20023b;

    public FirebaseRemoteConfigServerException(int i11, @NonNull String str) {
        super(str);
        this.f20023b = i11;
    }

    public int a() {
        return this.f20023b;
    }

    public FirebaseRemoteConfigServerException(int i11, @NonNull String str, Throwable th2) {
        super(str, th2);
        this.f20023b = i11;
    }

    public FirebaseRemoteConfigServerException(@NonNull String str, @NonNull FirebaseRemoteConfigException.a aVar) {
        super(str, aVar);
        this.f20023b = -1;
    }

    public FirebaseRemoteConfigServerException(int i11, @NonNull String str, @NonNull FirebaseRemoteConfigException.a aVar) {
        super(str, aVar);
        this.f20023b = i11;
    }
}
