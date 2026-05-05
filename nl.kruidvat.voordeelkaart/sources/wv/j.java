package wv;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: HeartBeatInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public interface j {

    /* JADX INFO: compiled from: HeartBeatInfo.java */
    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);

        private final int code;

        a(int i11) {
            this.code = i11;
        }

        public int b() {
            return this.code;
        }
    }

    @NonNull
    a b(@NonNull String str);
}
