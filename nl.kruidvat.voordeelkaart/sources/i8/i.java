package i8;

import androidx.glance.appwidget.protobuf.y;

/* JADX INFO: compiled from: LayoutProto.java */
/* JADX INFO: loaded from: classes3.dex */
public enum i implements y.a {
    DEFAULT_IDENTITY(0),
    BACKGROUND_NODE(1),
    UNRECOGNIZED(-1);

    public static final int BACKGROUND_NODE_VALUE = 1;
    public static final int DEFAULT_IDENTITY_VALUE = 0;
    private static final y.b<i> internalValueMap = new y.b<i>() { // from class: i8.i.a
        @Override // androidx.glance.appwidget.protobuf.y.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i findValueByNumber(int i11) {
            return i.b(i11);
        }
    };
    private final int value;

    i(int i11) {
        this.value = i11;
    }

    public static i b(int i11) {
        if (i11 == 0) {
            return DEFAULT_IDENTITY;
        }
        if (i11 != 1) {
            return null;
        }
        return BACKGROUND_NODE;
    }

    @Override // androidx.glance.appwidget.protobuf.y.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
