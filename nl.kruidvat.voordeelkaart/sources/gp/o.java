package gp;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: FileSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class o extends i0<File> {
    public o() {
        super(File.class);
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void f(File file, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        eVar.v2(file.getAbsolutePath());
    }
}
