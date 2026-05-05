package g20;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: COSInputStream.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h20.i> f30872a;

    /* JADX INFO: compiled from: COSInputStream.java */
    class a extends i20.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i20.c f30873c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i20.f fVar, i20.c cVar) {
            super(fVar);
            this.f30873c = cVar;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f30873c.close();
        }
    }

    private g(InputStream inputStream, List<h20.i> list) {
        super(inputStream);
        this.f30872a = list;
    }

    static g e(List<h20.j> list, d dVar, InputStream inputStream, i20.h hVar, h20.h hVar2) throws IOException {
        d dVar2;
        h20.h hVar3;
        InputStream byteArrayInputStream;
        if (list.isEmpty()) {
            return new g(inputStream, Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 1 && new HashSet(list).size() != list.size()) {
            throw new IOException("Duplicate");
        }
        InputStream inputStream2 = inputStream;
        int i11 = 0;
        while (i11 < list.size()) {
            if (hVar != null) {
                i20.c cVarF = hVar.f();
                dVar2 = dVar;
                hVar3 = hVar2;
                arrayList.add(list.get(i11).b(inputStream2, new i20.e(cVarF), dVar2, i11, hVar3));
                byteArrayInputStream = new a(cVarF, cVarF);
            } else {
                dVar2 = dVar;
                hVar3 = hVar2;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                arrayList.add(list.get(i11).b(inputStream2, byteArrayOutputStream, dVar2, i11, hVar3));
                byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            }
            inputStream2 = byteArrayInputStream;
            i11++;
            dVar = dVar2;
            hVar2 = hVar3;
        }
        return new g(inputStream2, arrayList);
    }

    public h20.i f() {
        if (this.f30872a.isEmpty()) {
            return h20.i.f34100c;
        }
        return this.f30872a.get(r0.size() - 1);
    }
}
