package to;

/* JADX INFO: compiled from: JsonNodeFeature.java */
/* JADX INFO: loaded from: classes4.dex */
public enum p implements k {
    READ_NULL_PROPERTIES(true),
    WRITE_NULL_PROPERTIES(true),
    STRIP_TRAILING_BIGDECIMAL_ZEROES(true);

    private static final int FEATURE_INDEX = 1;
    private final boolean _enabledByDefault;
    private final int _mask = 1 << ordinal();

    p(boolean z11) {
        this._enabledByDefault = z11;
    }

    @Override // qo.h
    public boolean a() {
        return this._enabledByDefault;
    }

    @Override // qo.h
    public int b() {
        return this._mask;
    }

    @Override // qo.h
    public boolean c(int i11) {
        return (i11 & this._mask) != 0;
    }

    @Override // to.k
    public int d() {
        return 1;
    }
}
