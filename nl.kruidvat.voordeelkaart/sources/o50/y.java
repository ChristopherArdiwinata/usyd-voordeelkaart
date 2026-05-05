package o50;

import kotlin.reflect.jvm.internal.impl.protobuf.i;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public enum y implements i.a {
    INTERNAL(0, 0),
    PRIVATE(1, 1),
    PROTECTED(2, 2),
    PUBLIC(3, 3),
    PRIVATE_TO_THIS(4, 4),
    LOCAL(5, 5);

    private static i.b<y> internalValueMap = new i.b<y>() { // from class: o50.y.a
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public y findValueByNumber(int i11) {
            return y.a(i11);
        }
    };
    private final int value;

    y(int i11, int i12) {
        this.value = i12;
    }

    public static y a(int i11) {
        if (i11 == 0) {
            return INTERNAL;
        }
        if (i11 == 1) {
            return PRIVATE;
        }
        if (i11 == 2) {
            return PROTECTED;
        }
        if (i11 == 3) {
            return PUBLIC;
        }
        if (i11 == 4) {
            return PRIVATE_TO_THIS;
        }
        if (i11 != 5) {
            return null;
        }
        return LOCAL;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
    public final int getNumber() {
        return this.value;
    }
}
