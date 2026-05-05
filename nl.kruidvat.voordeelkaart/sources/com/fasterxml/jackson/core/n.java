package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.exc.StreamConstraintsException;
import java.io.Serializable;

/* JADX INFO: compiled from: StreamReadConstraints.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static n f14832d = new n(1000, 1000, 20000000);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f14833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f14834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f14835c;

    protected n(int i11, int i12, int i13) {
        this.f14833a = i11;
        this.f14834b = i12;
        this.f14835c = i13;
    }

    public static n a() {
        return f14832d;
    }

    public void b(int i11) throws StreamConstraintsException {
        if (Math.abs(i11) > 100000) {
            throw new StreamConstraintsException(String.format("BigDecimal scale (%d) magnitude exceeds maximum allowed (%d)", Integer.valueOf(i11), 100000));
        }
    }

    public void c(int i11) throws StreamConstraintsException {
        if (i11 > this.f14834b) {
            throw new StreamConstraintsException(String.format("Number length (%d) exceeds the maximum length (%d)", Integer.valueOf(i11), Integer.valueOf(this.f14834b)));
        }
    }

    public void d(int i11) throws StreamConstraintsException {
        if (i11 > this.f14834b) {
            throw new StreamConstraintsException(String.format("Number length (%d) exceeds the maximum length (%d)", Integer.valueOf(i11), Integer.valueOf(this.f14834b)));
        }
    }

    public void e(int i11) throws StreamConstraintsException {
        if (i11 > this.f14833a) {
            throw new StreamConstraintsException(String.format("Depth (%d) exceeds the maximum allowed nesting depth (%d)", Integer.valueOf(i11), Integer.valueOf(this.f14833a)));
        }
    }

    public void f(int i11) throws StreamConstraintsException {
        if (i11 > this.f14835c) {
            throw new StreamConstraintsException(String.format("String length (%d) exceeds the maximum length (%d)", Integer.valueOf(i11), Integer.valueOf(this.f14835c)));
        }
    }
}
