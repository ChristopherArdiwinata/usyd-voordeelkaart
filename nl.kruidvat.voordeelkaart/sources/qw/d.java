package qw;

import com.google.protobuf.b0;

/* JADX INFO: compiled from: ApplicationProcessState.java */
/* JADX INFO: loaded from: classes4.dex */
public enum d implements b0.c {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);

    public static final int APPLICATION_PROCESS_STATE_UNKNOWN_VALUE = 0;
    public static final int BACKGROUND_VALUE = 2;
    public static final int FOREGROUND_BACKGROUND_VALUE = 3;
    public static final int FOREGROUND_VALUE = 1;
    private static final b0.d<d> internalValueMap = new b0.d<d>() { // from class: qw.d.a
        @Override // com.google.protobuf.b0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d findValueByNumber(int i11) {
            return d.b(i11);
        }
    };
    private final int value;

    /* JADX INFO: compiled from: ApplicationProcessState.java */
    private static final class b implements b0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b0.e f63820a = new b();

        private b() {
        }

        @Override // com.google.protobuf.b0.e
        public boolean isInRange(int i11) {
            return d.b(i11) != null;
        }
    }

    d(int i11) {
        this.value = i11;
    }

    public static d b(int i11) {
        if (i11 == 0) {
            return APPLICATION_PROCESS_STATE_UNKNOWN;
        }
        if (i11 == 1) {
            return FOREGROUND;
        }
        if (i11 == 2) {
            return BACKGROUND;
        }
        if (i11 != 3) {
            return null;
        }
        return FOREGROUND_BACKGROUND;
    }

    public static b0.e c() {
        return b.f63820a;
    }

    @Override // com.google.protobuf.b0.c
    public final int getNumber() {
        return this.value;
    }
}
