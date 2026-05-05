package t10;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: CIDKeyedType2CharString.java */
/* JADX INFO: loaded from: classes5.dex */
public class o extends v {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f70431q;

    public o(y10.b bVar, String str, int i11, int i12, List<Object> list, int i13, int i14) {
        super(bVar, str, String.format(Locale.US, "%04x", Integer.valueOf(i11)), i12, list, i13, i14);
        this.f70431q = i11;
    }
}
