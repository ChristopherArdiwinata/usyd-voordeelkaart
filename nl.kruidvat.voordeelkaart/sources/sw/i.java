package sw;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FirebaseRemoteConfigSettings.java */
/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f69958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f69959b;

    /* JADX INFO: compiled from: FirebaseRemoteConfigSettings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f69960a = 60;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f69961b = com.google.firebase.remoteconfig.internal.m.f20117j;

        @NonNull
        public i c() {
            return new i(this);
        }

        @NonNull
        public b d(long j11) throws IllegalArgumentException {
            if (j11 < 0) {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j11)));
            }
            this.f69960a = j11;
            return this;
        }

        @NonNull
        public b e(long j11) {
            if (j11 >= 0) {
                this.f69961b = j11;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j11 + " is an invalid argument");
        }
    }

    private i(b bVar) {
        this.f69958a = bVar.f69960a;
        this.f69959b = bVar.f69961b;
    }
}
