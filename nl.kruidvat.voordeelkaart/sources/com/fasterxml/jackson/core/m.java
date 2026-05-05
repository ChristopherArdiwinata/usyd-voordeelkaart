package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: StreamReadCapability.java */
/* JADX INFO: loaded from: classes.dex */
public enum m implements qo.h {
    DUPLICATE_PROPERTIES(false),
    SCALARS_AS_OBJECTS(false),
    UNTYPED_SCALARS(false),
    EXACT_FLOATS(false);

    private final boolean _defaultState;
    private final int _mask = 1 << ordinal();

    m(boolean z11) {
        this._defaultState = z11;
    }

    @Override // qo.h
    public boolean a() {
        return this._defaultState;
    }

    @Override // qo.h
    public int b() {
        return this._mask;
    }
}
