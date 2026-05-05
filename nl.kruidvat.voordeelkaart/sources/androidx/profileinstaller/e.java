package androidx.profileinstaller;

/* JADX INFO: compiled from: FileSectionType.java */
/* JADX INFO: loaded from: classes3.dex */
enum e {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    e(long j11) {
        this.mValue = j11;
    }

    public long b() {
        return this.mValue;
    }
}
