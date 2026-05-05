package com.google.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class UninitializedMessageException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f20282a;

    public UninitializedMessageException(u0 u0Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f20282a = null;
    }

    public InvalidProtocolBufferException a() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
