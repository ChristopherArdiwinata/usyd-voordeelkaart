package com.tom_roush.pdfbox.contentstream.operator.state;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class EmptyGraphicsStackException extends IOException {
    EmptyGraphicsStackException() {
        super("Cannot execute restore, the graphics stack is empty");
    }
}
