package wt;

import com.google.crypto.tink.shaded.protobuf.z;

/* JADX INFO: compiled from: KeyStatusType.java */
/* JADX INFO: loaded from: classes4.dex */
public enum z implements z.c {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);

    public static final int DESTROYED_VALUE = 3;
    public static final int DISABLED_VALUE = 2;
    public static final int ENABLED_VALUE = 1;
    public static final int UNKNOWN_STATUS_VALUE = 0;
    private static final z.d<z> internalValueMap = new z.d<z>() { // from class: wt.z.a
        @Override // com.google.crypto.tink.shaded.protobuf.z.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public z findValueByNumber(int i11) {
            return z.a(i11);
        }
    };
    private final int value;

    z(int i11) {
        this.value = i11;
    }

    public static z a(int i11) {
        if (i11 == 0) {
            return UNKNOWN_STATUS;
        }
        if (i11 == 1) {
            return ENABLED;
        }
        if (i11 == 2) {
            return DISABLED;
        }
        if (i11 != 3) {
            return null;
        }
        return DESTROYED;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
