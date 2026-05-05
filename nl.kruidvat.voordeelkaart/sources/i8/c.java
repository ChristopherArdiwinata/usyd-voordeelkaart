package i8;

import androidx.glance.appwidget.protobuf.y;

/* JADX INFO: compiled from: LayoutProto.java */
/* JADX INFO: loaded from: classes3.dex */
public enum c implements y.a {
    UNKNOWN_DIMENSION_TYPE(0),
    EXACT(1),
    WRAP(2),
    FILL(3),
    EXPAND(4),
    UNRECOGNIZED(-1);

    public static final int EXACT_VALUE = 1;
    public static final int EXPAND_VALUE = 4;
    public static final int FILL_VALUE = 3;
    public static final int UNKNOWN_DIMENSION_TYPE_VALUE = 0;
    public static final int WRAP_VALUE = 2;
    private static final y.b<c> internalValueMap = new y.b<c>() { // from class: i8.c.a
        @Override // androidx.glance.appwidget.protobuf.y.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c findValueByNumber(int i11) {
            return c.b(i11);
        }
    };
    private final int value;

    c(int i11) {
        this.value = i11;
    }

    public static c b(int i11) {
        if (i11 == 0) {
            return UNKNOWN_DIMENSION_TYPE;
        }
        if (i11 == 1) {
            return EXACT;
        }
        if (i11 == 2) {
            return WRAP;
        }
        if (i11 == 3) {
            return FILL;
        }
        if (i11 != 4) {
            return null;
        }
        return EXPAND;
    }

    @Override // androidx.glance.appwidget.protobuf.y.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
