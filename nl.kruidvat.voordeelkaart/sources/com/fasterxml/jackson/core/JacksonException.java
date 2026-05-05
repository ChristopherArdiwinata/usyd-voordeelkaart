package com.fasterxml.jackson.core;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class JacksonException extends IOException {
    protected JacksonException(String str) {
        super(str);
    }

    public abstract f a();

    public abstract String b();

    public abstract Object c();

    protected JacksonException(String str, Throwable th2) {
        super(str, th2);
    }
}
