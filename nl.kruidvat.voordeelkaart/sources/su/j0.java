package su;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: InstallIdProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public interface j0 {

    /* JADX INFO: compiled from: InstallIdProvider.java */
    public static abstract class a {
        static a a(String str, FirebaseInstallationId firebaseInstallationId) {
            return new c(str, firebaseInstallationId.getFid(), firebaseInstallationId.getAuthToken());
        }

        public static a b(String str) {
            return new c(str, null, null);
        }

        @NonNull
        public abstract String c();

        public abstract String d();

        public abstract String e();
    }

    a a();
}
