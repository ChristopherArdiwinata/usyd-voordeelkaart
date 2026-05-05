package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: CallbackException.java */
/* JADX INFO: loaded from: classes3.dex */
final class b extends RuntimeException {
    b(Throwable th2) {
        super("Unexpected exception thrown by non-Glide code", th2);
    }
}
