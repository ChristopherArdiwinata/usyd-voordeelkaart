package i8;

import androidx.glance.appwidget.protobuf.y;

/* JADX INFO: compiled from: LayoutProto.java */
/* JADX INFO: loaded from: classes3.dex */
public enum b implements y.a {
    UNSPECIFIED_CONTENT_SCALE(0),
    FIT(1),
    CROP(2),
    FILL_BOUNDS(3),
    UNRECOGNIZED(-1);

    public static final int CROP_VALUE = 2;
    public static final int FILL_BOUNDS_VALUE = 3;
    public static final int FIT_VALUE = 1;
    public static final int UNSPECIFIED_CONTENT_SCALE_VALUE = 0;
    private static final y.b<b> internalValueMap = new y.b<b>() { // from class: i8.b.a
        @Override // androidx.glance.appwidget.protobuf.y.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b findValueByNumber(int i11) {
            return b.b(i11);
        }
    };
    private final int value;

    b(int i11) {
        this.value = i11;
    }

    public static b b(int i11) {
        if (i11 == 0) {
            return UNSPECIFIED_CONTENT_SCALE;
        }
        if (i11 == 1) {
            return FIT;
        }
        if (i11 == 2) {
            return CROP;
        }
        if (i11 != 3) {
            return null;
        }
        return FILL_BOUNDS;
    }

    @Override // androidx.glance.appwidget.protobuf.y.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
