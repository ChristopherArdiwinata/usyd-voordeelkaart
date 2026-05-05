package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.i;

/* JADX INFO: loaded from: classes.dex */
public class JsonEOFException extends JsonParseException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final i f14829c;

    public JsonEOFException(g gVar, i iVar, String str) {
        super(gVar, str);
        this.f14829c = iVar;
    }
}
