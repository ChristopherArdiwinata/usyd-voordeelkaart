package wt;

import com.google.crypto.tink.shaded.protobuf.z;

/* JADX INFO: compiled from: OutputPrefixType.java */
/* JADX INFO: loaded from: classes4.dex */
public enum i0 implements z.c {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);

    public static final int CRUNCHY_VALUE = 4;
    public static final int LEGACY_VALUE = 2;
    public static final int RAW_VALUE = 3;
    public static final int TINK_VALUE = 1;
    public static final int UNKNOWN_PREFIX_VALUE = 0;
    private static final z.d<i0> internalValueMap = new z.d<i0>() { // from class: wt.i0.a
        @Override // com.google.crypto.tink.shaded.protobuf.z.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i0 findValueByNumber(int i11) {
            return i0.a(i11);
        }
    };
    private final int value;

    i0(int i11) {
        this.value = i11;
    }

    public static i0 a(int i11) {
        if (i11 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i11 == 1) {
            return TINK;
        }
        if (i11 == 2) {
            return LEGACY;
        }
        if (i11 == 3) {
            return RAW;
        }
        if (i11 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
