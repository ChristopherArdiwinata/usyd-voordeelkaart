package com.google.zxing;

/* JADX INFO: loaded from: classes4.dex */
public final class NotFoundException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final NotFoundException f20580c;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f20580c = notFoundException;
        notFoundException.setStackTrace(ReaderException.f20582b);
    }

    private NotFoundException() {
    }
}
