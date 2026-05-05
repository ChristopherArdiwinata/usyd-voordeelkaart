package com.google.zxing;

/* JADX INFO: loaded from: classes4.dex */
public final class FormatException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FormatException f20579c;

    static {
        FormatException formatException = new FormatException();
        f20579c = formatException;
        formatException.setStackTrace(ReaderException.f20582b);
    }

    private FormatException() {
    }

    public static FormatException a() {
        return ReaderException.f20581a ? new FormatException() : f20579c;
    }
}
