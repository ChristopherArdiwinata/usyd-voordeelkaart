package no;

import com.fasterxml.jackson.core.g;
import qo.h;

/* JADX INFO: compiled from: JsonReadFeature.java */
/* JADX INFO: loaded from: classes.dex */
public enum d implements h {
    ALLOW_JAVA_COMMENTS(false, g.a.ALLOW_COMMENTS),
    ALLOW_YAML_COMMENTS(false, g.a.ALLOW_YAML_COMMENTS),
    ALLOW_SINGLE_QUOTES(false, g.a.ALLOW_SINGLE_QUOTES),
    ALLOW_UNQUOTED_FIELD_NAMES(false, g.a.ALLOW_UNQUOTED_FIELD_NAMES),
    ALLOW_UNESCAPED_CONTROL_CHARS(false, g.a.ALLOW_UNQUOTED_CONTROL_CHARS),
    ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false, g.a.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER),
    ALLOW_LEADING_ZEROS_FOR_NUMBERS(false, g.a.ALLOW_NUMERIC_LEADING_ZEROS),
    ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS(false, g.a.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS),
    ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS(false, g.a.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS),
    ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS(false, g.a.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS),
    ALLOW_NON_NUMERIC_NUMBERS(false, g.a.ALLOW_NON_NUMERIC_NUMBERS),
    ALLOW_MISSING_VALUES(false, g.a.ALLOW_MISSING_VALUES),
    ALLOW_TRAILING_COMMA(false, g.a.ALLOW_TRAILING_COMMA);

    private final boolean _defaultState;
    private final g.a _mappedFeature;
    private final int _mask = 1 << ordinal();

    d(boolean z11, g.a aVar) {
        this._defaultState = z11;
        this._mappedFeature = aVar;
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
