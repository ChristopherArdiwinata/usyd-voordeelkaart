package com.google.protobuf;

import com.google.protobuf.b0;

/* JADX INFO: compiled from: NullValue.java */
/* JADX INFO: loaded from: classes4.dex */
public enum d1 implements b0.c {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int NULL_VALUE_VALUE = 0;
    private static final b0.d<d1> internalValueMap = new b0.d<d1>() { // from class: com.google.protobuf.d1.a
        @Override // com.google.protobuf.b0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d1 findValueByNumber(int i11) {
            return d1.a(i11);
        }
    };
    private final int value;

    d1(int i11) {
        this.value = i11;
    }

    public static d1 a(int i11) {
        if (i11 != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    @Override // com.google.protobuf.b0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
