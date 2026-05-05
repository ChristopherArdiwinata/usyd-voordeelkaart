package to;

/* JADX INFO: compiled from: EnumFeature.java */
/* JADX INFO: loaded from: classes4.dex */
public enum n implements k {
    READ_ENUM_KEYS_USING_INDEX(false),
    WRITE_ENUMS_TO_LOWERCASE(false);

    private static final int FEATURE_INDEX = 0;
    private final boolean _enabledByDefault;
    private final int _mask = 1 << ordinal();

    n(boolean z11) {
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
        return 0;
    }
}
