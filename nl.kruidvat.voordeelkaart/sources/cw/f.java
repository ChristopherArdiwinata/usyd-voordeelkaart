package cw;

import androidx.annotation.NonNull;
import cw.b;

/* JADX INFO: compiled from: TokenResult.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: compiled from: TokenResult.java */
    public static abstract class a {
        @NonNull
        public abstract f a();

        @NonNull
        public abstract a b(@NonNull b bVar);

        @NonNull
        public abstract a c(@NonNull String str);

        @NonNull
        public abstract a d(long j11);
    }

    /* JADX INFO: compiled from: TokenResult.java */
    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    @NonNull
    public static a a() {
        return new b.C0309b().d(0L);
    }

    public abstract b b();

    public abstract String c();

    @NonNull
    public abstract long d();
}
