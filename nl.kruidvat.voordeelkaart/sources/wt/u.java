package wt;

import com.google.crypto.tink.shaded.protobuf.z;

/* JADX INFO: compiled from: HashType.java */
/* JADX INFO: loaded from: classes4.dex */
public enum u implements z.c {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);

    public static final int SHA1_VALUE = 1;
    public static final int SHA224_VALUE = 5;
    public static final int SHA256_VALUE = 3;
    public static final int SHA384_VALUE = 2;
    public static final int SHA512_VALUE = 4;
    public static final int UNKNOWN_HASH_VALUE = 0;
    private static final z.d<u> internalValueMap = new z.d<u>() { // from class: wt.u.a
        @Override // com.google.crypto.tink.shaded.protobuf.z.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u findValueByNumber(int i11) {
            return u.a(i11);
        }
    };
    private final int value;

    u(int i11) {
        this.value = i11;
    }

    public static u a(int i11) {
        if (i11 == 0) {
            return UNKNOWN_HASH;
        }
        if (i11 == 1) {
            return SHA1;
        }
        if (i11 == 2) {
            return SHA384;
        }
        if (i11 == 3) {
            return SHA256;
        }
        if (i11 == 4) {
            return SHA512;
        }
        if (i11 != 5) {
            return null;
        }
        return SHA224;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
