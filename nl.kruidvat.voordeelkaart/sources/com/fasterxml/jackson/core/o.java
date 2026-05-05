package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.g;

/* JADX INFO: compiled from: StreamReadFeature.java */
/* JADX INFO: loaded from: classes.dex */
public enum o implements qo.h {
    AUTO_CLOSE_SOURCE(g.a.AUTO_CLOSE_SOURCE),
    STRICT_DUPLICATE_DETECTION(g.a.STRICT_DUPLICATE_DETECTION),
    IGNORE_UNDEFINED(g.a.IGNORE_UNDEFINED),
    INCLUDE_SOURCE_IN_LOCATION(g.a.INCLUDE_SOURCE_IN_LOCATION),
    USE_FAST_DOUBLE_PARSER(g.a.USE_FAST_DOUBLE_PARSER),
    USE_FAST_BIG_NUMBER_PARSER(g.a.USE_FAST_BIG_NUMBER_PARSER);

    private final boolean _defaultState;
    private final g.a _mappedFeature;
    private final int _mask;

    o(g.a aVar) {
        this._mappedFeature = aVar;
        this._mask = aVar.d();
        this._defaultState = aVar.b();
    }

    @Override // qo.h
    public boolean a() {
        return this._defaultState;
    }

    @Override // qo.h
    public int b() {
        return this._mask;
    }

    public g.a h() {
        return this._mappedFeature;
    }
}
