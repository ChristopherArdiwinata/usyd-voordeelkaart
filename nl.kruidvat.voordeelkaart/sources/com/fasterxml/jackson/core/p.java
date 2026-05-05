package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: StreamWriteCapability.java */
/* JADX INFO: loaded from: classes.dex */
public enum p implements qo.h {
    CAN_WRITE_BINARY_NATIVELY(false),
    CAN_WRITE_FORMATTED_NUMBERS(false);

    private final boolean _defaultState;
    private final int _mask = 1 << ordinal();

    p(boolean z11) {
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
