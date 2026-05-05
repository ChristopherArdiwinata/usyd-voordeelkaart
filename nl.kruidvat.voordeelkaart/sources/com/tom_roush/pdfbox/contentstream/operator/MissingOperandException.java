package com.tom_roush.pdfbox.contentstream.operator;

import e20.b;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class MissingOperandException extends IOException {
    public MissingOperandException(b bVar, List<g20.b> list) {
        super("Operator " + bVar.b() + " has too few operands: " + list);
    }
}
