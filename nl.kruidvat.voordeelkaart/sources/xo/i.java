package xo;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import wo.g0;

/* JADX INFO: compiled from: NioPathDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class i extends g0<Path> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f87706e;

    static {
        File[] fileArrListRoots = File.listRoots();
        int length = fileArrListRoots.length;
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            String path = fileArrListRoots[i11].getPath();
            if (path.length() >= 2 && Character.isLetter(path.charAt(0)) && path.charAt(1) == ':') {
                z11 = true;
                break;
            }
            i11++;
        }
        f87706e = z11;
    }

    public i() {
        super((Class<?>) b.a());
    }

    @Override // ro.l
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public Path e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (!gVar.f2(com.fasterxml.jackson.core.i.VALUE_STRING)) {
            return f.a(gVar2.g0(b.a(), gVar));
        }
        String strR1 = gVar.R1();
        if (strR1.indexOf(58) < 0) {
            return Paths.get(strR1, new String[0]);
        }
        if (f87706e && strR1.length() >= 2 && Character.isLetter(strR1.charAt(0)) && strR1.charAt(1) == ':') {
            return Paths.get(strR1, new String[0]);
        }
        try {
            URI uri = new URI(strR1);
            try {
                return Paths.get(uri);
            } catch (FileSystemNotFoundException e11) {
                try {
                    String scheme = uri.getScheme();
                    Iterator it = ServiceLoader.load(g.a()).iterator();
                    while (it.hasNext()) {
                        FileSystemProvider fileSystemProviderA = h.a(it.next());
                        if (fileSystemProviderA.getScheme().equalsIgnoreCase(scheme)) {
                            return fileSystemProviderA.getPath(uri);
                        }
                    }
                    return f.a(gVar2.b0(o(), strR1, e11));
                } catch (ServiceConfigurationError e12) {
                    e12.addSuppressed(e11);
                    return f.a(gVar2.b0(o(), strR1, e12));
                }
            } catch (Exception e13) {
                return f.a(gVar2.b0(o(), strR1, e13));
            }
        } catch (URISyntaxException e14) {
            return f.a(gVar2.b0(o(), strR1, e14));
        }
    }
}
