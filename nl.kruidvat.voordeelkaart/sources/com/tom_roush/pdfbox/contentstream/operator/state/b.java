package com.tom_roush.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: Restore.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends e20.c {
    @Override // e20.c
    public String b() {
        return "Q";
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) throws IOException {
        if (this.f24709a.g() <= 1) {
            throw new EmptyGraphicsStackException();
        }
        this.f24709a.y();
    }
}
