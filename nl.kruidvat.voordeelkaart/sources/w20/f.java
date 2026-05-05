package w20;

/* JADX INFO: compiled from: RenderingMode.java */
/* JADX INFO: loaded from: classes5.dex */
public enum f {
    FILL(0),
    STROKE(1),
    FILL_STROKE(2),
    NEITHER(3),
    FILL_CLIP(4),
    STROKE_CLIP(5),
    FILL_STROKE_CLIP(6),
    NEITHER_CLIP(7);

    private static final f[] VALUES = values();
    private final int value;

    f(int i11) {
        this.value = i11;
    }

    public static f a(int i11) {
        return VALUES[i11];
    }
}
