package op;

import androidx.annotation.NonNull;
import op.e;

/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o {

    /* JADX INFO: compiled from: ClientInfo.java */
    public static abstract class a {
        @NonNull
        public abstract o a();

        @NonNull
        public abstract a b(op.a aVar);

        @NonNull
        public abstract a c(b bVar);
    }

    /* JADX INFO: compiled from: ClientInfo.java */
    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);

        private final int value;

        b(int i11) {
            this.value = i11;
        }
    }

    @NonNull
    public static a a() {
        return new e.b();
    }

    public abstract op.a b();

    public abstract b c();
}
