package com.google.firebase.installations;

import androidx.annotation.NonNull;
import com.google.firebase.installations.a;

/* JADX INFO: compiled from: InstallationTokenResult.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: compiled from: InstallationTokenResult.java */
    public static abstract class a {
        @NonNull
        public abstract f a();

        @NonNull
        public abstract a b(@NonNull String str);

        @NonNull
        public abstract a c(long j11);

        @NonNull
        public abstract a d(long j11);
    }

    @NonNull
    public static a a() {
        return new a.b();
    }

    @NonNull
    public abstract String b();

    @NonNull
    public abstract long c();

    @NonNull
    public abstract long d();
}
