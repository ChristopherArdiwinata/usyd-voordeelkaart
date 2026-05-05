package i8;

import androidx.glance.appwidget.protobuf.y;

/* JADX INFO: compiled from: LayoutProto.java */
/* JADX INFO: loaded from: classes3.dex */
public enum j implements y.a {
    UNSPECIFIED_VERTICAL_ALIGNMENT(0),
    TOP(1),
    CENTER_VERTICALLY(2),
    BOTTOM(3),
    UNRECOGNIZED(-1);

    public static final int BOTTOM_VALUE = 3;
    public static final int CENTER_VERTICALLY_VALUE = 2;
    public static final int TOP_VALUE = 1;
    public static final int UNSPECIFIED_VERTICAL_ALIGNMENT_VALUE = 0;
    private static final y.b<j> internalValueMap = new y.b<j>() { // from class: i8.j.a
        @Override // androidx.glance.appwidget.protobuf.y.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j findValueByNumber(int i11) {
            return j.b(i11);
        }
    };
    private final int value;

    j(int i11) {
        this.value = i11;
    }

    public static j b(int i11) {
        if (i11 == 0) {
            return UNSPECIFIED_VERTICAL_ALIGNMENT;
        }
        if (i11 == 1) {
            return TOP;
        }
        if (i11 == 2) {
            return CENTER_VERTICALLY;
        }
        if (i11 != 3) {
            return null;
        }
        return BOTTOM;
    }

    @Override // androidx.glance.appwidget.protobuf.y.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
